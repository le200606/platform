package com.example.test_platform.dashboard.mapper;

import com.example.test_platform.dashboard.vo.RecentOrderVO;
import java.math.BigDecimal;
import java.util.List;

public interface DashboardMapper {

    Long countTodayOrders();

    BigDecimal sumTodayRevenue();

    Long countShops();

    Long countProducts();

    List<RecentOrderVO> selectRecentOrders();
}
