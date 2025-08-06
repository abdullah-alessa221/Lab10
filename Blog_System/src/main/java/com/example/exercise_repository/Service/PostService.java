package com.example.exercise_repository.Service;

import com.example.exercise_repository.Api.ApiException;
import com.example.exercise_repository.Model.Category;
import com.example.exercise_repository.Model.Comment;
import com.example.exercise_repository.Model.Post;
import com.example.exercise_repository.Repository.CategoryRepository;
import com.example.exercise_repository.Repository.PostRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@AllArgsConstructor
public class PostService {

    private final PostRepository postRepository;

    public void addPost(Post post){
        postRepository.save(post);
    }

    public List<Post> getPost(){
        return postRepository.findAll();
    }

    public void updatePost(Integer id, Post post){
        Post oldPost = postRepository.getPostById(id);

        if(oldPost == null){
            throw new ApiException("Post Not Found!");
        }

      oldPost.setCategoryId(post.getCategoryId());
        oldPost.setTitle(post.getTitle());
        oldPost.setContent(post.getContent());
        oldPost.setUserid(post.getUserid());

        postRepository.save(oldPost);
    }

    public void deletePost(Integer id){
        Post oldPost = postRepository.getPostById(id);

        if(oldPost == null){
            throw new ApiException("Post Not Found ");
        }

        postRepository.delete(oldPost);
    }

    public Post getPostByUserIdAndPostId(Integer userId, Integer postId) {
        Post p = postRepository.getPostByUserIdAndPostId(userId,postId);
        if (p == null) {
            throw new ApiException("Not found");
        }
        return p;
    }
    public Post getPostByTitle(String title){
        Post p = postRepository.getPostByTitle(title);
        if(!p.getTitle().equals(title)){
            throw new ApiException("Not Found");
        }
        return p;
    }
}
