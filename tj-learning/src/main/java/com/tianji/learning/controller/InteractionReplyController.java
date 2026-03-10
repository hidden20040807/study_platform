package com.tianji.learning.controller;


import com.tianji.api.dto.leanring.QuestionFormDTO;
import com.tianji.api.dto.leanring.ReplyDTO;
import com.tianji.common.domain.dto.PageDTO;
import com.tianji.learning.domain.query.ReplyPageQuery;
import com.tianji.learning.domain.vo.ReplyVO;
import com.tianji.learning.service.IInteractionReplyService;
import com.tianji.learning.service.impl.InteractionReplyServiceImpl;
import io.swagger.annotations.ApiOperation;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;

/**
 * <p>
 * 互动问题的回答或评论 前端控制器
 * </p>
 *
 * @author cwz
 * @since 2026-02-03
 */
@RestController
@RequestMapping("/replies")
@RequiredArgsConstructor
public class InteractionReplyController {

    private final IInteractionReplyService replyService;

    @ApiOperation("新增回复")
    @PostMapping
    public void saveReply(@Valid @RequestBody ReplyDTO replyDTO){
            replyService.addReplay(replyDTO);
    }


    @ApiOperation("分页查询回复")
    @GetMapping("page")
    public PageDTO<ReplyVO> queryReplyPage( ReplyPageQuery replyPageQuery){
        return replyService.queryReplyPage(replyPageQuery);
    }
}
