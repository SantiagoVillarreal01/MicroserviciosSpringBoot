package com.uce.logic.usercases;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.uce.controllers.converters.EntityConverters;
import com.uce.controllers.data.UserUI;
import com.uce.data.repository.UserRepository;
import com.uce.logic.validators.Result;

@Service
public class GetUserUserCase {

    @Autowired
    private UserRepository userRepository;
    

    public Result<UserUI> getUser(String userId) {
        Result<UserUI> result = null;
        try {
            var user = userRepository.findByUserId(userId).orElseThrow(() -> new Exception("Usuario no encontrado"));
            var userUI = EntityConverters.userEntityToUI(user);
            result = Result.success(userUI);
        } catch (Exception e) {
            result = Result.failure(e);
        }
        return result;
    }

}
