package com.iesvdm.crud_jdbc_project.controller;

import com.iesvdm.crud_jdbc_project.dao.UserDAO;
import com.iesvdm.crud_jdbc_project.dto.PiramideDTO;
import com.iesvdm.crud_jdbc_project.model.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

import java.util.ArrayList;
import java.util.List;

@Controller
public class PiramideController {

    //SIN SERVICE, SOLO ACTUAR SOBRE PLANTILLAS HTML



    //ENDPOINTS
    @GetMapping ("/piramide")
    public String recibirDatosUser(Model model, @ModelAttribute PiramideDTO piramideDTO){


        model.addAttribute("piramideDTO", piramideDTO);

        return "piramide";
    }


    @PostMapping("/piramide/generar")
    public String accesoLogin(Model model, @ModelAttribute PiramideDTO piramideDTO) {
        //Obtenemos la altura desde el DTO
        int altura = piramideDTO.getAltura();
        //Asignamos la ruta de la imagen a un STRING
        String gato ="/img/gato.png";
        //Creamos una lista de filas para almacenar cada fila de la pirámide
        List<String> filas = new ArrayList<>();
        for (int i = 0; i < altura; i++) {
            for (int j = 0; j < i; j++) {
                filas.add(gato);
            }
        }

        model.addAttribute("lista", filas);
        return "piramide";
    }

}
