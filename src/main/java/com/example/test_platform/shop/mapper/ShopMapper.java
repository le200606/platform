package com.example.test_platform.shop.mapper;

import com.example.test_platform.shop.dto.ShopPageQuery;
import com.example.test_platform.shop.vo.ShopDetailVO;
import com.example.test_platform.shop.vo.ShopListItemVO;
import java.util.List;

public interface ShopMapper {

    Long countShops(ShopPageQuery query);

    List<ShopListItemVO> selectShopPage(ShopPageQuery query);

    ShopDetailVO selectShopDetail(Long id);
}
