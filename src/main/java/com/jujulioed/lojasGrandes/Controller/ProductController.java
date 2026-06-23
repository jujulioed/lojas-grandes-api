package com.jujulioed.lojasGrandes.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;


@RestController
public class ProductController {

    @GetMapping("path")
    public String getProduct(@RequestParam String param) {
        return new String();
    }
    
}
