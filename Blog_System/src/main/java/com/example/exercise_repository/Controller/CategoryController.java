package com.example.exercise_repository.Controller;

import com.example.exercise_repository.Api.ApiResponse;
import com.example.exercise_repository.Model.Category;
import com.example.exercise_repository.Model.User;
import com.example.exercise_repository.Service.CategoryService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.Errors;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/category")
@RequiredArgsConstructor
public class CategoryController {

    private final CategoryService categoryService;

    @GetMapping("/get")
    public ResponseEntity<?> getCategories(){
        List<Category> result = categoryService.getCategories();
        return ResponseEntity.status(200).body(result);
    }

    @PostMapping("/add")
    public ResponseEntity<?> addCategory(@Valid @RequestBody Category category, Errors errors){
        if(errors.hasErrors()){
            String message = errors.getFieldError().getDefaultMessage();
            return ResponseEntity.status(400).body(new ApiResponse(message));
        }

        categoryService.addCategory(category);
        return ResponseEntity.status(200).body(new ApiResponse("Added Successfully"));
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<?> updateCategory(@PathVariable Integer id ,@Valid @RequestBody Category category, Errors errors){
        if(errors.hasErrors()){
            String message = errors.getFieldError().getDefaultMessage();
            return ResponseEntity.status(400).body(new ApiResponse(message));
        }

        categoryService.updateCategory(id,category);
        return ResponseEntity.status(200).body(new ApiResponse("Updated Successfully"));

    }


    @DeleteMapping("/delete/{id}")
    public ResponseEntity<?> deleteCategory(@PathVariable Integer id){
        categoryService.deleteCategory(id);
        return ResponseEntity.status(200).body(new ApiResponse("Deleted Successfully"));
    }


    @GetMapping("/get-category-by-name/{name}")
    public ResponseEntity<?> getCategoryByName(@PathVariable String name){

        return ResponseEntity.status(200).body( categoryService.getCategoryByName(name));
    }
}
