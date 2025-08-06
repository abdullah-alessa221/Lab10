package com.example.exercise_repository.Repository;

import com.example.exercise_repository.Model.Comment;
import com.example.exercise_repository.Model.Post;
import com.example.exercise_repository.Model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

@Repository
public interface CommentRepository extends JpaRepository<Comment,Integer> {

    @Query("select c from Comment c where c.commentId=?1 ")
    Comment getCommentById(Integer id);


    @Query("select c from Comment c where c.userId=?1 and c.postId=?2 ")
    Comment getCommentByUserIdAndPostId(Integer userId, Integer postId);

}
