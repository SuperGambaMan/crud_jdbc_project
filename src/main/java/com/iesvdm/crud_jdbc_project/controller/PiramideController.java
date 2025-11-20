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


    @PostMapping("/piramide/mostrar")
    public String accesoLogin(Model model, @ModelAttribute PiramideDTO piramideDTO) {
        //Obtenemos la altura desde el DTO
        int altura = piramideDTO.getAltura();
        //Asignamos la ruta de la imagen a un STRING
        String gato ="/img/gato.png";
        //Creamos una lista de filas para almacenar cada fila de la pirámide
        List<List<String>> piramide = new ArrayList<>();
        for (int i = 1; i <= altura; i++) {
            List<String> fila = new ArrayList<>();
            //vamos a crear los espacios para centrar la piramide
            for (int j = 1; j <= (altura-i); j++) {
                fila.add(" ");
            }
            //añadimos los gatos a la fila
            for (int k = 1; k <= (i*2-1); k++) {
                fila.add(gato);
            }
            //añadimos la fila a la piramide
            piramide.add(fila);
        }
        model.addAttribute("piramide", piramide);
        return "piramide";
    }

}
