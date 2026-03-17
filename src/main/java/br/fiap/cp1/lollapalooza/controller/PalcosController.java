package br.fiap.cp1.lollapalooza.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping
public class PalcosController {
    @GetMapping("/palcos")
    public String palcos(){
        return "Palco Budweiser --- Palco Samsung Galaxy --- Perrys by Fiat --- Palco Flying Fish";
    }
}
