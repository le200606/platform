package com.example.test_platform.order.mapper;

import com.example.test_platform.order.dto.OrderPageQuery;
import com.example.test_platform.order.vo.OrderListItemVO;
import java.util.List;

public interface OrderMapper {

    Long countOrders(OrderPageQuery query);

    List<OrderListItemVO> selectOrderPage(OrderPageQuery query);
}
