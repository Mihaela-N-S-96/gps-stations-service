package com.licenta.service.gps.stations.services;

import java.util.List;

public interface IFtpService {

    List<Boolean> filePresentInDays(String stationName, String date);
    List<String> getFileLinks(String stationName, String startDate, String endDate);
    String getDayOfYear(String date);//scoate nr de zile din data  001-> 1 ian, 002- 2 ian etc
    String getYearOfDate(String date);//scoate anul din data
    String getStationNameOld(String stationCode, String numberDay, String year);//formeaza numele statiei ex. adcs0010.20d.Z
    List<String> makePathsToDownload(String codStation, String dataStart, String dataFin, String emailUser); //formeaza url-ul cu ajut fct. de mai sus si descarca date pt un interval dat
    void downloadFileFromFtpToServer(String path, String station_name);
}
