package com.example.test_platform.order.controller;

import com.example.test_platform.common.page.PageResult;
import com.example.test_platform.common.result.Result;
import com.example.test_platform.order.dto.OrderPageQuery;
import com.example.test_platform.order.service.OrderService;
import com.example.test_platform.order.vo.OrderListItemVO;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/orders")
public class OrderController {

    private final OrderService orderService;

    public OrderController(OrderService orderService) {
        this.orderService = orderService;
    }

    @GetMapping("/page")
    public Result<PageResult<OrderListItemVO>> pageOrders(@ModelAttribute OrderPageQuery query) {
        return Result.success(orderService.pageOrders(query));
    }
}
