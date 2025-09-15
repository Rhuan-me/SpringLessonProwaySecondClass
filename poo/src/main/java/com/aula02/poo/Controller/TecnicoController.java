package com.aula02.poo.Controller;

import com.aula02.poo.Model.Tecnico;
import com.aula02.poo.Repositories.JogadorRepository;
import com.aula02.poo.Repositories.TecnicoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/tecnico")
public class TecnicoController {
    @Autowired
    private TecnicoRepository tecnicoRepository;

    @GetMapping
    public List<Tecnico> getAll() {
        return tecnicoRepository.findAll();
    }

    @PostMapping
    public Tecnico save(@RequestBody Tecnico tecnico){
        return tecnicoRepository.save(tecnico);
    }
}
