package com.examly.springapp.service;

import java.util.List;
import com.examly.springapp.model.GrievanceCategory;


public interface GrievanceCategoryService {


    GrievanceCategory saveCategory(GrievanceCategory category);
    
    List<GrievanceCategory> getAllCategories();
    
    GrievanceCategory getCategoryById(Long categoryId);
    
    GrievanceCategory updateCategory(Long categoryId,GrievanceCategory category);

    List<GrievanceCategory> searchByName(String query);
    
}
