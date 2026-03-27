package com.licenta.service.gps.stations.services;

import org.apache.commons.net.PrintCommandListener;
import org.apache.commons.net.ftp.FTP;
import org.apache.commons.net.ftp.FTPClient;
import org.apache.commons.net.ftp.FTPReply;
import org.springframework.stereotype.Service;

import java.io.*;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

@Service
public class FtpService implements IFtpService {
    // public FTPClient ftp;
    public FtpService() {
    }
    EmailService emailService = new EmailService();

    static int days [] = { 31, 28, 31, 30, 31, 30,
            31, 31, 30, 31, 30, 31 };
    String link;
    String path_ftp = "/home/eduard/GNSS_EPOS/data/";
    String local_server_path_for_file_download = "/var/www/html/backend/";//"/var/www/html/backend/"


    // Creare client FTP, vezi link-uri
    FTPClient ftpClient = new FTPClient();
    private String server="91.212.254.3";
    private int port=25;
    private String user="gps@infp.ro";
    private String password="Q=NHmV+M:W{H";


    void open() throws IOException {
        System.out.println("Aici");
        ftpClient = new FTPClient();
        ftpClient.addProtocolCommandListener(new PrintCommandListener(new PrintWriter(System.out)));
        ftpClient.connect(server, port);
        int reply = ftpClient.getReplyCode();
        if (!FTPReply.isPositiveCompletion(reply)) {
            ftpClient.disconnect();
            throw new IOException("Exception in connecting to FTP Server");
        }
        ftpClient.login(user, password);
    }

    void close() throws IOException {
        ftpClient.disconnect();
    }

    @Override
    public List<Boolean> filePresentInDays(String stationName, String date) {

        try {
            System.out.println("1");
            open();
        } catch (IOException e) {
            e.printStackTrace();
        }
        // This method shall return a list as - [true, true, false, ...]

        return null;
    }

    @Override
    public List<String> getFileLinks(String stationName, String startDate, String endDate) {
        return null;
    }

    @Override
    public String getDayOfYear(String date){

        // Extract the year, month and the
        // day from the date string


        String day1;
        int year = Integer.parseInt(date.substring(0, 4));
        int month = Integer.parseInt(date.substring(5, 7));
        int day = Integer.parseInt(date.substring(8));

        // If current year is a leap year and the date
        // given is after the 28th of February then
        // it must include the 29th February
        if (month > 2 && year % 4 == 0 &&
                (year % 100 != 0 || year % 400 == 0))
        {
            day++;
        }

        // Add the days in the previous months
        while (--month > 0)
        {
            day = day + days[month - 1];
        }
        if (day<=9) {
            day1= Integer.toString(day);
            day1="0"+"0"+day1;
        }
        else if(day<=99){
            day1=Integer.toString(day);
            day1="0"+day1;
        } else day1=Integer.toString(day);
        System.out.println("day of year="+ day1);
        return day1;
    }

    @Override
    public String getYearOfDate(String date){
        // Anul il poti extrage din ce iti vine din link, ii stii deja formatul: YYYY-MM-DDD; faci split dupa '-' si iti returneaza un vector de string-uri
        // Pe pozitia 0 vei avea anul si il poti formata in Integer
        //am nevoie de el in string .. nu stiu ce am crezut ca fac eu acolo..
        SimpleDateFormat formatData = new SimpleDateFormat("yyyy-MM-dd");
       // Date date1 = formatData.parse(date);

        return Integer.toString(Integer.parseInt(date.substring(0,4))); // Data aici nu poate fi parsata. Tu ii spui sa iti transforme in Integer primele 4 caractere, Adica Mon in cazul tau.
    }


    public String getStationNameNew(String stationCode, String numberDay, String year){
        String stationNameNew = stationCode.toUpperCase() +"00ROU_R_"+ year.substring(0,4)+numberDay+"0000_01D_30S_MO.rnx.gz";

        return stationNameNew;
    }
    @Override
    public String getStationNameOld(String stationCode, String numberDay, String year){
        String stationNameOld = stationCode.toLowerCase() +""+numberDay+"0."+ year.substring(2,4)+"d."+"Z";

        return stationNameOld;
    }


    @Override
    public void downloadFileFromFtpToServer(String path, String station_name){
        FTPClient ftpClient = new FTPClient();
        try {
            ftpClient.connect("91.212.254.52");
            ftpClient.login("eduard", "edi112");
                    ftpClient.enterLocalPassiveMode();
            ftpClient.setFileType(FTP.BINARY_FILE_TYPE);


        String remoteFile2 = path;
        File downloadFile2 = new File(local_server_path_for_file_download+station_name);
        OutputStream outputStream2 = new BufferedOutputStream(new FileOutputStream(downloadFile2));
        InputStream inputStream = ftpClient.retrieveFileStream(remoteFile2);
        byte[] bytesArray = new byte[4096];
        int bytesRead = -1;
        while ((bytesRead = inputStream.read(bytesArray)) != -1) {
            outputStream2.write(bytesArray, 0, bytesRead);
        }

           boolean success = ftpClient.completePendingCommand();
            if (success) {
                System.out.println("File #2 has been downloaded successfully.");
            }
            outputStream2.close();
            inputStream.close();
        } catch (IOException ex) {
            System.out.println("Error: " + ex.getMessage());
            ex.printStackTrace();
        } finally {
            try {
                if (ftpClient.isConnected()) {
                    ftpClient.logout();
                    ftpClient.disconnect();
                }
            } catch (IOException ex) {
                ex.printStackTrace();
            }
        }


    }

    @Override// make a list with all files paths that the user wants to download
    public List<String> makePathsToDownload(String codStation, String strStartDate, String strEndDate, String emailUser){
        System.out.println(path_ftp);
       int start = Integer.parseInt(getDayOfYear(strStartDate));
       int end = Integer.parseInt(getDayOfYear(strEndDate));
        String stationNameOld, stationNameNew;
       Integer yearOfDate = Integer.valueOf(getYearOfDate(strStartDate));

        List<String> list = new ArrayList<>();//empty list
       for(int i=start; i<=end; i++) {//from the start date to end date
if(yearOfDate<2023) {
     stationNameOld = getStationNameOld(codStation, Integer.toString(i), yearOfDate.toString());
    downloadFileFromFtpToServer(path_ftp+getYearOfDate(strStartDate)+"/"+i+"/"+stationNameOld, stationNameOld);
    list.add(local_server_path_for_file_download+stationNameOld);
}
else{
    stationNameNew = getStationNameNew(codStation, Integer.toString(i), yearOfDate.toString());
    downloadFileFromFtpToServer(path_ftp+getYearOfDate(strStartDate)+"/"+i+"/"+stationNameNew, stationNameNew);
    list.add(local_server_path_for_file_download+stationNameNew);
}


       }

       return list;

    }




}


