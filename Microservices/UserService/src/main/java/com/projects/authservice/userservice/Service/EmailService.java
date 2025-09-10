package com.projects.authservice.userservice.Service;

import com.projects.authservice.userservice.Utils.EmailDetails;

public interface EmailService {
    String sendSimpleMail(EmailDetails emailDetails);
    String sendMailWithAttachment(EmailDetails emailDetails);
}
