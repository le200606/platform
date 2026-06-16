package com.example.test_platform.dashboard.controller;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import com.example.test_platform.common.result.ResultCode;
import com.example.test_platform.dashboard.mapper.DashboardMapper;
import com.example.test_platform.dashboard.service.DashboardService;
import com.example.test_platform.dashboard.vo.RecentOrderVO;
import java.math.BigDecimal;
import java.util.List;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;

class DashboardControllerTest {

    private MockMvc mockMvc;

    @BeforeEach
    void setUp() {
        DashboardService dashboardService = new DashboardService(new EmptyDashboardMapper());
        mockMvc = MockMvcBuilders.standaloneSetup(new DashboardController(dashboardService)).build();
    }

    @Test
    void overviewReturnsUnifiedResultWithEmptyDatabaseValues() throws Exception {
        mockMvc.perform(get("/api/dashboard/overview"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.code").value(ResultCode.SUCCESS.getCode()))
                .andExpect(jsonPath("$.message").value(ResultCode.SUCCESS.getMessage()))
                .andExpect(jsonPath("$.data.todayOrderCount").value(0))
                .andExpect(jsonPath("$.data.todayRevenue").value(0))
                .andExpect(jsonPath("$.data.shopCount").value(0))
                .andExpect(jsonPath("$.data.productCount").value(0))
                .andExpect(jsonPath("$.data.recentOrders").isArray())
                .andExpect(jsonPath("$.data.recentOrders.length()").value(0));
    }

    private static class EmptyDashboardMapper implements DashboardMapper {

        @Override
        public Long countTodayOrders() {
            return null;
        }

        @Override
        public BigDecimal sumTodayRevenue() {
            return null;
        }

        @Override
        public Long countShops() {
            return null;
        }

        @Override
        public Long countProducts() {
            return null;
        }

        @Override
        public List<RecentOrderVO> selectRecentOrders() {
            return null;
        }
    }
}
