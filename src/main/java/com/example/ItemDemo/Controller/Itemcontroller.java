package com.example.ItemDemo.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.example.ItemDemo.Entity.Item;
import com.example.ItemDemo.Service.Itemservice;
 
@RestController
public class Itemcontroller {
	
	@Autowired
	private Itemservice is;
	
	@PostMapping("/Item")
	public Item resiteritem(@RequestBody Item i) {
		return is.registeritem(i);
	}
	
	@GetMapping("/Item")
	public List<Item> getitem(){
		return is.getItem();
	}
	
	@DeleteMapping("/Item/{id}")
	public void deleteitem(@PathVariable("id") Integer id) {
		is.deleteitem(id);
	}
}



