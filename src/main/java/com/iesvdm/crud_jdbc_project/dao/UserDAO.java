package com.iesvdm.crud_jdbc_project.dao;


import com.iesvdm.crud_jdbc_project.model.User;


public interface UserDAO{
    /*
    * @param user la password debe venir encriptada
    * @return user creado con su id
    */
    User create(User user);

    /*
     * @param username la password debe venir encriptada
     * @return user creado con su id
     */
    User finbByUsername(String username);
}
