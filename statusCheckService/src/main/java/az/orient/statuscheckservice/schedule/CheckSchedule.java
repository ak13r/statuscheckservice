package az.orient.statuscheckservice.schedule;

import az.orient.statuscheckservice.entity.User;
import az.orient.statuscheckservice.enums.ActiveStatus;
import az.orient.statuscheckservice.enums.EmailTemplates;
import az.orient.statuscheckservice.enums.EnumStatus;
import az.orient.statuscheckservice.repository.DataUserRepo;
import az.orient.statuscheckservice.service.EmailService;
import lombok.RequiredArgsConstructor;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@Component
@RequiredArgsConstructor
public class CheckSchedule {

    public final DataUserRepo dataUserRepo;
    public final EmailService emailService;


    @Scheduled(fixedDelay = 10000)
    public void start() {
        List<User> listUser = dataUserRepo.findUserByStatusAndActive(EnumStatus.PENDING.getValue(), ActiveStatus.ACTIVE.getValue());
        for (User user : listUser) {
            if (user.getToken() == null || user.getToken().isEmpty()) {
                user.setToken(UUID.randomUUID().toString());
                user.setTokenExpiredTime(LocalDateTime.now().plusMinutes(15));
                String baseUrl = "http://localhost:8585/statusCheck/login.html";
                String link = baseUrl + "?token=" + user.getToken();
                emailService.sendHtmlMail(user.getEmail(), EmailTemplates.SUBJECT.getSubject(), EmailTemplates.SUBJECT.formatBody(user.getName(),link));
                user.setStatus(EnumStatus.EMAIL_SENDED.getValue());
            }

        }
        dataUserRepo.saveAll(listUser);
        System.out.println(listUser);
    }
}
