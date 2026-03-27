package com.licenta.service.gps.stations.dao;

import com.licenta.service.gps.stations.domain.bo.StationDetails;

import java.util.List;

public interface StationDetailsDao {

    List<StationDetails> findLinkStationDetails(String cod);

}
