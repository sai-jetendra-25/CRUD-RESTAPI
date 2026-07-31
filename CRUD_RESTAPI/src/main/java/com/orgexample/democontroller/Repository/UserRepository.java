package com.orgexample.democontroller.Repository;


import com.orgexample.democontroller.Dto.CreateDto;
import com.orgexample.democontroller.Dto.UserDetails;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

@Repository
public class UserRepository {
    List<UserDetails> user = new ArrayList<>();

    public UserRepository() {
        user.add(new UserDetails(1, "sai", "sai@sdf", 32344));
        user.add(new UserDetails(2, "sai23", "sai@1sdf", 9344));
    }


    public List<UserDetails> findAll() {
        return this.user;
    }

    public UserDetails FindUserById(int id) {
        for (UserDetails use : user) {
            if (Objects.equals(use.getId(), id)) {
                return use;
            }
        }
        return null;
    }

    public UserDetails addUser(CreateDto createDto) {
        UserDetails newUser = new UserDetails();

        newUser.setId(createDto.getId());
        newUser.setName(createDto.getName());
        newUser.setEmail(createDto.getEmail());
        newUser.setPhone(createDto.getPhone());

        user.add(newUser);

        return newUser;
    }

    public UserDetails deleteUserById(int id) {
            for (UserDetails use : user) {
                if (use.getId() == id) {
                    user.remove(use);
                    return use;
                }}
            return null;
        }

    public UserDetails updateUserById(int id, CreateDto createDto) {
            UserDetails user = FindUserById(id);
            if (user != null) {
                user.setName(createDto.getName());
                user.setEmail(createDto.getEmail());
                user.setPhone(createDto.getPhone());
            }
            return user;
        }
    }


