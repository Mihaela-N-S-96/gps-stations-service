package com.licenta.service.gps.stations.services;


import org.springframework.web.bind.annotation.ResponseBody;

import javax.mail.*;
import javax.mail.internet.*;
import java.io.IOException;
import java.util.Date;
import java.util.Properties;

public class EmailService implements IEmailService {

    @ResponseBody
   public  String home(String email, String link) {
        try {
            sendEmail(email, link);
            return "Email Sent!";
        }catch(Exception ex) {
            return "Error in sending email: "+ex;
        }
    }

    public void sendEmail(String email, String link) throws AddressException, MessagingException, IOException {
System.out.println("LINK--------"+link);
        Properties props = new Properties();

        props.put("mail.smtp.auth", "true");
        props.put("mail.smtp.starttls.enable", "true");
        props.put("mail.smtp.host", "smtp.gmail.com");
        props.put("mail.smtp.port", "587");

        Session session = Session.getInstance(props, new Authenticator() {
            protected PasswordAuthentication getPasswordAuthentication() {
                return new PasswordAuthentication("gnss.infp.gps@gmail.com", "192837465!@#$%^&*");//6mai1996Jecu!@//MJ227@#XDaV!JecuMihaela96
            }
        });
        System.out.println("1--------");
        Message msg = new MimeMessage(session);
        msg.setFrom(new InternetAddress("gnss.infp.gps@gmail.com", false));

        msg.setRecipients(Message.RecipientType.TO, InternetAddress.parse(email));//mihaela.nicoleta.jecu@gmail.com
        msg.setSubject("Statii GNSS");
        System.out.println("2--------");
        MimeBodyPart infoPart = new MimeBodyPart();
        infoPart.setText("<p>Atasat se afla linkuri pentru descarcarea informatiilor statiei dorite. <br> Pentru descarcare: click dreapta -> new tab incognito windows.</p>" +
                "<br>--------------------------------------------------------" +
                "<br>Attached to the e-mail are your links for downloading data.<br>To download it, right-click -> Open link incognito window <br>", "UTF-8", "html");
        System.out.println("3--------");
        MimeBodyPart messageBodyPart = new MimeBodyPart();
        messageBodyPart.setText(link, "UTF-8", "html");
        Multipart multipart = new MimeMultipart();
        multipart.addBodyPart(infoPart);//seteaza info
        multipart.addBodyPart(messageBodyPart);//adauga link-urile


        msg.setContent(multipart);
        System.out.println("ajuns1--"+msg.getContent());
        Transport.send(msg);


    }}
