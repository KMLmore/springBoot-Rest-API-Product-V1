package com.cjc.app.service;

import java.util.List;

import com.cjc.app.model.Product;

public interface ProductService {

	Product addprod(Product product);

	Product getProduct(int id);

	String deleteProduct(int id);

	Product updateProduct(int id, Product product);

	List<Product> getAllProduct();







}
