package com.vacanze.holidays.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.vacanze.holidays.entity.Struttura;
import com.vacanze.holidays.service.StrutturaService;

import jakarta.validation.Valid;


@RestController
@RequestMapping("/strutture")
public class StrutturaController {

    // Dependency Injection \/
    private final StrutturaService strutturaService;

    // Constructor
    public StrutturaController(StrutturaService strutturaService) {
        this.strutturaService = strutturaService;
    }

    @PostMapping("/add")
    // ResponseEntity è una classe già fornita da Spring, restituisce status HTTP,
    // body della risposta (JSON)
    // Con @Valid deve essere sottoposto alle Validations applicate sui suoi
    // attributi
    // Con @RequestBody l'oggetto json proviente dal body della richiesta HTTP lo
    // converte in oggetto Java
    public ResponseEntity<Struttura> addStruttura(@Valid @RequestBody Struttura struttura) {
        Struttura strutturaSalvata = strutturaService.addStruttura(struttura);
        return ResponseEntity.status(HttpStatus.CREATED).body(strutturaSalvata);
    }

    @GetMapping("/all")
    public ResponseEntity<List<Struttura>> getAllStrutture() {
        List<Struttura> listaStrutture = strutturaService.findAll();
        return ResponseEntity.status(HttpStatus.OK).body(listaStrutture);
    }
     
    @GetMapping("/fascia/{fascia}")
    // Quando si ha un parametro nell'endpoint e quindi anche nella URL, è
    // importante ricordare di inserire @PathVariable con il rispettivo tipo
    // dell'attributo
    // In questo modo viene recuperato il valore nella URL e assegnato al parametro
    // del metodo.
    public ResponseEntity<List<Struttura>> getByFascia(@PathVariable Integer fascia) {
        // Richiamo il Service e conservo il risultato e lo assegno a una variabile. Poi
        // restituisco la risposta
        List<Struttura> struttureTrovate = strutturaService.findByFascia(fascia);
        return ResponseEntity.status(HttpStatus.OK).body(struttureTrovate);
    }

    // Utilizzo PatchMapping perché a differenza di PUT che modifica interamente una
    // risorsa, PATCH la modifica parzialmente.
    // Nell'endpoint, considerando che dovrò modificare solo la fascia, ma mi serve
    // il nome per trovare l'oggetto, inserisco entrambi i parametri dell'oggetto
    // Struttura
    @PatchMapping("/update/fasciabynome/{nome}/{fascia}")
    public ResponseEntity<Struttura> updateFasciaByNome(@PathVariable Integer fascia, @PathVariable String nome) {
        Struttura strutturaModificata = strutturaService.updateFasciaByNome(fascia, nome);
        return ResponseEntity.status(HttpStatus.OK).body(strutturaModificata);
    }

    @DeleteMapping("/delete/nome/{nome}")
    //In questo caso, per ricevere lo status HTTP non posso inserire void come tipo di ritorno (anche se nel Service è dichiarato così).
    //Avendo bisogno di ResponseEntity, per il void posso inserisco il tipo Void con la "V" maiuscola, messo a disposizione da Java. Ovviamente, vista la presenza di ResponseEntity, Void andrà tra parentesi acute <>
    public ResponseEntity<Void> deleteStrutturaByNome(@PathVariable String nome) {
        strutturaService.deleteByNome(nome);
        //.build() completa la costruzione della risposta senza body. 
        return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
    }
}