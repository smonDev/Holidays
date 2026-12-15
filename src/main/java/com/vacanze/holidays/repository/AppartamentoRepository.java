package com.vacanze.holidays.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.vacanze.holidays.entity.Appartamento;
import com.vacanze.holidays.entity.Struttura;

@Repository
public interface AppartamentoRepository extends JpaRepository<Appartamento, Integer> {
    //Dichiaro altri metodi da poter utilizzare non presenti in Jpa
     boolean existsByStruttura(Struttura struttura);
}
