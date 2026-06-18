package com.example.test_platform.product.service;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import com.example.test_platform.common.exception.BusinessException;
import com.example.test_platform.common.page.PageResult;
import com.example.test_platform.product.dto.ProductPageQuery;
import com.example.test_platform.product.dto.ProductSaveRequest;
import com.example.test_platform.product.dto.ProductStatusRequest;
import com.example.test_platform.product.mapper.ShopProductMapper;
import com.example.test_platform.product.vo.ProductCategoryOptionVO;
import com.example.test_platform.product.vo.ProductDetailVO;
import com.example.test_platform.product.vo.ProductListItemVO;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import org.junit.jupiter.api.Test;

class ShopProductServiceTest {

    @Test
    void pageProductsNormalizesPageParamsAndScopesByShop() {
        RecordingShopProductMapper mapper = new RecordingShopProductMapper();
        ShopProductService service = new ShopProductService(mapper);
        ProductPageQuery query = new ProductPageQuery();
        query.setPageNum(0);
        query.setPageSize(100);

        PageResult<ProductListItemVO> result = service.pageProducts(7L, query);

        assertThat(mapper.lastShopId).isEqualTo(7L);
        assertThat(result.getPageNum()).isEqualTo(1);
        assertThat(result.getPageSize()).isEqualTo(10);
        assertThat(result.getTotal()).isEqualTo(1L);
        assertThat(result.getRecords()).hasSize(1);
        assertThat(result.getRecords().get(0).getProductName()).isEqualTo("招牌饭");
    }

    @Test
    void createProductRejectsCategoryFromAnotherShop() {
        RecordingShopProductMapper mapper = new RecordingShopProductMapper();
        mapper.categoryExists = false;
        ShopProductService service = new ShopProductService(mapper);
        ProductSaveRequest request = new ProductSaveRequest();
        request.setCategoryId(99L);
        request.setProductName("招牌饭");
        request.setPrice(new BigDecimal("28.00"));
        request.setStock(20);
        request.setStatus("ON_SALE");

        assertThatThrownBy(() -> service.createProduct(7L, request))
                .isInstanceOf(BusinessException.class)
                .hasMessage("商品分类不属于当前店铺");
    }

    @Test
    void updateStatusRejectsUnsupportedStatus() {
        ShopProductService service = new ShopProductService(new RecordingShopProductMapper());
        ProductStatusRequest request = new ProductStatusRequest();
        request.setStatus("INVALID");

        assertThatThrownBy(() -> service.updateProductStatus(7L, 8L, request))
                .isInstanceOf(BusinessException.class)
                .hasMessage("商品状态不正确");
    }

    private static class RecordingShopProductMapper implements ShopProductMapper {

        private Long lastShopId;
        private boolean shopExists = true;
        private boolean categoryExists = true;

        @Override
        public boolean existsShop(Long shopId) {
            return shopExists;
        }

        @Override
        public boolean existsCategoryInShop(Long shopId, Long categoryId) {
            return categoryExists;
        }

        @Override
        public Long countProducts(Long shopId, ProductPageQuery query) {
            lastShopId = shopId;
            return 1L;
        }

        @Override
        public List<ProductListItemVO> selectProductPage(Long shopId, ProductPageQuery query) {
            lastShopId = shopId;
            ProductListItemVO item = new ProductListItemVO();
            item.setId(8L);
            item.setCategoryName("主食");
            item.setProductName("招牌饭");
            item.setPrice(new BigDecimal("28.00"));
            item.setStock(20);
            item.setSales(3);
            item.setStatus("ON_SALE");
            item.setCreatedAt(LocalDateTime.of(2026, 6, 16, 12, 30));
            return List.of(item);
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
