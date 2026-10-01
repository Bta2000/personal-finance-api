package com.codewithbita.personalfinanceapi.service;

import com.codewithbita.personalfinanceapi.entity.UserEntity;
import com.codewithbita.personalfinanceapi.enums.MessageCode;
import com.codewithbita.personalfinanceapi.exception.UserNotFoundException;
import com.codewithbita.personalfinanceapi.mapper.UserMapper;
import com.codewithbita.personalfinanceapi.model.UserModel;
import com.codewithbita.personalfinanceapi.repository.UserRepository;
import com.codewithbita.personalfinanceapi.validator.UserValidator;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class UserService {

    private final UserRepository userRepository;
    private final UserMapper userMapper;
    private final UserValidator userValidator;


    private final PasswordEncoder passwordEncoder;

    @Transactional(rollbackFor = Exception.class)
    public UserModel.ResponseModel createUser(UserModel.CreateUserModel user) {
        userValidator.createUserValidate(user);
        UserEntity userEntity = userMapper.createUserModelToEntity(user);
        setPasswordEncoder(userEntity);
        userEntity = userRepository.save(userEntity);
        return userMapper.entityToResponseModel(userEntity);
    }

    @Transactional(rollbackFor = Exception.class)
    public void deleteUser(Long id) {
        UserEntity userEntity = userRepository.findById(id).orElseThrow( () -> new UserNotFoundException(MessageCode.USER_NOT_FOUND));
        userRepository.delete(userEntity);
    }
    
    @Transactional(readOnly = true)
    public UserModel.ResponseModel getUser(Long id) {
        UserEntity userEntity = userRepository.findById(id).orElseThrow( () -> new UserNotFoundException(MessageCode.USER_NOT_FOUND));
        return userMapper.entityToResponseModel(userEntity);
    }

    public void setPasswordEncoder(UserEntity userEntity) {
        userEntity.setPassword(passwordEncoder.encode(userEntity.getPassword()));
    }

}