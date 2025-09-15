package com.aula02.poo.Repositories;

import com.aula02.poo.Model.Time;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface TimeRepository extends JpaRepository<Time,Long> {
    List<Time> findByCidade(String cidade);
}
