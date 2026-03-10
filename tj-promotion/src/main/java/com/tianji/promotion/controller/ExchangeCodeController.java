package com.tianji.promotion.controller;


import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.tianji.common.domain.dto.PageDTO;
import com.tianji.common.domain.query.PageQuery;
import com.tianji.promotion.domain.po.ExchangeCode;
import com.tianji.promotion.service.IExchangeCodeService;
import io.swagger.annotations.ApiOperation;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import org.springframework.web.bind.annotation.RestController;

/**
 * <p>
 * 兑换码 前端控制器
 * </p>
 *
 * @author cwz
 * @since 2026-02-24
 */
@RestController
@RequestMapping("/codes")
@RequiredArgsConstructor
public class ExchangeCodeController {

    private final IExchangeCodeService exchangeCodeService;

    @ApiOperation("查询兑换码分页列表")
    @GetMapping("/page")
    public PageDTO<ExchangeCode> pageExchangeCodes(Integer pageNo, Integer pageSize,Integer status, Long couponId) {
        Page pageQuery = Page.of(pageNo, pageSize);
        // 1. 分页查询
        Page<ExchangeCode> page = exchangeCodeService.lambdaQuery().eq(ExchangeCode::getExchangeTargetId, couponId).eq(ExchangeCode::getStatus, status).page(pageQuery);
        // 2. 转换为DTO
        return PageDTO.of(page);
    }


}
