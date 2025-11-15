package com.Product.Dao;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.Product.Entity.ProductEntity;
import com.Product.Repository.ProductRepository;


@Repository
public class ProductDao {
	@Autowired
	ProductRepository pc;
	
	public String PostAll(List <ProductEntity> a) {
		
		
		pc.saveAll(a);
		return "saved successfully";
	}
	public List<ProductEntity> getAll() {
		
		return pc.findAll();
		
	}

}
