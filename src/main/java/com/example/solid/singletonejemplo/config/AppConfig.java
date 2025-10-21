package com.example.solid.singletonejemplo.config;

import org.springframework.stereotype.Component;
import jakarta.annotation.PostConstruct;

@Component // ¡Esta anotación le dice a Spring que gestione esta clase como un bean Singleton!
public class AppConfig {

    private String databaseUrl;
    private int maxConnections;

    public AppConfig() {
        System.out.println("****** AppConfig CONSTRUCTOR LLAMADO ******");
        // Simula la carga de configuración
        this.databaseUrl = "jdbc:h2:mem:testdb";
        this.maxConnections = 10;
    }

    @PostConstruct // Se ejecuta después de que el constructor termina
    public void init() {
        System.out.println("****** AppConfig INICIALIZADO (@PostConstruct) ******");
        System.out.println("Configuración cargada: DB URL=" + databaseUrl + ", Max Conexiones=" + maxConnections);
    }

    // Getters
    public String getDatabaseUrl() { return databaseUrl; }
    public int getMaxConnections() { return maxConnections; }
}
