package com.reche.milagre.services;

import com.reche.milagre.models.MilagreModel;
import com.reche.milagre.repositories.MilagreRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping(path = "/milagre")
public class MilagreService {

    @Autowired
    private MilagreRepository milagreRepository;

    //GET
    @GetMapping
    public List<MilagreModel> milagreModelList(){
        return milagreRepository.findAll();
    }
    //POST
    @PostMapping
    public MilagreModel Criar(MilagreModel milagreModel){
        return milagreRepository.save(milagreModel);
    }
    //DELETE
    @DeleteMapping("/{id}")
    public void deletar(Long id){
        milagreRepository.deleteById(id);
    }
    //PUT
    @PutMapping("/{id)")
    public MilagreModel atualizar(Long id, MilagreModel milagreModel){
        MilagreModel newMilagre = milagreRepository.findById(id).get();
        newMilagre.getNome(milagreModel.getNome());
        return milagreRepository.save(newMilagre);
    }
}
