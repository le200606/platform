package com.example.test_platform.shop.controller;

import com.example.test_platform.common.page.PageResult;
import com.example.test_platform.common.result.Result;
import com.example.test_platform.shop.dto.ShopPageQuery;
import com.example.test_platform.shop.service.ShopService;
import com.example.test_platform.shop.vo.ShopDetailVO;
import com.example.test_platform.shop.vo.ShopListItemVO;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/shops")
public class ShopController {

    private final ShopService shopService;

    public ShopController(ShopService shopService) {
        this.shopService = shopService;
    }

    @GetMapping("/page")
    public Result<PageResult<ShopListItemVO>> pageShops(@ModelAttribute ShopPageQuery query) {
        return Result.success(shopService.pageShops(query));
    }

    @GetMapping("/{id}")
    public Result<ShopDetailVO> getShopDetail(@PathVariable Long id) {
        return Result.success(shopService.getShopDetail(id));
    }
}
