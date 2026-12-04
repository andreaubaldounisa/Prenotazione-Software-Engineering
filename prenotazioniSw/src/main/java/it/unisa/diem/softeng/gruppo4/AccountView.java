package it.unisa.diem.softeng.gruppo4;

import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.VBox;

/**
 * @brief Scena «Il mio account»: dati dell'utente e, solo per l'amministratore, gestione degli account.
 *
 * Contiene solo controlli grafici; li collega AccountController.
 */
public class AccountView {

    // dati dell'utente connesso
    private final BorderPane root;
    private final Label lblNomeUtente;
    private final Label lblRuolo;
    private final Button btnEsci;

    // pannello dell'amministratore
    private final VBox boxAmministrazione;
    private final TableView<Account> tvAccount;
    private final TableColumn<Account, String> colNomeUtente;
    private final TableColumn<Account, Ruolo> colRuolo;
    private final PasswordField pfNuovaPassword;
    private final Button btnRipristinaPassword;
    private final Button btnRimuoviAccount;

    public AccountView() {
        root = new BorderPane();
        lblNomeUtente = new Label();
        lblRuolo = new Label();
        btnEsci = new Button("Esci");

        boxAmministrazione = new VBox(8);
        tvAccount = new TableView<>();
        colNomeUtente = new TableColumn<>("Nome utente");
        colRuolo = new TableColumn<>("Ruolo");
        pfNuovaPassword = new PasswordField();
        pfNuovaPassword.setPromptText("Nuova password");
        btnRipristinaPassword = new Button("Ripristina password");
        btnRimuoviAccount = new Button("Rimuovi account");

        layout();
    }

    // dispone i controlli nella scena
    private void layout() {
        tvAccount.getColumns().add(colNomeUtente);
        tvAccount.getColumns().add(colRuolo);
        boxAmministrazione.getChildren().addAll(tvAccount, pfNuovaPassword,
                btnRipristinaPassword, btnRimuoviAccount);
        root.setTop(new VBox(8, lblNomeUtente, lblRuolo, btnEsci));
        root.setCenter(boxAmministrazione);
    }

    /** @return il nodo radice, da inserire nella finestra (Main) */
    public BorderPane getRoot() {
        return root;
    }

    public Label getLblNomeUtente() {
        return lblNomeUtente;
    }

    public Label getLblRuolo() {
        return lblRuolo;
    }

    public Button getBtnEsci() {
        return btnEsci;
    }

    public VBox getBoxAmministrazione() {
        return boxAmministrazione;
    }

    public TableView<Account> getTvAccount() {
        return tvAccount;
    }

    public TableColumn<Account, String> getColNomeUtente() {
        return colNomeUtente;
    }

    public TableColumn<Account, Ruolo> getColRuolo() {
        return colRuolo;
    }

    public PasswordField getPfNuovaPassword() {
        return pfNuovaPassword;
    }

    public Button getBtnRipristinaPassword() {
        return btnRipristinaPassword;
    }

    public Button getBtnRimuoviAccount() {
        return btnRimuoviAccount;
    }

    /** @brief Svuota il campo della nuova password dopo il ripristino. */
    public void pulisciNuovaPassword() {
        pfNuovaPassword.clear();
    }
}
