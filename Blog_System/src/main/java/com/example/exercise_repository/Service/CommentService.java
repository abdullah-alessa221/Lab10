package com.example.exercise_repository.Service;

import com.example.exercise_repository.Api.ApiException;
import com.example.exercise_repository.Model.Category;
import com.example.exercise_repository.Model.Comment;
import com.example.exercise_repository.Model.User;
import com.example.exercise_repository.Repository.CategoryRepository;
import com.example.exercise_repository.Repository.CommentRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@AllArgsConstructor
public class CommentService {


    private final CommentRepository commentRepository;

    public void addComment(Comment comment){
        commentRepository.save(comment);
    }

    public List<Comment> getComment(){
        return commentRepository.findAll();
    }

    public void updateComment(Integer id, Comment comment){

        Comment oldComment = commentRepository.getCommentById(id);

        if(oldComment == null){
            throw new ApiException("Comment Not Found!");
        }

        oldComment.setUserId(comment.getUserId());
        oldComment.setPostId(comment.getPostId());
        oldComment.setContent(comment.getContent());

        commentRepository.save(oldComment);
    }

    public void deleteComment(Integer id){
        Comment oldComment = commentRepository.getCommentById(id);

        if(oldComment == null){
            throw new ApiException("Comment Not Found ");
        }

        commentRepository.delete(oldComment);
    }

    public Comment getCommentById(Integer id){
        Comment c = commentRepository.getCommentById(id);

        if(c == null ){
            throw new ApiException("Not Found");
        }
        return c;
    }


    public Comment getCommentByUserIdAndPostId(Integer userId, Integer postId) {
        Comment c = commentRepository.getCommentByUserIdAndPostId(userId,postId);
        if (c == null) {
            throw new ApiException("Not found");
        }
        return c;
    }

}
