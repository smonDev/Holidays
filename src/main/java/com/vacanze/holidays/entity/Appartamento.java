package com.vacanze.holidays.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.validation.constraints.NotNull;

@Entity
public class Appartamento {

    //Attributes
    @Id
    @GeneratedValue (strategy = GenerationType.IDENTITY)
    private Integer id;
    @Column (unique = true, nullable = false)
    //Vincolo di Bean Validation. Posso utilizzare avendo già @Column - @Column (nullable = false) che mi esclude la possibilità che il valore sia null. 
    private Integer numero;
    private Integer piano;
    private String tipo;
    private double metri;
    private double prezzo;
    private String servizi;
    //Questo sarà il nuovo attributo della fk che fa riferimento alla tabella Struttura
    @ManyToOne
    @NotNull
    //JoinColumn serve a Hibernate per identificare la colonna che andrà visualizzata e dovrà comparire nel db, anche se l'attributo ha un altro nome. 
    @JoinColumn (name = "fk_struttura")
    private Struttura struttura;

    //Empty Constructor 
    public Appartamento() {

    }

    //Constructor
    public Appartamento(Integer id, Integer numero, Integer piano, String tipo, double metri, double prezzo,
            String servizi, Struttura struttura) {
        this.id = id;
        this.numero = numero;
        this.piano = piano;
        this.tipo = tipo;
        this.metri = metri;
        this.prezzo = prezzo;
        this.servizi = servizi;
        this.struttura = struttura;
    }

    //Get & Set
    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public Integer getNumero() {
        return numero;
    }

    public void setNumero(Integer numero) {
        this.numero = numero;
    }

    public Struttura getStruttura() {
        return struttura;
    }

    public void setStruttura(Struttura struttura) {
        this.struttura = struttura;
    }

    public Integer getPiano() {
        return piano;
    }

    public void setPiano(Integer piano) {
        this.piano = piano;
    }

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    public double getMetri() {
        return metri;
    }

    public void setMetri(double metri) {
        this.metri = metri;
    }

    public double getPrezzo() {
        return prezzo;
    }

    public void setPrezzo(double prezzo) {
        this.prezzo = prezzo;
    }

    public String getServizi() {
        return servizi;
    }

    public void setServizi(String servizi) {
        this.servizi = servizi;
    }

}
