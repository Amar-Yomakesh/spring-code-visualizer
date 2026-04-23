package com.amar.spring.service;

import lombok.extern.slf4j.Slf4j;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import java.time.DayOfWeek;
import java.time.LocalDateTime;
import java.time.LocalTime;


@Slf4j
@Component
public class ScheduledService {
    //@Scheduled(cron = "0 * * * * *", zone ="IST")
    public static void runTask(){
        if (!isRestrictedWindow()) {
            log.info("Running scheduler at {}", LocalDateTime.now());
        } else {
            log.info("restricted window");
        }

    }

    public static boolean isRestrictedWindow() {
        LocalDateTime now = LocalDateTime.now();
        DayOfWeek day = now.getDayOfWeek();
        LocalTime currTime = now.toLocalTime();

        // 1. Friday after 9:30 PM (21:30)
        if (day == DayOfWeek.FRIDAY && !currTime.isBefore(LocalTime.of(21, 30))) {
            return true;
        }
        // 2. All of Saturday
        if (day == DayOfWeek.SATURDAY || day == DayOfWeek.SUNDAY) {
            return true;
        }

        // 3. Sunday before 10:30 PM (22:30)
        if (day == DayOfWeek.SUNDAY && currTime.isAfter(LocalTime.of(22, 30))) {
            return true;
        }

        return false;
    }
}
