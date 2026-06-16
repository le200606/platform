package com.example.test_platform.order.controller;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import com.example.test_platform.common.result.ResultCode;
import com.example.test_platform.order.dto.OrderPageQuery;
import com.example.test_platform.order.mapper.OrderMapper;
import com.example.test_platform.order.service.OrderService;
import com.example.test_platform.order.vo.OrderListItemVO;
import java.util.List;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;

class OrderControllerTest {

    private MockMvc mockMvc;

    @BeforeEach
    void setUp() {
        OrderService orderService = new OrderService(new EmptyOrderMapper());
        mockMvc = MockMvcBuilders.standaloneSetup(new OrderController(orderService)).build();
    }

    @Test
    void pageOrdersReturnsUnifiedEmptyPageResult() throws Exception {
        mockMvc.perform(get("/api/orders/page")
                        .param("pageNum", "1")
                        .param("pageSize", "10")
                        .param("orderStatus", "CREATED"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.code").value(ResultCode.SUCCESS.getCode()))
                .andExpect(jsonPath("$.message").value(ResultCode.SUCCESS.getMessage()))
                .andExpect(jsonPath("$.data.pageNum").value(1))
                .andExpect(jsonPath("$.data.pageSize").value(10))
                .andExpect(jsonPath("$.data.total").value(0))
                .andExpect(jsonPath("$.data.records").isArray())
                .andExpect(jsonPath("$.data.records.length()").value(0));
    }

    private static class EmptyOrderMapper implements OrderMapper {

        @Override
        public Long countOrders(OrderPageQuery query) {
            return null;
        }

        @Override
        public List<OrderListItemVO> selectOrderPage(OrderPageQuery query) {
            return null;
        }
    }
}
