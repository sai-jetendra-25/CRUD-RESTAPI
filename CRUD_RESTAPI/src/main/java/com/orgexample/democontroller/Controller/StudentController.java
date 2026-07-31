package com.orgexample.democontroller.Controller;

import com.orgexample.democontroller.Dto.CreateDto;
import com.orgexample.democontroller.Dto.UserDetails;
import com.orgexample.democontroller.Repository.UserRepository;
import com.orgexample.democontroller.Service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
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

    @DeleteMapping("/{id}")
    public String deleteUser(@PathVariable int id) {
        userService.deleteUser(id);
        return "User deleted successfully";
    }

    @PutMapping("/{id}")
    public UserDetails updateUser(@RequestBody CreateDto createDto, @PathVariable int id) {
        return userService.updateUser(id, createDto);
    }
}
