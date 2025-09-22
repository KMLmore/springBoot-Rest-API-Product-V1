package com.cjc.app.service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.cjc.app.model.Product;
import com.cjc.app.repository.ProductRepository;

@Service
public class ProductServiceImpl implements ProductService {
	private ProductRepository productRepository;

	public ProductServiceImpl(com.cjc.app.repository.ProductRepository productRepository) {
		super();
		this.productRepository = productRepository;
	}

	@Override
	public Product addprod(Product product) {
		Product addpro = productRepository.save(product);
		return addpro;
	}

	@Override
	public Product getProduct(int id) {
		Optional<Product> findById = productRepository.findById(id);
		Product product = findById.get();
		return product;
	}

	@Override
	public List<Product> getAllProduct() {
		List<Product> findAll = productRepository.findAll();
		return findAll;
	}

	@Override
	public String deleteProduct(int id) {
		if (productRepository.existsById(id)) {
			productRepository.deleteById(id);
			return "record deleted successfully :" + id;
		}

		return "sorry record not deleted :" + id;
	}

	@Override
	public Product updateProduct(int id, Product product) {
		if (productRepository.existsById(id)) {
			product.setpId(id);
			Product updatedProduct = productRepository.save(product);
			return updatedProduct;
		}
		return null;
	}

}
