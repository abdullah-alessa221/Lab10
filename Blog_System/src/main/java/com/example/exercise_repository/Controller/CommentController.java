package com.example.exercise_repository.Controller;

import com.example.exercise_repository.Api.ApiResponse;
import com.example.exercise_repository.Model.Category;
import com.example.exercise_repository.Model.Comment;
import com.example.exercise_repository.Service.CategoryService;
import com.example.exercise_repository.Service.CommentService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.apache.coyote.Response;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.Errors;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/comment")
@RequiredArgsConstructor
public class CommentController {


    private final CommentService commentService;

    @GetMapping("/get")
    public ResponseEntity<?> getComment(){
        List<Comment> result = commentService.getComment();
        return ResponseEntity.status(200).body(result);
    }

    @PostMapping("/add")
    public ResponseEntity<?> addComment(@Valid @RequestBody Comment comment, Errors errors){
        if(errors.hasErrors()){
            String message = errors.getFieldError().getDefaultMessage();
            return ResponseEntity.status(400).body(new ApiResponse(message));
        }

        commentService.addComment(comment);
        return ResponseEntity.status(200).body(new ApiResponse("Added Successfully"));
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<?> updateComment(@PathVariable Integer id ,@Valid @RequestBody Comment comment, Errors errors){
        if(errors.hasErrors()){
            String message = errors.getFieldError().getDefaultMessage();
            return ResponseEntity.status(400).body(new ApiResponse(message));
        }

        commentService.updateComment(id,comment);
        return ResponseEntity.status(200).body(new ApiResponse("Updated Successfully"));

    }


    @DeleteMapping("/delete/{id}")
    public ResponseEntity<?> deleteComment(@PathVariable Integer id){
        commentService.deleteComment(id);
        return ResponseEntity.status(200).body(new ApiResponse("Deleted Successfully"));
    }

    @GetMapping("/get-by-id/{id}")
    public ResponseEntity<?> getCommentById(@PathVariable Integer id){
        return ResponseEntity.status(200).body(commentService.getCommentById(id));
    }


    @GetMapping("/get-by-userId-postId/{userId}/{postId}")
    public ResponseEntity<?> getCommentByUserIdAndPostId(@PathVariable Integer userId, @PathVariable Integer postId){
        return ResponseEntity.status(200).body(commentService.getCommentByUserIdAndPostId(userId,postId));
    }
}
