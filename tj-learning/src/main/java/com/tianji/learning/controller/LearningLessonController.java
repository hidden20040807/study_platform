package com.tianji.learning.controller;


import com.tianji.api.dto.leanring.LearningPlanDTO;
import com.tianji.common.domain.dto.PageDTO;
import com.tianji.common.domain.query.PageQuery;
import com.tianji.learning.domain.vo.LearningLessonVO;
import com.tianji.learning.domain.vo.LearningPlanPageVO;
import com.tianji.learning.service.ILearningLessonService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import io.swagger.annotations.ApiParam;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;

/**
 * <p>
 * 学生课表 前端控制器
 * </p>
 *
 * @author cwz
 * @since 2025-12-09
 */
@RestController
@Api(tags = "我的课表相关接口")
@RequestMapping("/lessons")
@RequiredArgsConstructor
public class LearningLessonController {
    private final ILearningLessonService lessonService;

    @ApiOperation("查询我的课表，排序字段 latest_learn_time:学习时间排序，create_time:购买时间排序")
    @GetMapping("/page")
    public PageDTO<LearningLessonVO> queryMyLessons(PageQuery query) {
        return lessonService.queryMyLessons(query);
    }

    @GetMapping("/now")
    @ApiOperation("查询我正在学习的课程")
    public LearningLessonVO queryMyCurrentLesson() {
        return lessonService.queryMyCurrentLesson();
    }

    @DeleteMapping("/{courseId}")
    @ApiOperation("删除该用户课程的信息")
    public void deleteLesson (@ApiParam(value = "课程id",example = "1") @PathVariable String courseId){
            lessonService.deleteCourseById(courseId);
    }

    @GetMapping("/{courseId}/valid")
    @ApiOperation("根据课程id，检查当前用户的课表中是否有该课程，课程状态是否有效")
    Long isLessonValid(@ApiParam(value = "课程id",example = "1")@PathVariable("courseId") Long courseId){
        return lessonService.isLessonValid(courseId);
    }

    @GetMapping("/{courseId}")
    @ApiOperation("查询用户课表中指定课程状态")
    LearningLessonVO getStatus(@ApiParam(value = "课程id",example = "1")@PathVariable("courseId") Long courseId){
        return lessonService.getStatus(courseId);
    }
    @GetMapping("/{courseId}/count")
    @ApiOperation("统计课程的学习人数")
    Integer countLearningLessonByCourse(@ApiParam(value = "课程id",example = "1")@PathVariable("courseId") Long courseId){
        return lessonService.countLearningLessonByCourse(courseId);
    }

    @ApiOperation("创建学习计划")
    @PostMapping("/plans")
    public void createLearningPlans(@Valid @RequestBody LearningPlanDTO planDTO){
        lessonService.createLearningPlan(planDTO.getCourseId(), planDTO.getFreq());
    }

    @ApiOperation("查询我的学习计划")
    @GetMapping("/plans")
    public LearningPlanPageVO queryMyPlans(PageQuery query){
        return lessonService.queryMyPlans(query);
    }

}
