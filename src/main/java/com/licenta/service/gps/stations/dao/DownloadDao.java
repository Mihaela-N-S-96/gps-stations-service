package com.licenta.service.gps.stations.dao;

import com.licenta.service.gps.stations.domain.bo.Download;
import com.licenta.service.gps.stations.domain.bo.Station;

import java.time.LocalDate;
import java.util.List;

public interface  DownloadDao {

    List<Download> findByYear(String year);
    List<Download> findAll();
    void insert(Download download);
    List<Download> selectByYear(String year);
    List<String> selectDistinctYear();
    List<Download> selectDisponibilityByMonthAndYear(String year);
}
