package com.vacanze.holidays.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;

@Entity
public class Struttura {

    //Attributes
    //La strategia GenerationType.IDENTITY delega al database la generazione automatica della chiave primaria, tramite auto-incremento, è fondamentale invece dichiarare l'identificativo dell'entità attraverso @Id.
    @Id
    @GeneratedValue (strategy = GenerationType.IDENTITY)
    private Integer id;
    //La colonna unique = true attiva l'univocità dell'attributo. Ciò significa che non devono esserci due strutture con lo stesso nome, neanche se l'Id è diverso.
    @Column (unique = true)
    private String nome;
    private String localita;
    private String tipo;
    //Devo impostare dei valori limiti, e non può essere null. Lo faccio così. Ovviamente, devo aggiungere la dipendenza delle Bean Validations. 
    @NotNull
    @Min (value = 1)
    @Max (value = 5)
    private Integer fascia;
    private String servizi;

    //Empty Constructor
    public Struttura() {

    }

    //Constructor
    public Struttura(Integer id, String nome, String localita, String tipo, Integer fascia, String servizi) {
        this.id = id;
        this.nome = nome;
        this.localita = localita;
        this.tipo = tipo;
        this.fascia = fascia;
        this.servizi = servizi;
    }

    //Getters & Setters
    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getLocalita() {
        return localita;
    }

    public void setLocalita(String localita) {
        this.localita = localita;
    }

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    public Integer getFascia() {
        return fascia;
    }

    public void setFascia(Integer fascia) {
        this.fascia = fascia;
    }

    public String getServizi() {
        return servizi;
    }

    public void setServizi(String servizi) {
        this.servizi = servizi;
    }

}
