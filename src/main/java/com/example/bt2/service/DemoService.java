package com.example.bt2.service;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

@Service
public class DemoService {

    private static final Logger logger = LoggerFactory.getLogger(DemoService.class);

    public void checkDiscount(String userId, String code) {
        if ("VIP".equals(code)) {
            logger.info("Ap dung thanh cong cho user: {}", userId);
        } else if ("EXPIRED".equals(code)) {
            logger.warn("Ma giam gia da het han: {}", code);
        } else {
            logger.error("Loi he thong khi check ma cho user: {}, code: {}", userId, code);
        }
    }
}
