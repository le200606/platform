package com.example.test_platform.order.dto;

public class OrderPageQuery {

    private Integer pageNum = 1;
    private Integer pageSize = 10;
    private String orderNo;
    private String orderStatus;
    private String payStatus;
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

    public String getOrderNo() {
        return orderNo;
    }

    public void setOrderNo(String orderNo) {
        this.orderNo = normalizeText(orderNo);
    }

    public String getOrderStatus() {
        return orderStatus;
    }

    public void setOrderStatus(String orderStatus) {
        this.orderStatus = normalizeText(orderStatus);
    }

    public String getPayStatus() {
        return payStatus;
    }

    public void setPayStatus(String payStatus) {
        this.payStatus = normalizeText(payStatus);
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
