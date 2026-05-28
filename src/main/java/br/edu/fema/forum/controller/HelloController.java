package br.edu.fema.forum.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;

/**
 * Controller responsável pelo primeiro endpoint da aplicação.
 *
 * Nesta etapa da apostila, ele serve apenas para testar se o Spring Boot
 * está rodando corretamente no navegador.
 */
@Controller
public class HelloController {

    /**
     * Endpoint principal da aplicação.
     *
     * Quando o usuário acessar http://localhost:8080/,
     * este método será executado e retornará um texto simples.
     */
    @RequestMapping("/")
    @ResponseBody
    public String hello() {
        return "Hello World Fema!";
    }
}