package com.tianji.learning.controller;


import com.tianji.api.dto.leanring.QuestionFormDTO;
import com.tianji.api.dto.leanring.QuestionFormForPutDTO;
import com.tianji.common.domain.dto.PageDTO;
import com.tianji.learning.domain.query.QuestionPageQuery;
import com.tianji.learning.domain.vo.QuestionVO;
import com.tianji.learning.service.IInteractionQuestionService;
import io.swagger.annotations.ApiOperation;
import io.swagger.annotations.ApiParam;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;

/**
 * <p>
 * 互动提问的问题表 前端控制器
 * </p>
 *
 * @author cwz
 * @since 2026-02-03
 */
@RestController
@RequestMapping("/questions")
@RequiredArgsConstructor
public class InteractionQuestionController {
    private final IInteractionQuestionService questionService;

    @ApiOperation("新增提问")
    @PostMapping
    public void saveQuestion(@Valid @RequestBody QuestionFormDTO questionDTO){
        questionService.saveQuestion(questionDTO);
    }
    @ApiOperation("更新提问")
    @PutMapping("/{id}")
    public void modifyQuestion(@Valid @RequestBody QuestionFormForPutDTO questionDTO, @PathVariable("id") Long id){
        questionService.modifyQuestion(questionDTO,id);
    }

    @ApiOperation("分页查询互动问题")
    @GetMapping("page")
    public PageDTO<QuestionVO> queryQuestionPage(QuestionPageQuery query){
        return questionService.queryQuestionPage(query);
    }

    @ApiOperation("根据id查询问题详情")
    @GetMapping("/{id}")
    public QuestionVO queryQuestionById(@ApiParam(value = "问题id", example = "1") @PathVariable("id") Long id){
        return questionService.queryQuestionById(id);
    }

    @ApiOperation("删除提问")
    @DeleteMapping("/{id}")
    public void deleteQuestion(@ApiParam(value = "问题id", example = "1")@PathVariable("id") Long id){
        questionService.deleteQuestion(id);
    }

}
