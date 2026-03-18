package com.example.demo.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.model.PiqueteDTO;
import com.example.demo.service.PiqueteService;

@RestController
@RequestMapping("/piquetes")
@CrossOrigin(origins = "http://localhost:4200")
public class PiqueteController {
    private final PiqueteService piqueteService;

    PiqueteController(PiqueteService piquetService){
        this.piqueteService = piquetService;
    }

    @PostMapping
    public ResponseEntity<Void> criar(@RequestBody PiqueteDTO dto) {
        System.out.println(dto);

        piqueteService.addPiquete(dto);
        System.out.println(piqueteService.getPiquetes());

        return ResponseEntity.ok().build();
    }
}
