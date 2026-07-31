package com.example.demo.controller;

import com.example.demo.ApiResponse;
import com.example.demo.models.User;
import com.example.demo.repository.UserRepo;
import com.example.demo.service.UserService;
import com.example.demo.utills.Jwt;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/auth")
public class AuthController {

    @Autowired
    private UserRepo userRepo;

    @Autowired
    private UserService userService;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Autowired
    private Jwt jwt;




    @PostMapping("/register")
    ResponseEntity register(@RequestBody Map<String,String> body){
        String userEmail = body.get("email");
        String password  = body.get("password");
        String userName  = body.get("name");
        password         = passwordEncoder.encode(password);

        if(userRepo.findByEmail(userEmail).isPresent()){
            ApiResponse response = new ApiResponse( false, "Email already exists",
                    HttpStatus.CONFLICT.value()
            );
            System.out.println(response.getMessage());
            return ResponseEntity
                    .status(HttpStatus.CONFLICT)
                    .body(response);
        }
        ApiResponse response = new ApiResponse( true, "User Register",
                HttpStatus.CREATED.value()
        );
        User user = new User();
        user.setEmail(userEmail);
        user.setName(userName);
        user.setPassword(password);
        userService.create(user);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @PostMapping("/login")
    ResponseEntity login(@RequestBody Map<String,String> body){
        String userEmail = body.get("email");
        String password  = body.get("password");
        var finduser = userRepo.findByEmail(userEmail);
        if(finduser.isEmpty()){
            ApiResponse response = new ApiResponse( false, "User Not Found",
                    HttpStatus.NOT_FOUND.value()
            );
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(response);
        };

        User user = finduser.get();

        if(!passwordEncoder.matches(password,user.getPassword())){
            ApiResponse response = new ApiResponse( false, "password Incorrect",
                    HttpStatus.NOT_ACCEPTABLE.value()
            );
            return ResponseEntity.status(HttpStatus.NOT_ACCEPTABLE).body(response);
        }

        String token = jwt.generateToken(userEmail);

        return  ResponseEntity.ok(Map.of("token",token,"success",true));

     }

    @GetMapping("/check")
    String check(){
        return "Ok";
    }
}
