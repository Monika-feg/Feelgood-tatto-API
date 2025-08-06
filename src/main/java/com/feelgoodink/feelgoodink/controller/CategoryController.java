package com.feelgoodink.feelgoodink.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.feelgoodink.feelgoodink.model.Category;
import com.feelgoodink.feelgoodink.service.CategoryService;

@RestController
@RequestMapping("api/categories")
@CrossOrigin(origins = "http://localhost:5173")
public class CategoryController {

    @Autowired
    private CategoryService categoryService;

    @PostMapping("/newCategory")
    public Category createCategory(@RequestBody Category category) {
        return categoryService.creaCategory(category);
    }

    @GetMapping()
    public List<Category> getAllCategories() {
        return categoryService.getALLCategory();
    }

    @GetMapping("/{id}")
    public Category findCategoryById(@PathVariable String id) {
        return categoryService.findCategoryById(id);
    }

    @PatchMapping("editCategory/{id}")
    public Category updateCategory(@PathVariable String id, @RequestBody Category category) {
        return categoryService.updateCategory(id, category);
    }
}
