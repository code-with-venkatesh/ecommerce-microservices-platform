package org.example.user_auth_service.services;

import org.example.user_auth_service.models.User;
import org.example.user_auth_service.repos.UserRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class UserService {

    @Autowired
    private UserRepo userRepo;

    public User getUserDetailsById(Long id) {
       Optional<User> optionalUser = userRepo.findById(id);
       if(optionalUser.isEmpty()) {
           return null;
       }

       return optionalUser.get();
    }
}
