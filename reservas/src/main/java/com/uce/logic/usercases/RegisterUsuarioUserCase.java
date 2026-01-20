package com.uce.logic.usercases;

import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import com.uce.data.entities.apis.UserEntityAPI;
import com.uce.logic.validators.Result;

import tools.jackson.databind.JsonNode;
import tools.jackson.databind.ObjectMapper;

@Service
public class RegisterUsuarioUserCase {

    public Result<UserEntityAPI> execute(String idCliente) {
        try {
            RestTemplate restTemplate = new RestTemplate();
            String url = "https://jsonplaceholder.typicode.com/users/" + idCliente;
            UserEntityAPI user = restTemplate.getForObject(url, UserEntityAPI.class);
            return Result.success(user);
        } catch (Exception e) {
            return Result.failure(e);
        }
    }

    public Result<UserEntityAPI> execute2(String idCliente) {
        try {
            RestTemplate restTemplate = new RestTemplate();
            String url = "http://localhost:8081/api/users/get-user/" + idCliente;
            String jsonResponse = restTemplate.getForObject(url, String.class);
            
            ObjectMapper mapper = new ObjectMapper();
            JsonNode root = mapper.readTree(jsonResponse);
            JsonNode resultNode = root.path("result");
            
            if (!resultNode.isMissingNode() && !resultNode.isNull()) {
                UserEntityAPI user = mapper.treeToValue(resultNode, UserEntityAPI.class);
                return Result.success(user);
            }
            
            return Result.failure(new Exception("No se encontró el campo 'result' en el JSON"));
        } catch (Exception e) {
            System.err.println("Error crítico en comunicación: " + e.getMessage());
            return Result.failure(e);
        }
    }   
}