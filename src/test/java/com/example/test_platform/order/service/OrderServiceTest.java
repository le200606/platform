package com.example.test_platform.order.service;

import static org.assertj.core.api.Assertions.assertThat;

import com.example.test_platform.common.page.PageResult;
import com.example.test_platform.order.dto.OrderPageQuery;
import com.example.test_platform.order.mapper.OrderMapper;
import com.example.test_platform.order.vo.OrderListItemVO;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import org.junit.jupiter.api.Test;

class OrderServiceTest {

    @Test
    void pageOrdersNormalizesPageParamsAndEmptyRecords() {
        OrderService orderService = new OrderService(new EmptyOrderMapper());
        OrderPageQuery query = new OrderPageQuery();
        query.setPageNum(0);
        query.setPageSize(100);

        PageResult<OrderListItemVO> pageResult = orderService.pageOrders(query);

        assertThat(pageResult.getPageNum()).isEqualTo(1);
        assertThat(pageResult.getPageSize()).isEqualTo(10);
        assertThat(pageResult.getTotal()).isZero();
        assertThat(pageResult.getRecords()).isEmpty();
    }

    @Test
    void pageOrdersReturnsMapperRecords() {
        OrderService orderService = new OrderService(new ValueOrderMapper());
        OrderPageQuery query = new OrderPageQuery();
        query.setPageNum(2);
        query.setPageSize(5);
        query.setOrderNo("O202606160001");

        PageResult<OrderListItemVO> pageResult = orderService.pageOrders(query);

        assertThat(pageResult.getPageNum()).isEqualTo(2);
        assertThat(pageResult.getPageSize()).isEqualTo(5);
        assertThat(pageResult.getTotal()).isEqualTo(1L);
        assertThat(pageResult.getRecords()).hasSize(1);
        assertThat(pageResult.getRecords().get(0).getOrderNo()).isEqualTo("O202606160001");
        assertThat(pageResult.getRecords().get(0).getShopName()).isEqualTo("示例店铺");
    }

    private static class EmptyOrderMapper implements OrderMapper {

        @Override
        public Long countOrders(OrderPageQuery query) {
            return null;
        }

        @Override
        public List<OrderListItemVO> selectOrderPage(OrderPageQuery query) {
            return null;
        }
    }

    private static class ValueOrderMapper implements OrderMapper {

        @Override
        public Long countOrders(OrderPageQuery query) {
            return 1L;
        }

        @Override
        public List<OrderListItemVO> selectOrderPage(OrderPageQuery query) {
            OrderListItemVO item = new OrderListItemVO();
            item.setId(1L);
            item.setOrderNo("O202606160001");
            item.setShopName("示例店铺");
            item.setReceiverName("张三");
            item.setReceiverPhone("13800000000");
            item.setPayAmount(new BigDecimal("42.50"));
            item.setOrderStatus("CREATED");
            item.setPayStatus("UNPAID");
            item.setCreatedAt(LocalDateTime.of(2026, 6, 16, 10, 30));
            return List.of(item);
        }
    }
}
