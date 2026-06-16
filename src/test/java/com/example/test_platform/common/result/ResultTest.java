package com.example.test_platform.common.result;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;

class ResultTest {

    @Test
    void successWrapsDataWithSuccessCodeAndMessage() {
        Result<String> result = Result.success("pong");

        assertThat(result.getCode()).isEqualTo(ResultCode.SUCCESS.getCode());
        assertThat(result.getMessage()).isEqualTo(ResultCode.SUCCESS.getMessage());
        assertThat(result.getData()).isEqualTo("pong");
        assertThat(result.getTimestamp()).isPositive();
    }

    @Test
    void failWrapsResultCodeWithoutData() {
        Result<Void> result = Result.fail(ResultCode.PARAM_ERROR);

        assertThat(result.getCode()).isEqualTo(ResultCode.PARAM_ERROR.getCode());
        assertThat(result.getMessage()).isEqualTo(ResultCode.PARAM_ERROR.getMessage());
        assertThat(result.getData()).isNull();
        assertThat(result.getTimestamp()).isPositive();
    }

    @Test
    void failCanOverrideMessage() {
        Result<Void> result = Result.fail(ResultCode.BUSINESS_ERROR, "库存不足");

        assertThat(result.getCode()).isEqualTo(ResultCode.BUSINESS_ERROR.getCode());
        assertThat(result.getMessage()).isEqualTo("库存不足");
        assertThat(result.getData()).isNull();
    }
}
