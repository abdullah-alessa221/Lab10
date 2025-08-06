package com.example.exercise_repository.Service;

import com.example.exercise_repository.Api.ApiException;
import com.example.exercise_repository.Model.Category;
import com.example.exercise_repository.Model.User;
import com.example.exercise_repository.Repository.CategoryRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@AllArgsConstructor
public class CategoryService {

    private final CategoryRepository categoryRepository;

    public void addCategory(Category category){
        categoryRepository.save(category);
    }

    public List<Category> getCategories(){
       return categoryRepository.findAll();
    }

    public void updateCategory(Integer id, Category category){
        Category oldCategory = categoryRepository.getCategoryById(id);

        if(oldCategory == null){
            throw new ApiException("Category Not Found!");
        }

        oldCategory.setCategoryId(category.getCategoryId());
        oldCategory.setName(category.getName());

        categoryRepository.save(oldCategory);
    }

    public void deleteCategory(Integer id){
        Category oldCategory = categoryRepository.getCategoryById(id);

        if(oldCategory == null){
            throw new ApiException("Category Not Found ");
        }

        categoryRepository.delete(oldCategory);
    }


    public Category getCategoryByName(String name){
        Category oldCategory = categoryRepository.getCategoryByName(name);
        if(oldCategory == null){
            throw new ApiException("Category with this name: "+name+" Not Found!");
        }
        return oldCategory;
    }
}
