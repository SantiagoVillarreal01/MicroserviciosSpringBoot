package com.uce.logic.usercases;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.uce.data.repository.UserRepository;
import com.uce.logic.validators.Result;

@Service
public class DeleteUsersUserCase {

    @Autowired
    private UserRepository userRepository;

    public Result<Boolean> delete(String userId) {
        try {
            var user = userRepository.findByUserId(userId);
            if (user.isPresent()) {
                userRepository.delete(user.get());
                return Result.success(true);
            }
            return Result.failure(new Exception("Usuario no encontrado"));
        } catch (Exception e) {
            return Result.failure(e);
        }
    }
}
    

