package com.example.test_platform.product.controller;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import com.example.test_platform.common.result.ResultCode;
import com.example.test_platform.product.dto.ProductPageQuery;
import com.example.test_platform.product.dto.ProductSaveRequest;
import com.example.test_platform.product.mapper.ShopProductMapper;
import com.example.test_platform.product.service.ShopProductService;
import com.example.test_platform.product.vo.ProductCategoryOptionVO;
import com.example.test_platform.product.vo.ProductDetailVO;
import com.example.test_platform.product.vo.ProductListItemVO;
import java.util.List;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;

class ShopProductControllerTest {

    private MockMvc mockMvc;

    @BeforeEach
    void setUp() {
        ShopProductService service = new ShopProductService(new EmptyShopProductMapper());
        mockMvc = MockMvcBuilders.standaloneSetup(new ShopProductController(service)).build();
    }

    @Test
    void pageProductsReturnsUnifiedEmptyPageResult() throws Exception {
        mockMvc.perform(get("/api/shops/7/products/page")
                        .param("pageNum", "1")
                        .param("pageSize", "10"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.code").value(ResultCode.SUCCESS.getCode()))
                .andExpect(jsonPath("$.message").value(ResultCode.SUCCESS.getMessage()))
                .andExpect(jsonPath("$.data.pageNum").value(1))
                .andExpect(jsonPath("$.data.pageSize").value(10))
                .andExpect(jsonPath("$.data.total").value(0))
                .andExpect(jsonPath("$.data.records").isArray());
    }

    @Test
    void createProductReturnsUnifiedResult() throws Exception {
        String body = """
                {
                  "categoryId": 1,
                  "productName": "招牌饭",
                  "price": 28.00,
                  "stock": 20,
                  "status": "ON_SALE"
                }
                """;

        mockMvc.perform(post("/api/shops/7/products")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(body))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.code").value(ResultCode.SUCCESS.getCode()))
                .andExpect(jsonPath("$.data").doesNotExist());
    }

    private static class EmptyShopProductMapper implements ShopProductMapper {

        @Override
        public boolean existsShop(Long shopId) {
            return true;
        }

        @Override
        public boolean existsCategoryInShop(Long shopId, Long categoryId) {
            return true;
        }

        @Override
        public Long countProducts(Long shopId, ProductPageQuery query) {
            return null;
        }

        @Override
        public List<ProductListItemVO> selectProductPage(Long shopId, ProductPageQuery query) {
            return null;
        }

        @Override
        public ProductDetailVO selectProductDetail(Long shopId, Long productId) {
            return null;
        }

        @Override
        public int insertProduct(Long shopId, ProductSaveRequest request) {
            return 1;
        }

        @Override
        public int updateProduct(Long shopId, Long productId, ProductSaveRequest request) {
            return 1;
        }

        @Override
        public int updateProductStatus(Long shopId, Long productId, String status) {
            return 1;
        }

        @Override
        public int softDeleteProduct(Long shopId, Long productId) {
            return 1;
        }

        @Override
        public List<ProductCategoryOptionVO> selectCategoryOptions(Long shopId) {
            return List.of();
        }
    }
}
