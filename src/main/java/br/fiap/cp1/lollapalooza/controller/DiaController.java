package br.fiap.cp1.lollapalooza.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/dia")
public class DiaController {
    @GetMapping
    public String dia() {
        return "Sexta-feira, 20 de março - Sábado, 21 de março - Domingo, 22 de março";
    }

    @GetMapping("/headliner")
    public String headliner(){
        return "Sexta-feira (20/03), 21h30 às 23h: Sabrina Carpenter";
    }

}

