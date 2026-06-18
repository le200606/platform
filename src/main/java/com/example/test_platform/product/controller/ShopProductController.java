package com.example.test_platform.product.controller;

import com.example.test_platform.common.page.PageResult;
import com.example.test_platform.common.result.Result;
import com.example.test_platform.product.dto.ProductPageQuery;
import com.example.test_platform.product.dto.ProductSaveRequest;
import com.example.test_platform.product.dto.ProductStatusRequest;
import com.example.test_platform.product.service.ShopProductService;
import com.example.test_platform.product.vo.ProductCategoryOptionVO;
import com.example.test_platform.product.vo.ProductDetailVO;
import com.example.test_platform.product.vo.ProductListItemVO;
import java.util.List;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/shops/{shopId}")
public class ShopProductController {

    private final ShopProductService shopProductService;

    public ShopProductController(ShopProductService shopProductService) {
        this.shopProductService = shopProductService;
    }

    @GetMapping("/products/page")
    public Result<PageResult<ProductListItemVO>> pageProducts(
            @PathVariable Long shopId,
            @ModelAttribute ProductPageQuery query
    ) {
        return Result.success(shopProductService.pageProducts(shopId, query));
    }

    @GetMapping("/products/{productId}")
    public Result<ProductDetailVO> getProductDetail(@PathVariable Long shopId, @PathVariable Long productId) {
        return Result.success(shopProductService.getProductDetail(shopId, productId));
    }

    @PostMapping("/products")
    public Result<Void> createProduct(@PathVariable Long shopId, @RequestBody ProductSaveRequest request) {
        shopProductService.createProduct(shopId, request);
        return Result.success();
    }

    @PutMapping("/products/{productId}")
    public Result<Void> updateProduct(
            @PathVariable Long shopId,
            @PathVariable Long productId,
            @RequestBody ProductSaveRequest request
    ) {
        shopProductService.updateProduct(shopId, productId, request);
        return Result.success();
    }

    @PatchMapping("/products/{productId}/status")
    public Result<Void> updateProductStatus(
            @PathVariable Long shopId,
            @PathVariable Long productId,
            @RequestBody ProductStatusRequest request
    ) {
        shopProductService.updateProductStatus(shopId, productId, request);
        return Result.success();
    }

    @DeleteMapping("/products/{productId}")
    public Result<Void> deleteProduct(@PathVariable Long shopId, @PathVariable Long productId) {
        shopProductService.deleteProduct(shopId, productId);
        return Result.success();
    }

    @GetMapping("/categories")
    public Result<List<ProductCategoryOptionVO>> listCategoryOptions(@PathVariable Long shopId) {
        return Result.success(shopProductService.listCategoryOptions(shopId));
    }
}
