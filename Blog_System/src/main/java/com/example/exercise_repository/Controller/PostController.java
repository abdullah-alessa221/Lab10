package com.example.exercise_repository.Controller;

import com.example.exercise_repository.Api.ApiResponse;
import com.example.exercise_repository.Model.Category;
import com.example.exercise_repository.Model.Post;
import com.example.exercise_repository.Service.CategoryService;
import com.example.exercise_repository.Service.PostService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.Errors;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/post")
@RequiredArgsConstructor
public class PostController {

    private final PostService postService;

    @GetMapping("/get")
    public ResponseEntity<?> getPost(){
        List<Post> result = postService.getPost();
        return ResponseEntity.status(200).body(result);
    }

    @PostMapping("/add")
    public ResponseEntity<?> addPost(@Valid @RequestBody Post post, Errors errors){
        if(errors.hasErrors()){
            String message = errors.getFieldError().getDefaultMessage();
            return ResponseEntity.status(400).body(new ApiResponse(message));
        }

        postService.addPost(post);
        return ResponseEntity.status(200).body(new ApiResponse("Added Successfully"));
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<?> updatePost(@PathVariable Integer id ,@Valid @RequestBody Post post, Errors errors){
        if(errors.hasErrors()){
            String message = errors.getFieldError().getDefaultMessage();
            return ResponseEntity.status(400).body(new ApiResponse(message));
        }

        postService.updatePost(id,post);
        return ResponseEntity.status(200).body(new ApiResponse("Updated Successfully"));

    }


    @DeleteMapping("/delete/{id}")
    public ResponseEntity<?> deletePost(@PathVariable Integer id){
        postService.deletePost(id);
        return ResponseEntity.status(200).body(new ApiResponse("Deleted Successfully"));
    }




    @GetMapping("/get-by-usrId-postId/{userId}/{postId}")
    public ResponseEntity<?> getPostByUserIdAndPostId(@PathVariable Integer userId, @PathVariable Integer postId){
        return ResponseEntity.status(200).body(postService.getPostByUserIdAndPostId(userId,postId));
    }

    @GetMapping("/get-by-title/{title}")
    public ResponseEntity<?> getPostByTitle(@PathVariable String title){
        return ResponseEntity.status(200).body(postService.getPostByTitle(title));
    }
}
