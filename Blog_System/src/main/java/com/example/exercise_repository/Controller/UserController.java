package com.example.exercise_repository.Controller;

import com.example.exercise_repository.Api.ApiResponse;
import com.example.exercise_repository.Model.User;
import com.example.exercise_repository.Service.UserService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.Value;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.Errors;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/user")
@RequiredArgsConstructor
public class UserController {

    private final UserService userService;

    @GetMapping("/get-users")
    public ResponseEntity<?> getUsers(){
        List<User> result = userService.getUsers();
        return ResponseEntity.status(200).body(result);
    }

    @PostMapping("/add-user")
    public ResponseEntity<?> addUser(@Valid @RequestBody User user, Errors errors){
        if(errors.hasErrors()){
            String message = errors.getFieldError().getDefaultMessage();
            return ResponseEntity.status(400).body(new ApiResponse(message));
        }

        userService.addUser(user);
        return ResponseEntity.status(200).body(new ApiResponse("Added Successfully"));
    }

    @PutMapping("/update-user/{id}")
    public ResponseEntity<?> updateUser(@PathVariable Integer id ,@Valid @RequestBody User user, Errors errors){
        if(errors.hasErrors()){
            String message = errors.getFieldError().getDefaultMessage();
            return ResponseEntity.status(400).body(new ApiResponse(message));
        }

        userService.updateUser(id,user);
        return ResponseEntity.status(200).body(new ApiResponse("Updated Successfully"));

    }


    @DeleteMapping("/delete-user/{id}")
    public ResponseEntity<?> deleteUser(@PathVariable Integer id){
        userService.deleteUser(id);
        return ResponseEntity.status(200).body(new ApiResponse("Deleted Successfully"));
    }


    @GetMapping("/get-use-by-email/{email}")
    public ResponseEntity<?> getUserByEmail(@PathVariable String email){

        return ResponseEntity.status(200).body( userService.getUserByEmail(email));
    }


    @GetMapping("/check-user-credentials/{id}/{email}/{password}")
    public ResponseEntity<?> checkUserCredentialsById( @PathVariable Integer id, @PathVariable String email, @PathVariable String password  ) {
        User user = userService.checkUserCredentialsById(id, email, password);
        return ResponseEntity.status(200).body(user);
    }

    @GetMapping("/get-users-by-age/{age}")
    public ResponseEntity<?> getUsersWithAgeOrAbove(@PathVariable Integer age) {
        List<User> users = userService.getUsersWithAgeOrAbove(age);
        return ResponseEntity.status(200).body(users);
    }

}
