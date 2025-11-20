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
    //================== LOGIN ===========================
    @GetMapping ("/login")
    public String recibirDatosUser(Model model, @ModelAttribute User user){


        model.addAttribute("user", user);

        return "login";
    }

    //================== USUARIO ===========================
    //Necesitamos @Autowired de UserDao para poder llamarlo para crear un users
    @Autowired
    private UserDAO userDAO;


    @PostMapping("/login/iniciocorrecto")
    public String accesoLogin(Model model, @ModelAttribute User user) {

        String username = user.getUsername();
        String password = user.getPassword();
        User userBuscado = userDAO.findByUsername(username);

        if (userBuscado == null) {
            model.addAttribute("error", "Usuario o contraseña incorrectos");
            return "login";
        }

        if (userBuscado != null &&
                userBuscado.getPassword().equals("123456") &&
                userBuscado.getUsername().equals("admin")) {

            model.addAttribute("user", userBuscado);
            return "redirect:/login/admin";
        }else if (userBuscado.getPassword().equals(password)) {
            return "iniciocorrecto";
        }

        model.addAttribute("error", "Usuario o contraseña incorrectos");
        return "login";
    }

    //================== ADMIN ===========================
    @GetMapping("/login/admin")
    public String adminDatos(Model model, @ModelAttribute User user) {
        model.addAttribute("user", user);
        return "admin";  // esto carga admin.html desde templates
    }

    @GetMapping("/login/admin/agregar")
    public String agregar(Model model, @ModelAttribute User user) {

        // Obtener todos los usuarios de la tabla
        List<User> listaUsuarios = userDAO.getAll();

        // Añadir lista al modelo
        model.addAttribute("usuarios", listaUsuarios);

        model.addAttribute("user", user);
        return "agregar";  // cargaría templates/agregar.html
    }

    @PostMapping("/login/admin/agregar")
    public String rellenarTabla(Model model, @ModelAttribute User user) {

        // guardar en BD
        userDAO.create(user);

        // recargar la vista (redirect obliga a nuevo GET)
        return "redirect:/login/admin/agregar";
    }
}

