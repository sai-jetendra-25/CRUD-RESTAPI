package com.orgexample.democontroller.Repository;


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
}
