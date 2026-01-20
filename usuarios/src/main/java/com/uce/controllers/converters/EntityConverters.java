package com.uce.controllers.converters;

import com.uce.controllers.data.UserUI;
import com.uce.data.entities.db.UserEntityDB;

public class EntityConverters {

    public static UserUI userEntityToUI(UserEntityDB userEntity) {
        return new UserUI(
            userEntity.getUserId(), 
            userEntity.getName(), 
            userEntity.getUsername(), 
            userEntity.getEmail(),         
            userEntity.getPhone());
    }
    
}
