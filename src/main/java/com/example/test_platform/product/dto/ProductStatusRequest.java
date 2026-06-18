package com.example.test_platform.product.dto;

public class ProductStatusRequest {

    private String status;

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        if (status == null || status.trim().isEmpty()) {
            this.status = null;
            return;
        }
        this.status = status.trim();
    }
}
