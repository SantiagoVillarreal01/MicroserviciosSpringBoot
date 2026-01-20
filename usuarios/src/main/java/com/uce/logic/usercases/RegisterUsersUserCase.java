package com.uce.logic.usercases;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.uce.data.entities.db.UserEntityDB;
import com.uce.data.repository.UserRepository;
import com.uce.logic.validators.Result;
import com.uce.logic.validators.UUIDUsers;

@Service
public class RegisterUsersUserCase {

    @Autowired
    private UserRepository userRepository;

    public Result<UserEntityDB> register(String name, String username, String email, String password,  String phone) {
        try {
            if (userRepository.findByEmail(email).isPresent()) {
                return Result.failure(new Exception("El correo electrónico ya está registrado"));
            }

            var userEntity = UserEntityDB.builder()
                    .userId("USR-" + UUIDUsers.generateRandomCode()) 
                    .name(name)
                    .username(username)
                    .email(email)
                    .password(password) 
                    .phone(phone)
                    .build();

            var savedUser = userRepository.save(userEntity);

            return Result.success(savedUser);
        } catch (Exception e) {
            return Result.failure(e);
        }
    }

}
