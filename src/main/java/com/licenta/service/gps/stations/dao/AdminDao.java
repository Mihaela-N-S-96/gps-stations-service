package com.licenta.service.gps.stations.dao;

import com.licenta.service.gps.stations.domain.bo.Admin;

import java.util.List;

public interface AdminDao {

    // Aici ai declarat metoda ca primeste ca parametru de intrare un string (eamil-ul)
    Admin findByUserName(Admin admin);
     void insert(Admin admin);
}
