package com.feelgoodink.feelgoodink.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.mongodb.core.MongoOperations;
import org.springframework.data.mongodb.core.query.Criteria;
import org.springframework.data.mongodb.core.query.Query;
import org.springframework.stereotype.Service;

import com.feelgoodink.feelgoodink.model.Category;

@Service
public class CategoryService {

    @Autowired
    private MongoOperations mongoOperations;

    public Category creaCategory(Category category) {
        return mongoOperations.insert(category);
    }

    public List<Category> getALLCategory() {
        return mongoOperations.findAll(Category.class);

    }

    public Category findCategoryById(String id) {
        Query query = new Query();
        query.addCriteria(Criteria.where("id").is(id));
        return mongoOperations.findOne(query, Category.class);
    }

    public Category updateCategory(String id, Category category) {
        category.setId(id);
        return mongoOperations.save(category);
    }

}
