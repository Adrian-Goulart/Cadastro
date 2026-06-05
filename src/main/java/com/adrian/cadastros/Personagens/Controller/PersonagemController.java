package com.adrian.cadastros.Personagens.Controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping
public class PersonagemController {

    @GetMapping("/boasvindas")
    public String boasVindas() {
        return "Bem vindo meu friendo";
    }
}
