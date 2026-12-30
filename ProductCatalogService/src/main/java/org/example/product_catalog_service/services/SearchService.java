package org.example.product_catalog_service.services;

import org.example.product_catalog_service.models.Product;
import org.example.product_catalog_service.repos.ProductRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

@Service
public class SearchService {

    @Autowired
    private ProductRepo productRepo;

    public Page<Product> searchProducts(String query, Integer pageSize, Integer pageNumber) {
        Sort sortByPriceDesc = Sort.by("price").descending();
        Sort sortByIdDesc = Sort.by("id").descending();
        Sort sort = sortByPriceDesc.and(sortByIdDesc);
        return productRepo.findByName(query, PageRequest.of(pageNumber,pageSize,sort));
    }
}


/*
{
	"query" : "laptop",
	"pageSize" :6,
	"pageNumber" : 0,
	"sortParams" : [
		{
			"sortCriteria" : "price",
			 "sortType" : "ASC"
		},
		{
			"sortCriteria" : "id",
			"sortType" :"DESC"
		},
		{
			"sortCriteria" : "description",
			"sortType" : "ASC"
		}
	]
}
 */
