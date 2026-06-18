package com.example.test_platform.product.service;

import com.example.test_platform.common.exception.BusinessException;
import com.example.test_platform.common.page.PageResult;
import com.example.test_platform.common.result.ResultCode;
import com.example.test_platform.product.dto.ProductPageQuery;
import com.example.test_platform.product.dto.ProductSaveRequest;
import com.example.test_platform.product.dto.ProductStatusRequest;
import com.example.test_platform.product.mapper.ShopProductMapper;
import com.example.test_platform.product.vo.ProductCategoryOptionVO;
import com.example.test_platform.product.vo.ProductDetailVO;
import com.example.test_platform.product.vo.ProductListItemVO;
import java.math.BigDecimal;
import java.util.Collections;
import java.util.List;
import java.util.Set;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class ShopProductService {

    private static final Set<String> PRODUCT_STATUSES = Set.of("ON_SALE", "OFF_SALE");

    private final ShopProductMapper shopProductMapper;

    public ShopProductService(ShopProductMapper shopProductMapper) {
        this.shopProductMapper = shopProductMapper;
    }

    public PageResult<ProductListItemVO> pageProducts(Long shopId, ProductPageQuery query) {
        assertShopExists(shopId);
        ProductPageQuery safeQuery = query == null ? new ProductPageQuery() : query;
        safeQuery.normalizePage();
        Long total = shopProductMapper.countProducts(shopId, safeQuery);
        List<ProductListItemVO> records = shopProductMapper.selectProductPage(shopId, safeQuery);
        return PageResult.of(
                records == null ? Collections.emptyList() : records,
                total,
                safeQuery.getPageNum(),
                safeQuery.getPageSize()
        );
    }

    public ProductDetailVO getProductDetail(Long shopId, Long productId) {
        assertShopExists(shopId);
        ProductDetailVO detail = shopProductMapper.selectProductDetail(shopId, productId);
        if (detail == null) {
            throw new BusinessException(ResultCode.NOT_FOUND, "商品不存在");
        }
        return detail;
    }

    @Transactional
    public void createProduct(Long shopId, ProductSaveRequest request) {
        assertShopExists(shopId);
        validateSaveRequest(shopId, request);
        shopProductMapper.insertProduct(shopId, request);
    }

    @Transactional
    public void updateProduct(Long shopId, Long productId, ProductSaveRequest request) {
        assertShopExists(shopId);
        validateSaveRequest(shopId, request);
        int affectedRows = shopProductMapper.updateProduct(shopId, productId, request);
        if (affectedRows == 0) {
            throw new BusinessException(ResultCode.NOT_FOUND, "商品不存在");
        }
    }

    @Transactional
    public void updateProductStatus(Long shopId, Long productId, ProductStatusRequest request) {
        assertShopExists(shopId);
        String status = request == null ? null : request.getStatus();
        if (!PRODUCT_STATUSES.contains(status)) {
            throw new BusinessException(ResultCode.PARAM_ERROR, "商品状态不正确");
        }
        int affectedRows = shopProductMapper.updateProductStatus(shopId, productId, status);
        if (affectedRows == 0) {
            throw new BusinessException(ResultCode.NOT_FOUND, "商品不存在");
        }
    }

    @Transactional
    public void deleteProduct(Long shopId, Long productId) {
        assertShopExists(shopId);
        int affectedRows = shopProductMapper.softDeleteProduct(shopId, productId);
        if (affectedRows == 0) {
            throw new BusinessException(ResultCode.NOT_FOUND, "商品不存在");
        }
    }

    public List<ProductCategoryOptionVO> listCategoryOptions(Long shopId) {
        assertShopExists(shopId);
        List<ProductCategoryOptionVO> options = shopProductMapper.selectCategoryOptions(shopId);
        return options == null ? Collections.emptyList() : options;
    }

    private void assertShopExists(Long shopId) {
        if (shopId == null || !shopProductMapper.existsShop(shopId)) {
            throw new BusinessException(ResultCode.NOT_FOUND, "店铺不存在");
        }
    }

    private void validateSaveRequest(Long shopId, ProductSaveRequest request) {
        if (request == null) {
            throw new BusinessException(ResultCode.PARAM_ERROR, "商品信息不能为空");
        }
        if (request.getCategoryId() == null) {
            throw new BusinessException(ResultCode.PARAM_ERROR, "请选择商品分类");
        }
        if (!shopProductMapper.existsCategoryInShop(shopId, request.getCategoryId())) {
            throw new BusinessException(ResultCode.BUSINESS_ERROR, "商品分类不属于当前店铺");
        }
        if (request.getProductName() == null) {
            throw new BusinessException(ResultCode.PARAM_ERROR, "请输入商品名称");
        }
        if (request.getPrice() == null || request.getPrice().compareTo(BigDecimal.ZERO) < 0) {
            throw new BusinessException(ResultCode.PARAM_ERROR, "商品价格不正确");
        }
        if (request.getStock() == null || request.getStock() < 0) {
            throw new BusinessException(ResultCode.PARAM_ERROR, "商品库存不正确");
        }
        if (request.getStatus() == null) {
            request.setStatus("OFF_SALE");
        }
        if (!PRODUCT_STATUSES.contains(request.getStatus())) {
            throw new BusinessException(ResultCode.PARAM_ERROR, "商品状态不正确");
        }
    }
}
