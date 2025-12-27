package com.examly.springapp.controller;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import com.examly.springapp.model.GrievanceCategory;
import com.examly.springapp.service.GrievanceCategoryService;

@RestController
@RequestMapping("/api/grievance-categories")
public class GrievanceCategoryController {

    @Autowired
    private GrievanceCategoryService categoryService;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public GrievanceCategory addCategory(@RequestBody GrievanceCategory category){ 
        return categoryService.saveCategory(category); 
    }
    @GetMapping
    public List<GrievanceCategory> getAllCategories(){ 
        return categoryService.getAllCategories(); 
    }
    @GetMapping("/{id}")
    public GrievanceCategory getCategoryById(@PathVariable Long id){ 
        return categoryService.getCategoryById(id); 
    }
    @PutMapping("/{id}")
    public GrievanceCategory updateCategory(@PathVariable Long id, @RequestBody GrievanceCategory category){ 
        return categoryService.updateCategory(id,category); 
    }

   @GetMapping("/search/{query}")
   public List<GrievanceCategory> searchCategories(@PathVariable String query) {
    return categoryService.searchByName(query);
   }




}
