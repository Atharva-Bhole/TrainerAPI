package com.projects.authservice.userservice;

import com.projects.authservice.userservice.Controller.UserController;
import com.projects.authservice.userservice.Model.User;
import com.projects.authservice.userservice.Service.UserService;
import com.projects.authservice.userservice.Utils.Roles;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;


import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

@WebMvcTest(UserController.class)
public class UserControllerTest {
    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private UserService userService;

    @Test
    @WithMockUser(roles = "ADMIN")
    void getTrainers_shouldReturnListOfTrainers() throws Exception{
        User alice = new User();
        alice.setFirstName("Alice");
        alice.setLastName("Bob");
        alice.setEmail("alice@example.com");
        alice.setPassword("alice");
        alice.setRole(Roles.TRAINER);
        User bob = new User();
        bob.setFirstName("Bob");
        bob.setLastName("Charles");
        bob.setEmail("bob@example.com");
        bob.setPassword("bob");
        bob.setRole(Roles.TRAINER);
        List<User> trainers = Arrays.asList(
            alice,
            bob
        );

        Mockito.when(userService.findAllTrainers()).thenReturn(trainers);
        mockMvc.perform(get("/users/trainers")).andExpect(status().isOk())
                .andExpect(jsonPath("$[0].firstName").value("Alice"))
                .andExpect(jsonPath("$[1].firstName").value("Bob"));

    }

}
