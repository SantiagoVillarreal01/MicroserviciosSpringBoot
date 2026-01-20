package com.uce.controllers.services;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.uce.controllers.converters.ResultAPI;
import com.uce.logic.usercases.DeleteUsersUserCase;
import com.uce.logic.usercases.GetAllUsersUserCase;
import com.uce.logic.usercases.GetUserUserCase;
import com.uce.logic.usercases.RegisterUsersUserCase;
import com.uce.logic.usercases.UpdateUsersUserCase;

@RestController
@RequestMapping("/api/users")
public class UserService {

    @Autowired
    private RegisterUsersUserCase registerUserCase;

    @Autowired
    private GetUserUserCase getUserCase;

    @Autowired
    private GetAllUsersUserCase getAllUsersCase;

    @Autowired
    private UpdateUsersUserCase updateUsersCase;

    @Autowired
    private DeleteUsersUserCase deleteUsersCase;

    //Registrar un nuevo usuario
    @PostMapping("/register")
    public ResultAPI registerUser(
            @RequestParam("name") String name,
            @RequestParam("username") String username,
            @RequestParam("email") String email,
            @RequestParam("password") String password,     
            @RequestParam("phone") String phone) {

        return registerUserCase.register(name, username, email, password,  phone).fold(
                val -> new ResultAPI(val.getUserId()), 
                ex -> new ResultAPI(ex.getMessage()));
    }

    //Obtener un usuario por su ID 
    @GetMapping("/get-user/{userId}")
    public ResultAPI getUser(@PathVariable("userId") String userId) {
        return getUserCase.getUser(userId).fold(
                val -> new ResultAPI(val),
                ex -> new ResultAPI(ex.getMessage()));
    }

    //Listar todos los usuarios
    @GetMapping("/get-all-users")
    public ResultAPI getAll() {
        return getAllUsersCase.getAllUsers().fold(
                val -> new ResultAPI(val),
                ex -> new ResultAPI(ex.getMessage()));
    }

    //Listar todos los usuarios con paginación
    @GetMapping("/get-all-users/{page}")
    public ResultAPI getAllPaging(@PathVariable("page") int page) {
        return getAllUsersCase.getAllUsersPagginResult(page).fold(
                val -> new ResultAPI(val),
                ex -> new ResultAPI(ex.getMessage()));
    }

    //Actualizar Nombre y Apellido
    @PutMapping("/update-name/{userId}")
    public ResultAPI updateName(@PathVariable("userId") String userId, @RequestParam("name") String newName) {
        return updateUsersCase.updateName(userId, newName).fold(
                val -> new ResultAPI(val),
                ex -> new ResultAPI(ex.getMessage()));
    }

    //Actualizar Teléfono
    @PutMapping("/update-phone/{userId}")
    public ResultAPI updatePhone(@PathVariable("userId") String userId, @RequestParam("phone") String newPhone) {
        return updateUsersCase.updatePhone(userId, newPhone).fold(
                val -> new ResultAPI(val),
                ex -> new ResultAPI(ex.getMessage()));
    }

    //Actualizar Nombre de Usuario
    @PutMapping("/update-username/{userId}")
    public ResultAPI updateUserName(@PathVariable("userId") String userId, @RequestParam("username") String newUserName) {
        return updateUsersCase.updateUserName(userId, newUserName).fold(
                val -> new ResultAPI(val),
                ex -> new ResultAPI(ex.getMessage()));
    }

    //Eliminar usuario
    @DeleteMapping("/delete-user/{userId}")
    public ResultAPI deleteUser(@PathVariable("userId") String userId) {
        return deleteUsersCase.delete(userId).fold(
                val -> new ResultAPI("Usuario eliminado correctamente"),
                ex -> new ResultAPI(ex.getMessage()));
    }
}
