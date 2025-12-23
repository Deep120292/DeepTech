package com.deep.service;

import com.deep.entity.UserDetails;

import java.util.List;

public interface UserService {

    public UserDetails createUser(UserDetails user);

    public List<UserDetails> getAllUsers();

    public UserDetails getUserById(Long userId);

    public UserDetails updateUser(Long userId, UserDetails user);

    public void deleteUser(Long userId);
}
