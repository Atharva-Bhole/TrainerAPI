package com.projects.authservice.userservice.Controller;

import com.projects.authservice.userservice.Model.User;
import com.projects.authservice.userservice.Repository.UserRepository;
import com.projects.authservice.userservice.Service.UserService;
import com.projects.authservice.userservice.Utils.Roles;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/users")
public class UserController {
    @Autowired
    private UserService userService;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Autowired
    private UserRepository userRepository;

    @GetMapping("/trainers")
    public List<User> getTrainers(){
        return userService.findAllTrainers();
    }

    @GetMapping("/students")
    public List<User> getStudents(){
        return userService.findAllStudents();
    }

//    Format for Bulk Upload is
//    FirstName, Email, Password
    @PreAuthorize("hasAnyRole('ADMIN', 'TRAINER')")
    @PostMapping("/bulk-upload")
    public ResponseEntity<?> bulkUpload(@RequestParam("file")MultipartFile file){

        if(file.isEmpty()){
            return ResponseEntity.badRequest().body("File is empty");
        }

        try(BufferedReader br = new BufferedReader(new InputStreamReader(file.getInputStream()))){
            String line;
            List<User> users = new ArrayList<>();
            br.readLine();

            while((line = br.readLine()) != null){
                String[] data = line.split(",");
                if(data.length < 3) continue;
                User student = new User();
                student.setFirstName(data[0]);
                student.setEmail(data[1]);
                student.setPassword(passwordEncoder.encode(data[2]));
                student.setRole(Roles.STUDENT);
                users.add(student);
            }

            userService.saveAll(users);
            return ResponseEntity.ok("Bulk upload complete" + users.size() + "students inserted successfully");
        }catch(Exception e){
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Error in processing the file "+e.getMessage());
        }
    }
}
