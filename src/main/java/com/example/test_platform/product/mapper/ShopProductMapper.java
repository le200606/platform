package com.example.test_platform.product.mapper;

import com.example.test_platform.product.dto.ProductPageQuery;
import com.example.test_platform.product.dto.ProductSaveRequest;
import com.example.test_platform.product.vo.ProductCategoryOptionVO;
import com.example.test_platform.product.vo.ProductDetailVO;
import com.example.test_platform.product.vo.ProductListItemVO;
import java.util.List;
import org.apache.ibatis.annotations.Param;

public interface ShopProductMapper {

    boolean existsShop(@Param("shopId") Long shopId);

    boolean existsCategoryInShop(@Param("shopId") Long shopId, @Param("categoryId") Long categoryId);

    Long countProducts(@Param("shopId") Long shopId, @Param("query") ProductPageQuery query);

    List<ProductListItemVO> selectProductPage(@Param("shopId") Long shopId, @Param("query") ProductPageQuery query);

    ProductDetailVO selectProductDetail(@Param("shopId") Long shopId, @Param("productId") Long productId);

    int insertProduct(@Param("shopId") Long shopId, @Param("request") ProductSaveRequest request);

    int updateProduct(@Param("shopId") Long shopId, @Param("productId") Long productId, @Param("request") ProductSaveRequest request);

    int updateProductStatus(@Param("shopId") Long shopId, @Param("productId") Long productId, @Param("status") String status);

    int softDeleteProduct(@Param("shopId") Long shopId, @Param("productId") Long productId);

    List<ProductCategoryOptionVO> selectCategoryOptions(@Param("shopId") Long shopId);
}
