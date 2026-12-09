package com.ntunghoi.bdd;

import org.springframework.boot.test.context.SpringBootTest;

import com.ntunghoi.demo.DemoApplication;

import io.cucumber.spring.CucumberContextConfiguration;

@CucumberContextConfiguration
@SpringBootTest(classes = DemoApplication.class)
public class CucumberSpringConfiguration {

}
