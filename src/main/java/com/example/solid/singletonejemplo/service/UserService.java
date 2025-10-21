package com.example.solid.singletonejemplo.service;

import com.example.solid.singletonejemplo.config.AppConfig;
import org.springframework.stereotype.Service;

@Service
public class UserService {

    private final AppConfig appConfig;

    // Spring inyecta la ÚNICA instancia de AppConfig aquí
    public UserService(AppConfig appConfig) {
        System.out.println("****** UserService CONSTRUCTOR - Recibiendo AppConfig: " + appConfig.hashCode() + " ******");
        this.appConfig = appConfig;
    }

    public String getUserConfigInfo() {
        return "UserService usando DB URL: " + appConfig.getDatabaseUrl();
    }
}