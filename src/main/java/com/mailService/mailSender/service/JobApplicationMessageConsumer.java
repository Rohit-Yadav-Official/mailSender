package com.mailService.mailSender.service;

import com.mailService.mailSender.dto.JobApplicationSubmittedMessage;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class JobApplicationMessageConsumer {

    @Autowired
    SendEmailService sendEmailService;

    @RabbitListener(queues = "JobApplicationSubmitted")
    public void handleJobApplicationSubmitted(JobApplicationSubmittedMessage message) {
        System.out.println("Received message: " + message);

        // Simulate sending an email
        sendEmailService.sendMail(message.getEmail(),"Job applied succesfully ", message.getBody());
    }



}
