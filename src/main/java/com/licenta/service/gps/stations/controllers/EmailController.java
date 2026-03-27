//package com.licenta.service.gps.stations.controllers;//package com.licenta.services.gps.stations.controllers;
//
//import org.springframework.mail.javamail.JavaMailSender;
//import org.springframework.web.bind.annotation.*;
//import javax.mail.*;
//import javax.mail.internet.*;
//import java.io.IOException;
//import java.util.Date;
//import java.util.Properties;
//
//
//@RestController
//@RequestMapping("/simpleemail")
//@CrossOrigin("*")
//public class EmailController  {
//private JavaMailSender sender;
//
//
//@GetMapping
//    String home() {
//
//        try { System.out.println("aici");
//            sendEmail();
//            return "Email Sent!";
//        }catch(Exception ex) {
//            return "Error in sending email: "+ex;
//        }
//    }
//
//    private void sendEmail() throws  AddressException, MessagingException, IOException{
//
//        Properties props = new Properties();
//
//        props.put("mail.smtp.auth", "true");
//        props.put("mail.smtp.starttls.enable", "true");
//        props.put("mail.smtp.host", "smtp.gmail.com");
//        props.put("mail.smtp.port", "587");
//
//        Session session = Session.getInstance(props, new javax.mail.Authenticator() {
//            protected PasswordAuthentication getPasswordAuthentication() {//gnss.infp@gmail.com
////                return new PasswordAuthentication("mihaela.nicoleta.jecu@gmail.com", "MJ227@#XDaV!JecuMihaela96");//MJ227@#XDaV!JecuMihaela96
//                return new PasswordAuthentication("gnss.infp.gps@gmail.com", "6mai1996Jecu!@");//MJ227@#XDaV!JecuMihaela96
//            }
//        });
//
//        Message msg = new MimeMessage(session);
//        msg.setFrom(new InternetAddress("gnss.infp.gps@gmail.com", false));
//
//        msg.setRecipients(Message.RecipientType.TO, InternetAddress.parse("gnss.infp.gps@gmail.com"));//mihaela.nicoleta.jecu@gmail.com
//        msg.setSubject("Statii GNSS");
//        String  links = "Tutorials point email<br>MihaelaNicoletaJecu";
//        msg.setContent(links, "text/html");
//        msg.setSentDate(new Date());
//
//        MimeBodyPart messageBodyPart = new MimeBodyPart();
//        String content="<a  href='http://rognss.infp.ro/2020/336/vrap3360.20d.Z'>ACTIVAR CUENTA</a><br> <a  href='http://rognss.infp.ro/2020/336/vrap3360.20d.Z'>ACTIVAR CUENTA</a><br> <a  href='http://rognss.infp.ro/2020/336/vrap3360.20d.Z'>ACTIVAR CUENTA</a>";
//        messageBodyPart.setText(content, "UTF-8", "html");
//
//        Multipart multipart = new MimeMultipart();
//        messageBodyPart.setText(content, "UTF-8", "html");
//        multipart.addBodyPart(messageBodyPart);
//        MimeBodyPart attachPart = new MimeBodyPart();
//
//        attachPart.attachFile("C:\\Users\\mihaela\\Desktop\\alta_aplicatie.txt");
//        multipart.addBodyPart(attachPart);
//        msg.setContent(multipart);
//        Transport.send(msg);
//
//
//
//
//    }
//
//}
