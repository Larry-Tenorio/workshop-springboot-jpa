package com.larryestudos.course.services;


import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.larryestudos.course.entities.Category;
import com.larryestudos.course.entities.User;
import com.larryestudos.course.repositories.CategoryRepository;
import com.larryestudos.course.repositories.UserRepository;

@Service
public class CategoryService {

	@Autowired
	private CategoryRepository repository;
	
	public List<Category> findAll() {
		return repository.findAll();
	}
	
	public Category findById(Long id) {
		Optional<Category> obj = repository.findById(id);
		return obj.get();
	}
}
