package com.iesvdm.crud_jdbc_project.dao;

import com.iesvdm.crud_jdbc_project.model.User;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.support.GeneratedKeyHolder;
import org.springframework.jdbc.support.KeyHolder;
import org.springframework.stereotype.Repository;

import java.sql.PreparedStatement;
import java.util.List;

@Slf4j

@Repository

public class UserDAOImplSQL implements UserDAO {

    @Autowired
    private JdbcTemplate jdbcTemplate;

    //INYECCION DE JdbcTemplate POR CONSTRUCTOR
    public UserDAOImplSQL(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    @Override
    public User create() {
        return null;
    }

    @Override
    public User create(User user) {
        String sql = """
                insert into user (username, password)
                values (                  ?,         ?);
                """;

        String[] ids = {"id"};
        // Keyholder para recuperar el id autoincremental
        KeyHolder keyHolder = new GeneratedKeyHolder();

        //Otra manera de hacerlo
        jdbcTemplate.update(con -> {

            PreparedStatement ps = con.prepareStatement(sql, ids);

            ps.setString(1, user.getUsername()); //set String por que es una palabra
            ps.setString(2, user.getPassword());
            return ps;
        }, keyHolder);

        //Recuperar el id generado y asignarlo al user
        user.setId(keyHolder.getKey().longValue());


        return user;
    }

    @Override
    public User findByUsername(String username) {
        String sql = """
                select * from user
                where username = ?;
                """;

        User user = jdbcTemplate.queryForObject(sql, (rs,rowNums) ->
            User.builder()
                    .id(rs.getLong("id"))
                    .username(rs.getString("username"))
                    .password(rs.getString("password"))
                    .build()
                , username);
            return user;


    }

    @Override
    public List<User> getAll() {
        List<User> listUsers = jdbcTemplate.query(
                """
                select * from user;
                """,
                (rs,rowNums) -> new User(
                                rs.getLong("id"),
                                rs.getString("username"),
                                rs.getString("password")
                )
        );
        return listUsers;
    }
}
