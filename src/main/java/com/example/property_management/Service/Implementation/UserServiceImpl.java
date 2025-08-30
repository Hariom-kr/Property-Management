package com.example.property_management.Service.Implementation;

import com.example.property_management.Converter.UserConverter;
import com.example.property_management.DTO.UserDTO;
import com.example.property_management.Exception.BusinessException;
import com.example.property_management.Exception.ErrorModel;
import com.example.property_management.PropertyEntity.UserEntity;
import com.example.property_management.Repository.UserRepository;
import com.example.property_management.Service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class UserServiceImpl implements UserService
{
    @Autowired
    private UserRepository userRepository;
    @Autowired
    private UserConverter userConverter;
    @Override
    public UserDTO register(UserDTO userDTO)
    {

        Optional<UserEntity> optue=userRepository.findByOwnerEmail(userDTO.getOwnerEmail());
        if(optue.isPresent())
        { List<ErrorModel> errorModelList=new ArrayList<>();
            ErrorModel errorModel=new ErrorModel();
            errorModel.setCode("EMAIL ALREADY EXISTS");
            errorModel.setMessage("Please try with another Email Id");
            errorModelList.add(errorModel);
            throw new BusinessException(errorModelList);
        }
        UserEntity userEntity=userConverter.convertDTOtoEntity(userDTO);
        userEntity=userRepository.save(userEntity);
        userDTO=userConverter.convertEntitytoDTO(userEntity);
        return userDTO;
    }

    @Override
    public UserDTO login(String email, String password) {
        UserDTO userDTO=null;
        Optional<UserEntity> optionalUserEntity=userRepository.findByOwnerEmailAndPassword(email, password);
        if(optionalUserEntity.isPresent())
        {
            userDTO=userConverter.convertEntitytoDTO(optionalUserEntity.get());
        }
        else {
            List<ErrorModel> errorModelList=new ArrayList<>();
            ErrorModel errorModel=new ErrorModel();
            errorModel.setCode("INVALID_LOGIN");
            errorModel.setMessage("Incorrect Email or Password");
            errorModelList.add(errorModel);
            throw new BusinessException(errorModelList);
        }
        return userDTO;
    }
}
