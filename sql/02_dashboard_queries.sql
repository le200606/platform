USE platform;

-- 今日订单数
SELECT COUNT(*) AS today_order_count
FROM t_order
WHERE deleted = 0
  AND DATE(created_at) = CURRENT_DATE();

-- 今日实收金额
SELECT COALESCE(SUM(pay_amount), 0) AS today_revenue
FROM t_order
WHERE deleted = 0
  AND pay_status = 'PAID'
  AND DATE(paid_at) = CURRENT_DATE();

-- 店铺总数
SELECT COUNT(*) AS shop_count
FROM t_shop
WHERE deleted = 0;

-- 商品总数
SELECT COUNT(*) AS product_count
FROM t_product
WHERE deleted = 0;

-- 最近订单
SELECT
    o.order_no,
    s.shop_name,
    o.receiver_name,
    o.pay_amount,
    o.order_status,
    o.created_at
FROM t_order o
LEFT JOIN t_shop s ON s.id = o.shop_id
WHERE o.deleted = 0
ORDER BY o.created_at DESC
LIMIT 8;
