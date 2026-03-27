package com.licenta.service.gps.stations.controllers;

import com.licenta.service.gps.stations.dao.DbDownloadDao;
import com.licenta.service.gps.stations.dao.DbGnssStationDao;
import com.licenta.service.gps.stations.domain.bo.Download;
import com.licenta.service.gps.stations.domain.bo.GnssStation;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.List;

@RestController
@RequestMapping("/download")
@CrossOrigin("*")
public class DownloadController {

    DbDownloadDao dbDownloadDao;
    DbGnssStationDao dbGnssStationDao;
    GnssStation gnssStation;
    Download download;

    public DownloadController(DbDownloadDao dbDownloadDao, DbGnssStationDao dbGnssStationDao ){
        this.dbDownloadDao = dbDownloadDao;
        this.dbGnssStationDao= dbGnssStationDao;
    }


    @GetMapping
    public List<Download> findAllDownload(){ return dbDownloadDao.findAll();//pentru grafice
    }

    @GetMapping("/by/{year}")
    public List<Download > findByYear(@PathVariable("year") String year){
        System.out.println(year);
        return dbDownloadDao.findByYear(year);
    }

    @GetMapping("/{code}/{data}")
       public List<String> markCalendar(@PathVariable("code") String code , @PathVariable ("data") String data){

if(data.length()<10)//exista o problema aici (verificata si din postman: cand primeste 2020-07 returneaza cu o luna in urma)
    //pt a evita asta am setat formatul din front : concatenat -10 la data pe care o trimit
        data = data + "-01"; //de la calendar primesc o data de formatul : 2020-01 (imi trebuie numai luna pt a pune marcatori pe calendar si dásta adaug 01)
//       String data2= data.concat("-01");
        gnssStation= new GnssStation();
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");
        gnssStation.setData_of(LocalDate.parse(data, formatter));//LocalDate.parse(date, DateTimeFormat.forPattern("ddMMyyyy"))
        gnssStation.setCod_statie(code);
        return  dbGnssStationDao.findAllByCode(gnssStation);
    }


    @GetMapping(value = "/data/{data_st_statie}/{data_fin_statie}/{email}/{cod}")//register info into DB about who makes a request
    public void insertRequest(@PathVariable("data_st_statie") String data_st_statie , @PathVariable ("data_fin_statie") String data_fin_statie,
                              @PathVariable("email") String email , @PathVariable ("cod") String cod){
        System.out.println(data_fin_statie);
        download= new Download();
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");
        download.setData_st_statie(LocalDate.parse(data_st_statie, formatter));
        download.setData_fin_statie(LocalDate.parse(data_fin_statie, formatter));
        download.setEmail(email);
        download.setCod(cod);
        dbDownloadDao.insert(download);
    }

    @GetMapping("/{year}")//retrieves all requests by year
        public List<Download> selectByYear(@PathVariable("year") String year){
        return dbDownloadDao.selectByYear(year);
    }

    @GetMapping("/selected/year")
       public List<String> selectDistinctYear(){
        return dbDownloadDao.selectDistinctYear();
    }

    @GetMapping("/disponibility/{year}")
        public List<Download> selectDisponibilityByMonthAndYear(@PathVariable("year") String year){
        return dbDownloadDao.selectDisponibilityByMonthAndYear(year);
    }
}
