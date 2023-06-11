package com.example.JobPortal.service.implementation;

import com.example.JobPortal.model.EmailRequestModel;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.stereotype.Service;

import javax.mail.MessagingException;
import javax.mail.internet.MimeMessage;
import java.util.Properties;

@Service
public class EmailServiceImp {
    @Autowired
    private JavaMailSender javaMailSender;
    public boolean sendEmail(EmailRequestModel request) throws MessagingException {
        String from="farazhaider156@gmail.com";
        boolean flag=false;
        MimeMessage message=javaMailSender.createMimeMessage();
        MimeMessageHelper mimeMessageHelper=new MimeMessageHelper(message);
        mimeMessageHelper.setFrom(from);
        mimeMessageHelper.setTo(request.getTo());
        mimeMessageHelper.setSubject(request.getSubject());
        mimeMessageHelper.setText(request.getMessage());
        javaMailSender.send(message);
        flag=true;
        return flag;
    }


}
