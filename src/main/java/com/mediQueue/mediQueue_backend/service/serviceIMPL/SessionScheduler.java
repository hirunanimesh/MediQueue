package com.mediQueue.mediQueue_backend.service.serviceIMPL;

import com.mediQueue.mediQueue_backend.controller.SessionTemplate;
import com.mediQueue.mediQueue_backend.entity.ENUM.SessionStatus;
import com.mediQueue.mediQueue_backend.entity.Session;
import com.mediQueue.mediQueue_backend.entity.SessionTemplates;
import com.mediQueue.mediQueue_backend.repo.SessionRepo;
import com.mediQueue.mediQueue_backend.repo.SessionTemplateRepo;
import lombok.RequiredArgsConstructor;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.RestController;

import java.time.DayOfWeek;
import java.time.LocalDate;
import java.util.List;


@Service
@RequiredArgsConstructor
public class SessionScheduler {
    private final SessionTemplateRepo templateRepository;

    private final SessionRepo sessionRepository;

    @Scheduled(cron = "00 00 00 * * *")
    public void createDailySessions(){
        LocalDate today = LocalDate.now();
//        DayOfWeek todayDay = today.getDayOfWeek();

        java.time.DayOfWeek javaDay = LocalDate.now().getDayOfWeek();

        com.mediQueue.mediQueue_backend.entity.ENUM.DayOfWeek customDay =
                com.mediQueue.mediQueue_backend.entity.ENUM.DayOfWeek.valueOf(javaDay.name());


        List<SessionTemplates> templates = templateRepository.findByActiveTrueAndDayOfWeek(customDay);

        System.out.println("Templates for today: " + templates.size());
        for (SessionTemplates template:templates){
            boolean exists = sessionRepository.existsBySessionTemplateAndSessionDate(template, today);
            if(!exists){
                Session  session = new Session();
                session.setSessionTemplate(template);
                session.setDoctor(template.getDoctor());
                session.setMedicalCenter(template.getMedicalCenter());
                session.setSessionDate(today);
                session.setStartTime(template.getStartTime());
                session.setEndTime(template.getEndTime());
                session.setMaxPatients(template.getMaxPatients());
                session.setStatus(SessionStatus.UPCOMING);

                Session savedSession = sessionRepository.save(session);
                System.out.println("Created session: " + savedSession.getId() + " for template: " + template.getId());
            }
        }
    }

}


