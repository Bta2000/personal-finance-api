package com.codewithbita.personalfinanceapi.service;

import com.codewithbita.personalfinanceapi.entity.UserEntity;
import com.codewithbita.personalfinanceapi.mapper.UserMapper;
import com.codewithbita.personalfinanceapi.model.UserModel;
import com.codewithbita.personalfinanceapi.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class UserService {

    private final UserRepository userRepository;
    private final UserMapper userMapper;


    @Transactional(rollbackFor = Exception.class)
    public UserModel.ResponseModel createUser(UserModel.CreateUserModel user) {
        UserEntity userEntity = userMapper.createUserModelToEntity(user);
        userEntity = userRepository.save(userEntity);
        return userMapper.entityToResponseModel(userEntity);
    }
    
    @Transactional(readOnly = true)
    public UserModel.ResponseModel getUser(Long id) {
        UserEntity userEntity = userRepository.findById(id).orElseThrow( );
        return userMapper.entityToResponseModel(userEntity);
    }
}