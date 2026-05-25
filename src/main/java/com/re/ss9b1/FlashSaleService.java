package com.re.ss9b1;

import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Service
@Slf4j
public class FlashSaleService {

    public void applyDiscount(String userId, String code) {

        log.info("Đang xử lý mã: {} cho user: {}", code, userId);

        try {

            // ... logic xử lý flash sale

            log.info("Áp dụng mã giảm giá thành công cho userId={}, code={}",
                    userId, code);

        } catch (Exception e) {

            log.error("Áp dụng mã giảm giá thất bại cho userId={}, code={}",
                    userId, code, e);

        }

    }

}
