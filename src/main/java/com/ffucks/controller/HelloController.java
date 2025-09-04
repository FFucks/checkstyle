package com.ffucks.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HelloController {

    @GetMapping("/hello")
    public String hello() {return "Olá, Checkstyle! Este texto está em uma linha propositalmente muito muito muito longa para estourar o limite de 120 colunas e provocar falha no build."; }
}
