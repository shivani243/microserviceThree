package com.example.microserviceThree.Feign;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.*;

@FeignClient(name = "ms2", url = "http://localhost:8087")
public interface Microservice2Client {
    @GetMapping("/data")
    List<String> getAllMessages();
}

