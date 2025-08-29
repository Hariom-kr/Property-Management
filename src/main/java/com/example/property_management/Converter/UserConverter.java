package com.example.property_management.Converter;

import com.example.property_management.DTO.UserDTO;
import com.example.property_management.PropertyEntity.UserEntity;
import org.springframework.stereotype.Component;
@Component
public class UserConverter {
    public UserEntity convertDTOtoEntity(UserDTO userDTO)
    {
         UserEntity userEntity=new UserEntity();
         userEntity.setOwnerName(userDTO.getOwnerName());
         userEntity.setOwnerEmail(userDTO.getOwnerEmail());
         userEntity.setPassword(userDTO.getPassword());
         userEntity.setPhone(userDTO.getPhone());
         return userEntity;

    }
        public UserDTO convertEntitytoDTO(UserEntity userEntity)
        {
            UserDTO userDTO=new UserDTO();
            userDTO.setId(userEntity.getId());
            userDTO.setOwnerName(userEntity.getOwnerName());
            userDTO.setOwnerEmail(userEntity.getOwnerEmail());
            userDTO.setPhone(userEntity.getPhone());
            return userDTO;

        }

}
