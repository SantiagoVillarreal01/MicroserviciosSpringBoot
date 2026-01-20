package com.uce.data.entities.apis; 

import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class UserEntityAPI{
 //   public int id;
    private String userId;
    private String name;
    private String username;
    private String email;
 //   public Address address; 
    private String phone;
 //   public String website;
 //   public Company company;
}
