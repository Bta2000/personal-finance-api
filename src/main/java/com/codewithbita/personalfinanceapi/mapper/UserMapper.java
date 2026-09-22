package com.codewithbita.personalfinanceapi.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.NullValueMappingStrategy;
import com.codewithbita.personalfinanceapi.entity.UserEntity;
import com.codewithbita.personalfinanceapi.model.UserModel;

@Mapper(
        componentModel = "spring",
        nullValueMappingStrategy = NullValueMappingStrategy.RETURN_NULL
)
public interface UserMapper {

    UserModel.ResponseModel entityToResponseModel(UserEntity userEntity);

    UserEntity createUserModelToEntity(UserModel.CreateUserModel userModel);
}