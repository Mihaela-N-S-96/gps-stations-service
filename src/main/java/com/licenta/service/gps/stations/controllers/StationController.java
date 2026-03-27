package com.licenta.service.gps.stations.controllers;

import com.licenta.service.gps.stations.dao.DbStationDao;
import com.licenta.service.gps.stations.dao.DbStationDetailsDao;
import com.licenta.service.gps.stations.domain.bo.Station;
import com.licenta.service.gps.stations.domain.bo.StationDetails;
import com.licenta.service.gps.stations.services.FtpService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;

@RestController
@RequestMapping("/stations")
@CrossOrigin("*")
public class StationController {

    @Autowired
    DbStationDao dbStationDao;
    FtpService ftpService;
    DbStationDetailsDao dbStationDetailsDao;
    Station station;

        public StationController(DbStationDao dbStationDao, FtpService ftpService, DbStationDetailsDao dbStationDetailsDao)  {  // GnssStationExist gnssStationExist,
        this.dbStationDao = dbStationDao;
        this.ftpService = ftpService;
        this.dbStationDetailsDao = dbStationDetailsDao;

    }

    //scoate toate statiile-->station-mapper.xml
    @GetMapping
    public List<Station> findAllStations() {
        return dbStationDao.findAll();
    }

    //inseraza o statie
    @PutMapping("/insert")
    public void insertStation(@RequestBody Station station){
            dbStationDao.insert(station);
    }

    //scoate log-ul statiei in functie de codu -->station-mapper.xml
    @GetMapping("/{code}")
    public HashMap<String, String> findStationFile(@PathVariable("code") String code) {
        System.out.println(code);
        Station station = dbStationDao.findOneByCode(code);
         station.getCale();  //"C:Users\\mihaela\\Desktop\\ADCS"
        return new HashMap<>() {{
            put("fileContent", dbStationDao.findFile(station.getCale()));
        }};
    }

    //scoate disponibilitatea fisierelor in functie de codul statiei -- ??!!
    @GetMapping("/{code}/{date}")
    public HashMap<String, List<Boolean>> checkStationForFiles(@PathVariable String code, @PathVariable String date) {

        return new HashMap<>() {{
            put("daysList", ftpService.filePresentInDays(code, date));//code, date
        }};
    }

    //scoate link-ul in functie de codul statiei  -->stationDetails-mapper.xml
    @GetMapping("/getLink/{code}")
    public List<StationDetails> findLinkStation(@PathVariable ("code") String code){
        return dbStationDetailsDao.findLinkStationDetails(code);
    }


    //fa update in functie de parametrii primiti -->station-mapper.xml
    @PutMapping(value = "/update/{cod}/{status}/{constelatie}/{cale}") //@PathVariable(value="id") Long id, @PathVariable(value="title") String title, @PathVariable(value="body") String body, @PathVariable(value="photo_path") String photo_path, @PathVariable(value="date_created") String date_created
    public void update(@PathVariable("cod") String cod ,@PathVariable("status") String status ,@PathVariable("constelatie") String constelatie ,@PathVariable("cale") String cale ){
    station=new Station();
    station.setCod(cod);
    station.setStatus(status);
    station.setGps_glonass_galileo(constelatie);
    station.setCale("/var/www/html/backend/"+cale);

        dbStationDao.update(station);
    }

    //scoate tot dupa cod statie -->station-mapper.xml
    @GetMapping("/find/{code}")
    public Station findAllByCode(@PathVariable("code") String code) {

      return dbStationDao.findAllByCode(code);
    }

    //selecteaza anii distincti pentru disponibilitate date -->station-mapper.xml
    @GetMapping("/selected/year")
    public List<String> selectDistinctYear(){

            return dbStationDao.selectDistinctYear();
    }


}
