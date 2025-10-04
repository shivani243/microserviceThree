package com.example.microserviceThree.service;

import com.example.microserviceThree.Feign.Microservice2Client;
import org.springframework.stereotype.Service;

import java.util.*;

@Service
public class DataService {
    private final Microservice2Client client;

    public DataService(Microservice2Client client) {
        this.client = client;
    }

    public List<String> fetchData() {
        return client.getAllMessages();
    }
}

