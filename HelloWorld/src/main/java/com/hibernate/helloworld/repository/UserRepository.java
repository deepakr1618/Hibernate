package com.hibernate.helloworld.repository;

import com.hibernate.helloworld.model.User;
import jakarta.data.repository.*;
import jakarta.validation.constraints.NotNull;

import java.util.List;
import java.util.Optional;

@Repository
public interface UserRepository extends BasicRepository<User, Integer> {

    @Find
    Optional<User> findUser(@NotNull Integer id);

    @Find
    @OrderBy("dob")
    List<User> getUsers();

    @Query("where role like :rolePattern order by dob")
    List<User> findByRoleIgnoreCaseLike(String rolePattern);
}
