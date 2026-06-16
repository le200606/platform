package com.example.test_platform.dashboard.service;

import com.example.test_platform.dashboard.mapper.DashboardMapper;
import com.example.test_platform.dashboard.vo.DashboardOverviewVO;
import com.example.test_platform.dashboard.vo.RecentOrderVO;
import java.math.BigDecimal;
import java.util.Collections;
import java.util.List;
import org.springframework.stereotype.Service;

@Service
public class DashboardService {

    private final DashboardMapper dashboardMapper;

    public DashboardService(DashboardMapper dashboardMapper) {
        this.dashboardMapper = dashboardMapper;
    }

    public DashboardOverviewVO getOverview() {
        DashboardOverviewVO overview = new DashboardOverviewVO();
        overview.setTodayOrderCount(defaultLong(dashboardMapper.countTodayOrders()));
        overview.setTodayRevenue(defaultMoney(dashboardMapper.sumTodayRevenue()));
        overview.setShopCount(defaultLong(dashboardMapper.countShops()));
        overview.setProductCount(defaultLong(dashboardMapper.countProducts()));
        overview.setRecentOrders(defaultList(dashboardMapper.selectRecentOrders()));
        return overview;
    }

    private Long defaultLong(Long value) {
        return value == null ? 0L : value;
    }

    private BigDecimal defaultMoney(BigDecimal value) {
        return value == null ? BigDecimal.ZERO : value;
    }

    private List<RecentOrderVO> defaultList(List<RecentOrderVO> value) {
        return value == null ? Collections.emptyList() : value;
    }
}
