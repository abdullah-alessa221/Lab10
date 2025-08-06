package com.example.exercise_repository.Repository;

import com.example.exercise_repository.Model.Category;
import com.example.exercise_repository.Model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

@Repository
public interface CategoryRepository extends JpaRepository<Category,Integer> {

    @Query("select c from Category c where c.categoryId=?1 ")
    Category getCategoryById(Integer id);

    @Query("select c from Category c where c.name=?1 ")
    Category getCategoryByName(String name);

}
