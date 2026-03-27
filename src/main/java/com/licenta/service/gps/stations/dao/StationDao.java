package com.licenta.service.gps.stations.dao;

import com.licenta.service.gps.stations.domain.bo.Post;
import com.licenta.service.gps.stations.domain.bo.Station;

import java.util.HashMap;
import java.util.List;

public interface StationDao {
    List<Station> findAll();
    Station findAllByCode(String cod);
    Station findOneByCode(String cod);//station}/{startDate}/{finDate
    String findFile(String cale);
    void insert(Station station);
    void update(Station station);
    List<String> selectDistinctYear();

}
