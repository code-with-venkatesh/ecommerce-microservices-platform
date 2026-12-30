package org.example.product_catalog_service.controllers;

import org.example.product_catalog_service.dtos.SearchRequestDto;
import org.example.product_catalog_service.models.Product;
import org.example.product_catalog_service.services.SearchService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/search")
public class SearchController {

    @Autowired
    private SearchService searchService;

    @PostMapping
    public Page<Product> searchProducts(@RequestBody SearchRequestDto searchRequestDto) {
      return  searchService.searchProducts(searchRequestDto.getQuery(),
              searchRequestDto.getPageSize(),
              searchRequestDto.getPageNumber());
    }
}
