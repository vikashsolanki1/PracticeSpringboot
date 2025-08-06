package com.practice.demo.Controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import static org.springframework.boot.autoconfigure.liquibase.LiquibaseProperties.UiService.LOGGER;

@RestController

public class SimpleApi {
    @RequestMapping(value="/cald",method = RequestMethod.GET) // OR GetMapping("/cald")
    public String Textmsg(){
        return "Simple API Called";
    }


}
