USE platform;

-- 订单分页总数
SELECT COUNT(*) AS total
FROM t_order o
LEFT JOIN t_shop s ON s.id = o.shop_id
WHERE o.deleted = 0;

-- 订单分页列表
SELECT
    o.id,
    o.order_no,
    s.shop_name,
    o.receiver_name,
    o.receiver_phone,
    o.pay_amount,
    o.order_status,
    o.pay_status,
    o.created_at
FROM t_order o
LEFT JOIN t_shop s ON s.id = o.shop_id
WHERE o.deleted = 0
ORDER BY o.created_at DESC
LIMIT 10 OFFSET 0;

-- 按订单号筛选
SELECT
    o.id,
    o.order_no,
    s.shop_name,
    o.receiver_name,
    o.receiver_phone,
    o.pay_amount,
    o.order_status,
    o.pay_status,
    o.created_at
FROM t_order o
LEFT JOIN t_shop s ON s.id = o.shop_id
WHERE o.deleted = 0
  AND o.order_no LIKE CONCAT('%', 'ORDER_NO_KEYWORD', '%')
ORDER BY o.created_at DESC
LIMIT 10 OFFSET 0;

-- 按订单状态和支付状态筛选
SELECT
    o.id,
    o.order_no,
    s.shop_name,
    o.receiver_name,
    o.receiver_phone,
    o.pay_amount,
    o.order_status,
    o.pay_status,
    o.created_at
FROM t_order o
LEFT JOIN t_shop s ON s.id = o.shop_id
WHERE o.deleted = 0
  AND o.order_status = 'CREATED'
  AND o.pay_status = 'UNPAID'
ORDER BY o.created_at DESC
LIMIT 10 OFFSET 0;
