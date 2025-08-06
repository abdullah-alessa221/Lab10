package com.example.exercise_repository.Repository;

import com.example.exercise_repository.Model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface UserRepository extends JpaRepository<User,Integer> {

    @Query("select u from User u where u.Id=?1 ")
    User giveMeUserById(Integer id);


    @Query("select u from User u where u.email=?1 ")
    User giveMeUserByEmail(String email);


    @Query("select u from User u where u.userName=?1 and u.password=?2 ")
    User findByUsernameAndPassword(String username, String password);


    @Query("select u from User u where u.age >= ?1")
    List<User> getUsersWithAgeOrAbove(Integer age);



}
