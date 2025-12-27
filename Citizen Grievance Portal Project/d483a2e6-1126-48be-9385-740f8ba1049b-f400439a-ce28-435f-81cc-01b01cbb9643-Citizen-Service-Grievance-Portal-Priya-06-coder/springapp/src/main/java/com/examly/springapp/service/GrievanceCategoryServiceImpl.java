package com.examly.springapp.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.examly.springapp.model.GrievanceCategory;
import com.examly.springapp.repository.GrievanceCategoryRepository;

@Service
public class GrievanceCategoryServiceImpl implements GrievanceCategoryService{
    
    @Autowired
    GrievanceCategoryRepository grievanceCategoryRepository;

    @Override
    public GrievanceCategory saveCategory(GrievanceCategory category) {
        return grievanceCategoryRepository.save(category);
    }

    @Override
    public List<GrievanceCategory> getAllCategories() {
        return  grievanceCategoryRepository.findAll();
    }

    @Override
    public GrievanceCategory getCategoryById(Long categoryId) {
        return grievanceCategoryRepository.findById(categoryId).orElse(null);
    }

    @Override
    public GrievanceCategory updateCategory(Long categoryId,GrievanceCategory category) {
        category.setCategoryId(categoryId);
        return grievanceCategoryRepository.save(category);


    }

    @Override
    public List<GrievanceCategory> searchByName(String query) {
        return grievanceCategoryRepository.findByCategoryNameContainingIgnoreCase(query);
    }

    
}
