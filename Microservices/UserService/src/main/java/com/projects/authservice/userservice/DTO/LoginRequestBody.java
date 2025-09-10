package com.projects.authservice.userservice.DTO;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
public class LoginRequestBody {
    private String email;
    private String password;
}
