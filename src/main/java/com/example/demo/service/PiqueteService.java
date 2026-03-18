package com.example.demo.service;


import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

import com.example.demo.model.PiqueteDTO;

@Service
public class PiqueteService {
    private List<PiqueteDTO> piquetes = new ArrayList<>();

    public void addPiquete(PiqueteDTO piqueteDTO){
        piquetes.add(piqueteDTO);
    }

    public List<PiqueteDTO> getPiquetes(){
        return piquetes;
    }

    public PiqueteDTO getPiquete(int index){
        if (piquetes.size() < 1) return null;
        if (piquetes.size() < index) return null;

        return piquetes.get(index);
    }
}
