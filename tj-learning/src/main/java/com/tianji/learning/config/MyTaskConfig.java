package com.tianji.learning.config;

import com.tianji.learning.service.ILearningLessonService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import java.util.Date;

@Component
@RequiredArgsConstructor
@Slf4j
public class MyTaskConfig {
    private final ILearningLessonService learningLessonService;
    @Scheduled(fixedRate = 1000000) // 每1000秒执行
    public void updateLearningLessonStatusTask() {
        boolean bool=learningLessonService.updateLearningLessonStatus();
        if(bool){
                log.info("updateLearningLessonStatusTask: updated");
        }
        else{
            log.info("updateLearningLessonStatusTask: nothing will be updated");
        }
    }
}
