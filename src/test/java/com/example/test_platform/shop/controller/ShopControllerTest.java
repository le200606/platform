package com.example.test_platform.shop.controller;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import com.example.test_platform.common.result.ResultCode;
import com.example.test_platform.shop.dto.ShopPageQuery;
import com.example.test_platform.shop.mapper.ShopMapper;
import com.example.test_platform.shop.service.ShopService;
import com.example.test_platform.shop.vo.ShopDetailVO;
import com.example.test_platform.shop.vo.ShopListItemVO;
import java.util.List;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;

class ShopControllerTest {

    private MockMvc mockMvc;

    @BeforeEach
    void setUp() {
        ShopService shopService = new ShopService(new EmptyShopMapper());
        mockMvc = MockMvcBuilders.standaloneSetup(new ShopController(shopService)).build();
    }

    @Test
    void pageShopsReturnsUnifiedEmptyPageResult() throws Exception {
        mockMvc.perform(get("/api/shops/page")
                        .param("pageNum", "1")
                        .param("pageSize", "10"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.code").value(ResultCode.SUCCESS.getCode()))
                .andExpect(jsonPath("$.message").value(ResultCode.SUCCESS.getMessage()))
                .andExpect(jsonPath("$.data.pageNum").value(1))
                .andExpect(jsonPath("$.data.pageSize").value(10))
                .andExpect(jsonPath("$.data.total").value(0))
                .andExpect(jsonPath("$.data.records").isArray())
                .andExpect(jsonPath("$.data.records.length()").value(0));
    }

    private static class EmptyShopMapper implements ShopMapper {

        @Override
        public Long countShops(ShopPageQuery query) {
            return null;
        }

        @Override
        public List<ShopListItemVO> selectShopPage(ShopPageQuery query) {
            return null;
        }

        @Override
        public ShopDetailVO selectShopDetail(Long id) {
            return null;
        }
    }
}
