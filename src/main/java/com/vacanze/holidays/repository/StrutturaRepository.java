package com.vacanze.holidays.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.vacanze.holidays.entity.Struttura;

@Repository
public interface StrutturaRepository extends JpaRepository<Struttura, Integer> {
    //Dichiaro solo la firma dei metodi che voglio creare io, non presenti in Jpa
    List<Struttura>findByFascia(Integer fascia);
    //Utilizzo Optional (un contenitore) che potrà contenere un valore o essere vuoto, in questo caso conterrà Struttura.
    //Utilizzando Struttura e non controllando che il risultato sia diverso da null, si rischia di generare una NullPointerException quando tenti di utilizzare l'oggetto.
    //Optional mette a disposizione dei metodi per gestire questa situazione nel caso in cui l'oggetto sia assente.
    //PER UNO O PIÙ OGGETTI USO LIST
    Optional<Struttura> findByNome(String nome);
    //Non mi serve necessariamente un tipo di ritorno su delete, quindi metto void.
    void deleteByNome(String nome);
    boolean existsByNome(String nome);
}
