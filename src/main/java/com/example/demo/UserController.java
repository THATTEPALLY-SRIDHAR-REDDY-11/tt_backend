package com.example.demo;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

// @Controller

@RestController
@CrossOrigin(origins = "*")
public class UserController
{
    @Autowired
    UserRepository userRepo;

    @GetMapping("/demo")
    String demo()
    {
        return "Iam good how are you!! ";
    }

    @GetMapping("/users")
public List<Users> getAllUsers()
{
    return this.userRepo.findAll();
}

 @PostMapping("/register")
  public ResponseEntity<String>register(@RequestBody UserRegistrationDto registrationDto)
  {
    Users u=this.userRepo.findByEmail(registrationDto.getEmail());
    if(u!=null){
        return ResponseEntity.status(HttpStatus.CONFLICT).body("Email already exists");
          //throw RuntimeException("Email already Exists")
    }

    Users user = new Users();
    user.setEmail(registrationDto.getEmail());
    user.setPassword(registrationDto.getPassword());
    user.setName(registrationDto.getName());

    this.userRepo.save(user);
    return ResponseEntity.status(HttpStatus.CREATED).body("User Registered Successfully");

  }
}
