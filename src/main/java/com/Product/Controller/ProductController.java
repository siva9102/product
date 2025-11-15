package com.Product.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.Product.Entity.ProductEntity;
import com.Product.Service.ProductService;

@RestController
@RequestMapping(value = "/pro/api")
public class ProductController {
	@Autowired
	ProductService ps;

	@PostMapping(value = "/Postvalue")
	public String PostAll(@RequestBody List<ProductEntity> a) {

		return ps.PostAll(a);
	}

	 @GetMapping(value="/getvalue")
	public List<ProductEntity> getAll()
	{
	return ps.getAll();
	}

}
