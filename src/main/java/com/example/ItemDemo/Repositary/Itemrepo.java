package com.example.ItemDemo.Repositary;

import org.springframework.data.repository.CrudRepository;

import com.example.ItemDemo.Entity.Item;

public interface Itemrepo extends CrudRepository<Item,Integer> {
	
	

}
