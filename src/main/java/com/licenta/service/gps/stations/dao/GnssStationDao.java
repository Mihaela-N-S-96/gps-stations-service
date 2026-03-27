package com.licenta.service.gps.stations.dao;

import com.licenta.service.gps.stations.domain.bo.GnssStation;
import com.licenta.service.gps.stations.domain.bo.Station;

import java.util.List;

public interface GnssStationDao {


    List<String> findAllByCode (GnssStation gnssStation);

}
