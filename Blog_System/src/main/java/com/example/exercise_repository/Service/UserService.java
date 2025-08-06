package com.example.exercise_repository.Service;

import com.example.exercise_repository.Api.ApiException;
import com.example.exercise_repository.Model.User;
import com.example.exercise_repository.Repository.UserRepository;
import lombok.NoArgsConstructor;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class UserService {

    private final UserRepository userRepository;

    public List<User> getUsers(){
        return userRepository.findAll();
    }

    public void addUser(User user){
        userRepository.save(user);
    }

    public void updateUser(Integer id, User user){
        User oldUser = userRepository.giveMeUserById(id);
        if(oldUser == null){
            throw new ApiException("User Not Found!");
        }


       oldUser.setUserName(user.getUserName());
       oldUser.setPassword(user.getPassword());
       oldUser.setEmail(user.getEmail());


       userRepository.save(oldUser);
    }

    public void deleteUser(Integer id){
        User oldUser = userRepository.giveMeUserById(id);

        if(oldUser == null){
            throw new ApiException("User Not Found ");
        }

        userRepository.delete(oldUser);
    }


    public User getUserByEmail(String email){
        User olduser = userRepository.giveMeUserByEmail(email);
        if(olduser == null){
            throw new ApiException("User with this email: "+email+" Not Found!");
        }
        return olduser;
    }


    public User checkUserCredentialsById(Integer id, String email, String password) {
        User user = userRepository.giveMeUserById(id);
        if (user == null) {
            throw new ApiException("User ID not found");
        }

        if (!user.getEmail().equals(email) || !user.getPassword().equals(password)) {
            throw new ApiException("Email or password does not match for this user ID");
        }

        return user;
    }

    public List<User> getUsersWithAgeOrAbove(Integer age) {
        return userRepository.getUsersWithAgeOrAbove(age);
    }
}
