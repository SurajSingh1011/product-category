package com.example.product_category.mapper;

import com.example.product_category.dto.ProductDto;
import com.example.product_category.dto.ProductDtoPost;
import com.example.product_category.entity.Product;

public class ProductMapper {
    public static ProductDto mapToProductDto(Product product,ProductDto productDto){
        productDto.setName(product.getName());
        productDto.setPrice(product.getPrice().toString());
        productDto.setDescription(product.getDescription());
        productDto.setCategoryCode(product.getCategoryCode());
        productDto.setQuantity(product.getQuantity());
        return productDto;
    }
    public static Product mapToProduct(ProductDto productDto,Product product){
        product.setName(productDto.getName());
        product.setPrice(Double.valueOf(productDto.getPrice()));
        product.setDescription(productDto.getDescription());
        product.setCategoryCode(productDto.getCategoryCode());
        product.setQuantity(productDto.getQuantity());
        return product;
    }

    public static ProductDtoPost mapToProductDtoPost(Product product, ProductDtoPost productDtoPost){
        productDtoPost.setName(product.getName());
        productDtoPost.setPrice(product.getPrice().toString());
        productDtoPost.setDescription(product.getDescription());
        productDtoPost.setCategoryCode(product.getCategoryCode());
        productDtoPost.setQuantity(product.getQuantity());
        return productDtoPost;
    }

    public static Product mapToProduct(ProductDtoPost productDtoPost,Product product){
        product.setName(productDtoPost.getName());
        product.setPrice(Double.valueOf(productDtoPost.getPrice()));
        product.setDescription(productDtoPost.getDescription());
        product.setCategoryCode(productDtoPost.getCategoryCode());
        product.setQuantity(productDtoPost.getQuantity());
        return product;
    }
}
