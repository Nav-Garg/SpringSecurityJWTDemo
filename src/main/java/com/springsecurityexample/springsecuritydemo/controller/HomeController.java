package com.springsecurityexample.springsecuritydemo.controller;

import java.util.logging.Logger;

import lombok.extern.slf4j.Slf4j;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@Slf4j
@RestController
public class HomeController {

//    Logger logger = (Logger) LoggerFactory.getLogger(HomeController.class);

    @RequestMapping("/demo")
    public String test() {
        log.info("start api");
        return "Hello Spring Security Demo";
    }


}
