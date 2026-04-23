package com.amar.spring.controller;


import com.amar.spring.model.SuccesMessage;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.http.MediaType;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping(value = "/spring-api", produces = MediaType.APPLICATION_JSON_VALUE)
public class BasicController {

    private static final Logger log = LoggerFactory.getLogger(BasicController.class);

    @GetMapping("/health")
    public SuccesMessage healthCheck(){

        return new SuccesMessage("Health Check Successful");

    }
}
