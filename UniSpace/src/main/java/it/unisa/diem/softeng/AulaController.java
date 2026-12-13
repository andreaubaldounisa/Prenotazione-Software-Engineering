package it.unisa.diem.softeng;

import it.unisa.diem.softeng.Eccezioni.ArchivioException;
import it.unisa.diem.softeng.Eccezioni.ValidazioneException;
import it.unisa.diem.softeng.Esterno.ArchivioAule;
import it.unisa.diem.softeng.Esterno.Aula;
import java.time.LocalTime;
import java.time.format.DateTimeParseException;
import java.util.List;
import javafx.collections.FXCollections;

/**
 * @brief Collega AulaView ad ArchivioAule (IF-1.1 - IF-1.6).
 * @author Andrea Ubaldo Buscetto.
 */
public class AulaController {

    private static final String MESSAGGIO_GENERICO = "Operazione non riuscita. Riprova.";

    private final AulaView view;
    private final ArchivioAule model;

    /**
     * @pre view != null && model != null
     */
    public AulaController(AulaView view, ArchivioAule model) {
        if (view == null || model == null) {
            throw new IllegalArgumentException("Gli argomenti sono obbligatori.");
        }
        this.view = view;
        this.model = model;
        bindings();
        setBehaviours();
    }

    private void bindings() {
        mostra(model.getTutteLeAule());
        view.btEliminaSetDisableProperty(view.getTabellaSelectedItemProperty().isNull());
        view.getTabellaSelectedItemProperty().addListener((o, prima, aula) -> {
            if (aula != null) {
                compila(aula.getCodice(), aula.getNome(), aula.getEdificio(),
                        String.valueOf(aula.getPiano()), String.valueOf(aula.getCapienza()));
            }
        });
    }

    private void setBehaviours() {
        view.btNuovaSetOnAction(e -> onNuova());
        view.btSalvaSetOnAction(e -> onSalva());
        view.btEliminaSetOnAction(e -> onElimina());
        view.btCercaSetOnAction(e -> onCerca());
        view.btMostraTutteSetOnAction(e -> mostra(model.getTutteLeAule()));
        view.btDisponibiliSetOnAction(e -> onDisponibili());
    }

    private void onNuova() {
        view.deseleziona();
        compila("", "", "", "", "");
    }

    private void onSalva() {
        Aula selezionata = view.getAulaSelezionata();
        try {
            Aula aula = new Aula(view.getTfCodiceTextProperty().get(), view.getTfNomeTextProperty().get(),
                    view.getTfEdificioTextProperty().get(),
                    Integer.parseInt(view.getTfPianoTextProperty().get().trim()),
                    Integer.parseInt(view.getTfCapienzaTextProperty().get().trim()));
            if (selezionata == null) {
                model.aggiungiAula(aula);
            } else {
                model.modificaAula(selezionata.getCodice(), aula);
            }
            onNuova();
            mostra(model.getTutteLeAule());
            Dialoghi.mostraInfo("Aula salvata");
        } catch (NumberFormatException e) {
            Dialoghi.mostraErrore("Piano e capienza devono essere numeri interi.");
        } catch (ValidazioneException | ArchivioException e) {
            Dialoghi.mostraErrore(e.getMessage());
        } catch (RuntimeException e) {
            Dialoghi.mostraErrore(MESSAGGIO_GENERICO);
        }
    }

    private void onElimina() {
        Aula selezionata = view.getAulaSelezionata();
        if (selezionata == null || !Dialoghi.chiediConferma("Eliminare l'aula " + selezionata
                + "? Saranno eliminate anche le sue prenotazioni passate.")) {
            return;
        }
        try {
            model.rimuoviAula(selezionata.getCodice());
            onNuova();
            mostra(model.getTutteLeAule());
            Dialoghi.mostraInfo("Aula eliminata");
        } catch (ValidazioneException | ArchivioException e) {
            Dialoghi.mostraErrore(e.getMessage());
        } catch (RuntimeException e) {
            Dialoghi.mostraErrore(MESSAGGIO_GENERICO);
        }
    }

    private void onCerca() {
        try {
            mostra(model.cercaAule(view.getCbCriterioValueProperty().get(), view.getTfValoreTextProperty().get()));
        } catch (ValidazioneException e) {
            Dialoghi.mostraErrore(e.getMessage());
        }
    }

    private void onDisponibili() {
        try {
            mostra(model.cercaAuleDisponibili(view.getDpDataValueProperty().get(),
                    LocalTime.parse(view.getTfOraInizioTextProperty().get().trim()),
                    LocalTime.parse(view.getTfOraFineTextProperty().get().trim())));
        } catch (DateTimeParseException e) {
            Dialoghi.mostraErrore("Le ore vanno scritte nel formato hh:mm.");
        } catch (ValidazioneException e) {
            Dialoghi.mostraErrore(e.getMessage());
        }
    }

    // copia la lista: la tabella si aggiorna anche se cambiano solo i campi di un'aula
    private void mostra(List<Aula> aule) {
        view.setAule(FXCollections.observableArrayList(aule));
    }

    private void compila(String codice, String nome, String edificio, String piano, String capienza) {
        view.getTfCodiceTextProperty().set(codice);
        view.getTfNomeTextProperty().set(nome);
        view.getTfEdificioTextProperty().set(edificio);
        view.getTfPianoTextProperty().set(piano);
        view.getTfCapienzaTextProperty().set(capienza);
    }
}
