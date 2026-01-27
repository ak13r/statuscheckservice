package az.orient.statuscheckservice.service;

import jakarta.mail.internet.MimeMessage;
import lombok.RequiredArgsConstructor;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class EmailService {

    private final JavaMailSender mailSender;

    public void sendHtmlMail(String to, String subject, String html) {
        try {
            MimeMessage message = mailSender.createMimeMessage();
            MimeMessageHelper helper =
                    new MimeMessageHelper(message, true, "UTF-8");

            helper.setFrom("yasin.huseyn.dev@gmail.com");
            helper.setTo(to);
            helper.setSubject(subject);
            helper.setText(html, true); // <-- true = HTML

            mailSender.send(message);
            System.out.println("Email göndərildi!");
        } catch (Exception e) {
            throw new RuntimeException("Email göndərilə bilmədi", e);
        }
    }
}


