package com.projects.authservice.userservice.Controller;

import com.projects.authservice.userservice.DTO.ForgotPasswordRequest;
import com.projects.authservice.userservice.DTO.LoginRequestBody;
import com.projects.authservice.userservice.DTO.LoginResponseDTO;
import com.projects.authservice.userservice.DTO.ResetPasswordRequest;
import com.projects.authservice.userservice.Model.User;
import com.projects.authservice.userservice.Repository.UserRepository;
import com.projects.authservice.userservice.Service.EmailService;
import com.projects.authservice.userservice.Service.MyUserDetailsService;
import com.projects.authservice.userservice.Service.UserService;
import com.projects.authservice.userservice.Utils.EmailDetails;
import com.projects.authservice.userservice.Utils.JwtUtil;
import com.projects.authservice.userservice.Utils.Roles;
import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
public class AuthController {
    @Autowired
    private UserService userService;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Autowired
    private AuthenticationManager authenticationManager;

    @Autowired
    private JwtUtil jwtUtil;

    @Autowired
    private MyUserDetailsService userDetailsService;

    @Autowired
    private EmailService emailService;

    @PostMapping("/register")
    public User register(@RequestBody User user) {
        user.setPassword(passwordEncoder.encode(user.getPassword()));
        if(user.getRole() == null){
            user.setRole(Roles.STUDENT);
        }

        return userRepository.save(user);
    }

    @PostMapping("/login")
    public ResponseEntity<LoginResponseDTO> login(@RequestBody LoginRequestBody loginRequestBody, HttpServletResponse response) {
        User user = userService.findUserByEmail(loginRequestBody.getEmail()).orElse(null);
        if(user == null){
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).build();
        }

        if(!passwordEncoder.matches(loginRequestBody.getPassword(), user.getPassword())){
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).build();
        }
        String jwtToken = jwtUtil.generateToken(user.getEmail(), user.getRole().name());

        Cookie jwtCookie = new Cookie("jwt", jwtToken);
        jwtCookie.setHttpOnly(true);
        jwtCookie.setSecure(true);
        jwtCookie.setPath("/");

        response.addCookie(jwtCookie);
        return ResponseEntity.ok(new LoginResponseDTO(true, "User successfully logged in"));
    }

    @PostMapping("/forgot-password")
    public ResponseEntity<?> forgotPassword(@RequestBody ForgotPasswordRequest request) {
        String email = request.getEmail();

        User user = userService.findUserByEmail(email).orElse(null);
        if (user == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body("User with given email not found.");
        }

        String jwtToken = jwtUtil.generateToken(email, Roles.STUDENT.name());
        user.setForgotPasswordToken(jwtToken);
        userRepository.save(user); // <-- ensure persistence

        String resetLink = "http://localhost:8080/reset-password/" + jwtToken;
        String messageBody = "Please click the following link to reset your password:\n" + resetLink;

        EmailDetails details = new EmailDetails(
                email,
                "Forgot Password Email",
                messageBody,
                null
        );

        String status = emailService.sendSimpleMail(details);

        return ResponseEntity.ok(status);
    }

    @PostMapping("/reset-password")
    public ResponseEntity<?> resetPassword(@RequestBody ResetPasswordRequest request){
        String token = request.getToken();
        String newPassword = request.getNewPassword();

        if(!jwtUtil.validateToken(token)){
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("Invalid token");
        }

        String email = jwtUtil.extractEmail(token);
        User user = userService.findUserByEmail(email).orElse(null);
        if(user == null || !token.equals(user.getForgotPasswordToken())){
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("Invalid token");
        }

        String encodedPassword = passwordEncoder.encode(newPassword);
        user.setPassword(encodedPassword);
        user.setForgotPasswordToken(null);
        userRepository.save(user);

        return ResponseEntity.ok("Password reset successful");
    }

}
