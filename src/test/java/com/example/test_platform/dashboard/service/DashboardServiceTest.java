package com.example.test_platform.dashboard.service;

import static org.assertj.core.api.Assertions.assertThat;

import com.example.test_platform.dashboard.mapper.DashboardMapper;
import com.example.test_platform.dashboard.vo.DashboardOverviewVO;
import com.example.test_platform.dashboard.vo.RecentOrderVO;
import java.math.BigDecimal;
import java.util.List;
import org.junit.jupiter.api.Test;

class DashboardServiceTest {

    @Test
    void getOverviewUsesZeroAndEmptyListWhenDatabaseReturnsNulls() {
        DashboardService dashboardService = new DashboardService(new EmptyDashboardMapper());

        DashboardOverviewVO overview = dashboardService.getOverview();

        assertThat(overview.getTodayOrderCount()).isZero();
        assertThat(overview.getTodayRevenue()).isEqualByComparingTo(BigDecimal.ZERO);
        assertThat(overview.getShopCount()).isZero();
        assertThat(overview.getProductCount()).isZero();
        assertThat(overview.getRecentOrders()).isEmpty();
    }

    @Test
    void getOverviewReturnsRealMapperValues() {
        DashboardService dashboardService = new DashboardService(new ValueDashboardMapper());

        DashboardOverviewVO overview = dashboardService.getOverview();

        assertThat(overview.getTodayOrderCount()).isEqualTo(3L);
        assertThat(overview.getTodayRevenue()).isEqualByComparingTo("125.50");
        assertThat(overview.getShopCount()).isEqualTo(2L);
        assertThat(overview.getProductCount()).isEqualTo(8L);
        assertThat(overview.getRecentOrders()).hasSize(1);
        assertThat(overview.getRecentOrders().get(0).getOrderNo()).isEqualTo("O202606150001");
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

    private static class ValueDashboardMapper implements DashboardMapper {

        @Override
        public Long countTodayOrders() {
            return 3L;
        }

        @Override
        public BigDecimal sumTodayRevenue() {
            return new BigDecimal("125.50");
        }

        @Override
        public Long countShops() {
            return 2L;
        }

        @Override
        public Long countProducts() {
            return 8L;
        }

        @Override
        public List<RecentOrderVO> selectRecentOrders() {
            RecentOrderVO recentOrder = new RecentOrderVO();
            recentOrder.setOrderNo("O202606150001");
            return List.of(recentOrder);
        }
    }
}
