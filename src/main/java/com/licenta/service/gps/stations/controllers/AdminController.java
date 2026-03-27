package com.licenta.service.gps.stations.controllers;

import com.licenta.service.gps.stations.dao.DbAdminDao;
import com.licenta.service.gps.stations.domain.bo.Admin;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/admin")
@CrossOrigin("*")
public class AdminController {

    Admin admin;
    DbAdminDao dbAdminDao;

    public AdminController (DbAdminDao dbAdminDao) {
        this.dbAdminDao= dbAdminDao;
    }

    @PutMapping("/logare/{username}/{password}")
    public int findByUserNameAndPass(@PathVariable (value = "username") String username,
                                                 @PathVariable (value = "password") String password){

        admin= new Admin();
        admin.setUsername(username);
        admin.setPassword(password);

        if(dbAdminDao.findByUserName(admin).getPassword().equals(admin.getPassword()))
        return 1;
        else return 0;
    }
}
