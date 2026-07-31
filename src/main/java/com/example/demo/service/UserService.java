package com.example.demo.service;

import com.example.demo.models.ToDo;
import com.example.demo.models.User;
import com.example.demo.repository.UserRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class UserService {
     @Autowired
     private UserRepo userRepo;

     public User create(User data){
         return userRepo.save(data);
     }
     public  User getuser(int id){
         return  userRepo.getReferenceById(id);
     }
}
