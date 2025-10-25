package com.mailService.mailSender.controllers;


import com.mailService.mailSender.service.SendEmailService;
import jakarta.mail.MessagingException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.io.IOException;

@RestController
@RequestMapping("/email")
public class emailControllers {


    @Autowired
    private  SendEmailService sendEmailService;

    @GetMapping("/verifyEmail")
    public void sendMail(@RequestParam ("token") String token, @RequestParam("email") String email) {

        String verificationUrl = "http://localhost:8090/api/user/verify-email?token=" + token;
        try {
            sendEmailService.sendMail(email, "Email Verification",
                     verificationUrl);
        } catch (Exception e){
            e.printStackTrace();
        }
        // sendEmailService.sendMail("1032220230@tcetmumbai.in", "You applied for job successfully", "this are the few similar sejection");
    }

    @GetMapping("/applyforjob")
    public void sendMailForApplyingJob(@RequestParam ("body") String body, @RequestParam("email") String email){

        sendEmailService.sendMail(email,"Job applied succesfully ", body);

    }










}
