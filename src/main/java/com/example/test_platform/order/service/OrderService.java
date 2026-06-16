package com.example.test_platform.order.service;

import com.example.test_platform.common.page.PageResult;
import com.example.test_platform.order.dto.OrderPageQuery;
import com.example.test_platform.order.mapper.OrderMapper;
import com.example.test_platform.order.vo.OrderListItemVO;
import java.util.Collections;
import java.util.List;
import org.springframework.stereotype.Service;

@Service
public class OrderService {

    private final OrderMapper orderMapper;

    public OrderService(OrderMapper orderMapper) {
        this.orderMapper = orderMapper;
    }

    public PageResult<OrderListItemVO> pageOrders(OrderPageQuery query) {
        OrderPageQuery safeQuery = query == null ? new OrderPageQuery() : query;
        safeQuery.normalizePage();
        Long total = orderMapper.countOrders(safeQuery);
        List<OrderListItemVO> records = orderMapper.selectOrderPage(safeQuery);
        return PageResult.of(
                records == null ? Collections.emptyList() : records,
                total,
                safeQuery.getPageNum(),
                safeQuery.getPageSize()
        );
    }
}
