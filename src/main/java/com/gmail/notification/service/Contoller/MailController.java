package com.gmail.notification.service.Contoller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.gmail.notification.service.DTO.MailRequestDto;
import com.gmail.notification.service.DTO.MailResponseDto;
import com.gmail.notification.service.Service.MailService;

@RestController
@RequestMapping("/api")
public class MailController {

    @Autowired
    private MailService mailService;

    @PostMapping("/sendNotification")
    public ResponseEntity<MailResponseDto> sendMail(
            @RequestBody MailRequestDto request) {

        if (request.getTomail() == null || request.getTomail().isBlank()
                || request.getSubject() == null || request.getSubject().isBlank()
                || request.getBody() == null || request.getBody().isBlank()) {

            return ResponseEntity.badRequest()
                    .body(new MailResponseDto("FAILED", null, "Invalid request"));
        }

        try {
            mailService.sendMail(request);
            return ResponseEntity.ok(
                    new MailResponseDto("SUCCESS", "Email sent successfully", null)
            );
        } catch (Exception e) {
            e.printStackTrace(); 
            return ResponseEntity.internalServerError()
                    .body(new MailResponseDto("FAILED", null, "Unable to send email"));
        }
    }
}
