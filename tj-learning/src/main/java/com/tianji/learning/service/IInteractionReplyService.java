package com.tianji.learning.service;

import com.tianji.api.dto.leanring.ReplyDTO;
import com.tianji.common.domain.dto.PageDTO;
import com.tianji.learning.domain.po.InteractionReply;
import com.baomidou.mybatisplus.extension.service.IService;
import com.tianji.learning.domain.query.ReplyPageQuery;
import com.tianji.learning.domain.vo.ReplyVO;

/**
 * <p>
 * 互动问题的回答或评论 服务类
 * </p>
 *
 * @author cwz
 * @since 2026-02-03
 */
public interface IInteractionReplyService extends IService<InteractionReply> {
        void addReplay(ReplyDTO replyDTO);
        PageDTO<ReplyVO> queryReplyPage(ReplyPageQuery replyPageQuery);
        PageDTO<ReplyVO> queryReplyAdminPage(ReplyPageQuery replyPageQuery);
        void hiddenReply(Long id, Boolean hidden);
}
