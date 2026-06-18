package com.example.test_platform.shop.dto;

public class ShopPageQuery {

    private Integer pageNum = 1;
    private Integer pageSize = 10;
    private String shopName;
    private String status;
    private String businessStatus;
    private Integer offset = 0;

    public Integer getPageNum() {
        return pageNum;
    }

    public void setPageNum(Integer pageNum) {
        this.pageNum = pageNum;
    }

    public Integer getPageSize() {
        return pageSize;
    }

    public void setPageSize(Integer pageSize) {
        this.pageSize = pageSize;
    }

    public String getShopName() {
        return shopName;
    }

    public void setShopName(String shopName) {
        this.shopName = normalizeText(shopName);
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = normalizeText(status);
    }

    public String getBusinessStatus() {
        return businessStatus;
    }

    public void setBusinessStatus(String businessStatus) {
        this.businessStatus = normalizeText(businessStatus);
    }

    public Integer getOffset() {
        return offset;
    }

    public void setOffset(Integer offset) {
        this.offset = offset;
    }

    public void normalizePage() {
        int normalizedPageNum = pageNum == null || pageNum < 1 ? 1 : pageNum;
        int normalizedPageSize = pageSize == null || pageSize < 1 || pageSize > 50 ? 10 : pageSize;
        this.pageNum = normalizedPageNum;
        this.pageSize = normalizedPageSize;
        this.offset = (normalizedPageNum - 1) * normalizedPageSize;
    }

    private String normalizeText(String value) {
        if (value == null || value.trim().isEmpty()) {
            return null;
        }
        return value.trim();
    }
}
