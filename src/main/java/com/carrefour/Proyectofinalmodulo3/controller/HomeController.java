package com.carrefour.Proyectofinalmodulo3.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class HomeController {

    @GetMapping({ "/"})
    public String index() {
        return "index";
    }

    @GetMapping( "/pantalla1")
    public String pantalla1() {
        return "pantalla1";
    }

    @GetMapping("/pantalla2")
    public String pantalla2() {
        return "pantalla2";
    }
}