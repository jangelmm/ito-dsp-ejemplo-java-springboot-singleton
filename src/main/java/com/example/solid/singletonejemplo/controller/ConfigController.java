package com.example.solid.singletonejemplo.controller;

import com.example.solid.singletonejemplo.config.AppConfig;
import com.example.solid.singletonejemplo.service.UserService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/config")
public class ConfigController {

    private final AppConfig appConfig;
    private final UserService userService;

    // Spring inyecta la MISMA instancia de AppConfig aquí
    public ConfigController(AppConfig appConfig, UserService userService) {
        System.out.println("****** ConfigController CONSTRUCTOR - Recibiendo AppConfig: " + appConfig.hashCode() + " ******");
        this.appConfig = appConfig;
        this.userService = userService;
    }

    @GetMapping("/info")
    public String getConfigInfo() {
        String controllerInfo = "ConfigController usando Max Conexiones: " + appConfig.getMaxConnections();
        String serviceInfo = userService.getUserConfigInfo();

        // Comprobaremos si ambas clases recibieron la misma instancia
        return controllerInfo + " | " + serviceInfo +
                " | HashCode de AppConfig en Controller: " + appConfig.hashCode();
    }
}