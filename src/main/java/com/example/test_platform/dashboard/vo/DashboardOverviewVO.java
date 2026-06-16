package com.example.test_platform.dashboard.vo;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

public class DashboardOverviewVO {

    private Long todayOrderCount;
    private BigDecimal todayRevenue;
    private Long shopCount;
    private Long productCount;
    private List<RecentOrderVO> recentOrders = new ArrayList<>();

    public Long getTodayOrderCount() {
        return todayOrderCount;
    }

    public void setTodayOrderCount(Long todayOrderCount) {
        this.todayOrderCount = todayOrderCount;
    }

    public BigDecimal getTodayRevenue() {
        return todayRevenue;
    }

    public void setTodayRevenue(BigDecimal todayRevenue) {
        this.todayRevenue = todayRevenue;
    }

    public Long getShopCount() {
        return shopCount;
    }

    public void setShopCount(Long shopCount) {
        this.shopCount = shopCount;
    }

    public Long getProductCount() {
        return productCount;
    }

    public void setProductCount(Long productCount) {
        this.productCount = productCount;
    }

    public List<RecentOrderVO> getRecentOrders() {
        return recentOrders;
    }

    public void setRecentOrders(List<RecentOrderVO> recentOrders) {
        this.recentOrders = recentOrders;
    }
}
