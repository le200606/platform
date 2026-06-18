USE platform;

-- 店铺分页总数
SELECT COUNT(*) AS total
FROM t_shop s
LEFT JOIN t_merchant m ON m.id = s.merchant_id
WHERE s.deleted = 0;

-- 店铺分页列表
SELECT
    s.id,
    s.shop_name,
    m.merchant_name,
    s.phone,
    s.address,
    s.business_status,
    s.status,
    (
        SELECT COUNT(*)
        FROM t_product p
        WHERE p.shop_id = s.id AND p.deleted = 0
    ) AS product_count,
    (
        SELECT COUNT(*)
        FROM t_product_category c
        WHERE c.shop_id = s.id AND c.deleted = 0
    ) AS category_count,
    s.created_at
FROM t_shop s
LEFT JOIN t_merchant m ON m.id = s.merchant_id
WHERE s.deleted = 0
ORDER BY s.created_at DESC
LIMIT 10 OFFSET 0;

-- 店铺详情
SELECT
    s.id,
    s.shop_name,
    m.merchant_name,
    s.logo,
    s.description,
    s.phone,
    s.address,
    s.business_status,
    s.status,
    (
        SELECT COUNT(*)
        FROM t_product p
        WHERE p.shop_id = s.id AND p.deleted = 0
    ) AS product_count,
    (
        SELECT COUNT(*)
        FROM t_product_category c
        WHERE c.shop_id = s.id AND c.deleted = 0
    ) AS category_count,
    s.created_at
FROM t_shop s
LEFT JOIN t_merchant m ON m.id = s.merchant_id
WHERE s.deleted = 0
  AND s.id = 1;

-- 某店铺商品分页总数
SELECT COUNT(*) AS total
FROM t_product p
LEFT JOIN t_product_category c ON c.id = p.category_id
WHERE p.deleted = 0
  AND p.shop_id = 1;

-- 某店铺商品分页列表
SELECT
    p.id,
    p.category_id,
    c.category_name,
    p.product_name,
    p.image,
    p.price,
    p.stock,
    p.sales,
    p.status,
    p.created_at
FROM t_product p
LEFT JOIN t_product_category c ON c.id = p.category_id
WHERE p.deleted = 0
  AND p.shop_id = 1
ORDER BY p.created_at DESC
LIMIT 10 OFFSET 0;

-- 某店铺商品分类下拉
SELECT
    id,
    category_name
FROM t_product_category
WHERE shop_id = 1
  AND deleted = 0
  AND status = 'ENABLED'
ORDER BY sort ASC, id ASC;

-- 新增商品模板，执行前请替换参数并取消注释
-- INSERT INTO t_product (
--     shop_id,
--     category_id,
--     product_name,
--     image,
--     description,
--     price,
--     stock,
--     status
-- ) VALUES (
--     1,
--     1,
--     '商品名称',
--     NULL,
--     '商品描述',
--     18.00,
--     100,
--     'OFF_SALE'
-- );

-- 编辑商品模板，执行前请替换参数并取消注释
-- UPDATE t_product
-- SET
--     category_id = 1,
--     product_name = '商品名称',
--     image = NULL,
--     description = '商品描述',
--     price = 18.00,
--     stock = 100,
--     status = 'ON_SALE'
-- WHERE id = 1
--   AND shop_id = 1
--   AND deleted = 0;

-- 上下架模板，执行前请替换参数并取消注释
-- UPDATE t_product
-- SET status = 'OFF_SALE'
-- WHERE id = 1
--   AND shop_id = 1
--   AND deleted = 0;

-- 删除商品模板，执行前请替换参数并取消注释
-- UPDATE t_product
-- SET deleted = 1
-- WHERE id = 1
--   AND shop_id = 1
--   AND deleted = 0;
