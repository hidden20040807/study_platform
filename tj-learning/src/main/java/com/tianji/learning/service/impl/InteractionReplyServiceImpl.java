package com.tianji.learning.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.tianji.api.client.user.UserClient;
import com.tianji.api.dto.leanring.ReplyDTO;
import com.tianji.api.dto.user.UserDTO;
import com.tianji.common.autoconfigure.mq.RabbitMqHelper;
import com.tianji.common.constants.MqConstants;
import com.tianji.common.domain.dto.PageDTO;
import com.tianji.common.utils.BeanUtils;
import com.tianji.common.utils.UserContext;
import com.tianji.learning.domain.po.InteractionQuestion;
import com.tianji.learning.domain.po.InteractionReply;
import com.tianji.learning.domain.query.ReplyPageQuery;
import com.tianji.learning.domain.vo.ReplyVO;
import com.tianji.learning.mapper.InteractionReplyMapper;
import com.tianji.learning.service.IInteractionQuestionService;
import com.tianji.learning.service.IInteractionReplyService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import lombok.RequiredArgsConstructor;
import org.apache.catalina.User;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * <p>
 * 互动问题的回答或评论 服务实现类
 * </p>
 *
 * @author cwz
 * @since 2026-02-03
 */
@Service
@RequiredArgsConstructor
public class InteractionReplyServiceImpl extends ServiceImpl<InteractionReplyMapper, InteractionReply> implements IInteractionReplyService {

    private final IInteractionQuestionService questionService;
    private final UserClient userClient;
    private final RabbitMqHelper mqHelper;
    @Override
    public void addReplay(ReplyDTO replyDTO) {
        InteractionReply interactionReply= BeanUtils.copyBean(replyDTO,InteractionReply.class);
        interactionReply.setUserId(UserContext.getUser());

        if(replyDTO.getAnswerId()==null){
            //回复的是回答
            InteractionQuestion question=questionService.getById(replyDTO.getQuestionId());
            //回答数+1
            question.setAnswerTimes(question.getAnswerTimes()+1);
            question.setLatestAnswerId(interactionReply.getId());
            questionService.updateById(question);
            //增加积分
            mqHelper.send(MqConstants.Exchange.LEARNING_EXCHANGE, MqConstants.Key.QA_LIKED_TIMES_KEY, interactionReply.getUserId());
        }
        else{
            getById(interactionReply.getAnswerId());
            //回复的是评论，评论数+1
            InteractionReply parentReply=getById(interactionReply.getAnswerId());
            parentReply.setReplyTimes(parentReply.getReplyTimes()+1);
            updateById(parentReply);
        }

        if(replyDTO.getIsStudent()){
            //如果是学员回答，问题的回答数+1
            Integer answerTimes=questionService.lambdaQuery().eq(InteractionQuestion::getId,replyDTO.getQuestionId()).select(InteractionQuestion::getAnswerTimes).one().getAnswerTimes();
            questionService.update(new LambdaUpdateWrapper<InteractionQuestion>()
                    .eq(InteractionQuestion::getId,replyDTO.getQuestionId())
                    .set(InteractionQuestion::getAnswerTimes, answerTimes+1));
        }

        //存入回答
        save(interactionReply);
    }

    @Override
    public PageDTO<ReplyVO> queryReplyPage(ReplyPageQuery replyPageQuery) {
        Long questionId=replyPageQuery.getQuestionId();
        Long answerId=replyPageQuery.getAnswerId();
        if(answerId==null&&questionId==null){
           log.error("查询回答分页失败，参数错误，questionId和answerId不能同时为空");
            return PageDTO.empty(replyPageQuery.toMpPageDefaultSortByCreateTimeDesc());
        }

        Page<InteractionReply> page=null;
        if(answerId==null){
            //查询问题下的回答
            page= lambdaQuery()
                    .eq(questionId!=null,InteractionReply::getQuestionId,questionId)
                    .eq(InteractionReply::getHidden,false)
                    .page(replyPageQuery.toMpPageDefaultSortByCreateTimeDesc());

        }else{
            //查询回答下的评论
            page= lambdaQuery()
                    .eq(answerId!=null,InteractionReply::getAnswerId,answerId)
                    .eq(InteractionReply::getHidden,false)
                    .page(replyPageQuery.toMpPageDefaultSortByCreateTimeDesc());

        }
        //转换成VO
        List<InteractionReply>records= page.getRecords();
        List<ReplyVO>replyVOs=BeanUtils.copyList(records,ReplyVO.class);



        for(int i=0;i<replyVOs.size();i++){
            ReplyVO replyVO=replyVOs.get(i);
            String TargetName=userClient.queryUserById(records.get(i).getTargetUserId()).getName();
            replyVO.setTargetUserName(TargetName);
            if(!replyVO.getAnonymity()){
                //如果不是匿名，查询用户信息
                UserDTO userDTO=userClient.queryUserById(replyVO.getUserId());
                replyVO.setUserIcon(userDTO.getIcon());
                replyVO.setUserName(userDTO.getName());
                replyVO.setUserType(userDTO.getType());
            }


        }
        return PageDTO.of(page,replyVOs);
    }

    @Override
    public PageDTO<ReplyVO> queryReplyAdminPage(ReplyPageQuery replyPageQuery) {
        Long questionId=replyPageQuery.getQuestionId();
        Long answerId=replyPageQuery.getAnswerId();
        if(answerId==null&&questionId==null){
            log.error("查询回答分页失败，参数错误，questionId和answerId不能同时为空");
            return PageDTO.empty(replyPageQuery.toMpPageDefaultSortByCreateTimeDesc());
        }

        Page<InteractionReply> page=null;
        if(answerId==null){
            //查询问题下的回答
            page= lambdaQuery()
                    .eq(questionId!=null,InteractionReply::getQuestionId,questionId)
                    .page(replyPageQuery.toMpPageDefaultSortByCreateTimeDesc());

        }else{
            //查询回答下的评论
            page= lambdaQuery()
                    .eq(answerId!=null,InteractionReply::getAnswerId,answerId)
                    .page(replyPageQuery.toMpPageDefaultSortByCreateTimeDesc());

        }
        //转换成VO
        List<InteractionReply>records= page.getRecords();
        List<ReplyVO>replyVOs=BeanUtils.copyList(records,ReplyVO.class);

        for(int i=0;i<replyVOs.size();i++){
            ReplyVO replyVO=replyVOs.get(i);
            String TargetName=userClient.queryUserById(records.get(i).getTargetUserId()).getName();
            replyVO.setTargetUserName(TargetName);

            UserDTO userDTO=userClient.queryUserById(replyVO.getUserId());
            replyVO.setUserIcon(userDTO.getIcon());
            replyVO.setUserName(userDTO.getName());
            replyVO.setUserType(userDTO.getType());



        }
        return PageDTO.of(page,replyVOs);
    }

    @Override
    public void hiddenReply(Long id, Boolean hidden) {
        lambdaUpdate().eq(InteractionReply::getId,id).set(InteractionReply::getHidden,hidden).update();
        //如果隐藏的是回答，还要隐藏下面的评论
        InteractionReply interactionReply=lambdaQuery().eq(InteractionReply::getId,id).one();
        if(interactionReply.getAnswerId()==null){
            lambdaUpdate().eq(InteractionReply::getAnswerId,id).set(InteractionReply::getHidden,hidden).update();
        }

    }


}
