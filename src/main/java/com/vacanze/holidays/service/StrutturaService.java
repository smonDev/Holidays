package com.vacanze.holidays.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.vacanze.holidays.entity.Struttura;
import com.vacanze.holidays.repository.AppartamentoRepository;
import com.vacanze.holidays.repository.StrutturaRepository;

import jakarta.transaction.Transactional;

@Transactional // gestisce le transazioni con il db
@Service
public class StrutturaService {
    private final AppartamentoRepository appartamentoRepository;
    // Rispettiamo con private l'incapsulamento, il Repo deve essere accessibile
    // internamente al Service. final perché impedisce di riassegnare il riferimento
    // a un altro oggetto dopo la sua inizializzazione.
    private final StrutturaRepository strutturaRepository;

    // Dependency Injection: con l'implementazione di AppartamentoRepository il
    // Costruttore adesso può interrogare sia la tabella Struttura, sia la tabella
    // Appartamento.
    // Constructor
    public StrutturaService(StrutturaRepository strutturaRepository, AppartamentoRepository appartamentoRepository) {
        this.strutturaRepository = strutturaRepository;
        this.appartamentoRepository = appartamentoRepository;
    }

    public Struttura addStruttura(Struttura struttura) {
        // Ricevo un oggetto Struttura dal parametro
        // Verificare se esiste già una struttura con lo stesso nome. Se esiste, lancio
        // un'eccezione, altrimenti la salvo
        if (strutturaRepository.existsByNome(struttura.getNome())) {
            throw new IllegalArgumentException("Errore, esiste già una struttura con questo nome!");
        } else
            return strutturaRepository.save(struttura);
    }

    public List<Struttura> findAll() {
       return strutturaRepository.findAll();
    }
    
    // Per trovare tutte le strutture per fascia, ho già il metodo pronto nel
    // Repository, devo solo selezionare il tipo di ritorno e impostarlo come return
    public List<Struttura> findByFascia(Integer fascia) {
        return strutturaRepository.findByFascia(fascia);
    }

    // Nel metodo seguente, devo ricevere il nome della Struttura e la nuova fascia
    // che voglio assegnargli
    public Struttura updateFasciaByNome(Integer fascia, String nome) {
        // Cerco la struttura nel db attraverso il nome, se non esiste, lancio
        // l'eccezione, se lo trovo invece modifico la fascia legata a quel nome
        Struttura strutturaDaModificare = strutturaRepository.findByNome(nome)
                .orElseThrow(() -> new IllegalArgumentException("Struttura non trovata!"));
        // Se almeno una di queste condizioni è vera lancio l'eccezione
        if (fascia == null || fascia < 1 || fascia > 5)
            throw new IllegalArgumentException(
                    "Errore, il valore non può essere null e deve essere compreso tra 1 e 5");
        // L'else non è obbligatorio perché il throw interrompe l'esecuzione se si
        // verifica.
        else {
            // Passo la nuova fascia all'oggetto da modificare
            strutturaDaModificare.setFascia(fascia);
            // Passo l'oggetto modificato al Repository e restituisco il risultato del
            // salvataggio.
            return strutturaRepository.save(strutturaDaModificare);
        }
    }

    // Qui ci torna utile @Transactional perché date le diverse operazioni da fare
    // nel db in questo metodo, con transactional le operazioni vengono realmente eseguite, ma fanno parte di un'unica transazione.
    // Se si verifica una RuntimeException, si verifica il ROLLBACK, tornando alla condizione precedente, senza salvare/modificare alcun dato.
    // Se tutto va a buon fine le modifiche vengono confermate con COMMIT.
    public void deleteByNome(String nome) {
        // Primo APPROCCIO, findByNome e OrElseThrow. La logica dovrà essere la
        // seguente:
        // Ricevo il nome della struttura da eliminare, recuperarla dal db, lanciare
        // un'eccezione se la struttura non esiste.
        Struttura strutturaDaEliminare = strutturaRepository.findByNome(nome).orElseThrow(
                () -> new IllegalArgumentException("Errore, struttura con nome: " + nome + " non trovata!"));
        // Verificare se esistono appartamenti associati alla Struttura
        // Se nel db (richiamato dal Repository) sono presenti uno o più appartamenti
        // nella struttura che voglio eliminare
        if (appartamentoRepository.existsByStruttura(strutturaDaEliminare)) {
            // Lancio l'eccezione
            throw new IllegalArgumentException(
                    "Errore, esistono appartamenti associati a questa Struttura. Non è possibile eliminare l'intera struttura.");
        }
        // Altrimenti
        strutturaRepository.delete(strutturaDaEliminare);
    }
    // Secondo APPROCCIO, existsByNome. CI TORNA UTILE SE NON VOGLIAMO INSERIRE UN
    // ULTERIORE CONTROLLO SU POSSIBILI APPARTAMENTI ASSOCIATI ALLA STRUTTURA. NEL
    // CASO VOLESSIMO FARE QUESTO CONTROLLO
    // FACCIAMO RIFERIMENTO AL PRIMO APPROCCIO, PERCHÉ CONTIENE IL METODO
    // .FINDBYNOME, CHE RECUPERA UN OGGETTO, NON UN BOOLEANO COME EXISTSBYNOME.
    /*
     * if(!strutturaRepository.existsByNome(nome)) {
     * throw new
     * IllegalArgumentException("Attenzione, non esiste alcuna struttura con questo nome!"
     * );
     * }
     * strutturaRepository.deleteByNome(nome);
     */
}
