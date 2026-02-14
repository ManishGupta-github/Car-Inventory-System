package com.FifthApi.controller;

import com.FifthApi.entity.Registrationf;
import com.FifthApi.entity.User;
import com.FifthApi.payload.RegistrationfDto;
import com.FifthApi.repository.FifthRepository;
import com.FifthApi.repository.UserRepository;
import com.FifthApi.service.FifthService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

import java.io.FileNotFoundException;
import java.io.FileReader;
import java.util.List;
import java.util.Optional;

//http://localhost:8080/api/v1/saveReg/{id}
@RestController
@RequestMapping("/api/v1/saveReg")
public class FifthController {
    private FifthService fs;
    private FifthRepository fr;
    private UserRepository ur;
    public FifthController(FifthService fs, FifthRepository fr, UserRepository ur) {
        this.fs = fs;
        this.fr = fr;

        this.ur = ur;
    }

    @PostMapping("/post")
    public ResponseEntity<?> saveRegistration(@RequestBody RegistrationfDto show)
    {

        Optional<Registrationf> byEmail = fr.findByEmail(show.getEmail());
        if(byEmail.isPresent())
        {
            return new ResponseEntity<>("email exist",HttpStatus.FORBIDDEN);
        }
        RegistrationfDto registrationf = fs.saveReg(show);
        return new ResponseEntity<>(registrationf, HttpStatus.CREATED);

    }
    @GetMapping("/{id}")
   public ResponseEntity<Registrationf> getById(@PathVariable long id)  {
       Registrationf regById = fs.getRegById(id);
       return new ResponseEntity<>(regById,HttpStatus.OK);
   }
    @PostMapping("/user")
    public ResponseEntity<?> saveRegistration(@RequestBody User show)
    {
        Optional<User> opEmail = ur.findByEmail(show.getEmail());
        if(opEmail.isPresent())
        {
            return new ResponseEntity<>("email exists",HttpStatus.FORBIDDEN);
        }

        User user = fs.saveUserReg(show);
        return new ResponseEntity<>(user, HttpStatus.CREATED);

    }
}
