package com.tianji.learning.controller;

import com.tianji.common.domain.dto.PageDTO;
import com.tianji.learning.domain.query.ReplyPageQuery;
import com.tianji.learning.domain.vo.ReplyVO;
import com.tianji.learning.service.IInteractionReplyService;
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
@RequestMapping("/admin/replies")
@RequiredArgsConstructor
public class InteractionReplyAdminController {

    private final IInteractionReplyService replyService;


    @ApiOperation("分页查询回复")
    @GetMapping("page")
    public PageDTO<ReplyVO> queryReplyPage( ReplyPageQuery replyPageQuery){
        return replyService.queryReplyAdminPage(replyPageQuery);
    }

    @ApiOperation("管理端隐藏或显示回复")
    @PutMapping("/{id}/hidden/{hidden}")
    public void hiddenReply(@PathVariable("id") Long id,@PathVariable("hidden") Boolean hidden){
       replyService.hiddenReply(id,hidden);
    }
}
