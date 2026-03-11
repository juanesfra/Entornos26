package com.example.controller;

import com.example.model.User;
import com.example.service.UserService;

public class UserController {

    private UserService userService;

    public UserController() {
        userService = new UserService();
    }

    public void createUser(String name, String email) {
        // Validación: Si el nombre o el email están vacíos (quitando espacios en blanco)
        if (name.trim().isEmpty() || email.trim().isEmpty()) {
            System.out.println("ERROR: El nombre y el email no pueden estar vacíos.");
            return; // Esto detiene el proceso aquí y no añade al usuario
        }

        // Si los datos son válidos, se deberia procesar
        userService.addUser(new User(name, email));
    }
}