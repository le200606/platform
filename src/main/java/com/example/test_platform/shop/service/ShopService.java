package com.example.test_platform.shop.service;

import com.example.test_platform.common.exception.BusinessException;
import com.example.test_platform.common.page.PageResult;
import com.example.test_platform.common.result.ResultCode;
import com.example.test_platform.shop.dto.ShopPageQuery;
import com.example.test_platform.shop.mapper.ShopMapper;
import com.example.test_platform.shop.vo.ShopDetailVO;
import com.example.test_platform.shop.vo.ShopListItemVO;
import java.util.Collections;
import java.util.List;
import org.springframework.stereotype.Service;

@Service
public class ShopService {

    private final ShopMapper shopMapper;

    public ShopService(ShopMapper shopMapper) {
        this.shopMapper = shopMapper;
    }

    public PageResult<ShopListItemVO> pageShops(ShopPageQuery query) {
        ShopPageQuery safeQuery = query == null ? new ShopPageQuery() : query;
        safeQuery.normalizePage();
        Long total = shopMapper.countShops(safeQuery);
        List<ShopListItemVO> records = shopMapper.selectShopPage(safeQuery);
        return PageResult.of(
                records == null ? Collections.emptyList() : records,
                total,
                safeQuery.getPageNum(),
                safeQuery.getPageSize()
        );
    }

    public ShopDetailVO getShopDetail(Long id) {
        ShopDetailVO detail = shopMapper.selectShopDetail(id);
        if (detail == null) {
            throw new BusinessException(ResultCode.NOT_FOUND, "店铺不存在");
        }
        return detail;
    }
}
