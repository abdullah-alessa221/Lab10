package com.example.exercise_repository.Repository;

import com.example.exercise_repository.Model.Post;
import com.example.exercise_repository.Model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

public interface PostRepository extends JpaRepository<Post,Integer> {

    @Query("select p from Post p where p.postId=?1 ")
    Post getPostById(Integer id);


    @Query("select p from Post p where p.userid=?1 and p.postId=?2 ")
    Post getPostByUserIdAndPostId(Integer userId, Integer postId);

    @Query("select p from Post p where p.title=?1 ")
    Post getPostByTitle(String title);

}
