package com.iesvdm.crud_jdbc_project.dao;


import com.iesvdm.crud_jdbc_project.model.User;

import java.util.List;


public interface UserDAO{
    User create();

    /*
    * @param user la password debe venir encriptada
    * @return user creado con su id
    */
    User create(User user);

    /*
     * @param username la password debe venir encriptada
     * @return user creado con su id
     */
    User findByUsername(String username);

    List<User> getAll();
}
