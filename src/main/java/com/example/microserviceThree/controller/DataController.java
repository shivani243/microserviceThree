package com.example.microserviceThree.controller;

import com.example.microserviceThree.service.DataService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.*;

@RestController
@RequestMapping("/ms3")
public class DataController {
    private final DataService dataService;

    public DataController(DataService dataService) {
        this.dataService = dataService;
    }

    @GetMapping("/from-ms2")
    public List<String> getDataFromMS2() {
        return dataService.fetchData();
    }
}

