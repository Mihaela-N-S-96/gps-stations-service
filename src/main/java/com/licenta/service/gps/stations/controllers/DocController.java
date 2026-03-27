package com.licenta.service.gps.stations.controllers;//package com.licenta.service.gps.stations.controllers;
//
//import org.springframework.stereotype.Controller;
//import org.springframework.web.bind.annotation.PathVariable;
//import org.springframework.web.bind.annotation.RequestMapping;
//
//import javax.servlet.http.HttpServletRequest;
//import javax.servlet.http.HttpServletResponse;
//import java.io.IOException;
//import java.nio.file.Files;
//import java.nio.file.Path;
//import java.nio.file.Paths;
//
//@Controller
//@RequestMapping("/download")
//public class DocController {
//    @RequestMapping("/pdf/{fileName:.+}")
//    public void downloadPDFResource( HttpServletRequest request,
//                                     HttpServletResponse response,
//                                     @PathVariable("fileName") String fileName)
//    {
//        //If user is not authorized - he should be thrown out from here itself
//
//        //Authorized user will download the file
//        String dataDirectory = request.getServletContext().getRealPath("/copie_actual_bun/");
//        Path file = Paths.get(dataDirectory, fileName);
//        System.out.println(file);
//        if (Files.exists(file))
//        {      System.out.println("exista");
//            response.setContentType("application/txt");
//            response.addHeader("Content-Disposition", "attachment; filename="+fileName);
//            try
//            {       System.out.println("aici");
//                Files.copy(file, response.getOutputStream());
//                response.getOutputStream().flush();   System.out.println("aici");
//            }
//            catch (IOException ex) {
//                ex.printStackTrace();
//            }
//        }
//    }
//}
