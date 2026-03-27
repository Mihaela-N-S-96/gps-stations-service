package com.licenta.service.gps.stations.services;

import com.licenta.service.gps.stations.domain.bo.Email;
import org.springframework.stereotype.Service;

import javax.mail.MessagingException;
import javax.mail.internet.AddressException;
import java.io.IOException;


public interface IEmailService  {

    String home(String email, String link);
    void sendEmail(String email, String link) throws AddressException, MessagingException, IOException;

}
