package com.orgexample.democontroller.Service;


import com.orgexample.democontroller.Dto.CreateDto;
import com.orgexample.democontroller.Dto.UserDetails;
import com.orgexample.democontroller.Repository.UserRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserService {
    private final UserRepository userRepository;

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public List<UserDetails> getAllusers() {
        return this.userRepository.findAll();
    }

    public UserDetails getid(int id) {
        return userRepository.FindUserById(id);
    }

    public UserDetails createUser(CreateDto createDto) {
        return userRepository.addUser(createDto);
    }
    public UserDetails deleteUser(int id){
        return userRepository.deleteUserById(id);
    }
    public UserDetails updateUser(int id, CreateDto createDto) {
        if(userRepository. FindUserById(id)==null){
            return null;
        }
        return userRepository.updateUserById(id, createDto);
    }
}
