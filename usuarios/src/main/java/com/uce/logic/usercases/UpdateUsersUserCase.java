package com.uce.logic.usercases;

import org.springframework.beans.factory.annotation.Autowired;

import com.uce.controllers.converters.EntityConverters;
import com.uce.controllers.data.UserUI;
import com.uce.data.repository.UserRepository;
import com.uce.logic.validators.Result;
import org.springframework.stereotype.Service;

@Service
public class UpdateUsersUserCase {

    @Autowired
    private UserRepository userRepository;

    public Result<UserUI> updateName(String userId, String newName) {
        Result<UserUI> result = null;
        try{
            var user = userRepository.findByUserId(userId).orElseThrow(() -> new Exception("Usuario no encontrado"));
            user.setName(newName);
            userRepository.save(user);
            var userUI = EntityConverters.userEntityToUI(user);
            result = Result.success(userUI);
        }catch(Exception e){
            result = Result.failure(e);
        }
        return result;
    }

    public Result<UserUI> updatePhone(String userId, String newPhone) {
        Result<UserUI> result = null;
        try{
            var user = userRepository.findByUserId(userId).orElseThrow(() -> new Exception("Usuario no encontrado"));
            user.setPhone(newPhone);
            userRepository.save(user);
            var userUI = EntityConverters.userEntityToUI(user);
            result = Result.success(userUI);
        }catch(Exception e){
            result = Result.failure(e);
        }
        return result;
    }

    public Result<UserUI> updateUserName(String userId, String newUserName) {
        Result<UserUI> result = null;
        try{
            var user = userRepository.findByUserId(userId).orElseThrow(() -> new Exception("Usuario no encontrado"));
            user.setUsername(newUserName);
            userRepository.save(user);
            var userUI = EntityConverters.userEntityToUI(user);
            result = Result.success(userUI);
        }catch(Exception e){
            result = Result.failure(e);
        }
        return result;
    }
    
}
