package com.example.test_platform.common.page;

import java.util.Collections;
import java.util.List;

public class PageResult<T> {

    private final List<T> records;
    private final long total;
    private final int pageNum;
    private final int pageSize;

    private PageResult(List<T> records, long total, int pageNum, int pageSize) {
        this.records = records == null ? Collections.emptyList() : records;
        this.total = Math.max(total, 0L);
        this.pageNum = Math.max(pageNum, 1);
        this.pageSize = Math.max(pageSize, 1);
    }

    public static <T> PageResult<T> of(List<T> records, Long total, int pageNum, int pageSize) {
        return new PageResult<>(records, total == null ? 0L : total, pageNum, pageSize);
    }

    public List<T> getRecords() {
        return records;
    }

    public long getTotal() {
        return total;
    }

    public int getPageNum() {
        return pageNum;
    }

    public int getPageSize() {
        return pageSize;
    }
}
