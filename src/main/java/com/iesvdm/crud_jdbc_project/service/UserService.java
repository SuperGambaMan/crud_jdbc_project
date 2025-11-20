package com.iesvdm.crud_jdbc_project.service;

import com.iesvdm.crud_jdbc_project.dao.UserDAO;
import com.iesvdm.crud_jdbc_project.model.User;
import org.springframework.stereotype.Service;

@Service
public class UserService {

    private UserDAO userDAO;

    public UserService(UserDAO userDAO){
        this.userDAO = userDAO;
    }

    public String findByUserName(String username){
        User user = userDAO.findByUsername(username);
        return user.getUsername();
    }
}

