package com.aula02.poo.Controller;

import com.aula02.poo.Model.Jogador;
import com.aula02.poo.Repositories.JogadorRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/jogador")
public class JogadorController {

    @Autowired
    private JogadorRepository jogadorRepository;


    @GetMapping
    public List<Jogador> getAll(){
        return jogadorRepository.findAll();
    }

    @GetMapping("/time/{time_id}")
    public List<Jogador> getAllByTime(@PathVariable Long time_id){
        return jogadorRepository.findByTime_id(time_id);
    }



}
