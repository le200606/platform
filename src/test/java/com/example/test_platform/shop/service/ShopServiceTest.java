package com.example.test_platform.shop.service;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import com.example.test_platform.common.exception.BusinessException;
import com.example.test_platform.common.page.PageResult;
import com.example.test_platform.shop.dto.ShopPageQuery;
import com.example.test_platform.shop.mapper.ShopMapper;
import com.example.test_platform.shop.vo.ShopDetailVO;
import com.example.test_platform.shop.vo.ShopListItemVO;
import java.time.LocalDateTime;
import java.util.List;
import org.junit.jupiter.api.Test;

class ShopServiceTest {

    @Test
    void pageShopsNormalizesPageParamsAndReturnsEmptyRecords() {
        ShopService shopService = new ShopService(new EmptyShopMapper());
        ShopPageQuery query = new ShopPageQuery();
        query.setPageNum(0);
        query.setPageSize(100);

        PageResult<ShopListItemVO> result = shopService.pageShops(query);

        assertThat(result.getPageNum()).isEqualTo(1);
        assertThat(result.getPageSize()).isEqualTo(10);
        assertThat(result.getTotal()).isZero();
        assertThat(result.getRecords()).isEmpty();
    }

    @Test
    void getShopDetailReturnsMapperValue() {
        ShopService shopService = new ShopService(new ValueShopMapper());

        ShopDetailVO detail = shopService.getShopDetail(1L);

        assertThat(detail.getId()).isEqualTo(1L);
        assertThat(detail.getShopName()).isEqualTo("测试店铺");
        assertThat(detail.getProductCount()).isEqualTo(3);
    }

    @Test
    void getShopDetailThrowsBusinessExceptionWhenMissing() {
        ShopService shopService = new ShopService(new EmptyShopMapper());

        assertThatThrownBy(() -> shopService.getShopDetail(404L))
                .isInstanceOf(BusinessException.class)
                .hasMessage("店铺不存在");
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

    private static class ValueShopMapper extends EmptyShopMapper {

        @Override
        public Long countShops(ShopPageQuery query) {
            return 1L;
        }

        @Override
        public List<ShopListItemVO> selectShopPage(ShopPageQuery query) {
            ShopListItemVO item = new ShopListItemVO();
            item.setId(1L);
            item.setShopName("测试店铺");
            item.setMerchantName("测试商户");
            item.setPhone("13800000000");
            item.setAddress("测试地址");
            item.setBusinessStatus("OPEN");
            item.setStatus("ENABLED");
            item.setProductCount(3);
            item.setCategoryCount(2);
            item.setCreatedAt(LocalDateTime.of(2026, 6, 16, 12, 0));
            return List.of(item);
        }

        @Override
        public ShopDetailVO selectShopDetail(Long id) {
            ShopDetailVO detail = new ShopDetailVO();
            detail.setId(id);
            detail.setShopName("测试店铺");
            detail.setMerchantName("测试商户");
            detail.setPhone("13800000000");
            detail.setAddress("测试地址");
            detail.setBusinessStatus("OPEN");
            detail.setStatus("ENABLED");
            detail.setProductCount(3);
            detail.setCategoryCount(2);
            detail.setCreatedAt(LocalDateTime.of(2026, 6, 16, 12, 0));
            return detail;
        }
    }
}
