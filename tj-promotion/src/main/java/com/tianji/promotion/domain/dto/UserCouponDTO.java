package com.tianji.promotion.domain.dto;

import com.tianji.promotion.service.ICouponService;
import lombok.Data;

@Data
public class UserCouponDTO {
    /**
     * 用户id
     */
    private Long userId;
    /**
     * 优惠券id
     */
    private Long couponId;

    private Integer serialNum;
}
