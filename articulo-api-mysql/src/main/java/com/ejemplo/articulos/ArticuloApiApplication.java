/**************************************************************/
/*
TALENTO TECH 
Curso BACKEND JAVA
Comisión 26223
Tutora: Valentina Lembo
Profesora: Gisele Milagros González
Alumno : Raul Cristian Bruña
-----------------------------------------------------------------
TRABAJO FINAL INTEGRADOR
------------------------

Aplicación backend de gestión de artículos mediante API REST
empleando JAVA, Spring Boot y base de datos relacional MySQL.

*****************************************************************/
package com.ejemplo.articulos;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

// Marca esta clase como el punto de entrada de Spring Boot
@SpringBootApplication
public class ArticuloApiApplication {
    public static void main(String[] args) {
        // Lanza la aplicación
        SpringApplication.run(ArticuloApiApplication.class, args);
    }
}
