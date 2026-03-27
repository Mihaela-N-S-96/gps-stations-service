package com.licenta.service.gps.stations.controllers;


import com.licenta.service.gps.stations.domain.bo.Post;
import com.licenta.service.gps.stations.dao.DbPostDao;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.io.InputStreamResource;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import javax.servlet.http.HttpServletResponse;
import java.io.*;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

import java.util.List;


@RestController
@RequestMapping("/posts")
@CrossOrigin("*")
public class PostController {


    private static String UPLOAD_FOLDER = "/var/www/html/backend/"; //calea de pe server unde sunt salvate log-urile
    @Autowired
    DbPostDao dbPostDao;


    public PostController(DbPostDao dbPostDao) {
        this.dbPostDao = dbPostDao;
    }

    @GetMapping
    public List<Post> findAllPosts(){
        System.out.println("a intrat aici");
        return dbPostDao.findAll();
    }

   @PutMapping("/post")//method = {RequestMethod.GET}
    public void publishPost(@RequestBody Post post){ //@RequestBody Post post

        dbPostDao.insert(post);

    }

    @GetMapping("/{id}")
    public List<Post> findById(@PathVariable(value="id") Long id){
        return dbPostDao.findById(id);
    }

    @GetMapping("/delete/{id}")
    public void delete(@PathVariable(value="id") Long id){

        int ret=  dbPostDao.delete(id);
        if (ret >=1)    System.out.println(id);
        else   System.out.println("nu");
    }

    @PutMapping("/update/{id}") //@PathVariable(value="id") Long id, @PathVariable(value="title") String title, @PathVariable(value="body") String body, @PathVariable(value="photo_path") String photo_path, @PathVariable(value="date_created") String date_created
    public void update(@RequestBody Post post){System.out.println(post.getSub_title());
        dbPostDao.update(post);
    }



    @PatchMapping(value = "/upload", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)//am folosit si pt pdf
    public  ResponseEntity<?> upload(@RequestPart("file")  MultipartFile file) throws IOException
    {
        System.out.print("daaa1");

    File convertFile = new File("/var/www/html/backend/" + file.getOriginalFilename());
        convertFile.createNewFile();
        FileOutputStream fout = new FileOutputStream(convertFile);
        fout.write(file.getBytes());
        System.out.print("daaa4");
        fout.close();
        return new ResponseEntity<>("File is uploaded successfully", HttpStatus.OK);
    }

    @PatchMapping(value="/upload_pdf" , consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public ResponseEntity<Object> upload_pdf(@RequestParam("file") MultipartFile file) throws IOException
    {

        if(file.isEmpty()){
            return new ResponseEntity<>("Please select a file and try again", HttpStatus.NOT_FOUND);
        }

        try{
            //read and write the file to the selected location-
            byte[] bytes = file.getBytes();
            Path path = Paths.get(UPLOAD_FOLDER + file.getOriginalFilename());//unde trimite pdf-ul
            Files.write(path, bytes);
        }catch (IOException e)
        {
            e.printStackTrace();
        }

        return new ResponseEntity<>("File is uploaded successfully", HttpStatus.OK);
    }

    @GetMapping("/file/{id}")//get img
    public ResponseEntity<InputStreamResource> findPath(@PathVariable(value="id") Long id) throws FileNotFoundException, IOException{

        Post inputFilePath = dbPostDao.findPathById(id);

        FileInputStream imageStream = new FileInputStream("/var/www/html/backend/"+inputFilePath.getPhoto_path());


        byte[] data = imageStream.readAllBytes();

        InputStream is = new BufferedInputStream(
                new FileInputStream(inputFilePath.getPhoto_path()));
        return ResponseEntity.ok()

//                .contentType(MediaType.parseMediaType(imageStream.getFD().toString()))//nu decomm
                .body(new InputStreamResource(is));
    }

    @GetMapping("/pdf_path/{id}")
    public String findPathFileById(@PathVariable(value="id") Long id){

        return dbPostDao.findPathFileById(id).getFile_path();
    }

    @GetMapping("/pdf/{id}")
    public void showPdf(HttpServletResponse response, @PathVariable(value="id") Long id) throws IOException {
        response.setContentType("application/pdf");
        String cale = dbPostDao.findPathFileById(id).getFile_path();

        InputStream inputStream = new FileInputStream(new File(UPLOAD_FOLDER+cale));
        int nRead;
        while ((nRead = inputStream.read()) != -1) {
            response.getWriter().write(nRead);
        }
    }

}


