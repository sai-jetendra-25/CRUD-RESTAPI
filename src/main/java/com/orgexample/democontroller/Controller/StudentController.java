package com.orgexample.democontroller.Controller;

import com.orgexample.democontroller.Dto.CreateDto;
import com.orgexample.democontroller.Dto.UserDetails;
import com.orgexample.democontroller.Service.UserService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/user")
public class StudentController {

    private final UserService userService;

    public StudentController(UserService userService) {
        this.userService = userService;
    }

    @GetMapping
    public List<UserDetails> getAllusers() {
        return userService.getAllusers();
    }

    @GetMapping("/{id}")
    public UserDetails getuserbyid(@PathVariable int id) {
        return userService.getid(id);
    }


    @PostMapping
    public UserDetails createUser(@RequestBody CreateDto createDto) {
        return userService.createUser(createDto);
    }
}
