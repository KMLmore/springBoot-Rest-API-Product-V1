package com.cjc.app.rest;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.cjc.app.model.Product;
import com.cjc.app.service.ProductService;

@RequestMapping(value = "/api/v1/")
@RestController
public class ProductController {
	@Autowired
	private ProductService productService;

	public ProductController(ProductService productService) {
		super();
		this.productService = productService;
	}

	// url: Post: http://localhost:9090/api/v1/products
	@PostMapping(value = "/products")
	public ResponseEntity<Product> addProduct(@RequestBody Product product) {
		Product p = productService.addprod(product);
		return new ResponseEntity<Product>(p, HttpStatus.OK);

	}

	// url: get: http://localhost:9090/api/v1/products/id
	@GetMapping(value = "/products/{id}")
	public ResponseEntity<Product> getProduct(@PathVariable int id) {
		Product getProduct = productService.getProduct(id);
		return new ResponseEntity<Product>(getProduct, HttpStatus.OK);

	}

	// url: get: http://localhost:9090/api/v1/products
	@GetMapping(value = "/products")
	public ResponseEntity<List<Product>> getAllProduct() {
		List<Product> list = productService.getAllProduct();
		return new ResponseEntity<List<Product>>(list, HttpStatus.OK);
	}

	// url: delete: http://localhost:9090/api/v1/products/id
	@DeleteMapping(value = "/products/{id}")
	public ResponseEntity<String> deleteProduct(@PathVariable int id) {
		String msg = productService.deleteProduct(id);
		return new ResponseEntity<String>(msg, HttpStatus.OK);
	}

	// url: put: http://localhost:9090/api/v1/products/id
	@PutMapping(value = "/products/{id}")
	public ResponseEntity<Product> updateProduct(@PathVariable int id, @RequestBody Product product) {
		Product updateProduct = productService.updateProduct(id, product);
		return new ResponseEntity<Product>(updateProduct, HttpStatus.OK);
	}
}
