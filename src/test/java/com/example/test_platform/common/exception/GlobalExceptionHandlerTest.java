package com.example.test_platform.common.exception;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import com.example.test_platform.common.result.ResultCode;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

class GlobalExceptionHandlerTest {

    private MockMvc mockMvc;

    @BeforeEach
    void setUp() {
        mockMvc = MockMvcBuilders.standaloneSetup(new TestController())
                .setControllerAdvice(new GlobalExceptionHandler())
                .build();
    }

    @Test
    void businessExceptionReturnsBusinessResult() throws Exception {
        mockMvc.perform(get("/test/framework/business-error"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.code").value(ResultCode.BUSINESS_ERROR.getCode()))
                .andExpect(jsonPath("$.message").value("库存不足"))
                .andExpect(jsonPath("$.data").doesNotExist())
                .andExpect(jsonPath("$.timestamp").isNumber());
    }

    @Test
    void unexpectedExceptionReturnsSystemResultWithoutLeakingDetail() throws Exception {
        mockMvc.perform(get("/test/framework/system-error"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.code").value(ResultCode.SYSTEM_ERROR.getCode()))
                .andExpect(jsonPath("$.message").value(ResultCode.SYSTEM_ERROR.getMessage()))
                .andExpect(jsonPath("$.data").doesNotExist())
                .andExpect(jsonPath("$.timestamp").isNumber());
    }

    @RestController
    @RequestMapping("/test/framework")
    static class TestController {

        @GetMapping("/business-error")
        void businessError() {
            throw new BusinessException(ResultCode.BUSINESS_ERROR, "库存不足");
        }

        @GetMapping("/system-error")
        void systemError() {
            throw new IllegalStateException("database password leaked");
        }
    }
}
