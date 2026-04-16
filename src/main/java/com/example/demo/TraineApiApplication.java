package com.example.demo;

import java.util.List;
import java.util.Scanner;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import com.example.demo.entities.Traine;
import com.example.demo.service.ITraineService;

@SpringBootApplication
public class TraineApiApplication implements CommandLineRunner {

  

    public static void main(String[] args) {
        SpringApplication.run(TraineApiApplication.class, args);
    }  
}
