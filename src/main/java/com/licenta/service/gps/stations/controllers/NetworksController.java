package com.licenta.service.gps.stations.controllers;

import com.licenta.service.gps.stations.dao.DbNetworkDao;
import com.licenta.service.gps.stations.domain.bo.Network;
import com.licenta.service.gps.stations.services.FtpService;

import org.apache.commons.net.ftp.FTPSClient;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.method.annotation.StreamingResponseBody;

import javax.servlet.http.HttpServletResponse;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.Arrays;
import java.util.List;
import java.util.zip.ZipEntry;
import java.util.zip.ZipOutputStream;

@RestController
@RequestMapping("/networks")
@CrossOrigin("*")//merge asa
public class NetworksController {


    DbNetworkDao dbNetworkDao;
    FtpService ftpService;

    public NetworksController(DbNetworkDao dbNetworkDao, FtpService ftpService) {

        this.dbNetworkDao = dbNetworkDao;
        this.ftpService = ftpService;
    }

    @GetMapping
    public List<Network> findAllNetworks() {
        return dbNetworkDao.findAll();
    }

    @GetMapping("/justnetworks")
    public List<Network> findJustNetworks() {
        System.out.println("22");
        return dbNetworkDao.findJustNetwork();
    }

    // Rute necesare pentru a lua datele
//    @GetMapping("/files/{station}/{startDate}/{finDate}/{emailUser}")//DESCARCA date pentru o statie selectata si un interval de timp
//    public void download(@PathVariable String station, @PathVariable String startDate, @PathVariable String finDate, @PathVariable String emailUser){
//
//        System.out.print("statia este ->"+station+ " startDate->"+startDate+" finDate->"+finDate+ "email->"+emailUser+"/n");
//        ftpService.makePathsToDownload(station, startDate, finDate, emailUser);
//    }

    //


    @GetMapping(path = "/files/{station}/{startDate}/{finDate}/{emailUser}", produces = MediaType.APPLICATION_OCTET_STREAM_VALUE)//zip file and download it to PC
    public ResponseEntity<StreamingResponseBody> downloadZip(HttpServletResponse response, @PathVariable String station, @PathVariable String startDate, @PathVariable String finDate, @PathVariable String emailUser) {
        System.out.print("statia este ->"+station+ " startDate->"+startDate+" finDate->"+finDate+ "email->"+emailUser+"/n");
        // list of file paths for download

        List<String> paths =  ftpService.makePathsToDownload(station, startDate, finDate, emailUser);// make a list

        int BUFFER_SIZE = 1024;

        StreamingResponseBody streamResponseBody = out -> {

            final ZipOutputStream zipOutputStream = new ZipOutputStream(response.getOutputStream());
            ZipEntry zipEntry = null;
            InputStream inputStream = null;
            for (String path : paths) {
                System.out.println(path);
            }

            try {
                for (String path : paths) {

                    File file = new File(path);
                    zipEntry = new ZipEntry(file.getName());

                    inputStream = new FileInputStream(file);

                    zipOutputStream.putNextEntry(zipEntry);
                    byte[] bytes = new byte[BUFFER_SIZE];
                    int length;
                    while ((length = inputStream.read(bytes)) >= 0) {
                        zipOutputStream.write(bytes, 0, length);
                    }

                }
                // set zip size in response
                response.setContentLength((int) (zipEntry != null ? zipEntry.getSize() : 0));
            } catch (IOException e) {
//                logger.error("Exception while reading and streaming data {} ", e);
            } finally {
                if (inputStream != null) {
                    inputStream.close();
                }
                if (zipOutputStream != null) {
                    zipOutputStream.close();
                }
            }

        };

        response.setContentType("application/zip");
        response.setHeader("Content-Disposition", "attachment; filename=INCDFP_Data.zip");
        response.addHeader("Pragma", "no-cache");
        response.addHeader("Expires", "0");

        return ResponseEntity.ok()
                .body(streamResponseBody);

    }



    }



