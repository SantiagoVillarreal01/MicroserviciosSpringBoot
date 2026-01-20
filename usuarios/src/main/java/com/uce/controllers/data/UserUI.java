package com.uce.controllers.data;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class UserUI {
    private String userId;
    private String name;
    private String username;
    private String email;   
    private String phone;
}