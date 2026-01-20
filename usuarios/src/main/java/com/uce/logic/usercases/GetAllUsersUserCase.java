package com.uce.logic.usercases;

import java.util.List;
import java.util.ArrayList;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import com.uce.controllers.converters.EntityConverters;
import com.uce.data.repository.UserRepository;
import com.uce.controllers.data.UserUI;
import com.uce.logic.validators.Result;


@Service
public class GetAllUsersUserCase {

    @Autowired
    private UserRepository userRepository;

    public Result<List<UserUI>> getAllUsers() {

        Result<List<UserUI>> result = null;
        List<UserUI> usersUI = new ArrayList<>();

        try {
            var users = userRepository.findAll();
            users.forEach(u -> usersUI.add(
                    EntityConverters.userEntityToUI(u)));
            result = Result.success(usersUI);
        } catch (Exception e) {
            result = Result.failure(e);
        }
        return result;
    }

    public Result<List<UserUI>> getAllUsersPagginResult(int page) {
        Result<List<UserUI>> result = null;
        List<UserUI> usersUI = new ArrayList<>();
        try {
            Pageable pageable = PageRequest.of(page, 5);
            var users = userRepository.findAllPaging(pageable);
            users.forEach(u -> usersUI.add(
                    EntityConverters.userEntityToUI(u)));
            result = Result.success(usersUI);
        } catch (Exception e) {
            result = Result.failure(e);
        }
        return result;
    }

    
}
