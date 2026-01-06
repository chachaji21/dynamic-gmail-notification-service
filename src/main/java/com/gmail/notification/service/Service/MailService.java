package com.gmail.notification.service.Service;

import java.util.Properties;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSenderImpl;
import org.springframework.stereotype.Service;

import com.gmail.notification.service.DTO.MailRequestDto;
import com.gmail.notification.service.Entity.MailConfig;
import com.gmail.notification.service.Repository.MailConfigRepository;

@Service
public class MailService {

    @Autowired
    private MailConfigRepository mailConfigRepository;

    public void sendMail(MailRequestDto request) {

    	MailConfig config = mailConfigRepository.findById(1)
    	        .orElseThrow(() -> new RuntimeException("Mail config not found"));
    	
        JavaMailSenderImpl mailSender = new JavaMailSenderImpl();
        mailSender.setHost(config.getHost());
        mailSender.setPort(config.getPort());
        mailSender.setUsername(config.getUsername());
        mailSender.setPassword(config.getPassword());

        Properties props = mailSender.getJavaMailProperties();
        props.put("mail.smtp.auth", config.getAuth());
        props.put("mail.smtp.starttls.enable", config.getStarttls());
        props.put("mail.transport.protocol", "smtp");
        props.put("mail.debug", "false");

        SimpleMailMessage message = new SimpleMailMessage();
        message.setFrom(config.getUsername());   
        message.setTo(request.getTomail());
        message.setSubject(request.getSubject());
        message.setText(request.getBody());

        mailSender.send(message);
    }
}
