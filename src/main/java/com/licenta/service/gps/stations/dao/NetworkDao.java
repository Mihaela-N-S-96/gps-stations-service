package com.licenta.service.gps.stations.dao;

import com.licenta.service.gps.stations.domain.bo.Network;

import java.util.List;

public interface NetworkDao {
    List<Network> findAll();
    List<Network> findJustNetwork();

}
