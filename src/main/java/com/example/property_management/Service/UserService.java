package com.example.property_management.Service;

import com.example.property_management.DTO.UserDTO;

public interface UserService {
    public UserDTO register(UserDTO userDTO);
    UserDTO login(String email, String password);
}
