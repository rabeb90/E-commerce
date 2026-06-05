package main.service;


import main.entity.Category;

import java.util.ArrayList;
import java.util.List;

public class CategoryService {

    List<Category> categories = new ArrayList<>();

    public void addCategory(Category category){
        categories.add(category);
    }

    public void updateCategory(Long id, Category category){
        categories.stream().filter(p -> p.getId().equals(id)).findFirst().ifPresent(p -> {
            p.setName(category.getName());
            p.setDescription(category.getDescription());
        });
    }

    public void deleteCategory(Long id){
        categories.removeIf(p-> p.getId().equals(id));
    }
}
