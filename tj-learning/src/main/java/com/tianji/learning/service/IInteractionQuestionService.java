package com.tianji.learning.service;

import com.tianji.api.dto.leanring.QuestionFormDTO;
import com.tianji.api.dto.leanring.QuestionFormForPutDTO;
import com.tianji.common.domain.dto.PageDTO;
import com.tianji.learning.domain.po.InteractionQuestion;
import com.baomidou.mybatisplus.extension.service.IService;
import com.tianji.learning.domain.query.QuestionAdminPageQuery;
import com.tianji.learning.domain.query.QuestionPageQuery;
import com.tianji.learning.domain.vo.QuestionAdminVO;
import com.tianji.learning.domain.vo.QuestionVO;

/**
 * <p>
 * 互动提问的问题表 服务类
 * </p>
 *
 * @author cwz
 * @since 2026-02-03
 */
public interface IInteractionQuestionService extends IService<InteractionQuestion> {
    void saveQuestion(QuestionFormDTO questionDTO);
    void modifyQuestion(QuestionFormForPutDTO questionDTO, Long id);
    PageDTO<QuestionVO> queryQuestionPage(QuestionPageQuery query);
    QuestionVO queryQuestionById(Long id);
    void deleteQuestion(Long id);
    PageDTO<QuestionAdminVO> queryQuestionPageAdmin(QuestionAdminPageQuery query);
    void  hiddenQuestion(Long id, Boolean hidden);
    QuestionAdminVO queryQuestionAdminById(Long id);
}
