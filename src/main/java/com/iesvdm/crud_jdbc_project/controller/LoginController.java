package com.iesvdm.crud_jdbc_project.controller;

import com.iesvdm.crud_jdbc_project.dao.UserDAO;
import com.iesvdm.crud_jdbc_project.model.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

import java.util.List;

@Controller
public class LoginController {

    //SIN SERVICE, SOLO ACTUAR SOBRE PLANTILLAS HTML



    //ENDPOINTS
    @GetMapping ("/login")
    public String recibirDatosUser(Model model, @ModelAttribute User user){


        model.addAttribute("user", user);

        return "login";
    }


    //Necesitamos @Autowired de UserDao para poder llamarlo para crear un users
    @Autowired
    private UserDAO userDAO;

    @PostMapping("/login/iniciocorrecto")
    public String accesoLogin(Model model, @ModelAttribute User user) {

        String username = user.getUsername();
        String password = user.getPassword();
        User userBuscado = userDAO.findByUsername(username);

        if (userBuscado != null &&
                userBuscado.getUsername().equals(username) &&
                userBuscado.getPassword().equals(password)) {

            model.addAttribute("user", userBuscado);
            return "iniciocorrecto";
        }

        model.addAttribute("error", "Usuario o contraseña incorrectos");
        return "login";
    }

}
