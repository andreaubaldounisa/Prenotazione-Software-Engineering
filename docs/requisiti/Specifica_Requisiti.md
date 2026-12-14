# Documento di Specifica dei Requisiti

<p align="center">
  <img src="img/logo.jpg" alt="UniSpace Logo" width="190" style="border-radius: 24px;" />
</p>
<h1 align="center">UniSpace</h1>
<h3 align="center">Sistema di Gestione e Prenotazione Aule Universitarie</h3>
<p align="center">
  <b>Documento di Specifica dei Requisiti Software (SRS)</b><br>
  <i>Corso di Ingegneria del Software — A.A. 2026/2027</i><br>
  Università degli Studi di Salerno — Dipartimento di Ingegneria dell'Informazione ed Elettrica e Matematica Applicata (DIEM)
</p>

<br>
<p align="center">
  <img src="https://img.shields.io/badge/Stato-Definitivo-green" />
  <img src="https://img.shields.io/badge/Gruppo-04-green" />
  <img src="https://img.shields.io/badge/Target-Java_8_/_JavaFX-orange" />
</p>
<br>


### Informazioni sul documento

| Proprietà | Dettaglio |
|:---|:---|
| **Titolo Progetto** | UniSpace — Sistema di Gestione e Prenotazione Aule Universitarie |
| **Committente** | Dipartimento Universitario (DIEM) |
| **Gruppo di Lavoro** | Gruppo 4 |
| **Data di Riferimento** | 30 Novembre 2026 |
| **Stato Specifica** | Definitivo|
| **Base Documentale** | Documentazione PDF di descrizione del progetto |


---

## Sommario rapido

1. [Descrizione dell’applicazione](#1-descrizione-dellapplicazione)
2. [Requisiti funzionali](#2-requisiti-funzionali)
3. [Requisiti non funzionali e vincoli](#3-requisiti-non-funzionali-e-vincoli)
4. [Casi d’uso — descrizione testuale](#4-casi-duso--descrizione-testuale)
5. [Tracciabilità](#5-tracciabilità)
6. [Appendice A – Mock-up dell’interfaccia utente](#appendice-a--mock-up-dellinterfaccia-utente)

---

## 1. Descrizione dell’applicazione

[↩ Torna al sommario](#sommario-rapido)

### Scopo e obiettivo

L’applicazione UniSpace permette alla segreteria di un dipartimento universitario la gestione degli spazi didattici tramite prenotazioni. Ogni prenotazione è formulata su richiesta di un docente ed è legata a un'aula. UniSpace permette, mediante interfaccia grafica, la gestione delle prenotazioni, delle aule e dei docenti. In particolare:
- **Aule:**
    - **Inserimento delle aule:** il sistema consente la registrazione di un'aula.
    - **Modifica di un'aula:** il sistema consente, data un'aula, l'aggiornamento di alcuni suoi parametri.
    - **Cancellazione di un'aula:** il sistema consente, data un'aula, la sua rimozione dal sistema.
    - **Visualizzazione delle aule:** il sistema consente la visualizzazione di un riepilogo delle aule registrate nel sistema.
    - **Ricerca di un'aula:** il sistema consente la ricerca di un'aula per nome, codice, capienza minima e per disponibilità in una data fascia oraria.
    
- **Docenti:**
    - **Inserimento dei docenti:** il sistema consente la registrazione di un docente.
    - **Modifica di un docente:** il sistema consente, dato un docente, l'aggiornamento di alcuni suoi parametri.
    - **Cancellazione di un docente:** il sistema consente, dato un docente, la sua rimozione dal sistema.
    - **Visualizzazione dei docenti:** il sistema consente la visualizzazione di un riepilogo dei docenti registrati nel sistema. Tale riepilogo può essere ordinato per cognome o nome.
    - **Ricerca di un docente:** il sistema consente la ricerca di un docente per cognome e codice identificativo (e-mail istituzionale). 

- **Prenotazioni:**
    - **Inserimento delle prenotazioni:** il sistema consente l'inserimento di una prenotazione singola o con cadenza settimanale. Una prenotazione con cadenza settimanale si ripete nello stesso giorno della settimana (es. `Lunedì`, `Martedì`,...) della prima occorrenza fino ad una data di termine.
    - **Modifica delle prenotazioni:** il sistema consente, data una prenotazione, la modifica di alcuni suoi parametri. Per una prenotazione ricorrente le modifiche si applicano solo alle occorrenze future.
    - **Cancellazione delle prenotazioni:** il sistema consente la disdetta delle prenotazioni. Se la prenotazione è ricorrente è possibile specificare la cancellazione di una sua occorrenza o di quelle future.
    - **Visualizzazione delle prenotazioni con filtri:** il sistema consente la visualizzazione di un riepilogo delle prenotazioni registrate nel sistema. Tale riepilogo è ordinato per data e ora. Consente, inoltre, l'applicazione di filtri per aula prenotata e per docente richiedente.

- **Account:**
  - **Accesso:** il sistema, per poter usare le sue funzionalità, consente l'autenticazione degli utenti.
  - **Registrazione:** il sistema consente la registrazione di un account. Il primo account registrato riveste il ruolo di *Segretario amministratore*.
  - **Rimozione account:** il sistema consente la cancellazione di un account precedentemente registrato in archivio.
  - **Visualizzazione account:** il sistema consente la visualizzazione degli account registrati nel sistema.
  - **Ripristino account:** il sistema consente il ripristino della password di un account *Segretario*.
  - **Disconnessione account:** il sistema consente la disconnessione (log-out) di un account attualmente autenticato.

- **Configurazione:**
  - **Inserimento del periodo delle attività accademiche:** il sistema consente l'impostazione del periodo nel quale sarà possibile effettuare prenotazioni.
  - **Configurazione dominio e-mail istituzionale:** il sistema consente la specificazione del dominio da usare per le e-mail istituzionali.

### Criterio di redazione dei requisiti

I requisiti sono stati affinati a partire dalla documentazione fornita. Sono stati redatti secondo i criteri di atomicità, completezza, coerenza, univocità e verificabilità.

Le funzionalità individuali sono specificate con un template di linguaggio naturale strutturato; le altre categorie sono riportate in tabelle compatte. Ogni requisito dispone di identificatore, categoria, priorità (intesa come *business value*) e fonte.

| Prefisso | Categoria | Natura | Uso nel documento |
|---|---|---|---|
| BF | Business Flow (scenari) | Funzionale | Processi (composti da una sequenza di attività) che portano a un obiettivo dell’utente/azienda; aggregano più funzionalità individuali. |
| IF | Individual Functionality (funzionalità individuali) | Funzionale | Singoli servizi (funzioni o azioni) che il sistema deve offrire. |
| DF | Data & Format (dati e formato dei dati) | Funzionale | Dati acquisiti, memorizzati, elaborati o prodotti dal sistema e relativi formati. |
| UI | User Interface (interfaccia utente) | Funzionale | Richieste sul metodo di interfacciamento tra l'utente ed il sistema (GUI, usabilità). |
| IS | System Interfaces (interfacce con altri sistemi) | Funzionale | Integrazioni e scambi con sistemi esterni. |
| NFC | Non-Functional Constraints (vincoli non funzionali) | Non funzionale | Vincoli che qualificano i requisiti funzionali o il progetto nel suo complesso: prestazioni, affidabilità, disponibilità, capacità, sicurezza, piattaforma e tecnologie, scadenze, ecc. |

### Priorità

- **MUST**: requisito necessario; la sua assenza compromette l’utilizzabilità del sistema o un’esigenza essenziale espressa dal cliente.
- **SHOULD**: requisito importante ma rinviabile a successive iterazioni o versioni del sistema.
- **NICE TO HAVE**: requisito non necessario (e pertanto rinviabile a successive versioni del sistema) ai fini dell'utilizzabilità del sistema ma che il cliente apprezzerebbe.

### Attori e stakeholder

| Attore / stakeholder | Tipo | Ruolo |
|---|---|---|
| Segretario | Attore primario | Utente della segreteria didattica che, dopo l'autenticazione, gestisce le anagrafiche di aule, docenti e prenotazioni (inserimento, modifica, cancellazione, visualizzazione e ricerca) e il periodo delle attività accademiche.|
| Segretario Amministratore | Attore primario (specializzazione del Segretario) | Segretario con privilegi aggiuntivi: è responsabile della gestione (inserimento, rimozione, visualizzazione e ripristino della password) degli account dei segretari. |
| Mail Server | Attore secondario («sistema») | Sistema di posta elettronica esterno che recapita al docente la ricevuta di inserimento, modifica o cancellazione di una prenotazione. |
| Docente | Stakeholder (non attore) | Responsabile delle prenotazioni; non accede all'applicazione, ma riceve le ricevute via e-mail. |
| Dipartimento universitario | Stakeholder (committente) | Ente per il quale il sistema è realizzato; i suoi spazi didattici, i suoi docenti e le sue aule popolano l'archivio gestito. |

### Ambito, glossario e assunzioni

Il sistema gestisce l'archivio di **un singolo dipartimento universitario**: tutte le aule, i docenti e le prenotazioni registrate appartengono allo stesso dipartimento, pertanto le entità non prevedono un attributo «dipartimento».

L'applicazione è **standalone**: è installata su un'unica postazione condivisa tra più segretari. Per questo il sistema include l'**autenticazione locale degli utenti**, che distingue il Segretario dal Segretario Amministratore e abilita le funzioni consentite a ciascun ruolo (A-8).

Sono **fuori ambito**:
- la gestione di più dipartimenti;
- l'accesso diretto dei docenti all'applicazione: i docenti ricevono soltanto le ricevute via e-mail.

#### Glossario

| Termine | Definizione |
|---|---|
| Docente | Persona del dipartimento indicata come responsabile di una o più prenotazioni. È un'entità gestita dal sistema, non un utente che vi accede. |
| E-mail istituzionale | Indirizzo di posta elettronica assegnato dall'ateneo al docente; identifica univocamente il docente nel sistema. |
| Aula | Spazio didattico del dipartimento che può essere prenotato per un'attività. |
| Codice aula | Codice identificativo univoco dell'aula assegnato dal dipartimento (es. `P3-01`). |
| Edificio | Denominazione dell'edificio in cui si trova l'aula (es. «Edificio E1»). |
| Piano | Livello dell'edificio in cui si trova l'aula: 0 indica il piano terra, valori negativi indicano piani interrati. |
| Capienza | Numero massimo di persone che l'aula può ospitare. |
| Data e ora | Le date sono espresse nel formato `GG-MM-AAAA`, gli orari nel formato `HH:MM` su 24 ore. |
| Segretario | Utente autenticato responsabile della gestione delle aule, dei docenti, delle prenotazioni e dell'impostazione dei dati di configurazione. |
| Segretario Amministratore | Segretario con privilegi aggiuntivi: può gestire gli account. |
| Account | Credenziali (username e password) e ruolo associati a un segretario. |
| Ricevuta | Messaggio e-mail inviato al docente con il riepilogo della prenotazione inserita, modificata o cancellata. |
|Prenotazione (prenotazione singola) | Prenotazione con una sola occorrenza (valida una tantum).|
|Prenotazione ricorrente (serie) | Prenotazione contenente delle occorrenze settimanali, dalla data di inizio alla data di termine (inclusa), nello stesso giorno della settimana, con stessa fascia oraria, aula, docente, tipo e denominazione dell'attività.|
|Occorrenza | Data di svolgimento di una prenotazione.|
|Prenotazione passata| Indica una prenotazione (o un'occorrenza di una serie ricorrente) la cui ora di termine è trascorsa. Per le prenotazioni ricorrenti, laddove non specificato l'occorrenza, ci si riferisce all'esaurimento della serie.|
|Prenotazione futura| Indica una prenotazione la cui ora di inizio non è ancora trascorsa.|
|Prenotazione in corso| Indica una prenotazione che non è passata e non è futura.|
|Utente|Laddove non specificato, si intende il *Segretario* (e quindi, per la relazione di specializzazione che sussiste tra le due figure, anche il *Segretario amministratore*)|

#### Assunzioni

| ID | Questione | Opzioni valutate | Scelta e motivazione | Impatto |
|---|---|---|---|---|
| A-1| La traccia qualifica l'e-mail come «istituzionale» senza definire il criterio. | (a) Nessun controllo sul dominio; (b) verifica del dominio di ateneo. | (b) con dominio configurabile (es. `unisa.it`): rende verificabile l'aggettivo «istituzionale» senza legare il sistema a un solo ateneo. | DF-5 |
| A-2 | Trattamento di maiuscole/minuscole e spazi nel confronto degli identificativi e dei dati soggetti a potenziali ricerche. | (a) Confronto esatto; (b) confronto che ignora maiuscole/minuscole e spazi esterni. | (b): evita duplicati apparenti come `Mario.Rossi@unisa.it` e `mario.rossi@unisa.it`, che il committente considererebbe lo stesso docente. | DF-3, DF-9, DF-18.3 |
| A-3 | Univocità del nome dell'aula. | (a) Nome univoco; (b) nome non univoco. | (b): la traccia impone l'unicità al solo codice identificativo; aule di edifici diversi possono avere lo stesso nome. | DF-7, DF-9 |
| A-4 | Modificabilità degli identificativi (e-mail del docente, codice dell'aula). | (a) Identificativi immutabili; (b) modificabili se resta garantita l'unicità. | (b): la traccia richiede la modifica dei dati senza escludere gli identificativi; l'immutabilità sarebbe un vincolo non espresso dal committente. | DF-3, DF-9, IF-1.2, IF-2.2, IF-3.3 |
| A-5 | Cancellazione di un'aula o di un docente con prenotazioni associate. | (a) Cancellazione a cascata delle prenotazioni associate; (b) blocco della cancellazione finché esistono prenotazioni future (o in corso). | (b): preserva l'integrità dell'archivio ed evita eliminazioni accidentali di attività già pianificate, segnalando all'operatore il motivo del rifiuto. | DF-12, IF-1.3, IF-2.3 |
| A-6 | Gestione dei conflitti durante l'inserimento di una prenotazione ricorrente. | (a) Inserimento atomico (rifiuto dell'intera serie se almeno una data è in conflitto, sono escluse le occorrenze che cadono in un giorno festivo o fuori dal periodo accademico (*DF-15.2*); (b) inserimento parziale delle sole date libere. | (a): garantisce la coerenza della pianificazione settimanale ed evita la creazione involontaria di serie incomplete. | IF-3.2 , DF-15.2| 
| A-7 | Creazione dell'account amministratore | (a) Account amministratore predefinito con credenziali fisse; (b) il primo account registrato assume il ruolo di Segretario Amministratore. | (b): evita credenziali note a priori (che potrebbe rappresentare un rischio per la sicurezza del sistema) e non richiede una configurazione preventiva. | DF-18.2, IF-0.2|
| A-8 | Necessità dell'autenticazione degli utenti | (a) Nessuna autenticazione; (b) autenticazione locale con due ruoli (Segretario e Segretario Amministratore). | (b): la postazione è condivisa tra più segretari e le responsabilità di gestione degli utenti vanno riservate a un ruolo specifico. | DF-18, IF-0.1, IF-0.2, UC-01 |
---

## 2. Requisiti funzionali

[↩ Torna al sommario](#sommario-rapido)

Questa sezione applica la categorizzazione seguendo la documentazione fornita:

- I Business Flow descrivono i processi aziendali, ovvero le macro-operazioni che uniscono più funzioni elementari per raggiungere un obiettivo finale. 
 
- Le Individual Functionality sono state scomposte in requisiti atomici e descritte con il template strutturato. 
 
- Dati, interfacce utente e integrazioni sono riportati separatamente per evitare accorpamenti e duplicazioni.

### 2.1 Business Flow (BF)

| Codice | Nome | Priorità | Descrizione | Casi d’uso |
|---|---|---|---|---|
| BF-1 |Gestione anagrafica aule |MUST |Il segretario mantiene aggiornato l'elenco delle aule di dipartimento, attraverso le funzioni di ricerca, modifica, visualizzazione, cancellazione e creazione, per renderle disponibili alle prenotazioni.  |UC-03, UC-04, UC-05, UC-06, UC-07 e UC-13|
| BF-2 |Gestione anagrafica docenti |MUST |Il segretario mantiene aggiornato l'elenco dei docenti di dipartimento attraverso le funzioni di ricerca, modifica, visualizzazione, cancellazione e creazione, per poterli associare alle prenotazioni.|UC-08, UC-09, UC-10, UC-11, UC-12 e UC-13 |
| BF-3 |Prenotazione di un'aula |MUST |Il segretario verifica le aule disponibili in una data e fascia oraria, inserisce prenotazioni singole o ricorrenti (con controllo delle sovrapposizioni). |UC-15, UC-17 e UC-23|
| BF-4 |Consultazione e eliminazione di una prenotazione |MUST |Il segretario attraverso l'elenco delle prenotazioni, consulta tutte le prenotazioni (ordinate per data e ora e filtrabili per aula o docente), e all'occorrenza cancella una singola prenotazione o tutte le prenotazioni future di un'intera ricorrenza. |UC-14, UC-17, UC-18, UC-19, UC-20, UC-21, UC-23 e UC-29|
| BF-5|Autenticazione di un account| MUST|Il segretario per interagire col sistema si autentica con nome utente e password. L'account può poi essere disconnesso.|UC-01, UC-28|
| BF-6|Registrazione di un account| MUST|Il segretario amministratore può aggiungere degli account per altri segretari. Se non c'è alcun Segretario amministratore, il primo account che verrà creato ricoprirà tale ruolo.|UC-02|
| BF-7|Gestione degli account| MUST|Il segretario amministratore può visualizzare l'elenco degli account registrati nel sistema, può rimuoverli e ripristinare le loro password.|UC-25, UC-26 e UC-27|
| BF-8|Impostazione dei dati di configurazione| MUST|Il segretario può impostare i dati utili (periodo accademico e dominio e-mail istituzionale) per il corretto funzionamento del sistema.|UC-24 e UC-30|

### 2.2 Individual Functionality (IF) — schede strutturate

#### 2.2.0 Funzionalità Autenticazione e Account (BF-5, BF-6 e BF-7)
##### [IF-0.1](#if-01) – Accesso al sistema
##### [IF-0.2](#if-02) – Creazione account
##### [IF-0.3](#if-03) – Visualizzazione degli account
##### [IF-0.4](#if-04) – Rimozione account
##### [IF-0.5](#if-05) – Ripristino password account
##### [IF-0.6](#if-06) – Disconnessione account
---
#### 2.2.1 Funzionalità Aule (BF-1)
##### [IF-1.1](#if-11) – Creazione aula
##### [IF-1.2](#if-12) – Modifica aula
##### [IF-1.3](#if-13) – Cancellazione aula
##### [IF-1.4](#if-14) – Visualizzazione lista aule
##### [IF-1.5](#if-15) – Ricerca aula
##### [IF-1.6](#if-16) - Ricerca aule disponibili
---
#### 2.2.2 Funzionalità Docenti (BF-2)
##### [IF-2.1](#if-21) – Creazione docente
##### [IF-2.2](#if-22) – Modifica docente
##### [IF-2.3](#if-23) – Cancellazione docente
##### [IF-2.4](#if-24) – Visualizzazione lista docenti
##### [IF-2.5](#if-25) – Ricerca docente
---
#### 2.2.3 Funzionalità Prenotazioni (BF-3 e BF-4)
##### [IF-3.1](#if-31) – Inserimento prenotazione singola
##### [IF-3.2](#if-32) – Inserimento prenotazione ricorrente
##### [IF-3.3](#if-33) – Modifica prenotazione
##### [IF-3.4](#if-34) - Cancellazione prenotazione singola
##### [IF-3.5](#if-35) – Cancellazione prenotazioni ricorrente
##### [IF-3.6](#if-36) – Visualizzazione prenotazioni
##### [IF-3.7](#if-37) – Visualizzazione prenotazioni filtrate
##### [IF-3.8](#if-38) – Ricerca prenotazioni
##### [IF-3.9](#if-39) – Invio e-mail di conferma prenotazione
---
#### 2.2.4 Funzionalità di Configurazione (BF-8)
##### [IF-4.1](#if-41) – Configurazione del periodo delle attività accademiche
##### [IF-4.2](#if-42) – Configurazione dominio e-mail istituzionale
---

<a id="if-01"></a>
#### IF-0.1 – *Accesso al sistema*

| Identificatore | Priorità | Fonte |
|---|---|---|
| IF-0.1 | MUST | Deduzione |

| Campo | Descrizione |
|---|---|
| **Nome**|Accesso al sistema.|
| **Descrizione** |Il sistema permette all'utente di autenticarsi (*UI-7*) tramite nome utente e password, abilitando così le funzioni consentite dal ruolo associato all'account (*A-8*).|
| **Input** |*Nome utente*<br> *Password*|
| **Output** |In caso di successo, il sistema apre la schermata principale dell'applicazione; altrimenti restituisce un messaggio di errore generico (es. <<*Nome utente o Password errati*>>) (*UI-2*).|
| **Elaborazione** |Cerca l'account con il nome utente indicato (*DF-18*), calcola l'hash della password inserita e lo confronta con quello memorizzato. Se i due valori coincidono, autentica l'utente con il ruolo dell'account ad esso associato.|
| **Precondizioni** |L'archivio degli account (*DF-17*) è caricato in memoria ed esiste almeno un account (*IF-0.2*).|
| **Postcondizioni** |In caso di successo, l'utente è autenticato ed ha accesso alle funzionalità indicate dal ruolo dell'account; in caso di errore, l'utente non viene autenticato e l'archivio resta invariato.|
| **Effetti collaterali** |Nessuno.|
| **Requisiti/Dati necessari** |DF-17, DF-18, A-2, A-8, IF-0.2, UI-2 e UI-7.|
| **Casi d'uso correlati** |UC-01|

<a id="if-02"></a>
#### IF-0.2 – *Creazione account*

| Identificatore |  Priorità | Fonte |
|---|---|---|
| IF-0.2 | MUST | Deduzione|

| Campo | Descrizione |
|---|---|
| **Nome**|Creazione account.|
| **Descrizione** |Il sistema permette all'utente la creazione di un nuovo account (*A-8* e *UI-8*). Se l'archivio non contiene alcun account, il primo account creato assume il ruolo di *Segretario amministratore* (*A-7, DF-18.2*). Successivamente, solo il Segretario amministratore potrà creare nuovi account che avranno come ruolo quello di *Segretario*.|
| **Input** |*Nome utente*<br> *Password*|
| **Output** |In caso di successo, il sistema restituisce un messaggio di conferma (*UI-2*); altrimenti restituisce un messaggio di errore con relativa specifica del vincolo violato.|
| **Elaborazione** |Verifica che nome utente e password rispettino i valori ammessi (*DF-18.1,  DF-18.3 e A-2*). Se l'archivio (*DF-17*) non contiene altri account, allora all'account che si sta creando viene assegnato il ruolo di *Segretario amministratore*, altrimenti di *Segretario*. Calcola l'hash della password e memorizza in archivio nome utente, hash della password e ruolo (*DF-18*).|
| **Precondizioni** |L'archivio degli account (*DF-17*) è caricato in memoria e o l'archivio è vuoto o l'utente che sta compiendo l'operazione è registrato come *Segretario amministratore*.|
| **Postcondizioni** |In caso di successo, il nuovo account è presente nell'archivio (*DF-17*); in caso di errore, l'utente non viene registrato e l'archivio resta invariato.|
| **Effetti collaterali** |Aggiornamento persistente del file locale di archivio (*DF-17*).|
| **Requisiti/Dati necessari** |DF-17, DF-18, DF-18.1, DF-18.2, A-2, A-7, A-8, UI-2 e UI-8|
| **Casi d'uso correlati** |UC-02|

<a id="if-03"></a>
#### IF-0.3 – *Visualizzazione degli account*

| Identificatore |  Priorità | Fonte |
|---|---|---|
| IF-0.3 | MUST | Deduzione|

| Campo | Descrizione |
|---|---|
| **Nome**|Visualizzazione degli account.|
| **Descrizione** |Il sistema permette al *Segretario amministratore* la visualizzazione dell'elenco completo degli account presenti in archivio (*DF-17* e *UI-9*).|
| **Input** |*Richiesta* di *visualizzazione* dell'elenco degli *account*|
| **Output** |Viene mostrato a schermo l'elenco degli account registrati nel sistema.|
| **Elaborazione** |Il sistema accede all'archivio, legge gli account ivi memorizzati (DF-18) e presenta i loro *nomi utente* all'utente|
| **Precondizioni** |L'archivio degli account (*DF-17*) è caricato in memoria.|
| **Postcondizioni** |L'archivio resta invariato.|
| **Effetti collaterali** |Nessuno.|
| **Requisiti/Dati necessari** |DF-17, DF-18, A-8 e UI-9|
| **Casi d'uso correlati** |UC-25|

<a id="if-04"></a>
#### IF-0.4 – *Rimozione account*

| Identificatore |  Priorità | Fonte |
|---|---|---|
| IF-0.4 | MUST | Deduzione|

| Campo | Descrizione |
|---|---|
| **Nome**|Rimozione account.|
| **Descrizione** |Il sistema permette al *Segretario amministratore* la rimozione di un account dall'archivio (*DF-17* e *UI-9*), identificato dal proprio *nome utente* (*DF-18.3*).|
| **Input** |*Utente* da rimuovere dall'archivio.|
| **Output** |In caso di successo, il sistema restituisce un messaggio di conferma (*UI-2*); altrimenti restituisce un messaggio di errore con relativa specifica del vincolo violato.|
| **Elaborazione** |Il sistema accede all'archivio e rimuove l'account selezionato.|
| **Precondizioni** |L'archivio degli account (*DF-17*) è caricato in memoria, l'account da rimuovere è stato precedentemente registrato nel sistema e non è un *Segretario amministratore*.|
| **Postcondizioni** |In caso di successo, l'account selezionato è stato rimosso dall'archivio (*DF-17*); in caso di errore, l'archivio resta invariato.|
| **Effetti collaterali** |Aggiornamento persistente del file locale di archivio (*DF-17*).|
| **Requisiti/Dati necessari** |DF-17, DF-18, DF-18.3, A-2, UI-2 e UI-9|
| **Casi d'uso correlati** |UC-26|

<a id="if-05"></a>
#### IF-0.5 – *Ripristino password account*

| Identificatore |  Priorità | Fonte |
|---|---|---|
| IF-0.5 | MUST | Deduzione|

| Campo | Descrizione |
|---|---|
| **Nome**|Ripristino password account.|
| **Descrizione** |Il sistema permette al *Segretario amministratore* il ripristino della password di un account *Segretario* (*A-8* e *UI-9*).|
| **Input** |*Nome utente* dell'account del quale ripristinare la password <br> *Nuova password*|
| **Output** |In caso di successo, il sistema restituisce un messaggio di conferma (*UI-2*); altrimenti restituisce un messaggio di errore con relativa specifica del vincolo violato.|
| **Elaborazione** |Il sistema accede all' archivio (*DF-17*), cerca l'account del quale ripristinare la password (*DF-18* e *DF-18.3*) ed imposta una nuova password che deve essere in accordo a *DF-18.1*.|
| **Precondizioni** |L'archivio degli account (*DF-17*) è caricato in memoria e l'account del quale fare il ripristino della password è stato precedentemente registrato nel sistema.|
| **Postcondizioni** |In caso di successo, l'account è presente nell'archivio con una nuova password (*DF-17*); in caso di errore, l'archivio resta invariato.|
| **Effetti collaterali** |Aggiornamento persistente del file locale di archivio (*DF-17*).|
| **Requisiti/Dati necessari** |DF-17, DF-18, DF-18.1, DF-18.3, A-2, A-8, UI-2 e UI-9|
| **Casi d'uso correlati** |UC-27|

<a id="if-06"></a>
#### IF-0.6 – *Disconnessione account*

| Identificatore |  Priorità | Fonte |
|---|---|---|
| IF-0.6 | MUST | Deduzione|

| Campo | Descrizione |
|---|---|
| **Nome**|Disconnessione account.|
| **Descrizione** |Il sistema permette all'utente autenticato di terminare la propria sessione (log-out). Per usare di nuovo il sistema è necessario effettuare un nuovo accesso (*A-8*).|
| **Input** |*Richiesta* di *disconnessione*|
| **Output** |Il sistema restituisce un messaggio di avvenuta disconnessione (*UI-2*).|
| **Elaborazione** |Il sistema termina la sessione dell'account (*DF-18.3*) corrente e mostra la schermata di log-in (*UI-7*).|
| **Precondizioni** |Un utente ha precedentemente effettuato l'accesso al sistema e la sessione è attiva.|
| **Postcondizioni** |La sessione è terminata e le funzionalità del sistema non sono accessibili fino a un nuovo accesso. L'archivio resta invariato.|
| **Effetti collaterali** |Nessuno.|
| **Requisiti/Dati necessari** |DF-18, DF-18.3, A-8, UI-2 e UI-7.|
| **Casi d'uso correlati** |UC-28|

<a id="if-11"></a>
#### IF-1.1 – *Creazione aula*

| Identificatore |  Priorità | Fonte |
|---|---|---|
| IF-1.1 |MUST |Documentale: P. 17 e 19|

| Campo | Descrizione |
|---|---|
| **Nome**|Creazione aula.|
| **Descrizione** |Il sistema permette all'utente la creazione di nuove aule attraverso l'inserimento dei relativi dati (*DF-7*).|
| **Input** |*Codice identificativo*<br> *Nome*<br> *Edificio*<br> *Piano*<br> *Capienza dell'aula*.|
| **Output** |Il sistema restituisce un messaggio di conferma se la creazione dell'aula è avvenuta con successo, altrimenti restituisce un messaggio di errore con relativa specifica del vincolo violato (*UI-2*).|
| **Elaborazione** |Verifica che tutti i campi obbligatori siano valorizzati (*DF-8*), che il codice identificativo non sia già presente in archivio secondo A-2 (*DF-9*), che la capienza sia un intero >= 1 (*DF-10*) e che il piano sia un intero valido (*DF-11*). Se tutti i controlli hanno esito positivo, aggiunge l'aula all'archivio.|
| **Precondizioni** | l'archivio delle aule è caricato in memoria.|
| **Postcondizioni** |In caso di successo, la nuova aula è presente nell'archivio; in caso di errore, l'archivio resta invariato.|
| **Effetti collaterali** |Aggiornamento persistente del file locale di archivio (*DF-17*).|
| **Requisiti/Dati necessari** |DF-7, DF-8, DF-9, DF-10, DF-11, DF-17, A-2, UI-2 e UI-11.|
| **Casi d'uso correlati** |UC-03|

<a id="if-12"></a>
#### IF-1.2 – *Modifica aula*

| Identificatore |  Priorità | Fonte |
|---|---|---|
| IF-1.2 |MUST |Documentale: P. 19|

| Campo | Descrizione |
|---|---|
| **Nome**|Modifica aula.|
| **Descrizione** |Il sistema permette all'utente la modifica delle aule specificandone i dati aggiornati (*DF-7*).|
| **Input** |*Aula selezionata dall'archivio*<br> Nuovi valori per uno o più dei seguenti campi: *Codice identificativo*, *Nome*, *Edificio*, *Piano* e *Capienza*|
| **Output** |Il sistema restituisce un messaggio di conferma se la modifica dell'aula è avvenuta con successo, altrimenti restituisce un messaggio di errore con relativa specifica del vincolo violato (*UI-2*).|
| **Elaborazione** |Verifica che i campi dei quali si è richiesta la modifica siano correttamente valorizzati (*DF-8*): che il codice identificativo non sia già presente in archivio per un'altra aula secondo *A-2* (*DF-9*), che la capienza sia un intero >= 1 (*DF-10*) e che il piano sia un intero valido (*DF-11*). Se tutti i controlli hanno esito positivo, modifica l'aula nell'archivio.|
| **Precondizioni** |L'archivio delle aule è caricato in memoria e l'aula da modificare è stata precedentemente registrata nel sistema.|
| **Postcondizioni** |In caso di successo, l'aula e le prenotazioni ad essa associata vengono aggiornate nell'archivio; in caso di errore, l'archivio resta invariato.|
| **Effetti collaterali** |Aggiornamento persistente del file locale di archivio (*DF-17*) e, in caso di modifica del codice identificativo, suo aggiornamento anche tra i dati delle prenotazioni (passate, in corso e future) legate all'aula selezionata (*A-4*).|
| **Requisiti/Dati necessari** |DF-7, DF-8, DF-9, DF-10, DF-11, DF-17, A-2, A-4, UI-2 e UI-12|
| **Casi d'uso correlati** |UC-04|

<a id="if-13"></a>
#### IF-1.3 – *Cancellazione aula*

| Identificatore | Priorità | Fonte |
|---|---|---|
| IF-1.3 | MUST |Documentale: P. 19|

| Campo | Descrizione |
|---|---|
| **Nome**|Cancellazione aula.|
| **Descrizione** |Il sistema permette all'utente la cancellazione di un'aula dall'archivio, identificata dal relativo codice identificativo (*DF-7*), a condizione che non vi siano prenotazioni future (o in corso) associate (*A-5*).|
| **Input** |*Aula selezionata dall'archivio* (identificata dal relativo codice identificativo)|
| **Output** |Il sistema restituisce un messaggio di conferma se la cancellazione dell'aula è avvenuta con successo, altrimenti restituisce un messaggio di errore con relativa specifica del vincolo violato (*UI-2*).|
| **Elaborazione** |Il sistema verifica che non ci siano prenotazioni future (o in corso) associate all'aula (*DF-12 e A-5*) e procede con la cancellazione dell'aula dall'archivio.|
| **Precondizioni** |L'archivio delle aule è caricato in memoria e l'aula da cancellare è stata precedentemente registrata nel sistema.|
| **Postcondizioni** |In caso di successo, l'aula viene cancellata dall'archivio e vengono rimosse anche le prenotazioni (che per la *A-5* devono essere già tutte passate) ad essa associate; in caso di errore, l'archivio resta invariato.|
| **Effetti collaterali** |Aggiornamento persistente del file locale di archivio (*DF-17*) e cancellazione delle prenotazioni associate all'aula.|
| **Requisiti/Dati necessari** |DF-7, DF-12, DF-17, A-5, UI-2 e UI-13.|
| **Casi d'uso correlati** |UC-05, UC-13|

<a id="if-14"></a>
#### IF-1.4 – *Visualizzazione lista aule*

| Identificatore |  Priorità | Fonte |
|---|---|---|
| IF-1.4 |MUST |Documentale: P. 17 e 19|

| Campo | Descrizione |
|---|---|
| **Nome**|Visualizzazione lista aule.|
| **Descrizione** |Il sistema permette all'utente la visualizzazione dell'elenco completo delle aule presenti in archivio.|
| **Input** |*Richiesta di visualizzazione dell'elenco delle aule*|
| **Output** |Viene mostrato in sola lettura l'elenco delle aule presenti in archivio (*DF-17*). Se non ce ne sono, il sistema mostra un messaggio che indica l'assenza di aule registrate (*UI-2*).|
| **Elaborazione** |Il sistema accede all'archivio, legge le aule ivi memorizzate (*DF-7*) e le presenta all'utente|
| **Precondizioni** |L'archivio delle aule è caricato in memoria|
| **Postcondizioni** |L'archivio resta invariato.|
| **Effetti collaterali** |Nessuno.|
| **Requisiti/Dati necessari** |DF-7, DF-17, UI-2 e UI-14|
| **Casi d'uso correlati** |UC-06|

<a id="if-15"></a>
#### IF-1.5 – *Ricerca aula*

| Identificatore | Priorità | Fonte |
|---|---|---|
| IF-1.5 |MUST |Documentale: P. 17 e 19|

| Campo | Descrizione |
|---|---|
| **Nome**|Ricerca aula.|
| **Descrizione** |Il sistema permette all'utente di cercare una o più aule in base a un parametro scelto tra:<br>&bull; Nome<br>&bull; Codice identificativo<br>&bull; Capienza minima|
| **Input** |*Criterio* di *ricerca* e relativo *valore* per il quale cercare delle corrispondenze|
| **Output** |Elenco delle aule che verificano la corrispondenza secondo il criterio specificato. Se l'elenco è vuoto viene mostrato un messaggio che attesti l'esito nullo della ricerca (*UI-2*).|
| **Elaborazione** |Il sistema confronta il valore inserito con le aule presenti in archivio (*DF-7* e *DF-17*) e seleziona quelle per cui:<br>&bull; Il nome corrisponde al valore inserito (*A-2*);<br>&bull; Il codice identificativo corrisponde al valore inserito;<br>&bull; La capienza è maggiore o uguale al valore inserito.|
| **Precondizioni** |L'archivio delle aule è caricato in memoria.|
| **Postcondizioni** |L'archivio resta invariato.|
| **Effetti collaterali** |L'elenco delle aule filtrate dal criterio di ricerca e dal valore da cercare è visibile a schermo in sola lettura.|
| **Requisiti/Dati necessari** |DF-7, DF-17, A-2, UI-2 e UI-14|
| **Casi d'uso correlati** |UC-07|

<a id="if-16"></a>
#### IF-1.6 – *Ricerca aule disponibili*

| Identificatore  | Priorità | Fonte |
|---|---|---|
| IF-1.6 |MUST | Documentale: P.20|

| Campo | Descrizione |
|---|---|
| **Nome**|Ricerca aule disponibili.|
| **Descrizione** |Il sistema, fornita una data ed una sua fascia oraria, permette all'utente la ricerca delle aule che per quell'intervallo temporale risultano disponibili (ovvero senza prenotazioni che si sovrappongono alla suddetta fascia oraria nel giorno specificato).|
| **Input** |Data e fascia oraria per le quali si vogliono ricercare le aule disponibili|
| **Output** |Viene mostrata, in sola lettura, la lista delle aule (*DF-7*) disponibili nella data e nella fascia oraria specificate. Se nessuna aula è disponibile viene mostrato un messaggio esplicativo della situazione (*UI-2*).|
| **Elaborazione** |Il sistema prendendo in input la data e la fascia oraria specificata (*DF-19*), procede a filtrare le aule contenute nell'archivio (*DF-17*), mostrando a schermo le aule disponibili per il suddetto intervallo temporale.|
| **Precondizioni** |L'archivio delle aule e delle prenotazioni è caricato in memoria (*DF-17*) e la data e l'ora verificano i requisiti di validità (*DF-15.2 e DF-15.3*).|
| **Postcondizioni** |L'archivio resta inalterato.|
| **Effetti collaterali** |Nessuno|
| **Requisiti/Dati necessari** |DF-7, DF-15.2, DF-15.3, DF-17, DF-19, UI-2 e UI-14|
| **Casi d'uso correlati** |UC-14|

---

<a id="if-21"></a>
#### IF-2.1 – *Creazione docente*

| Identificatore |  Priorità | Fonte |
|---|---|---|
| IF-2.1 |MUST | Documentale: P.19|

| Campo | Descrizione |
|---|---|
| **Nome**|Creazione docente.|
| **Descrizione** |Il sistema permette all'utente l'aggiunta di nuovi docenti attraverso l'inserimento dei relativi dati (*DF-1*).|
| **Input** |*E-mail istituzionale*<br> *Nome*<br> *Cognome*|
| **Output** |Il sistema restituisce un messaggio di conferma se l'aggiunta del docente è avvenuta con successo, altrimenti restituisce un messaggio di errore con relativa specifica del vincolo violato (*UI-2*).|
| **Elaborazione** |Verifica che tutti i campi obbligatori siano valorizzati (*DF-2*), che l'e-mail non sia già presente in archivio secondo *DF-3* (cfr. *A-2*), che il formato della e-mail sia corretto (*DF-4*), che i caratteri usati per il nome ed il cognome rientrino tra quelli ammessi (*DF-6*) e che il dominio istituzionale coincida con quello configurato (*DF-5*). Se tutti i controlli hanno esito positivo, aggiunge il docente all'archivio.|
| **Precondizioni** |L'archivio dei docenti è caricato in memoria.|
| **Postcondizioni** |In caso di successo, il nuovo docente è presente nell'archivio; in caso di errore, l'archivio resta invariato.|
| **Effetti collaterali** |Aggiornamento persistente del file locale di archivio (*DF-17*).|
| **Requisiti/Dati necessari** |DF-1, DF-2, DF-3, DF-4, DF-5, DF-6, DF-17, A-1, A-2, UI-2 e UI-15.|
| **Casi d'uso correlati** |UC-08|

<a id="if-22"></a>
#### IF-2.2 – *Modifica docente*

| Identificatore | Priorità | Fonte |
|---|---|---|
| IF-2.2 |MUST | Documentale: P.19|

| Campo | Descrizione |
|---|---|
| **Nome**|Modifica docente.|
| **Descrizione** |Il sistema permette all'utente la modifica dei docenti specificandone i dati aggiornati (*DF-1*).|
| **Input** |*Docente selezionato dall'archivio*<br> Nuovi valori per uno o più dei seguenti campi: *E-mail istituzionale*, *Nome* e *Cognome*|
| **Output** |Il sistema restituisce un messaggio di conferma se la modifica del docente è avvenuta con successo, altrimenti restituisce un messaggio di errore con relativa specifica del vincolo violato (*UI-2*).|
| **Elaborazione** |Verifica che tutti i campi modificati siano valorizzati correttamente (*DF-2*): che l'e-mail istituzionale non sia già presente in archivio (se non per il docente selezionato) in accordo con *DF-3* (*A-2*), che il formato della e-mail sia corretto (*DF-4*), che i caratteri usati per nome e cognome rientrino tra quelli ammessi (*DF-6*) e che il dominio istituzionale coincida con quello configurato (*DF-5*). Se tutti i controlli hanno esito positivo, modifica il docente registrato nell'archivio.|
| **Precondizioni** |L'archivio dei docenti è caricato in memoria e il docente da modificare è stato precedentemente registrato nel sistema.|
| **Postcondizioni** |In caso di successo, il docente e le prenotazioni a lui associate vengono aggiornate nell'archivio; in caso di errore, l'archivio resta invariato.|
| **Effetti collaterali** |Aggiornamento persistente del file locale di archivio (*DF-17*) e modifica delle prenotazioni associate al docente (*A-4*).|
| **Requisiti/Dati necessari** |DF-1, DF-2, DF-3, DF-4, DF-5, DF-6, DF-17, A-1, A-2, A-4, UI-2 e UI-16.|
| **Casi d'uso correlati** |UC-09|

<a id="if-23"></a>
#### IF-2.3 – *Cancellazione docente*

| Identificatore |  Priorità | Fonte |
|---|---|---|
| IF-2.3 |MUST | Documentale: P.19|

| Campo | Descrizione |
|---|---|
| **Nome**|Cancellazione docente.|
| **Descrizione** |Il sistema permette all'utente la cancellazione di un docente dall'archivio, a condizione che non vi siano prenotazioni future (o in corso) associate.|
| **Input** | *Docente da cancellare* (identificato univocamente dalla sua e-mail (*DF-3*))|
| **Output** |Il sistema restituisce un messaggio di conferma se la cancellazione del docente è avvenuta con successo, altrimenti restituisce un messaggio di errore con relativa specifica del vincolo violato (*UI-2*).|
| **Elaborazione** |Verifica che il docente non sia associato a prenotazioni future o in corso (*DF-12*) e, nel caso favorevole, procede con la cancellazione dei dati all'interno dell'archivio.|
| **Precondizioni** |L'archivio dei docenti è caricato in memoria e il docente da cancellare è stato precedentemente registrato nell'archivio.|
| **Postcondizioni** |In caso di successo, il docente viene cancellato dall'archivio e vengono rimosse anche le prenotazioni (che per la *A-5* devono essere già tutte passate) associate; in caso di errore, l'archivio resta invariato|
| **Effetti collaterali** |Aggiornamento persistente del file locale di archivio (*DF-17*) e rimozione delle prenotazioni associate al docente.|
| **Requisiti/Dati necessari** |DF-1, DF-3, DF-5, DF-12, DF-17, A-5, UI-2 e UI-17.|
| **Casi d'uso correlati** |UC-10, UC-13|

<a id="if-24"></a>
#### IF-2.4 – *Visualizzazione lista docenti*

| Identificatore  | Priorità | Fonte |
|---|---|---|
| IF-2.4  |MUST | Documentale: P.19|

| Campo | Descrizione |
|---|---|
| **Nome**|Visualizzazione lista docenti.|
| **Descrizione** |Il sistema permette all'utente la visualizzazione ordinata per cognome o per nome dell'elenco completo dei docenti registrati in archivio.|
| **Input** |*Richiesta di visualizzazione* dell'elenco dei docenti<br> *Criterio di ordinamento* (se non viene valorizzato, si esegue l'ordinamento per Cognome)|
| **Output** |Viene mostrata in sola lettura la lista dei docenti presenti in archivio. Se non ce ne sono, il sistema mostra un messaggio che indica l'assenza di docenti registrati (*UI-2*).|
| **Elaborazione** |Il sistema accede all'archivio, legge i docenti ivi memorizzati (*DF-1*) e li presenta all'utente secondo l'ordinamento stabilito in input. Se due docenti sono uguali secondo il criterio di ordinamento selezionato, verranno ordinati secondo il criterio rimanente (es. Il criterio selezionato è il cognome e due docenti hanno lo stesso cognome, quindi verrà mostrato l'ordinamento per nome).|
| **Precondizioni** |L'archivio dei docenti (*DF-17*) è caricato in memoria.|
| **Postcondizioni** |L'archivio resta invariato.|
| **Effetti collaterali** |Nessuno.|
| **Requisiti/Dati necessari** |DF-1, DF-17, A-2, UI-2 e UI-17.|
| **Casi d'uso correlati** |UC-11|

<a id="if-25"></a>
#### IF-2.5 – *Ricerca docente*

| Identificatore | Priorità | Fonte |
|---|---|---|
| IF-2.5  |MUST | Documentale: P.19

| Campo | Descrizione |
|---|---|
| **Nome**|Ricerca docente.|
| **Descrizione** |Il sistema permette all'utente di cercare uno o più docenti in base a un parametro scelto tra:<br>&bull; Cognome<br>&bull; Codice identificativo (e-mail istituzionale)|
| **Input** |*Criterio di ricerca*<br> *Valore* per il quale *cercare* delle corrispondenze nell'archivio dei docenti|
| **Output** |Elenco dei docenti che verificano la corrispondenza secondo il criterio specificato. Se l'elenco è vuoto viene mostrato un messaggio che attesti l'esito nullo della ricerca (*UI-2*).|
| **Elaborazione** |Il sistema confronta il valore inserito con i docenti presenti in archivio (*DF-1* e *DF-17*) e seleziona quelli per cui:<br>&bull; Il cognome coincide col valore inserito (in accordo con *A-2*);<br>&bull; Il codice identificativo (e-mail) corrisponde al valore inserito (in accordo con *A-2*).|
| **Precondizioni** |L'archivio dei docenti è caricato in memoria.|
| **Postcondizioni** |L'archivio resta invariato.|
| **Effetti collaterali** |L'elenco dei docenti filtrato dal criterio di ricerca e dal valore da cercare è visibile a schermo in sola lettura.|
| **Requisiti/Dati necessari** |DF-1, DF-17, A-2, UI-2 e UI-17.|
| **Casi d'uso correlati** |UC-12|
---

<a id="if-31"></a>
#### IF-3.1 – *Inserimento prenotazione singola*

| Identificatore |  Priorità | Fonte |
|---|---|---|
| IF-3.1 |MUST | Documentale: P.20|

| Campo | Descrizione |
|---|---|
| **Nome**|Inserimento prenotazione singola.|
| **Descrizione** |Il sistema permette all'utente la registrazione di una prenotazione per un'aula in una specifica fascia oraria di un dato giorno (*DF-13*). La prenotazione è da intendersi una-tantum.|
| **Input** |*Aula da prenotare*<br> *Docente* richiedente la prenotazione<br> *Tipo di attività* da svolgersi<br> *Denominazione* dell'attività<br> *Data* per la quale si vuole prenotare l'attività<br> *Ora di inizio* e *ora di fine* dell'attività|
| **Output** |Il sistema restituisce un messaggio di conferma se la prenotazione dell'aula è avvenuta con successo, altrimenti restituisce un messaggio di errore con relativa specifica del vincolo violato (*UI-2*).|
| **Elaborazione** |Il sistema applica i controlli di validità previsti (*DF-14, DF-15 e DF-19*). Se tutti i controlli hanno esito positivo, viene registrata la prenotazione all'interno dell'archivio.|
| **Precondizioni** |L'archivio delle aule, dei docenti e delle prenotazioni è caricato in memoria e l'aula e il docente selezionati sono stati precedentemente immessi nell'archivio.|
| **Postcondizioni** |In caso di successo, la prenotazione viene aggiunta nell'archivio; in caso di errore, l'archivio resta invariato.|
| **Effetti collaterali** |Aggiornamento persistente del file locale di archivio (*DF-17*)|
| **Requisiti/Dati necessari** |DF-13, DF-14, DF-15, DF-17, DF-19, UI-1 e UI-2.|
| **Casi d'uso correlati** |UC-15, UC-17 e UC-23|

<a id="if-32"></a>
#### IF-3.2 – *Inserimento prenotazione ricorrente*

| Identificatore |  Priorità | Fonte |
|---|---|---|
| IF-3.2 |MUST | Documentale: P.20|

| Campo | Descrizione |
|---|---|
| **Nome**|Inserimento prenotazione ricorrente.|
| **Descrizione** |Il sistema permette all'utente la registrazione di una serie di prenotazioni con cadenza settimanale a partire da una data di inizio fino a una data di termine inclusa (es. se la data di inizio fosse un `Mercoledì`, verranno prenotati tutti i `Mercoledì` fino alla data di termine) (*DF-13*).|
| **Input** |*Aula* da prenotare<br> *Docente* richiedente la prenotazione<br> *Tipo di attività* da svolgersi<br> *Denominazione* dell'attività<br> *Data di inizio* e *data di termine* dell'attività<br> *Ora di inizio* e *ora di fine* dell'attività|
| **Output** |Il sistema restituisce un messaggio di conferma se la prenotazione dell'aula è avvenuta con successo, altrimenti restituisce un messaggio di errore con relativa specifica del vincolo violato (*UI-2*).|
| **Elaborazione** |Verifica la validità di tutti i campi obbligatori (*DF-14, DF-15, DF-19*), che l'ora di inizio preceda l'ora di fine e che la data di termine sia successiva alla data di inizio. Genera tutte le occorrenze settimanali fino alla data di termine inclusa e verifica per ciascuna occorrenza l'assenza di sovrapposizioni sia per l'aula sia per il docente (due fasce con il solo estremo in comune non si considerano sovrapposte). In base ad A-6, registra l'intera serie collegando le occorrenze tra loro solo se tutte le date risultano libere; in presenza anche di un solo conflitto, rifiuta l'intera operazione.|
| **Precondizioni** |L'archivio delle aule, dei docenti e delle prenotazioni è caricato in memoria e l'aula e il docente selezionati sono stati precedentemente immessi nell'archivio.|
| **Postcondizioni** |In caso di successo, la prenotazione viene aggiunta nell'archivio; in caso di errore, l'archivio resta invariato.|
| **Effetti collaterali** |Aggiornamento persistente del file locale di archivio (*DF-17*).|
| **Requisiti/Dati necessari** |DF-13, DF-14, DF-15, DF-17, DF-19, A-6, UI-1 e UI-2.|
| **Casi d'uso correlati** |UC-15, UC-16, UC-17 e UC-23|

<a id="if-33"></a>
#### IF-3.3 – *Modifica prenotazione*

| Identificatore | Priorità | Fonte |
|---|---|---|
| IF-3.3 | SHOULD| Deduzione|

| Campo | Descrizione |
|---|---|
| **Nome** | Modifica prenotazione. |
| **Descrizione** | Il sistema permette all'utente la modifica dei dati di una prenotazione. Nello specifico è possibile modificare, in accordo alla considerazione A-4: aula prenotata, docente richiedente la prenotazione, tipo di attività, denominazione, data di inizio, fascia oraria e, se ricorrente, data di termine. Resta invariata la natura della prenotazione (singola o ricorrente). Per le prenotazioni ricorrenti la modifica si applica esclusivamente alle occorrenze future o in corso. |
| **Input** | *Prenotazione* da modificare<br> Nuovi valori per uno o più tra: *Aula* prenotata, *Docente* richiedente, *Tipo* di attività, *Denominazione* attività, *Data di inizio* (per prenotazioni singole non ancora passate e per le prenotazioni ricorrenti per le quali la prima occorrenza non è ancora passata), *Fascia oraria* ed eventuale, per prenotazioni ricorrenti, *Data di termine* |
| **Output** | Il sistema restituisce un messaggio di conferma se la modifica è avvenuta con successo; altrimenti restituisce un messaggio di errore specificando il vincolo violato (*UI-2*).|
| **Elaborazione** | Verifica la validità dei nuovi dati (*DF-15*) e che: l'ora di inizio preceda quella di fine, e l'assenza di sovrapposizioni per aula e docente escludendo dal controllo la prenotazione originale (e, se ricorrente, le sue occorrenze future). In caso di serie ricorrente si segue l'A-6. Se tutti i controlli hanno esito positivo, aggiorna la prenotazione in archivio.|
| **Precondizioni** | L'archivio delle aule, dei docenti e delle prenotazioni è caricato in memoria, la prenotazione selezionata è stata precedentemente registrata nell'archivio e non è passata.|
| **Postcondizioni** | In caso di successo, la prenotazione (o le sue occorrenze future) è aggiornata (sono aggiornate) nell'archivio; in caso di errore, l'archivio resta invariato. |
| **Effetti collaterali** | Aggiornamento persistente del file locale di archivio (*DF-17*). |
| **Requisiti/Dati necessari** | DF-13, DF-14, DF-15, DF-17, DF-19, A-4, A-6, UI-2 e UI-4. |
| **Casi d'uso correlati** | UC-17, UC-20 e UC-23|

<a id="if-34"></a>
#### IF-3.4 – *Cancellazione prenotazione singola*

| Identificatore |  Priorità | Fonte |
|---|---|---|
| IF-3.4 |MUST | Documentale: P.20|

| Campo | Descrizione |
|---|---|
| **Nome**|Cancellazione prenotazione singola.|
| **Descrizione** |Il sistema permette all'utente la cancellazione dall'archivio di una prenotazione singola non passata (oppure una singola occorenza non passata di una serie ricorrente).|
| **Input** |*Prenotazione da cancellare* dall'archivio|
| **Output** |Il sistema restituisce un messaggio di conferma se la cancellazione è avvenuta con successo; altrimenti restituisce un messaggio di errore specificando la causa (*UI-2*).|
| **Elaborazione** |Accede all'archivio, verifica che la prenotazione selezionata non sia passata, e rimuove la prenotazione selezionata. Se la prenotazione fa parte di una serie ricorrente, elimina esclusivamente l'occorrenza indicata lasciando invariate tutte le altre.|
| **Precondizioni** |L'archivio delle prenotazioni è caricato in memoria e la prenotazione selezionata è stata precedentemente immessa nell'archivio e non è passata.|
| **Postcondizioni** |In caso di successo, la prenotazione non è più presente nell'archivio e sia l'aula sia il docente ad essa associata tornano disponibili nella data e fascia oraria liberate; in caso di errore, l'archivio resta invariato.|
| **Effetti collaterali** |Aggiornamento persistente del file locale di archivio (*DF-17*).|
| **Requisiti/Dati necessari** |DF-13, DF-17, UI-2 e UI-5.|
| **Casi d'uso correlati** |UC-21 e UC-23|

<a id="if-35"></a>
#### IF-3.5 – *Cancellazione prenotazione ricorrente*

| Identificatore |  Priorità | Fonte |
|---|---|---|
| IF-3.5 |MUST | Documentale: P.20|

| Campo | Descrizione |
|---|---|
| **Nome**|Cancellazione prenotazioni ricorrente.|
| **Descrizione** |Il sistema permette all'utente la cancellazione di tutte le occorrenze future (o in corso) di una prenotazione ricorrente.|
| **Input** |*Prenotazione ricorrente da rimuovere* dall'archivio|
| **Output** |Il sistema restituisce un messaggio di conferma se la cancellazione è avvenuta con successo; altrimenti restituisce un messaggio di errore specificandone la causa (*UI-2*).|
| **Elaborazione** |Accede all'archivio e rimuove tutte le occorrenze future o in corso della prenotazione selezionata.|
| **Precondizioni** | L'archivio delle prenotazioni è caricato in memoria, la prenotazione selezionata è presente in archivio ed è ricorrente. |
| **Postcondizioni** | In caso di successo, tutte le occorrenze future o in corso della serie non sono più presenti nell'archivio e sia l'aula sia il docente tornano disponibili nelle relative date e fasce orarie; in caso di errore, l'archivio resta invariato. |
| **Effetti collaterali** |Aggiornamento persistente del file locale di archivio (*DF-17*).|
| **Requisiti/Dati necessari** |DF-13, DF-17, UI-2 e UI-5|
| **Casi d'uso correlati** |UC-21, UC-22 e UC-23|

<a id="if-36"></a>
#### IF-3.6 – *Visualizzazione prenotazioni*

| Identificatore |  Priorità | Fonte |
|---|---|---|
| IF-3.6|MUST | Documentale: P.20|

| Campo | Descrizione |
|---|---|
| **Nome**|Visualizzazione prenotazioni.|
| **Descrizione** |Il sistema permette all'utente la visualizzazione ordinata per data e ora dell'elenco completo delle prenotazioni registrate in archivio.|
| **Input** |*Richiesta di visualizzazione* dell'elenco delle prenotazioni|
| **Output** |Viene mostrata, in sola lettura, la lista delle prenotazioni presenti in archivio. Se non ce ne sono, il sistema mostra un messaggio che indica l'assenza di prenotazioni registrate (*UI-2*).|
| **Elaborazione** |Il sistema accede all'archivio delle prenotazioni (*DF-17*), legge le prenotazioni ivi memorizzate (*DF-13*) e le presenta all'utente ordinandole per data ed ora.|
| **Precondizioni** |L'archivio delle prenotazioni è caricato in memoria.|
| **Postcondizioni** |L'archivio resta invariato.|
| **Effetti collaterali** |Nessuno.|
| **Requisiti/Dati necessari** |DF-13, DF-17, UI-2 e UI-3.|
| **Casi d'uso correlati** |UC-18|

<a id="if-37"></a>
#### IF-3.7 – *Visualizzazione prenotazioni filtrate*

| Identificatore |  Priorità | Fonte |
|---|---|---|
| IF-3.7 | MUST | Documentale: P.20|

| Campo | Descrizione |
|---|---|
| **Nome**|Visualizzazione prenotazioni filtrate.|
| **Descrizione** |Il sistema permette all'utente la visualizzazione ordinata per data e ora dell'elenco delle prenotazioni registrate in archivio che verificano il filtro specificato in input (aula (*DF-7*) o docente (*DF-1*)).|
| **Input** |*Filtro* da applicare all'elenco delle prenotazioni|
| **Output** |Viene mostrata, in sola lettura, la lista delle prenotazioni presenti in archivio che soddisfano il filtro passato in input. Se non ce ne sono, il sistema mostra un messaggio che indica l'assenza di prenotazioni che soddisfano il filtro (*UI-2*).|
| **Elaborazione** |Il sistema effettua una ricerca (*IF-3.8*) delle prenotazioni con filtro coincidente con l'aula o col docente in base a quanto riportato in input.|
| **Precondizioni** |L'archivio delle prenotazioni è caricato in memoria ed il filtro è sui docenti o sulle aule.|
| **Postcondizioni** |L'archivio resta invariato.|
| **Effetti collaterali** |Nessuno.|
| **Requisiti/Dati necessari** |DF-1, DF-7, DF-13, DF-17, IF-3.8, UI-2 e UI-3.|
| **Casi d'uso correlati** |UC-18 e UC-19|

<a id="if-38"></a>
#### IF-3.8 – *Ricerca prenotazioni*

| Identificatore |  Priorità | Fonte |
|---|---|---|
| IF-3.8 | MUST | Deduzione|

| Campo | Descrizione |
|---|---|
| **Nome**|Ricerca prenotazioni.|
| **Descrizione** |Il sistema permette all'utente la ricerca di una o più prenotazioni in base ad un parametro tra: <br>&bull; Aula prenotata<br>&bull; Docente richiedente<br>&bull; Tipo di attività<br>&bull; Data di inizio prenotazione<br>&bull; Fascia oraria|
| **Input** |*Criterio di ricerca* <br> *Valore* per il quale *cercare* delle corrispondenze nell'archivio delle prenotazioni|
| **Output** |Elenco delle prenotazioni che verificano la corrispondenza secondo il criterio specificato. Se l'elenco è vuoto viene mostrato un messaggio che attesti l'esito nullo della ricerca (*UI-2*).|
| **Elaborazione** |Il sistema accede all'archivio delle prenotazioni (*DF-17*) e confronta il valore inserito con le prenotazioni ivi memorizzate (*DF-13*) e seleziona quelle per le quali: <br>&bull; L'aula prenotata coincide col valore inserito<br>&bull; Il docente richiedente coincide col valore inserito<br>&bull; Il tipo di attività coincide col valore inserito<br>&bull; La data di inizio della prenotazione coincide col valore inserito<br>&bull; La fascia oraria coincide con il valore inserito|
| **Precondizioni** |L'archivio delle prenotazioni è caricato in memoria.|
| **Postcondizioni** |L'archivio resta invariato.|
| **Effetti collaterali** |Nessuno.|
| **Requisiti/Dati necessari** |DF-13, DF-17, DF-19, UI-2 e UI-3.|
| **Casi d'uso correlati** |UC-29|

<a id="if-39"></a>
#### IF-3.9 – *Invio e-mail di conferma prenotazione*

| Identificatore | Priorità | Fonte |
|---|---|---|
| IF-3.9 | MUST | Deduzione |

| Campo | Descrizione |
|---|---|
| **Nome** | Invio e-mail di conferma prenotazione.|
| **Descrizione** | Il sistema, dopo aver inserito, modificato o cancellato una prenotazione (*IF-3.1*, *IF-3.2*, *IF-3.3*, *IF-3.4* e *IF-3.5*), invia all'e-mail del docente richiedente una conferma circa l'esito positivo dell'operazione.|
| **Input** | Prenotazione della quale inviare la conferma|
| **Output** | In caso di successo, viene inviata un'e-mail al docente associato alla prenotazione e all'utente viene mostrato un messaggio circa il successo dell'operazione; in caso di fallimento, viene mostrato all'utente un avviso circa il mancato recapito della comunicazione (*IS-1* e *NFC-25*).|
| **Elaborazione** | 1. Il sistema legge i dati delle prenotazioni ricevuta in input (*DF-13*) <br>2. Il sistema recupera, dall'archivio (*DF-17*), l'e-mail del docente associato alla prenotazione (*DF-1*) <br>3. Il sistema affida al mail server (*IS-1* e *NFC-28*) la comunicazione da inviare al docente.|
| **Precondizioni** | L'archivio è caricato in memoria.|
| **Postcondizioni** | In caso di successo, l'e-mail è stata inviata al docente; in caso di fallimento, l'utente viene notificato del mancato recapito della comunicazione.|
| **Effetti collaterali** | Nessuno |
| **Requisiti/Dati necessari** | DF-1, DF-13, DF-17, IF-3.1, IF-3.2, IF-3.3, IF-3.4, IF-3.5, IS-1, NFC-25, NFC-28 e UI-2.|
| **Casi d'uso correlati** | UC-15, UC-20, UC-21 e UC-23 |

---

<a id="if-41"></a>
#### IF-4.1 – *Configurazione del periodo delle attività accademiche*

| Identificatore | Priorità | Fonte |
|---|---|---|
| IF-4.1 | MUST | Deduzione |

| Campo | Descrizione |
|---|---|
| **Nome** | Configurazione del periodo delle attività accademiche.|
| **Descrizione** | Il sistema permette all'utente la definizione e la modifica della data di inizio e della data di fine delle attività accademiche oltre che delle festività.|
| **Input** | Data di inizio delle attività accademiche<br>Data di fine delle attività accademiche<br>Date delle festività|
| **Output** | In caso di successo, un messaggio di conferma; in caso di fallimento, un messaggio che ne esplicita la causa (*UI-2*).|
| **Elaborazione** | a. La data di inizio deve precedere quella di fine<br>b. Nessuna prenotazione esistente (a meno che non sia già passata) deve cadere fuori dal nuovo periodo <br>c. Salvataggio delle date in modo persistente (come da *DF-17*) |
| **Precondizioni** | L'archivio delle configurazioni è caricato in memoria.|
| **Postcondizioni** | In caso di successo, le date del periodo accademico salvate in archivio verranno aggiornate; in caso di fallimento, l'archivio rimarrà invariato.|
| **Effetti collaterali** | Aggiornamento dell'archivio. |
| **Requisiti/Dati necessari** | DF-16, DF-16.1, DF-17, DF-19, UI-2 e UI-6|
| **Casi d'uso correlati** | UC-24 |

<a id="if-42"></a>
#### IF-4.2 – *Configurazione dominio e-mail istituzionale*

| Identificatore | Priorità | Fonte |
|---|---|---|
| IF-4.2 | MUST | Deduzione |

| Campo | Descrizione |
|---|---|
| **Nome** | Configurazione dominio e-mail istituzionale.|
| **Descrizione** | Il sistema permette all'utente la definizione e la modifica del dominio dell'e-mail istituzionale associata ai docenti (*DF-5*).|
| **Input** | *E-mail istituzionale*|
| **Output** | In caso di successo, un messaggio di conferma; in caso di fallimento, un messaggio che ne esplicita la causa (*UI-2*).|
| **Elaborazione** |Il sistema verifica la correttezza del dominio inserito (*DF-4*) e procede, in caso di esito positivo, al suo salvataggio in archivio (come da *DF-17*) |
| **Precondizioni** | L'archivio delle configurazioni è caricato in memoria.|
| **Postcondizioni** | In caso di successo, il dominio è salvato in archivio; in caso di fallimento, l'archivio rimarrà invariato.|
| **Effetti collaterali** | Aggiornamento dell'archivio. |
| **Requisiti/Dati necessari** | DF-5, DF-17, UI-2 e UI-6|
| **Casi d'uso correlati** | UC-30|

### 2.3 Requisiti relativi ai dati e ai formati (DF)

| Codice | Requisito | Categoria | Priorità | Descrizione | Fonte |
|---|---|---|---|---|---|
| DF-1 | Dati del docente | Dati – Docente | MUST | Per ogni docente il sistema memorizza: e-mail istituzionale, nome e cognome. | Documentale: P. 17 |
| DF-2 | Obbligatorietà dei dati del docente | Dati – Docente | MUST | Il sistema non registra un docente se e-mail, nome o cognome sono vuoti o composti solo da spazi. | Documentale: P. 17 |
| DF-3 | Unicità dell'e-mail del docente | Dati – Docente | MUST | Non possono esistere due docenti con la stessa e-mail istituzionale (confronto secondo *A-2*). Un inserimento o una modifica che violi il vincolo viene rifiutato e l'archivio resta invariato. | Documentale: P. 17; A-2 |
| DF-4 | Formato dell'e-mail | Dati – Docente | MUST | L'e-mail ha la forma `parte-locale@dominio`: contiene esattamente un carattere `@`, parte locale e dominio non vuoti, nessuno spazio interno e almeno un punto nel dominio. Nessun punto è il primo o l'ultimo carattere del dominio e non possono esserci due punti consecutivi. | Documentale: P. 17 |
| DF-5 | Dominio istituzionale dell'e-mail | Dati – Docente | SHOULD | Il dominio dell'e-mail coincide con il dominio istituzionale configurato (es. `unisa.it`). | A-1 |
| DF-6 | Caratteri ammessi in nome e cognome | Dati – Docente | SHOULD (rinviato) | Nome e cognome sono composti esclusivamente da lettere (anche accentate), apostrofi, spazi e trattini (es. «D'Amico», «De Luca», «Nicolò»). La presenza di altri caratteri non è ammessa. | Analisi (slide 17) |
| DF-7 | Dati dell'aula | Dati – Aula | MUST | Per ogni aula il sistema memorizza: codice identificativo, nome, edificio, piano e capienza. | Documentale: P. 17 |
| DF-8 | Obbligatorietà dei dati dell'aula | Dati – Aula | MUST | Il sistema non registra un'aula se codice, nome o edificio sono vuoti o composti solo da spazi, oppure se piano o capienza non sono valorizzati. | Documentale: P. 17 |
| DF-9 | Unicità del codice aula | Dati – Aula | MUST | Non possono esistere due aule con lo stesso codice identificativo (confronto secondo *A-2*). Un inserimento o una modifica che violi il vincolo viene rifiutato e l'archivio resta invariato. | Documentale: P. 17; A-2|
| DF-10 | Valori ammessi per la capienza | Dati – Aula | MUST | La capienza è un numero intero maggiore o uguale a 1. | Documentale: P. 17 |
| DF-11 | Valori ammessi per il piano | Dati – Aula | SHOULD | Il piano è un numero intero; 0 indica il piano terra e i valori negativi i piani interrati. | Analisi (slide 17) |
| DF-12 | Cancellazione con prenotazioni associate | Dati – Integrità | MUST | Il sistema non consente la cancellazione di un docente o di un'aula cui è associata almeno una prenotazione futura o in corso e segnala all'operatore il motivo del rifiuto. | Analisi (slide 17–18) e *A-5*|
| DF-13 | Dati della prenotazione | Dati – Prenotazione | MUST | Per ogni prenotazione il sistema memorizza: aula prenotata, docente richiedente, tipo di attività, denominazione attività, data di inizio, ora di inizio, ora di fine e, per prenotazioni ricorrenti, data di termine. | Documentale: P.18 |
| DF-14 | Obbligatorietà dei dati della prenotazione | Dati – Prenotazione | MUST | Il sistema non registra una prenotazione se aula prenotata, docente richiedente, tipo di attività, data di inizio, data di termine (solo se la prenotazione è ricorrente), ora di inizio o ora di fine non sono valorizzati o se la denominazione dell'attività è vuota o composta solo da spazi. | Documentale: P.18 |
| DF-15 | Valori ammessi per i dati della prenotazione | Dati - Prenotazione| MUST| I campi di una prenotazione devono verificare le condizioni espresse in: *DF-15.1*,*DF-15.2* e *DF-15.3*| Deduzione|
| DF-15.1 | Valori ammessi per tipo di attività nelle prenotazioni | Dati - Prenotazione| MUST| Il tipo di attività è un valore scelto tra: *lezione*, *esame*, *seminario*,*altro*. | Deduzione|
| DF-15.2 | Valori ammessi per la data nelle prenotazioni | Dati - Prenotazione| MUST| La data di inizio non precede la data corrente. La data di inizio e le date delle occorrenze cadono in un giorno lavorativo, ovvero compreso tra `Lunedì` e `Sabato` (inclusi), e non in una data festiva. La data di inizio e la data di termine (se presente) rientrano nel periodo delle attività accademiche (*DF-16*). La data di termine, se presente, è successiva alla data di inizio.  | Deduzione|
| DF-15.3 | Valori ammessi per l'ora nelle prenotazioni | Dati - Prenotazione| MUST| L'ora di fine è successiva all'ora di inizio. |Deduzione|
| DF-16 | Dati circa le norme generali dell'accademia| Dati - Configurazione| MUST| Il sistema memorizza il periodo delle attività accademiche, costituito da una data di inizio, da una data di fine (entrambe incluse nel periodo) e dall'elenco delle date festive. | Deduzione|
| DF-16.1 | Valori ammessi per il periodo accademico | Dati - Configurazione| MUST| La data di fine del periodo accademico è successiva a quella di inizio.| Deduzione|
| DF-17 | Persistenza dell'archivio | Dati - Persistenza | MUST | Il sistema salva in modo persistente i dati da esso trattati (aule, docenti, prenotazioni, informazioni di configurazione, account degli utenti) su file locale. | Documentale: P. 20 |
| DF-18 | Dati dell'account| Dati - Account | MUST | Per ogni account il sistema memorizza: nome utente, hash della password e ruolo| Deduzione|
| DF-18.1 | Valori ammessi per i dati dell'account| Dati - Account| MUST | Il nome dell'account non è né vuoto né composto da soli spazi. La password scelta ha almeno 7 caratteri, di cui almeno 2 cifre ed 1 speciale (!,",^,?,/,&,$,%,£,\,(,),[,],{,}). Il ruolo è uno tra *Segretario* e *Segretario Amministratore*| Deduzione|
| DF-18.2 | Nomina del segretario amministratore | Dati - Account| MUST | Il *segretario amministratore* è unico.| Deduzione|
| DF-18.3 | Unicità del nome utente | Dati - Account| MUST | Non possono esistere due account con lo stesso nome utente (cf. *A-2*). Un inserimento che violi il vincolo viene rifiutato e l'archivio resta invariato.| Deduzione|
| DF-19 | Formato della data e dell'ora | Dati - Formato | MUST | Tutte le date e le ore gestite dall'applicazione sono espresse nei seguenti formati:<br>&bull; Data: `gg-mm-aaaa`, corrispondente ad una data esistente del calendario <br>&bull; Ora: `hh:mm` (in formato 24h), con *hh* compreso tra 00 e 23 e *mm* compreso tra 00 e 59. | Deduzione|

### 2.4 Requisiti dell’interfaccia utente (UI)

| Codice | Requisito | Categoria | Priorità | Descrizione | Fonte |
|---|---|---|---|---|---|
| UI-1 | Modulo di inserimento di una prenotazione| UI-Prenotazioni| MUST | La GUI deve fornire all'utente un modulo per l'inserimento di una prenotazione (*IF-3.1* e *IF-3.2*). Essa deve permettere:<br>&bull; La scelta del docente, dell'aula e del tipo di attività da un elenco di voci provenienti da quelle precedentemente immesse nel sistema<br>&bull; Dei campi di testo per la specifica della denominazione dell'attività <br>&bull; Delle aree per la selezione della data di inizio occupazione e della fascia oraria interessata<br>&bull; Dei radio button per definire la ricorrenza della prenotazione. Se la prenotazione ricorrente è selezionata è possibile indicare la data di termine per le attività; altrimenti il campo non è modificabile| Documentale: P.18 |
| UI-2 | Presentazione degli esiti delle operazioni| UI-Avvisi| MUST | La GUI deve presentare all'utente dei messaggi circa l'esito dell'operazione che è stata completata | Deduzione |
| UI-3| Riepilogo e Ricerca delle prenotazioni | UI-Prenotazioni | MUST | La GUI deve fornire all'utente una schermata di riepilogo delle prenotazioni registrate nel sistema (*IF-3.6*). Lì deve essere possibile anche ricercare le prenotazioni in accordo ai criteri specificati in *IF-3.7* e *IF-3.8*| Deduzione |
| UI-4| Modifica delle prenotazioni | UI-Prenotazioni | SHOULD | Il sistema deve disporre di una schermata nella quale sia possibile modificare i campi di una prenotazione in accordo con *IF-3.3*| Deduzione |
| UI-5| Cancellazione delle prenotazioni | UI-Prenotazioni | MUST | Il sistema deve disporre di una schermata nella quale sia possibile cancellare una prenotazione singola o, per una ricorrente, una sua occorrenza o tutte quelle future a partire dalla data corrente in accordo con *IF-3.4* e *IF-3.5*| Documentale: P.20 |
| UI-6 | Modulo di inserimento dei dati circa le norme generali dell'accademia| UI-Configurazione| MUST | La GUI deve fornire all'utente un modulo per inserire nel sistema le informazioni circa le norme generali dell'accademia (*IF-4.1* e *IF-4.2*). In particolar modo, deve fornire un'area per la selezione delle date di inizio e fine attività accademiche e delle giornate festive. A ciò è da aggiungersi anche la possibilità di specificare il dominio dell'e-mail istituzionale dei docenti.| Deduzione |
| UI-7 | Schermata di accesso | UI - Account| MUST | Un utente si autentica nel sistema mediante la schermata di accesso (*A-8*). Essa è composta da campi di testo per l'inserimento di *nome utente* e *password* e di un pulsante per **recuperare la password**| Deduzione |
| UI-8 | Schermata di registrazione | UI - Account| MUST | Un utente si può registrare nel sistema mediante la schermata di registrazione. Essa è composta da campi di testo per l'inserimento di *nome utente* e *password* (da scrivere 2 volte per conferma). Tale schermata è visibile solo ai Segretari amministratori o a tutti per la prima configurazione del sistema (quando non esiste ancora alcun Segretario amministratore) (*A-7*)| Deduzione |
| UI-9 | Schermata di gestione degli account | UI - Account| MUST |Il sistema deve disporre di una schermata nella quale è mostrato a video l'elenco degli account registrati. La schermata permette, mediante pulsanti e caselle di testo, la rimozione di un account e la modifica della sua password.| Deduzione |
|UI-10|Finestra di richiesta conferma operazione| UI-Avvisi | MUST | Il sistema associa alle operazioni di cancellazione dei dati in archivio, una finestra per confermare la volontà di effettuare modifiche all'archivio. Tale riquadro consta di un riepilogo dell'attività che verrà svolta in caso di conferma e di due pulsanti: uno per continuare ed uno per annullare l'operazione. | Deduzione|
| UI-11 | Modulo di inserimento di un'aula| UI-Aule| MUST | La GUI deve fornire all'utente un modulo per l'inserimento di un'aula (*IF-1.1*).| Documentale: P.19 |
| UI-12 | Modifica delle aule| UI-Aule| MUST | La GUI deve fornire una schermata nella quale è possibile modificare i dati di un'aula (*IF-1.2*).| Documentale: P.19 |
| UI-13 | Cancellazione delle aule | UI-Aule| MUST | La GUI deve fornire una schermata per cancellare le aule (*IF-1.3*).| Documentale: P.19 |
| UI-14 | Riepologo e Ricerca delle aule| UI-Aule| MUST | La GUI deve fornire all'utente una schermata di riepilogo delle aule registrate nel sistema (*IF-1.4*). Lì deve essere possibile anche ricercare le aule (*IF-1.5* e *IF-1.6*)| Documentale: P.19 |
| UI-15 | Modulo di inserimento dei docenti | UI-Docenti | MUST | La GUI deve fornire all'utente un modulo per l'inserimento di un nuovo docente (*IF-2.1*). Tale modulo deve consentire l'inserimento dell'e-mail istituzionale, del nome e del cognome del docente. | Documentale: P.19 |
| UI-16 | Modifica dei docenti | UI-Docenti | MUST | La GUI deve fornire una schermata nella quale sia possibile modificare i dati anagrafici di un docente precedentemente selezionato (*IF-2.2*). In particolare, deve consentire la modifica dell'e-mail istituzionale, del nome e del cognome. | Documentale: P.19 |
| UI-17 | Riepilogo, ricerca e cancellazione dei docenti | UI-Docenti | MUST | La GUI deve fornire all'utente una schermata di riepilogo dei docenti registrati nel sistema (*IF-2.4*). L'elenco deve poter essere ordinato per cognome o nome e deve consentire la ricerca dei docenti per cognome o e-mail istituzionale (*IF-2.5*). Dalla medesima schermata deve essere possibile selezionare un docente e richiederne la cancellazione (*IF-2.3*). | Documentale: P.19 |

### 2.5 Interfacce con altri sistemi (IS)

| Codice | Requisito | Categoria | Priorità | Descrizione | Fonte |
|---|---|---|---|---|---|
| IS-1 | Interfacciamento del sistema con un Mail Server| Comunicazione | MUST | Il sistema si interfaccia con un mail server per inviare la conferma delle prenotazioni alle e-mail dei docenti. | Deduzione. |

---

## 3. Requisiti non funzionali e vincoli

[↩ Torna al sommario](#sommario-rapido)

I requisiti NFC qualificano il funzionamento del sistema o il progetto nel suo complesso. Ogni requisito è atomico, ha un identificatore univoco, una categoria, una priorità, una fonte e un criterio di verifica oggettivo.
 
#### Convenzioni usate in questa sezione
 

- **Postazione di riferimento.** PC con processore dual-core, 4 GB di RAM, disco SSD, Windows 10 e JRE 8 con JavaFX. È la configurazione minima su cui si misurano i requisiti di prestazione.
- **Archivio di riferimento.** Archivio con 100 aule, 500 docenti, 20 account e 5.000 prenotazioni, contando come prenotazione ogni occorrenza di una serie ricorrente.
- **Tempo di elaborazione.** Tempo impiegato dalla logica applicativa per completare un'operazione, escludendo il disegno dell'interfaccia grafica e l'invio dell'e-mail.
### 3.1 Interfaccia grafica e integrità dei dati
 
| Codice | Categoria | Priorità | Requisito / vincolo | Fonte | Criterio di verifica |
|---|---|---|---|---|---|
| NFC-1 | Interfaccia grafica | MUST | Tutte le funzionalità individuali (IF) che richiedono l'interazione dell'utente sono eseguibili dall'interfaccia grafica, senza usare la riga di comando né modificare a mano i file dell'archivio. | Documentale: P. 18 | Collaudo manuale con una checklist che elenca tutte le IF: ogni IF è eseguita dalla GUI. |
| NFC-2 | Integrità – Non sovrapposizione aula | MUST | Un'aula non può essere occupata contemporaneamente da più prenotazioni: per la stessa aula e la stessa data, le fasce orarie di due prenotazioni (o occorrenze di una serie) non possono intersecarsi; due fasce con il solo estremo in comune, di cui un estremo è di termine e l'altro di inizio, non sono sovrapposte. Un inserimento o una modifica che violerebbe il vincolo viene rifiutato per intero e l'archivio resta invariato. | Documentale: P. 20 | Test automatici (JUnit) con esito atteso:<br>&bull; stessa aula, stessa data, fascia sovrapposta (anche con docente diverso) → rifiutata;<br>&bull; stessa aula, fasce adiacenti (10:00–12:00 e 12:00–14:00) → accettata;<br>&bull; serie ricorrente con una sola occorrenza in conflitto sull'aula → rifiutata per intero, archivio invariato;<br>&bull; modifica di una prenotazione che mantiene la propria fascia → accettata. |
| NFC-3 | Integrità – Non sovrapposizione docente | MUST | Un docente non può essere responsabile contemporaneamente di più prenotazioni: per lo stesso docente e la stessa data, le fasce orarie di due prenotazioni (o occorrenze di una serie) non possono intersecarsi, anche se in aule diverse; due fasce con il solo estremo in comune, di cui un estremo è di termine e l'altro di inizio, non sono sovrapposte. Un inserimento o una modifica che violerebbe il vincolo viene rifiutato per intero e l'archivio resta invariato. | Documentale: P. 20 | Test automatici (JUnit) con esito atteso:<br>&bull; stesso docente, stessa data, aula diversa, fascia sovrapposta → rifiutata;<br>&bull; stesso docente, fasce adiacenti in aule diverse → accettata;<br>&bull; serie ricorrente con una sola occorrenza in conflitto sul docente → rifiutata per intero, archivio invariato;<br>&bull; modifica di una prenotazione che mantiene la propria fascia → accettata. |
| NFC-4 | Integrità – Data e ora correnti | MUST | La data e l'ora correnti, usate per stabilire se una prenotazione è passata, in corso o futura (Glossario) e per i controlli di DF-15.2, sono lette dall'orologio del sistema operativo della postazione, nell'ora locale. | Analisi del gruppo | Test JUnit che sostituiscono l'orologio con uno fisso (`java.time.Clock.fixed`) e verificano che:<br>&bull; una prenotazione terminata 1 minuto prima sia classificata passata;<br>&bull; una prenotazione iniziata 1 minuto prima e non ancora terminata sia classificata in corso;<br>&bull; una prenotazione che inizia 1 minuto dopo sia classificata futura. |
 
### 3.2 Usabilità
 
| Codice | Categoria | Priorità | Requisito / vincolo | Fonte | Criterio di verifica |
|---|---|---|---|---|---|
| NFC-5 | Usabilità – Lingua | MUST | Tutti i testi dell'interfaccia grafica, i messaggi all'utente e le ricevute e-mail (IS-1) sono in lingua italiana. | Analisi del gruppo | Ispezione di ogni schermata, di ogni messaggio prodotto dai casi di collaudo e di una ricevuta per ciascun tipo (inserimento, modifica, cancellazione). |
| NFC-6 | Usabilità – Messaggi senza dettagli tecnici | MUST | Nessun messaggio mostrato all'utente contiene dettagli tecnici (nomi di eccezioni, stack trace, nomi di classi o metodi). In caso di errore imprevisto il sistema mostra un messaggio generico e resta in esecuzione. | Analisi del gruppo (UI-2) | Ispezione dei messaggi mostrati in tutti i casi di collaudo con esito negativo, compreso il fallimento del salvataggio (NFC-17): nessun dettaglio tecnico e applicazione ancora in esecuzione dopo la chiusura del messaggio. |
| NFC-7 | Usabilità – Conferma delle cancellazioni | MUST | Ogni cancellazione (aula, docente, prenotazione singola, occorrenza di una serie, occorrenze future di una serie) è eseguita solo dopo la conferma esplicita dell'utente in una finestra che riepiloga l'elemento da cancellare (*UI-10*). Se l'utente annulla, l'archivio resta invariato. | Analisi del gruppo (A-5) | Per ciascun tipo di cancellazione:<br>&bull; scelta «Annulla» → elemento ancora presente in archivio;<br>&bull; scelta «Conferma» → elemento rimosso. |
| NFC-8 | Usabilità – Risoluzione minima | SHOULD | Tutte le schermate sono utilizzabili, senza elementi tagliati o sovrapposti, con una risoluzione dello schermo di 1920x1080 e 1280x720 pixel. | Analisi del gruppo | Ispezione di ogni schermata a 1920x1080 e 1280x720. |
| NFC-9 | Usabilità – Facilità di apprendimento | SHOULD | Un utente che non ha mai usato il sistema, senza formazione né manuale, completa l'inserimento di una prenotazione singola entro 3 minuti dalla comparsa della schermata principale. | Analisi del gruppo | Prova con almeno 3 persone esterne al gruppo, con aula e docente già presenti in archivio: il requisito è soddisfatto se tutte completano l'inserimento entro 3 minuti. |
 
### 3.3 Prestazioni e capacità
 
| Codice | Categoria | Priorità | Requisito / vincolo | Fonte | Criterio di verifica |
|---|---|---|---|---|---|
| NFC-10 | Capacità | MUST | Il sistema gestisce senza errori l'archivio di riferimento (100 aule, 500 docenti, 20 account, 5.000 prenotazioni). | Analisi del gruppo | Verifica per analisi del codice: aule, docenti, account e prenotazioni sono tenuti in collezioni dinamiche (`List`, `Set`) e salvati in file di testo letti riga per riga, senza limiti fissi al numero di elementi. |
| NFC-11 | Prestazioni – Consultazione | SHOULD (rinviato) | Con l'archivio di riferimento, sulla postazione di riferimento, il tempo di elaborazione di ogni visualizzazione, ricerca o filtro (aule, docenti, prenotazioni, aule disponibili) non supera 1 secondo. | Analisi del gruppo | Test automatico, eseguito sulla postazione di riferimento, che ripete 10 volte ciascuna operazione sull'archivio di riferimento: tutte le misure ≤ 1 s. |
| NFC-12 | Prestazioni – Aggiornamento | SHOULD (rinviato) | Con l'archivio di riferimento, sulla postazione di riferimento, il tempo di elaborazione di ogni inserimento, modifica o cancellazione, compresi il controllo delle sovrapposizioni (NFC-2, NFC-3) per una serie fino a 52 occorrenze, non supera 2 secondi. L'invio della ricevuta (NFC-25) è escluso dalla misura. | Analisi del gruppo | Test automatico, eseguito sulla postazione di riferimento, che ripete 10 volte: inserimento singolo, inserimento di una serie di 52 occorrenze, modifica, cancellazione. Tutte le misure ≤ 2 s. |
| NFC-13 | Prestazioni – Avvio | SHOULD | Con l'archivio di riferimento, sulla postazione di riferimento, la schermata di accesso compare entro 5 secondi dal lancio dell'applicazione. | Analisi del gruppo | Misura con cronometro su 5 avvii consecutivi: tutte le misure ≤ 5 s. |
 
### 3.4 Affidabilità e persistenza
 
| Codice | Categoria | Priorità | Requisito / vincolo | Fonte | Criterio di verifica |
|---|---|---|---|---|---|
| NFC-14 | Persistenza – Posizione dell'archivio | MUST | I file dell'archivio (DF-17) si trovano nella cartella `UniSpace` all'interno della cartella home dell'utente del sistema operativo (es. `C:\Users\<utente>\UniSpace`). Se la cartella non esiste, il sistema la crea all'avvio. | Analisi del gruppo  | Primo avvio su una postazione senza la cartella → cartella `UniSpace` creata nella home dell'utente, con i file dell'archivio al suo interno. |
| NFC-15 | Affidabilità – Istanza unica | SHOULD (rinviato) | Sulla stessa postazione può essere in esecuzione una sola istanza del sistema: un secondo avvio mostra un messaggio e termina senza leggere né modificare l'archivio. | Analisi del gruppo | &bull; Secondo avvio con la prima istanza attiva → messaggio e chiusura, file dell'archivio invariati;<br>&bull; dopo la chiusura forzata della prima istanza, un nuovo avvio riesce. |
| NFC-16 | Persistenza – Salvataggio immediato | MUST | Ogni operazione che modifica l'archivio è salvata su file prima che il sistema mostri il messaggio di esito positivo (UI-2). | Documentale: P. 20; Analisi del gruppo | Dopo il messaggio di esito positivo di un inserimento, di una modifica e di una cancellazione: chiusura forzata del processo (es. da Gestione attività) e riavvio → l'effetto dell'operazione è presente. |
| NFC-17 | Affidabilità – Salvataggio senza effetti parziali | MUST | Se il salvataggio su file non riesce (es. disco pieno, permessi insufficienti), l'operazione è annullata: i file sul disco restano nella versione precedente, i dati in memoria tornano allo stato precedente all'operazione e il sistema mostra un messaggio d'errore. | Analisi del gruppo ( *DF-17*) | Test JUnit in cui, dopo un primo salvataggio riuscito, la scrittura successiva viene fatta fallire simulando un errore di I/O:<br>&bull; l'operazione restituisce un errore;<br>&bull; il file dell'archivio ha la stessa impronta SHA-256 che aveva dopo il primo salvataggio;<br>&bull; l'elemento della seconda operazione non è presente in memoria. |
| NFC-18 | Persistenza – Primo avvio | MUST | Se all'avvio nessuno dei file dell'archivio esiste, il sistema crea un archivio vuoto e mostra la schermata di creazione del primo account (IF-0.2), che assume il ruolo di Segretario Amministratore. | Analisi del gruppo (A-7) | Avvio con cartella `UniSpace` vuota o assente → file dell'archivio vuoti creati e schermata di creazione dell'account mostrata; l'account creato ha ruolo Segretario Amministratore. |
| NFC-19 | Affidabilità – Archivio danneggiato o incompleto | MUST | Se all'avvio un file dell'archivio è presente ma non leggibile, non conforme al formato atteso o con riferimenti incoerenti (es. prenotazione relativa a un'aula inesistente), oppure esiste solo una parte dei file, il sistema mostra un messaggio che indica il file coinvolto, non modifica né sovrascrive alcun file e termina senza aprire la schermata di accesso. | Analisi del gruppo | &bull; File dell'archivio troncato a metà → messaggio con il nome del file, tutti i file con la stessa impronta SHA-256 di prima, schermata di accesso non mostrata;<br>&bull; rimozione di uno solo dei file dell'archivio → stesso esito. |
| NFC-20 | Affidabilità – Copia di sicurezza | SHOULD | Prima di sovrascrivere un file dell'archivio, il sistema ne conserva la versione precedente nella stessa cartella, con lo stesso nome seguito dall'estensione `.bak`. È conservata solo l'ultima versione precedente. | Analisi del gruppo | Due inserimenti consecutivi → il file `.bak` contiene l'archivio come era dopo il primo inserimento. |
| NFC-21 | Persistenza – Codifica dei caratteri | MUST | I file dell'archivio sono scritti e letti con codifica UTF-8, indipendentemente dalla codifica predefinita del sistema operativo. Lettere accentate e apostrofi (DF-6) sono conservati senza alterazioni. | Analisi del gruppo (DF-6) | Inserimento del docente «Nicolò D'Amico» e dell'aula di nome «Aula Società», chiusura e riavvio → testi identici a quelli inseriti. La prova è eseguita su Windows. |
 
### 3.5 Sicurezza
 
| Codice | Categoria | Priorità | Requisito / vincolo | Fonte | Criterio di verifica |
|---|---|---|---|---|---|
| NFC-22 | Sicurezza – Memorizzazione delle password degli account | MUST | Le password degli account (DF-18) non sono mai memorizzate né scritte in chiaro. Per ogni account il sistema memorizza l'hash della password calcolato con l'algoritmo PBKDF2WithHmacSHA256 (incluso in Java 8), con almeno 10.000 iterazioni e un sale casuale di 16 byte generato con `SecureRandom`, diverso per ogni account e memorizzato insieme all'hash. | Analisi del gruppo (DF-18) | &bull; Ricerca della password in chiaro in tutti i file della cartella `UniSpace` → nessuna occorrenza;<br>&bull; due account con la stessa password → hash memorizzati diversi;<br>&bull; test JUnit: password corretta accettata, password errata rifiutata. |
| NFC-23 | Sicurezza – Inserimento mascherato | MUST | Nei campi di inserimento della password i caratteri digitati sono mascherati e la password non è mai mostrata a schermo. | Analisi del gruppo | Ispezione delle schermate di accesso (IF-0.1) e di creazione dell'account (IF-0.2). |
| NFC-24 | Sicurezza – Controllo dei privilegi | MUST | Un utente autenticato come Segretario non può eseguire le funzioni che *Attori e stakeholder* riserva al Segretario Amministratore: i relativi comandi non sono abilitati nell'interfaccia e la logica applicativa rifiuta la richiesta anche se invocata direttamente. | Analisi del gruppo (A-8) | &bull; Accesso come Segretario → comandi riservati assenti dall'interfaccia;<br>&bull; test JUnit che invocano ciascuna funzione riservata con un utente di ruolo Segretario → richiesta rifiutata, archivio invariato. |
 
### 3.6 Interfaccia con il Mail Server
 
| Codice | Categoria | Priorità | Requisito / vincolo | Fonte | Criterio di verifica |
|---|---|---|---|---|---|
| NFC-25 | Mail – Esito indipendente dall'invio | MUST | L'invio della ricevuta (IS-1) avviene dopo il salvataggio dell'operazione e non ne modifica l'esito. Se l'invio fallisce (server non raggiungibile, invio rifiutato, configurazione assente o incompleta) oppure non si conclude entro 10 secondi, l'operazione resta salvata e il sistema mostra un avviso che indica che il docente non è stato notificato. Non sono previsti nuovi tentativi automatici di invio. | Analisi del gruppo (IS-1) | Indirizzo del mail server impostato su un host inesistente, poi inserimento di una prenotazione → prenotazione presente in archivio; avviso mostrato non oltre 11 secondi dal messaggio di esito positivo (10 s più 1 s di tolleranza). |
| NFC-26 | Mail – Interfaccia reattiva durante l'invio | MUST | Durante l'invio di una ricevuta l'interfaccia grafica resta utilizzabile: l'utente può consultare gli elenchi e avviare altre operazioni. | Analisi del gruppo | Con il mail server non raggiungibile (come in NFC-25), durante l'attesa dell'avviso si apre e si scorre l'elenco delle aule e si inserisce una nuova aula, senza blocchi dell'interfaccia. |
| NFC-27 | Mail – Connessione cifrata | SHOULD | La connessione al mail server avviene su canale cifrato (SMTP con STARTTLS oppure SMTP su SSL/TLS). | Analisi del gruppo | Invio di prova verso un server che accetta solo connessioni cifrate (es. porta 587 con STARTTLS obbligatorio) → ricevuta recapitata. |
| NFC-28 | Mail – Parametri esterni al codice | SHOULD | Indirizzo e porta del mail server, indirizzo del mittente e credenziali di accesso non compaiono nel codice sorgente dell'applicazione (`src/main/java`) e la password reale non compare in nessun file del repository; i test usano solo valori fittizi. I parametri sono letti da un file di configurazione nella cartella `UniSpace` (NFC-14), distinto dai file dell'archivio (DF-17). Se il file manca o è incompleto, le operazioni sulle prenotazioni restano possibili e si applica NFC-25. | Analisi del gruppo | &bull; ricerca dei parametri in `src/main/java` → nessuna occorrenza;<br>&bull; ricerca della password reale nel repository → nessuna occorrenza;<br>&bull; modifica del file di configurazione e riavvio → ricevute inviate con i nuovi parametri, senza ricompilare;<br>&bull; file rimosso → prenotazione salvata e avviso di NFC-25. |
 
### 3.7 Piattaforma, sviluppo e documentazione
 
| Codice | Categoria | Priorità | Requisito / vincolo | Fonte | Criterio di verifica |
|---|---|---|---|---|---|
| NFC-29 | Piattaforma – Linguaggio e GUI | MUST | Il sistema è sviluppato in Java SE 8 (sorgente e bytecode di livello 1.8) con interfaccia grafica JavaFX ed è eseguibile su un JRE 8 che includa JavaFX. | Documentale: P. 4; Analisi del gruppo | &bull; `pom.xml` con `maven.compiler.source` e `maven.compiler.target` uguali a `1.8`;<br>&bull; avvio dell'applicazione su un JRE 8 con JavaFX. |
| NFC-30 | Portabilità | SHOULD | Il sistema è eseguibile, senza modifiche al codice né ricompilazione, su Windows 10 o successivo e su almeno un sistema operativo tra macOS e Linux. | Analisi del gruppo | Con lo stesso pacchetto, su entrambi i sistemi operativi: accesso, inserimento di un'aula, di un docente e di una prenotazione, chiusura e riavvio → dati presenti. |
| NFC-31 | Sviluppo – Build automatica | MUST | Il progetto si compila, esegue i test e produce il pacchetto `UniSpace-1.0-SNAPSHOT.jar` con il solo comando `mvn clean package`, senza passi manuali. L'applicazione si avvia con `mvn exec:java -Dexec.mainClass=it.unisa.diem.softeng.Main`. | Documentale: P. 4, P. 16 | Su una copia appena clonata del repository, con JDK 8 (JavaFX incluso) e Maven installati, dalla cartella `UniSpace`: `mvn clean package` termina con BUILD SUCCESS e crea il JAR in `target/`; il comando di avvio apre la schermata di accesso. |
| NFC-32 | Sviluppo – Controllo di versione | MUST | Codice sorgente, test e documenti di progetto sono gestiti con git in un repository GitHub accessibile pubblicamente in lettura; ogni membro del gruppo registra con commit propri il codice che ha realizzato. | Documentale: P. 4, P. 5, P. 16 | &bull; Apertura del repository da un browser senza autenticazione;<br>&bull; `git log` mostra commit di ciascun membro del gruppo. |
| NFC-33 | Sviluppo – Test automatici | MUST | Le classi delle prenotazioni, degli account, della configurazione, della validazione, dei filtri, della persistenza e della notifica hanno test unitari automatizzati JUnit 5, e tutti i test attivi sono superati. Le classi dell'interfaccia grafica e l'anagrafica di aule e docenti si verificano con test di sistema manuali sui casi d'uso `UC-03`–`UC-12`. I test che richiedono un servizio esterno reale sono disattivati con `@Disabled` e motivati nel codice. | Documentale: P. 8, P. 16 | &bull; `mvn test` termina con 0 fallimenti e 0 errori;<br>&bull; ogni test disattivato riporta il motivo nell'annotazione `@Disabled`. |
| NFC-34 | Sviluppo – Documentazione del codice | MUST | Le classi e i metodi pubblici sono documentati con commenti Doxygen (`@brief`, `@param`, `@return`, `@pre`, `@post`); la documentazione HTML e LaTeX si genera dal `Doxyfile` presente nella cartella `UniSpace` del repository. | Documentale: P. 7, P. 16 | &bull; Dalla cartella `UniSpace`, `doxygen Doxyfile` crea `Doxygen/html` e `Doxygen/latex` senza errori;<br>&bull; ispezione delle pagine delle classi non grafiche: ogni classe e ogni metodo pubblico ha una descrizione. |
 
### 3.8 Motivazioni delle scelte
 
- **Data e ora correnti (NFC-4).** Il Glossario e DF-15.2 usano i concetti di «passata», «in corso», «futura» e «data corrente» senza dire da dove si ricava l'istante attuale. NFC-4 elimina l'ambiguità, e l'uso di un orologio sostituibile rende questi controlli testabili con JUnit.
- **Usabilità (NFC-5 – NFC-9).** Gli utenti sono impiegati di segreteria, non tecnici. Messaggi senza dettagli tecnici (NFC-6) e conferma delle cancellazioni (NFC-7) riducono gli errori operativi, in coerenza con A-5. 
- **Dimensionamento (NFC-10 – NFC-13).** Un dipartimento medio ha circa 30 aule e 150 docenti; l'archivio di riferimento deve poter contenere almeno 5.000 prenotazioni. La soglia di 1 secondo per le consultazioni, le operazioni più frequenti, mantiene l'interazione fluida; per gli aggiornamenti e per l'avvio, meno frequenti, si accettano 2 e 5 secondi.
- **Persistenza e affidabilità (NFC-14 – NFC-21).** La postazione è unica e condivisa, quindi l'archivio è uno solo e il rischio principale è la sua perdita o corruzione:
  - NFC-16 garantisce che ciò che l'utente vede confermato sia già su disco;
  - NFC-17 evita file scritti a metà; NFC-20 permette il ripristino manuale dell'ultima versione dalla copia `.bak`;
  - NFC-19 evita che un archivio danneggiato venga sostituito da uno vuoto, perdendo tutti i dati, e impedisce che la rimozione di uno solo dei file (per esempio quello che contiene gli account) faccia ripartire la creazione del primo Segretario Amministratore (NFC-18);
  - NFC-15 evita che due istanze sovrascrivano a vicenda l'archivio;
  - NFC-21 è necessario perché su Windows la codifica predefinita non è UTF-8 e altererebbe nomi come «Nicolò».
- **Sicurezza (NFC-22 – NFC-24).** PBKDF2WithHmacSHA256 è disponibile in Java 8 senza librerie esterne; il sale per account impedisce che password uguali producano hash uguali. NFC-24 richiede il controllo anche nella logica applicativa, non solo nell'interfaccia, così che sia verificabile con test JUnit. La password del mail server (NFC-28) resta nel file di configurazione locale: è un rischio accettato su una postazione singola, ma quel file non deve mai finire nel repository, che è pubblico (NFC-32).
- **Mail Server (NFC-25 – NFC-28).** La ricevuta è un servizio accessorio: un guasto del mail server non deve impedire la gestione delle prenotazioni, che è lo scopo principale del sistema. Per semplicità non sono previsti nuovi tentativi automatici: in caso di avviso la segreteria informa il docente con altri mezzi.
- **Piattaforma e processo (NFC-29 – NFC-34).** Riportano nel documento i vincoli delle slide 4, 5, 7, 8 e 16 della traccia (Maven, GitHub, Doxygen, JUnit), così che la checklist di valutazione diventi verificabile requisito per requisito.

## 4. Casi d’uso — descrizione testuale

[↩ Torna al sommario](#sommario-rapido)

### 4.1 Diagramma dei casi d'uso

![Diagramma dei casi d'uso](img/casi_uso_prenotazione_aule.svg)

*Figura 4.1 – Diagramma dei casi d'uso complessivo (UniSpace)*

<details>
<summary><b>▶ Clicca qui per visualizzare / nascondere il codice sorgente PlantUML (.puml)</b></summary>

```plantuml
@startuml casi_uso_prenotazione_aule
' Diagramma dei casi d'uso - UniSpace, Sistema di Gestione e Prenotazione Aule Universitarie
'
' Ruoli (tabella "Attori e stakeholder", A-8, BF-6, NFC-24):
'  - Segretario: anagrafiche aule e docenti, prenotazioni, periodo accademico;
'  - Segretario Amministratore: specializzazione del Segretario, con in piu'
'    la sola gestione degli account (registrazione, visualizzazione,
'    rimozione, ripristino password).
' Ogni caso d'uso e' tracciato su una o piu' IF (vedi tabella nella sezione 4.1).

title Diagramma dei casi d'uso - UniSpace (Gruppo 4)
left to right direction


actor "Segretario" as SEG
actor "Segretario\nAmministratore" as ADM
actor "Mail Server" as MAIL <<sistema>>

' Specializzazione: freccia verso l'attore piu' generale
SEG <|-- ADM

rectangle "UniSpace - Sistema Prenotazione Aule" {

  package "Autenticazione" {
    usecase "UC-01 Accedi al sistema" as UC01
    usecase "UC-28 Esci dal sistema\n(logout)" as UC28
  }

  package "Gestione account (solo Segretario Amministratore)" {
    usecase "UC-02 Registra account" as UC02
    usecase "UC-25 Visualizza account" as UC25
    usecase "UC-26 Rimuovi account" as UC26
    usecase "UC-27 Ripristina password\naccount" as UC27
  }

  package "Gestione anagrafiche" {
    package "Anagrafica aule" {
      usecase "UC-03 Inserisci aula" as UC03
      usecase "UC-04 Modifica aula" as UC04
      usecase "UC-05 Cancella aula" as UC05
      usecase "UC-06 Visualizza lista aule" as UC06
      usecase "UC-07 Cerca aula\n(nome, codice o capienza minima)" as UC07
    }
    usecase "UC-13 Verifica prenotazioni\nfuture o in corso collegate" as UC13
    package "Anagrafica docenti" {
      usecase "UC-08 Inserisci docente" as UC08
      usecase "UC-09 Modifica docente" as UC09
      usecase "UC-10 Cancella docente" as UC10
      usecase "UC-11 Visualizza lista docenti\n(ordinata per cognome o nome)" as UC11
      usecase "UC-12 Cerca docente\n(cognome o e-mail istituzionale)" as UC12
    }
  }

  package "Gestione prenotazioni" {
    usecase "UC-14 Cerca aule disponibili\n(data e fascia oraria)" as UC14
    usecase "UC-15 Inserisci prenotazione" as UC15
    usecase "UC-16 Definisci ricorrenza\nsettimanale" as UC16
    usecase "UC-17 Verifica sovrapposizioni\n(aula e docente)" as UC17
    usecase "UC-20 Modifica prenotazione" as UC20
    usecase "UC-18 Visualizza prenotazioni\n(ordinate per data e ora)" as UC18
    usecase "UC-19 Visualizza prenotazioni\nfiltrate (per aula o docente)" as UC19
    usecase "UC-29 Cerca prenotazioni\n(aula, docente, tipo, data\no fascia oraria)" as UC29
    usecase "UC-21 Cancella prenotazione" as UC21
    usecase "UC-22 Cancella occorrenze future\n(o in corso) della serie" as UC22
    usecase "UC-23 Notifica docente\nvia e-mail" as UC23
  }

  package "Configurazione" {
    usecase "UC-24 Configura periodo accademico\ne festivita'" as UC24
    usecase "UC-30 Configura dominio\ne-mail istituzionale" as UC30
  }
}

' --- Segretario (ereditato anche dal Segretario Amministratore) ---
SEG -- UC01
SEG -- UC28
SEG -- UC03
SEG -- UC04
SEG -- UC05
SEG -- UC06
SEG -- UC07
SEG -- UC08
SEG -- UC09
SEG -- UC10
SEG -- UC11
SEG -- UC12
SEG -- UC14
SEG -- UC15
SEG -- UC20
SEG -- UC18
SEG -- UC19
SEG -- UC29
SEG -- UC21
SEG -- UC24
SEG -- UC30

' --- Solo Segretario Amministratore ---
ADM -- UC02
ADM -- UC25
ADM -- UC26
ADM -- UC27

' --- include: sempre eseguito (freccia verso il caso incluso) ---
' ("right" in UC19 -> UC29 serve solo alla disposizione grafica)
UC15 ..> UC17 : <<include>>
UC20 ..> UC17 : <<include>>
UC15 ..> UC23 : <<include>>
UC20 ..> UC23 : <<include>>
UC21 ..> UC23 : <<include>>
UC05 ..> UC13 : <<include>>
UC10 ..> UC13 : <<include>>
UC19 .right.> UC29 : <<include>>

' --- extend: solo sotto condizione (freccia verso il caso esteso) ---
UC15 <.. UC16 : <<extend>>\n[ricorrenza selezionata]
UC21 <.. UC22 : <<extend>>\n[serie ricorrente e scelta\n"occorrenze future"]

' --- Layout: collegamento invisibile per portare il package Configurazione in fondo ---
UC29 -[hidden]-> UC24

' --- Attore secondario ---
UC23 -- MAIL

@enduml


```

📁 **File sorgente:** [casi_uso_prenotazione_aule.puml](casi_uso_prenotazione_aule.puml)
</details>


### Descrizione del diagramma dei casi d’uso

Il diagramma (Figura 4.1) rappresenta i servizi che UniSpace offre ai suoi attori. Ogni caso d'uso corrisponde a una o più funzionalità individuali (IF) della sezione 2.2; la corrispondenza completa è riportata nella tabella in fondo a questa sezione. I casi d'uso sono raggruppati in cinque aree: *Autenticazione*, *Gestione account*, *Gestione anagrafiche*, *Gestione prenotazioni* e *Configurazione*.
 
L'autenticazione (`UC-01 Accedi al sistema`) è una precondizione di tutti gli altri casi d'uso e per questo non è collegata a essi con relazioni «include». L'unica eccezione è `UC-02 Registra account` al primo avvio del sistema (vedi punto 1).
 
1. **Attori primari.**
   - Il **Segretario** si autentica (`UC-01`) e termina la sessione (`UC-28`). Gestisce l'anagrafica delle aule (`UC-03`–`UC-07`) e quella dei docenti (`UC-08`–`UC-12`). Gestisce le prenotazioni: ricerca delle aule disponibili (`UC-14`), inserimento (`UC-15`), modifica (`UC-20`), visualizzazione completa (`UC-18`) o filtrata per aula o docente (`UC-19`), ricerca (`UC-29`) e cancellazione (`UC-21`). Imposta infine i dati di configurazione: periodo delle attività accademiche e festività (`UC-24`) e dominio dell'e-mail istituzionale (`UC-30`). Questa ripartizione segue la tabella *Attori e stakeholder*, che *NFC-24* indica come riferimento per i privilegi.
   - Il **Segretario Amministratore** è una specializzazione del Segretario. La relazione è rappresentata dalla freccia con punta a triangolo rivolta verso il Segretario, cioè verso l'attore più generale. L'Amministratore eredita quindi tutti i casi d'uso del Segretario senza che sia necessario ricollegarli. In più gestisce in modo esclusivo gli account (*A-8*, *BF-6*, *BF-7*): registrazione (`UC-02`), visualizzazione (`UC-25`), rimozione (`UC-26`) e ripristino della password (`UC-27`).
   - **Primo avvio.** Quando l'archivio degli account è vuoto (*NFC-18*), `UC-02` si esegue senza autenticazione, dalla schermata di registrazione (*UI-8*), e l'account creato assume il ruolo di Segretario Amministratore (*A-7*, *DF-18.2*). Da quel momento solo l'Amministratore può registrare nuovi account, che hanno ruolo Segretario.
2. **Attore secondario.** Il **Mail Server** («sistema») partecipa soltanto a `UC-23 Notifica docente via e-mail` (*IF-3.9*, *IS-1*). L'invio avviene dopo il salvataggio e non ne modifica l'esito: se fallisce, l'operazione resta salvata e il segretario riceve un avviso (*NFC-25*).
3. **Relazioni «include».** Si usano quando il caso d'uso incluso viene eseguito *sempre* come passo del caso d'uso che lo include. La freccia è rivolta verso il caso d'uso incluso.
   - `UC-15 Inserisci prenotazione` e `UC-20 Modifica prenotazione` includono `UC-17 Verifica sovrapposizioni`. Il caso d'uso controlla che né l'aula (*NFC-2*) né il docente (*NFC-3*) siano già impegnati nella stessa data e fascia oraria. Due fasce con il solo estremo in comune non sono sovrapposte. Per una prenotazione ricorrente il controllo riguarda ogni occorrenza della serie e, in caso di conflitto, la serie è rifiutata per intero (*A-6*). Nella modifica sono escluse dal controllo la prenotazione originale e, se ricorrente, le sue occorrenze future (*IF-3.3*).
   - `UC-15`, `UC-20` e `UC-21 Cancella prenotazione` includono `UC-23 Notifica docente via e-mail`: ogni inserimento, modifica o cancellazione di una prenotazione produce una ricevuta per il docente (*IF-3.9*).
   - `UC-05 Cancella aula` e `UC-10 Cancella docente` includono `UC-13 Verifica prenotazioni future o in corso collegate`. La cancellazione è rifiutata se all'aula o al docente è associata almeno una prenotazione futura o in corso (*A-5*, *DF-12*). Se esistono solo prenotazioni passate, la cancellazione procede e le rimuove insieme all'aula o al docente (*IF-1.3*, *IF-2.3*).
   - `UC-19 Visualizza prenotazioni filtrate` include `UC-29 Cerca prenotazioni`, perché l'elenco filtrato per aula o docente si ottiene con la ricerca delle prenotazioni (*IF-3.7* usa *IF-3.8*). `UC-29` resta comunque avviabile direttamente dal Segretario.
4. **Relazioni «extend».** Si usano quando il caso d'uso che estende viene eseguito *solo al verificarsi di una condizione*, indicata tra parentesi quadre sulla freccia. La freccia è rivolta verso il caso d'uso esteso.
   - `UC-16 Definisci ricorrenza settimanale` estende `UC-15 Inserisci prenotazione` quando il segretario seleziona la ricorrenza. La prenotazione si ripete ogni settimana, nello stesso giorno della data di inizio, fino alla data di termine inclusa (*IF-3.2*). Le date festive non generano occorrenze (*A-6*), così tutte le occorrenze della serie rispettano *DF-15.2*; la serie è inserita solo se nessuna occorrenza è in conflitto (*A-6*).
   - `UC-22 Cancella occorrenze future (o in corso) della serie` estende `UC-21 Cancella prenotazione`. Si applica quando la prenotazione selezionata fa parte di una serie ricorrente e il segretario sceglie di eliminare tutte le occorrenze non ancora passate, cioè quelle future o in corso secondo il Glossario (*IF-3.5*). Le occorrenze passate restano invariate. Senza questa scelta, `UC-21` elimina la sola prenotazione singola o la sola occorrenza selezionata (*IF-3.4*). Poiché `UC-22` estende `UC-21`, anche in questo caso il docente riceve la ricevuta tramite `UC-23`.
5. **Elementi non rappresentati come casi d'uso.** La finestra di conferma delle cancellazioni (*UI-10*, *NFC-7*) e i messaggi di esito (*UI-2*) sono elementi dell'interfaccia che compaiono all'interno dei casi d'uso, non obiettivi autonomi dell'attore. Per questo sono descritti nei flussi testuali e non compaiono nel diagramma.
#### Corrispondenza tra casi d'uso e requisiti
 
La tabella fa da indice dei casi d'uso; l'elenco completo dei requisiti di ciascuno è nel campo *Requisiti correlati* della relativa scheda (sezione 4.2).
 
| Caso d'uso | Attore | Requisiti |
|---|---|---|
| UC-01 Accedi al sistema | Segretario | IF-0.1, UI-7 |
| UC-02 Registra account | Segretario Amministratore | IF-0.2, A-7, DF-18.2, UI-8, NFC-18 |
| UC-03 Inserisci aula | Segretario | IF-1.1, UI-11 |
| UC-04 Modifica aula | Segretario | IF-1.2, UI-12 |
| UC-05 Cancella aula | Segretario | IF-1.3, UI-13 |
| UC-06 Visualizza lista aule | Segretario | IF-1.4, UI-14 |
| UC-07 Cerca aula (nome, codice o capienza minima) | Segretario | IF-1.5, UI-14 |
| UC-08 Inserisci docente | Segretario | IF-2.1, UI-15 |
| UC-09 Modifica docente | Segretario | IF-2.2, UI-16 |
| UC-10 Cancella docente | Segretario | IF-2.3, UI-17 |
| UC-11 Visualizza lista docenti (ordinata per cognome o nome) | Segretario | IF-2.4, UI-17 |
| UC-12 Cerca docente (cognome o e-mail istituzionale) | Segretario | IF-2.5, UI-17 |
| UC-13 Verifica prenotazioni future o in corso collegate | — (incluso) | DF-12, A-5 |
| UC-14 Cerca aule disponibili | Segretario | IF-1.6, UI-14 |
| UC-15 Inserisci prenotazione | Segretario | IF-3.1, UI-1 |
| UC-16 Definisci ricorrenza settimanale | — (estende UC-15) | IF-3.2, A-6 |
| UC-17 Verifica sovrapposizioni | — (incluso) | NFC-2, NFC-3, A-6 |
| UC-18 Visualizza prenotazioni | Segretario | IF-3.6, UI-3 |
| UC-19 Visualizza prenotazioni filtrate (per aula o docente) | Segretario | IF-3.7, UI-3 |
| UC-20 Modifica prenotazione | Segretario | IF-3.3, UI-4 |
| UC-21 Cancella prenotazione | Segretario | IF-3.4, UI-5 |
| UC-22 Cancella occorrenze future (o in corso) della serie | — (estende UC-21) | IF-3.5, UI-5 |
| UC-23 Notifica docente via e-mail | Mail Server | IF-3.9, IS-1, NFC-25 |
| UC-24 Configura periodo accademico e festività | Segretario | IF-4.1, UI-6 |
| UC-25 Visualizza account | Segretario Amministratore | IF-0.3, UI-9 |
| UC-26 Rimuovi account | Segretario Amministratore | IF-0.4, UI-9 |
| UC-27 Ripristina password account | Segretario Amministratore | IF-0.5, UI-9 |
| UC-28 Esci dal sistema (logout) | Segretario | IF-0.6 |
| UC-29 Cerca prenotazioni (aula, docente, tipo, data o fascia oraria) | Segretario | IF-3.8, UI-3 |
| UC-30 Configura dominio e-mail istituzionale | Segretario | IF-4.2, UI-6 |

---
 
### 4.2 Descrizioni testuali dei casi d'uso
 
Le tabelle seguenti descrivono tutti i casi d'uso del diagramma (Figura 4.1), in ordine di identificatore. Valgono le convenzioni seguenti:
 
- «Segretario» comprende anche il Segretario Amministratore, che ne eredita i casi d'uso (*A-8*).
- Ogni caso d'uso richiede che l'utente sia autenticato (`UC-01`), con l'unica eccezione di `UC-02` al primo avvio (*NFC-18*).
- Le cancellazioni chiedono conferma in una finestra di riepilogo (*UI-10*, *NFC-7*); ogni operazione che modifica l'archivio è salvata su file prima del messaggio di esito positivo (*NFC-16*).
- Nei flussi alternativi, il codice «4a» indica un'alternativa al passo 4 del flusso normale.
---
### UC-01 – Accedi al sistema

| Campo | Descrizione |
|---|---|
| **Attori partecipanti** | Segretario (o Segretario Amministratore) |
| **Precondizioni** | L'applicazione è avviata, l'archivio degli account è caricato in memoria (*DF-17*) e contiene almeno un account (*IF-0.1*); se l'archivio è vuoto si esegue invece `UC-02` (*NFC-18*). È visibile la schermata di accesso (*UI-7*). |
| **Postcondizioni** | L'utente è autenticato e ha accesso alle sole funzioni consentite dal ruolo del proprio account (*A-8*, *NFC-24*). |
| **Flusso normale** | 1. L'utente inserisce nome utente e password; i caratteri della password sono mascherati (*NFC-23*).<br>2. L'utente seleziona il pulsante di accesso.<br>3. Il sistema cerca l'account con il nome utente indicato (*A-2*) e confronta l'hash della password inserita con quello memorizzato (*DF-18*, *NFC-22*).<br>4. Il sistema apre la schermata principale abilitando le funzioni previste dal ruolo dell'account. |
| **Flussi alternativi** | **3a. Credenziali errate:**<br>1. Il sistema mostra un messaggio generico (es. «Nome utente o password errati»), senza indicare quale dato è sbagliato (*IF-0.1*, *UI-2*).<br>2. L'utente non è autenticato e può ripetere l'inserimento. |
| **Requisiti correlati** | IF-0.1, DF-17, DF-18, A-2, A-8, NFC-18, NFC-22, NFC-23, NFC-24, UI-2 e UI-7. |

---

### UC-02 – Registra account
 
| Campo | Descrizione |
|---|---|
| **Attori partecipanti** | Segretario Amministratore (al primo avvio, il segretario che crea il primo account e ne diventa Amministratore, *A-7*) |
| **Precondizioni** | L'archivio degli account è caricato in memoria (*DF-17*). L'archivio è vuoto (primo avvio, *NFC-18*) oppure l'utente è autenticato come Segretario Amministratore (`UC-01`). È visibile la schermata di registrazione (*UI-8*). |
| **Postcondizioni** | Il nuovo account è presente in archivio. Ha ruolo Segretario Amministratore se è il primo account creato, altrimenti ruolo Segretario (*A-7*, *DF-18.2*). |
| **Flusso normale** | 1. L'utente inserisce il nome utente e la password del nuovo account, digitando la password due volte (*UI-8*); i caratteri sono mascherati (*NFC-23*).<br>2. L'utente seleziona il pulsante di registrazione.<br>3. Il sistema verifica che il nome utente non sia vuoto, che la password rispetti i valori ammessi (*DF-18.1*), che le due password coincidano (*UI-8*) e che il nome utente non sia già usato (*DF-18.3*, *A-2*).<br>4. Il sistema assegna il ruolo Segretario Amministratore se l'archivio non contiene account, altrimenti il ruolo Segretario (*A-7*, *DF-18.2*); calcola l'hash della password (*NFC-22*) e salva nome utente, hash e ruolo (*DF-18*, *NFC-16*).<br>5. Il sistema mostra un messaggio di conferma (*UI-2*). |
| **Flussi alternativi** | **3a. Dati non validi (nome utente vuoto, password non conforme o password non coincidenti):**<br>1. Il sistema indica il vincolo violato (*UI-2*) e l'archivio resta invariato.<br>2. L'utente può correggere i dati.<br>**3b. Nome utente già esistente:**<br>1. Il sistema rifiuta la registrazione segnalando la violazione dell'unicità (*DF-18.3*).<br>2. L'archivio resta invariato e l'utente può scegliere un altro nome utente.<br>**4a. Salvataggio non riuscito:**<br>1. Il sistema annulla l'operazione, lascia invariati i file e i dati in memoria e mostra un messaggio di errore (*NFC-17*). |
| **Requisiti correlati** | IF-0.2, DF-17, DF-18, DF-18.1, DF-18.2, DF-18.3, A-2, A-7, A-8, NFC-16, NFC-17, NFC-18, NFC-22, NFC-23, UI-2 e UI-8. |

---

### UC-03 – Inserisci aula

| Campo | Descrizione |
|---|---|
| **Attori partecipanti** | Segretario (o Segretario Amministratore) |
| **Precondizioni** | L'utente è autenticato (`UC-01`) e l'archivio delle aule è caricato in memoria (*DF-17*). |
| **Postcondizioni** | La nuova aula è registrata nell'archivio e salvata su file. |
| **Flusso normale** | 1. L'utente seleziona il comando «+ Nuova aula» e il sistema mostra il modulo di inserimento (*UI-11*).<br>2. L'utente compila i campi: codice identificativo, nome, edificio, piano e capienza (*DF-7*).<br>3. L'utente richiede il salvataggio.<br>4. Il sistema verifica che i campi obbligatori siano valorizzati (*DF-8*), che il codice non sia già presente in archivio (*DF-9*, *A-2*), che la capienza sia un intero maggiore o uguale a 1 (*DF-10*) e che il piano sia un intero (*DF-11*).<br>5. Il sistema aggiunge l'aula all'archivio e salva su file (*NFC-16*).<br>6. Il sistema mostra un messaggio di conferma (*UI-2*). |
| **Flussi alternativi** | **4a. Codice identificativo già esistente:**<br>1. Il sistema rifiuta l'inserimento segnalando la violazione dell'unicità (*DF-9*).<br>2. L'archivio resta invariato e l'utente può correggere il codice.<br>**4b. Dati incompleti o non validi (campi vuoti, capienza minore di 1, piano non intero):**<br>1. Il sistema indica i campi non conformi e il vincolo violato (*UI-2*).<br>2. L'archivio resta invariato e l'utente può correggere i dati.<br>**5a. Salvataggio non riuscito:**<br>1. Il sistema annulla l'operazione, lascia invariati i file e i dati in memoria e mostra un messaggio di errore (*NFC-17*). |
| **Requisiti correlati** | IF-1.1, DF-7, DF-8, DF-9, DF-10, DF-11, DF-17, A-2, NFC-16, NFC-17, UI-2 e UI-11. |

---
 
### UC-04 – Modifica aula
 
| Campo | Descrizione |
|---|---|
| **Attori partecipanti** | Segretario (o Segretario Amministratore) |
| **Precondizioni** | L'utente è autenticato (`UC-01`), l'archivio delle aule e delle prenotazioni è caricato in memoria (*DF-17*) e l'aula da modificare è registrata. |
| **Postcondizioni** | L'aula è aggiornata in archivio. Se è cambiato il codice identificativo, il nuovo codice è riportato in tutte le prenotazioni collegate all'aula (*A-4*). |
| **Flusso normale** | 1. L'utente seleziona un'aula dall'elenco (`UC-06`) o dai risultati di una ricerca (`UC-07`) e sceglie il comando di modifica.<br>2. Il sistema mostra i dati attuali dell'aula nella schermata di modifica (*UI-12*).<br>3. L'utente modifica uno o più campi tra codice identificativo, nome, edificio, piano e capienza (*DF-7*).<br>4. L'utente richiede il salvataggio.<br>5. Il sistema verifica che i campi modificati siano valorizzati correttamente (*DF-8*), che il codice non sia già usato da un'altra aula (*DF-9*, *A-2*), che la capienza sia un intero maggiore o uguale a 1 (*DF-10*) e che il piano sia un intero (*DF-11*).<br>6. Il sistema aggiorna l'aula; se il codice è cambiato, lo aggiorna anche nelle prenotazioni passate, in corso e future collegate (*A-4*). Salva su file (*NFC-16*).<br>7. Il sistema mostra un messaggio di conferma (*UI-2*). |
| **Flussi alternativi** | **5a. Codice identificativo già usato da un'altra aula:**<br>1. Il sistema rifiuta la modifica segnalando la violazione dell'unicità (*DF-9*).<br>2. L'archivio resta invariato e l'utente può correggere il codice.<br>**5b. Dati incompleti o non validi:**<br>1. Il sistema indica i campi non conformi e il vincolo violato (*UI-2*).<br>2. L'archivio resta invariato e l'utente può correggere i dati.<br>**6a. Salvataggio non riuscito:**<br>1. Il sistema annulla l'operazione, lascia invariati i file e i dati in memoria e mostra un messaggio di errore (*NFC-17*). |
| **Requisiti correlati** | IF-1.2, DF-7, DF-8, DF-9, DF-10, DF-11, DF-17, A-2, A-4, NFC-16, NFC-17, UI-2 e UI-12. |
 
---
 
### UC-05 – Cancella aula
 
| Campo | Descrizione |
|---|---|
| **Attori partecipanti** | Segretario (o Segretario Amministratore) |
| **Precondizioni** | L'utente è autenticato (`UC-01`), l'archivio delle aule e delle prenotazioni è caricato in memoria (*DF-17*) e l'aula da cancellare è registrata. |
| **Postcondizioni** | L'aula non è più presente in archivio; sono rimosse anche le sue prenotazioni, tutte già passate (*IF-1.3*, *A-5*). |
| **Flusso normale** | 1. L'utente seleziona un'aula dall'elenco (`UC-06`) o dai risultati di una ricerca (`UC-07`) e sceglie il comando di cancellazione (*UI-13*).<br>2. Il sistema esegue `UC-13 Verifica prenotazioni future o in corso collegate` sull'aula selezionata.<br>3. Il sistema mostra una finestra che riepiloga l'aula da cancellare e chiede conferma (*NFC-7*, *UI-10*).<br>4. L'utente conferma.<br>5. Il sistema rimuove l'aula e le sue prenotazioni passate e salva su file (*NFC-16*).<br>6. Il sistema mostra un messaggio di conferma (*UI-2*). |
| **Flussi alternativi** | **2a. All'aula sono associate prenotazioni future o in corso:**<br>1. Il sistema rifiuta la cancellazione e ne indica il motivo (*DF-12*, *UI-2*).<br>2. L'archivio resta invariato.<br>**4a. Annullamento:**<br>1. L'utente sceglie «Annulla» nella finestra di conferma e l'aula resta in archivio (*NFC-7*).<br>**5a. Salvataggio non riuscito:**<br>1. Il sistema annulla l'operazione, lascia invariati i file e i dati in memoria e mostra un messaggio di errore (*NFC-17*). |
| **Requisiti correlati** | IF-1.3, DF-7, DF-12, DF-17, A-5, NFC-7, NFC-16, NFC-17, UI-2, UI-10, UI-13 e UC-13. |
 ---
 
### UC-06 – Visualizza lista aule
 
| Campo | Descrizione |
|---|---|
| **Attori partecipanti** | Segretario (o Segretario Amministratore) |
| **Precondizioni** | L'utente è autenticato (`UC-01`) e l'archivio delle aule è caricato in memoria (*DF-17*). |
| **Postcondizioni** | L'elenco delle aule è visibile in sola lettura. L'archivio resta invariato. |
| **Flusso normale** | 1. L'utente apre la schermata di riepilogo delle aule (*UI-14*).<br>2. Il sistema legge le aule presenti in archivio (*DF-7*).<br>3. Il sistema mostra in sola lettura l'elenco delle aule con codice, nome, edificio, piano e capienza. |
| **Flussi alternativi** | **2a. Nessuna aula registrata:**<br>1. Il sistema mostra un messaggio che indica l'assenza di aule (*UI-2*). |
| **Requisiti correlati** | IF-1.4, DF-7, DF-17, UI-2 e UI-14. |
 
---

### UC-07 – Cerca aule
 
| Campo | Descrizione |
|---|---|
| **Attori partecipanti** |Segretario (o Segretario Amministratore)|
| **Precondizioni** |L'utente è autenticato (UC-01) e l'archivio delle aule è caricato in memoria (DF-17).|
| **Postcondizioni** |L'elenco delle aule che soddisfano il criterio è visibile in sola lettura. L'archivio resta invariato.|
| **Flusso normale** |1. Dalla schermata di riepilogo delle aule (*UI-14*), l'utente sceglie un criterio di ricerca tra nome, codice identificativo e capienza massima.<br>2. L'utente inserisce il valore da cercare.<br>3. L'utente avvia la ricerca.<br>4. Il sistema seleziona le aule il cui nome, codice identificativo o capienza massima, secondo il criterio scelto, corrisponde al valore inserito (*A-2*, *A-3*).<br>5. Il sistema mostra in sola lettura l'elenco delle aule trovate. |
| **Flussi alternativi** | **4a. Nessun aula corrisponde al criterio:**<br>1. Il sistema mostra un messaggio che attesta l'esito nullo della ricerca (*UI-2*). |
| **Requisiti correlati** |IF-1.5, DF-7, DF-17, A-2, A-3, UI-2 e UI-14.|
 
---

### UC-08 – Inserisci docente
 
| Campo | Descrizione |
|---|---|
| **Attori partecipanti** | Segretario |
| **Precondizioni** | L'utente è autenticato (`UC-01`), l'archivio dei docenti e delle configurazioni è caricato in memoria (*DF-17*) e il dominio istituzionale è stato configurato (`UC-30`). |
| **Postcondizioni** | Il nuovo docente è registrato nell'archivio e salvato in modo persistente su file locale. |
| **Flusso normale** | 1. L'utente accede alla sezione di gestione dei docenti e seleziona il comando di inserimento di un nuovo docente.<br>2. Il sistema mostra il modulo di inserimento (*UI-15*).<br>3. L'utente inserisce e-mail istituzionale, nome e cognome.<br>4. L'utente richiede il salvataggio.<br>5. Il sistema verifica che i campi siano valorizzati (*DF-2*), il formato dell'e-mail (*DF-4*), il dominio istituzionale (*DF-5*) e i caratteri di nome e cognome (*DF-6*).<br>6. Il sistema verifica che l'e-mail non sia già presente in archivio (*DF-3*, *A-2*).<br>7. Il sistema aggiunge il docente (*DF-1*) e salva su file (*NFC-16*).<br>8. Il sistema mostra un messaggio di conferma (*UI-2*). |
| **Flussi alternativi** | **4a. Operazione annullata:**<br>1. L'utente abbandona l'inserimento e l'archivio resta invariato.<br>**5a. Dati mancanti o non validi:**<br>1. Il sistema indica il vincolo violato (*UI-2*).<br>2. L'archivio resta invariato e l'utente può correggere i dati.<br>**6a. E-mail già presente:**<br>1. Il sistema rifiuta l'inserimento segnalando la violazione dell'unicità (*UI-2*).<br>2. L'archivio resta invariato e l'utente può correggere l'e-mail.<br>**7a. Salvataggio non riuscito:**<br>1. Il sistema annulla l'operazione, lascia invariati i file e i dati in memoria e mostra un messaggio di errore (*NFC-17*). |
| **Requisiti correlati** | IF-2.1, DF-1, DF-2, DF-3, DF-4, DF-5, DF-6, DF-17, A-1, A-2, NFC-16, NFC-17, UI-2 e UI-15. |
 
---
### UC-09 – Modifica docente
 
| Campo | Descrizione |
|---|---|
| **Attori partecipanti** | Segretario |
| **Precondizioni** | L'utente è autenticato (`UC-01`), l'archivio è caricato in memoria (*DF-17*) e il docente da modificare è presente nell'archivio. |
| **Postcondizioni** |Il docente è aggiornato in archivio e salvato su file. Se è cambiata l'e-mail istituzionale, il nuovo indirizzo è riportato in tutte le prenotazioni collegate al docente (*A-4*).  |
| **Flusso normale** |1. L'utente seleziona un docente dall'elenco (`UC-11`) o dai risultati di una ricerca (`UC-12`) e sceglie il comando di modifica.<br>2. Il sistema mostra i dati attuali del docente nella schermata di modifica (*UI-16*).<br>3. L'utente modifica uno o più campi tra e-mail istituzionale, nome e cognome (*DF-1*).<br>4. L'utente richiede il salvataggio.<br>5. Il sistema verifica che i campi siano valorizzati (*DF-2*), il formato dell'e-mail (*DF-4*), il dominio istituzionale (*DF-5*), i caratteri di nome e cognome (*DF-6*) e che l'e-mail non sia già usata da un altro docente (*DF-3*, *A-2*).<br>6. Il sistema aggiorna il docente; se l'e-mail istituzionale è cambiata, la aggiorna anche nelle prenotazioni passate, in corso e future collegate (*A-4*). Salva su file (*NFC-16*).<br>7. Il sistema mostra un messaggio di conferma (*UI-2*).  |
| **Flussi alternativi** | **4a. Operazione annullata:**<br>1. L'utente abbandona la modifica e l'archivio resta invariato.<br>**5a. E-mail istituzionale già usata da un altro docente:**<br>1. Il sistema rifiuta la modifica segnalando la violazione dell'unicità (*DF-3*, *UI-2*).<br>2. L'archivio resta invariato e l'utente può correggere l'e-mail.<br>**5b. Dati incompleti o non validi:**<br>1. Il sistema indica i campi non conformi e il vincolo violato (*UI-2*).<br>2. L'archivio resta invariato e l'utente può correggere i dati.<br>**6a. Salvataggio non riuscito:**<br>1. Il sistema annulla l'operazione, lascia invariati i file e i dati in memoria e mostra un messaggio di errore (*NFC-17*). |
| **Requisiti correlati** | IF-2.2, DF-1, DF-2, DF-3, DF-4, DF-5, DF-6, DF-17, A-1, A-2, A-4, NFC-16, NFC-17, UI-2 e UI-16. |
 
---

### UC-10 – Cancella docente
 
| Campo | Descrizione |
|---|---|
| **Attori partecipanti** | Segretario (o Segretario Amministratore) |
| **Precondizioni** | L'utente è autenticato (`UC-01`), l'archivio dei docenti e delle prenotazioni è caricato in memoria (*DF-17*) e il docente da cancellare è registrato. |
| **Postcondizioni** | Il docente non è più presente in archivio; sono rimosse anche le sue prenotazioni, tutte già passate (*IF-2.3*, *A-5*). |
| **Flusso normale** | 1. L'utente seleziona un docente dall'elenco (`UC-11`) o dai risultati di una ricerca (`UC-12`) e sceglie il comando di cancellazione (*UI-17*).<br>2. Il sistema esegue `UC-13 Verifica prenotazioni future o in corso collegate` sul docente selezionato.<br>3. Il sistema mostra una finestra che riepiloga il docente da cancellare e chiede conferma (*NFC-7*, *UI-10*).<br>4. L'utente conferma.<br>5. Il sistema rimuove il docente e le sue prenotazioni passate e salva su file (*NFC-16*).<br>6. Il sistema mostra un messaggio di conferma (*UI-2*). |
| **Flussi alternativi** | **2a. Al docente sono associate prenotazioni future o in corso:**<br>1. Il sistema rifiuta la cancellazione e ne indica il motivo (*DF-12*, *UI-2*).<br>2. L'archivio resta invariato.<br>**4a. Annullamento:**<br>1. L'utente sceglie «Annulla» nella finestra di conferma e il docente resta in archivio (*NFC-7*).<br>**5a. Salvataggio non riuscito:**<br>1. Il sistema annulla l'operazione, lascia invariati i file e i dati in memoria e mostra un messaggio di errore (*NFC-17*). |
| **Requisiti correlati** | IF-2.3, DF-1, DF-12, DF-17, A-5, NFC-7, NFC-16, NFC-17, UI-2, UI-10, UI-17 e UC-13. |
 
---
 
### UC-11 – Visualizza lista docenti
 
| Campo | Descrizione |
|---|---|
| **Attori partecipanti** | Segretario (o Segretario Amministratore) |
| **Precondizioni** | L'utente è autenticato (`UC-01`) e l'archivio dei docenti è caricato in memoria (*DF-17*). |
| **Postcondizioni** | L'elenco dei docenti, ordinato secondo il criterio scelto, è visibile in sola lettura. L'archivio resta invariato. |
| **Flusso normale** | 1. L'utente apre la schermata di riepilogo dei docenti (*UI-17*).<br>2. L'utente sceglie il criterio di ordinamento: cognome o nome.<br>3. Il sistema legge i docenti presenti in archivio (*DF-1*) e li ordina secondo il criterio scelto; a parità di valore, usa l'altro criterio (*IF-2.4*).<br>4. Il sistema mostra in sola lettura l'elenco dei docenti con e-mail, nome e cognome. |
| **Flussi alternativi** | **2a. Nessun criterio scelto:**<br>1. Il sistema ordina i docenti per cognome (*IF-2.4*).<br>**3a. Nessun docente registrato:**<br>1. Il sistema mostra un messaggio che indica l'assenza di docenti (*UI-2*). |
| **Requisiti correlati** | IF-2.4, DF-1, DF-17, A-2, UI-2 e UI-17. |
 
---
 
### UC-12 – Cerca docente
 
| Campo | Descrizione |
|---|---|
| **Attori partecipanti** | Segretario (o Segretario Amministratore) |
| **Precondizioni** | L'utente è autenticato (`UC-01`) e l'archivio dei docenti è caricato in memoria (*DF-17*). |
| **Postcondizioni** | L'elenco dei docenti che soddisfano il criterio è visibile in sola lettura. L'archivio resta invariato. |
| **Flusso normale** | 1. Dalla schermata di riepilogo dei docenti (*UI-17*), l'utente sceglie un criterio di ricerca tra cognome ed e-mail istituzionale.<br>2. L'utente inserisce il valore da cercare.<br>3. L'utente avvia la ricerca.<br>4. Il sistema seleziona i docenti il cui cognome o la cui e-mail, secondo il criterio scelto, corrisponde al valore inserito (*A-2*).<br>5. Il sistema mostra in sola lettura l'elenco dei docenti trovati. |
| **Flussi alternativi** | **4a. Nessun docente corrisponde al criterio:**<br>1. Il sistema mostra un messaggio che attesta l'esito nullo della ricerca (*UI-2*). |
| **Requisiti correlati** | IF-2.5, DF-1, DF-17, A-2, UI-2 e UI-17. |
 
---
 
### UC-13 – Verifica prenotazioni future o in corso collegate
 
| Campo | Descrizione |
|---|---|
| **Attori partecipanti** | Nessun attore diretto: caso d'uso incluso da `UC-05` e `UC-10` |
| **Precondizioni** | L'archivio delle prenotazioni è caricato in memoria (*DF-17*) ed è stata selezionata l'aula o il docente da cancellare. |
| **Postcondizioni** | Il caso d'uso chiamante riceve l'esito della verifica. L'archivio resta invariato. |
| **Flusso normale** | 1. Il sistema individua le prenotazioni associate all'aula o al docente selezionato (*DF-13*).<br>2. Il sistema classifica ogni prenotazione, e per le serie ricorrenti ogni occorrenza, come passata, in corso o futura (Glossario), usando la data e l'ora correnti della postazione (*NFC-4*).<br>3. Nessuna prenotazione è futura o in corso: il sistema restituisce esito positivo e il caso d'uso chiamante prosegue. |
| **Flussi alternativi** | **3a. Almeno una prenotazione è futura o in corso:**<br>1. Il sistema restituisce esito negativo.<br>2. Il caso d'uso chiamante rifiuta la cancellazione e ne indica il motivo (*DF-12*, *A-5*). |
| **Requisiti correlati** | DF-12, DF-13, DF-17, A-5 e NFC-4. |
 

---
### UC-14 – Cerca aule disponibili

| Campo | Descrizione |
|---|---|
| **Attori partecipanti** | Segretario|
| **Precondizioni** | L'utente è autenticato nel sistema (`UC-01`) e l'archivio delle aule e delle prenotazioni è caricato in memoria (*DF-17*). |
| **Postcondizioni** | L'elenco delle aule disponibili nella data e nella fascia oraria specificate è visibile a schermo in sola lettura. L'archivio resta invariato. |
| **Flusso normale** | 1. L'utente accede alla sezione dedicata alla ricerca delle aule disponibili.<br>2. L'utente inserisce la data e la fascia oraria (ora di inizio e ora di fine) desiderate.<br>3. L'utente conferma l'avvio della ricerca.<br>4. Il sistema valida i parametri inseriti verificando il formato di data e ora (DF-19), la validità della data rispetto ai giorni lavorativi e al periodo accademico (DF-15.2) e che l'ora di fine sia successiva all'ora di inizio (DF-15.3).<br>5. Il sistema filtra le aule presenti in archivio (DF-7) selezionando esclusivamente quelle prive di prenotazioni sovrapposte nella data e fascia oraria indicate (due fasce con il solo estremo in comune non sono considerate sovrapposte).<br>6. Il sistema mostra a schermo, in sola lettura, la lista delle aule disponibili. |
| **Flussi alternativi** | **4a. Data o fascia oraria non valide:**<br>1. Il sistema rileva una violazione di formato o di validità (es. data passata, festiva, fuori dal periodo accademico oppure ora di fine non successiva all'ora di inizio) e segnala l'errore a video (UI-2).<br>2. L'utente può correggere i parametri e ripetere la ricerca.<br>**6a. Nessuna aula disponibile:**<br>1. Nessuna aula risulta libera nell'intervallo richiesto (oppure l'archivio delle aule è vuoto).<br>2. Il sistema mostra un messaggio esplicativo che indica l'assenza di aule disponibili (UI-2). |
| **Requisiti correlati** |IF-1.6, DF-7, DF-15.2, DF-15.3, DF-17, DF-19 e UI-2. |

---

### UC-15 – Inserisci prenotazione

| Campo | Descrizione |
|---|---|
| **Attori partecipanti** | Segretario (o Segretario Amministratore); Mail Server («sistema»), tramite `UC-23` |
| **Precondizioni** | L'utente è autenticato (`UC-01`), l'archivio delle aule, dei docenti, delle prenotazioni e delle configurazioni è caricato in memoria (*DF-17*) e l'aula e il docente da associare sono registrati. |
| **Postcondizioni** | La prenotazione, o l'intera serie ricorrente, è registrata in archivio e salvata su file. Il docente ha ricevuto la ricevuta oppure il segretario ha visto l'avviso di mancato invio (*NFC-25*). |
| **Flusso normale** | 1. L'utente seleziona il comando «+ Nuova prenotazione» e il sistema mostra il modulo di inserimento (*UI-1*).<br>2. L'utente sceglie l'aula, il docente e il tipo di attività dagli elenchi proposti (*DF-15.1*) e inserisce la denominazione dell'attività, la data e la fascia oraria (ora di inizio e ora di fine).<br>3. L'utente richiede il salvataggio.<br>4. Il sistema verifica che i campi obbligatori siano valorizzati (*DF-14*), il formato di data e ora (*DF-19*) e i valori ammessi per data e ora (*DF-15.2*, *DF-15.3*).<br>5. Il sistema esegue `UC-17 Verifica sovrapposizioni` per l'aula e per il docente.<br>6. Il sistema registra la prenotazione e salva su file (*NFC-16*).<br>7. Il sistema mostra un messaggio di conferma (*UI-2*).<br>8. Il sistema esegue `UC-23 Notifica docente via e-mail`. |
| **Flussi alternativi** | **2a. Prenotazione ricorrente:**<br>1. L'utente seleziona la casella della ricorrenza e si esegue `UC-16 Definisci ricorrenza settimanale`.<br>2. I passi 4 e 5 si applicano a tutte le occorrenze della serie.<br>**4a. Dati mancanti o non validi:**<br>1. Il sistema indica il vincolo violato (*UI-2*).<br>2. L'archivio resta invariato e l'utente può correggere i dati.<br>**5a. Sovrapposizione rilevata (aula occupata o docente impegnato):**<br>1. Il sistema segnala il conflitto indicando la prenotazione già esistente.<br>2. L'inserimento è rifiutato per intero e l'archivio resta invariato (*NFC-2*, *NFC-3*).<br>**6a. Salvataggio non riuscito:**<br>1. Il sistema annulla l'operazione, lascia invariati i file e i dati in memoria e mostra un messaggio di errore (*NFC-17*).<br>2. Nessuna ricevuta viene inviata. |
| **Requisiti correlati** | IF-3.1, IF-3.9, DF-13, DF-14, DF-15, DF-15.1, DF-15.2, DF-15.3, DF-17, DF-19, NFC-2, NFC-3, NFC-16, NFC-17, NFC-25, IS-1, UI-1, UI-2, UC-16, UC-17 e UC-23. |

---
## UC-16 – Definisci ricorrenza settimanale
 
| Campo | Descrizione |
|---|---|
| **Attori partecipanti** | Segretario |
| **Precondizioni** | È in corso `UC-15 Inserisci prenotazione`, la data di inizio è stata inserita e l'utente ha selezionato la casella della ricorrenza (*UI-1*). |
| **Postcondizioni** | La data di termine è acquisita ed è determinato l'elenco delle occorrenze della serie, sottoposto ai controlli di `UC-15`. L'archivio resta invariato fino alla registrazione. |
| **Flusso normale** | 1. Il sistema abilita il campo della data di termine (*UI-1*).<br>2. L'utente inserisce la data di termine.<br>3. Il sistema verifica che la data sia nel formato previsto (*DF-19*), successiva alla data di inizio e compresa nel periodo delle attività accademiche (*DF-15.2*, *DF-16*).<br>4. Il sistema genera le occorrenze settimanali, nello stesso giorno della settimana della data di inizio, fino alla data di termine inclusa, escludendo le date festive (*A-6*).<br>5. Il flusso torna a `UC-15`. |
| **Flussi alternativi** | **3a. Data di termine mancante o non valida:**<br>1. Il sistema indica il vincolo violato (*UI-2*).<br>2. L'utente può correggere la data oppure deselezionare la ricorrenza. |
| **Requisiti correlati** | IF-3.2, A-6, DF-13, DF-14, DF-15, DF-15.2, DF-16, DF-19, UI-1 e UI-2. |
 
---
 
### UC-17 – Verifica sovrapposizioni (aula e docente)
 
| Campo | Descrizione |
|---|---|
| **Attori partecipanti** | Nessuno in modo diretto: è incluso in `UC-15` e `UC-20`. |
| **Precondizioni** | Sono disponibili aula, docente, fascia oraria e data (o elenco delle occorrenze) della prenotazione da verificare, già validati. L'archivio delle prenotazioni è caricato in memoria. |
| **Postcondizioni** | Il caso d'uso chiamante riceve l'esito della verifica. L'archivio resta invariato. |
| **Flusso normale** | 1. Per ogni data da verificare, il sistema individua le prenotazioni dello stesso giorno relative alla stessa aula o allo stesso docente.<br>2. Il sistema controlla che nessuna di esse abbia una fascia oraria sovrapposta (*NFC-2*, *NFC-3*). Due fasce con in comune il solo estremo, di termine per l'una e di inizio per l'altra, non sono sovrapposte.<br>3. Il sistema restituisce l'esito «nessun conflitto». |
| **Flussi alternativi** | **1a. Verifica richiesta da una modifica:**<br>1. Il sistema esclude dal confronto la prenotazione originale e, se ricorrente, le sue occorrenze future o in corso.<br>2. Il flusso prosegue dal passo 2.<br>**2a. Sovrapposizione rilevata sull'aula o sul docente:**<br>1. Il sistema restituisce l'esito negativo con le prenotazioni in conflitto.<br>2. Il caso d'uso chiamante rifiuta l'intera operazione, anche se il conflitto riguarda una sola occorrenza di una serie (*A-6*). |
| **Requisiti correlati** | NFC-2, NFC-3, A-6 e DF-13. |
 
---
### UC-18 – Visualizza prenotazioni
 
| Campo | Descrizione |
|---|---|
| **Attori partecipanti** | Segretario |
| **Precondizioni** | L'utente è autenticato (`UC-01`) e l'archivio delle prenotazioni è caricato in memoria (*DF-17*). |
| **Postcondizioni** | L'elenco completo delle prenotazioni è visibile in sola lettura, ordinato per data e ora. L'archivio resta invariato. |
| **Flusso normale** | 1. L'utente accede alla schermata di riepilogo delle prenotazioni (*UI-3*).<br>2. Il sistema legge le prenotazioni presenti in archivio (*DF-13*).<br>3. Il sistema le ordina per data e ora.<br>4. Il sistema mostra l'elenco. |
| **Flussi alternativi** | **2a. Nessuna prenotazione registrata:**<br>1. Il sistema mostra un messaggio che indica l'assenza di prenotazioni (*UI-2*). |
| **Requisiti correlati** | IF-3.6, DF-13, DF-17, UI-2 e UI-3. |
 
---
 
### UC-19 – Visualizza prenotazioni filtrate (per aula o docente)
 
| Campo | Descrizione |
|---|---|
| **Attori partecipanti** | Segretario |
| **Precondizioni** | L'utente è autenticato (`UC-01`) e l'archivio delle prenotazioni è caricato in memoria (*DF-17*). |
| **Postcondizioni** | Le prenotazioni relative all'aula o al docente scelto sono visibili in sola lettura, ordinate per data e ora. L'archivio resta invariato. |
| **Flusso normale** | 1. L'utente accede alla schermata di riepilogo delle prenotazioni (*UI-3*).<br>2. L'utente sceglie il filtro, per aula o per docente, e il relativo valore.<br>3. Il sistema esegue `UC-29 Cerca prenotazioni` con il criterio e il valore scelti.<br>4. Il sistema mostra le prenotazioni trovate, ordinate per data e ora. |
| **Flussi alternativi** | **3a. Nessuna prenotazione soddisfa il filtro:**<br>1. Il sistema mostra un messaggio che indica l'esito nullo (*UI-2*).<br>2. L'utente può scegliere un altro filtro. |
| **Requisiti correlati** | IF-3.7, IF-3.8, DF-1, DF-7, DF-13, DF-17, UI-2, UI-3 e UC-29. |
 
---
 
### UC-20 – Modifica prenotazione
 
| Campo | Descrizione |
|---|---|
| **Attori partecipanti** | Segretario; Mail Server («sistema»), tramite `UC-23` |
| **Precondizioni** | L'utente è autenticato (`UC-01`), gli archivi sono caricati in memoria (*DF-17*) e la prenotazione da modificare è registrata e non passata. |
| **Postcondizioni** | La prenotazione (per una serie, le sole occorrenze future o in corso) è aggiornata in archivio e su file. Il docente ha ricevuto la ricevuta oppure il segretario ha visto l'avviso di mancato invio (*NFC-25*). |
| **Flusso normale** | 1. L'utente seleziona una prenotazione e il comando di modifica.<br>2. Il sistema mostra la schermata di modifica con i dati attuali (*UI-4*).<br>3. L'utente modifica uno o più tra: aula, docente, tipo di attività, denominazione, data di inizio (solo se la prima occorrenza non è passata), fascia oraria e, per una serie, data di termine. La natura singola o ricorrente non è modificabile.<br>4. L'utente richiede il salvataggio.<br>5. Il sistema verifica campi obbligatori (*DF-14*), formati (*DF-19*) e valori ammessi (*DF-15.1*, *DF-15.2*, *DF-15.3*).<br>6. Il sistema esegue `UC-17 Verifica sovrapposizioni`.<br>7. Il sistema aggiorna la prenotazione e salva su file (*NFC-16*).<br>8. Il sistema mostra un messaggio di conferma (*UI-2*).<br>9. Il sistema esegue `UC-23 Notifica docente via e-mail`. |
| **Flussi alternativi** | **4a. Operazione annullata:**<br>1. L'utente abbandona la modifica e l'archivio resta invariato.<br>**5a. Dati mancanti o non validi:**<br>1. Il sistema indica il vincolo violato (*UI-2*).<br>2. L'archivio resta invariato e l'utente può correggere i dati.<br>**6a. Sovrapposizione rilevata:**<br>1. Il sistema segnala il conflitto indicando la prenotazione già esistente.<br>2. La modifica è rifiutata e l'archivio resta invariato (*NFC-2*, *NFC-3*).<br>**7a. Salvataggio non riuscito:**<br>1. Il sistema annulla l'operazione e mostra un messaggio di errore (*NFC-17*).<br>2. Nessuna ricevuta viene inviata. |
| **Requisiti correlati** | IF-3.3, IF-3.9, A-4, A-6, DF-13, DF-14, DF-15, DF-15.1, DF-15.2, DF-15.3, DF-17, DF-19, NFC-2, NFC-3, NFC-16, NFC-17, NFC-25, IS-1, UI-2, UI-4, UC-17 e UC-23. |
 
---
### UC-21 – Cancella prenotazione

| Campo | Descrizione |
|---|---|
| **Attori partecipanti** | Segretario (o Segretario Amministratore), Mail server (sistema) |
| **Precondizioni** | L'utente è autenticato (`UC-01`), l'archivio delle prenotazioni è caricato in memoria (*DF-17*) e la prenotazione da cancellare è registrata e non è passata. |
| **Postcondizioni** | La prenotazione singola (o la sola occorrenza selezionata di una serie ricorrente) non è più presente in archivio e sia l'aula sia il docente tornano disponibili nella data e fascia oraria liberate. Il docente ha ricevuto la ricevuta oppure il segretario ha visto l'avviso di mancato invio (*NFC-25*). |
| **Flusso normale** | 1. L'utente seleziona una prenotazione dall'elenco (`UC-18`), dall'elenco filtrato (`UC-19`) o dai risultati di una ricerca (`UC-29`) e sceglie il comando di cancellazione (*UI-5*).<br>2. Il sistema verifica che la prenotazione selezionata non sia passata rispetto alla data e all'ora correnti della postazione (*NFC-4*).<br>3. Il sistema mostra una finestra che riepiloga la prenotazione da cancellare e chiede conferma (*UI-10*, *NFC-7*).<br>4. L'utente conferma.<br>5. Il sistema rimuove dall'archivio la prenotazione selezionata (se appartiene a una serie ricorrente, elimina esclusivamente l'occorrenza indicata lasciando invariate tutte le altre) e salva su file (*NFC-16*).<br>6. Il sistema mostra un messaggio di conferma (*UI-2*).<br>7. Il sistema esegue `UC-23 Notifica docente via e-mail`. |
| **Flussi alternativi** | **1a. Serie ricorrente con scelta di cancellazione delle occorrenze future (o in corso):**<br>1. La prenotazione selezionata fa parte di una serie ricorrente e l'utente sceglie di eliminare tutte le occorrenze future o in corso.<br>2. Si esegue `UC-22 Cancella occorrenze future (o in corso) della serie`.<br>3. Se la cancellazione va a buon fine, il flusso prosegue dal passo 7 (`UC-23`).<br>**2a. Prenotazione già passata:**<br>1. Il sistema rifiuta la cancellazione segnalando l'impossibilità di eliminare prenotazioni passate (*UI-2*).<br>2. L'archivio resta invariato.<br>**4a. Annullamento:**<br>1. L'utente sceglie «Annulla» nella finestra di conferma e la prenotazione resta in archivio (*NFC-7*).<br>**5a. Salvataggio non riuscito:**<br>1. Il sistema annulla l'operazione, lascia invariati i file e i dati in memoria e mostra un messaggio di errore (*NFC-17*).<br>2. Nessuna ricevuta viene inviata. |
| **Requisiti correlati** | IF-3.4, IF-3.9, DF-13, DF-17, NFC-4, NFC-7, NFC-16, NFC-17, NFC-25, IS-1, UI-2, UI-5, UI-10, UC-22 e UC-23. |

---
### UC-22 – Cancella occorrenze future (o in corso) della serie

| Campo | Descrizione |
|---|---|
| **Attori partecipanti** | Segretario (o Segretario Amministratore), Mail server (sistema) |
| **Precondizioni** | È in corso `UC-21 Cancella prenotazione`, la prenotazione selezionata appartiene a una serie ricorrente e l'utente ha scelto di cancellare tutte le occorrenze future o in corso (*UI-5*). |
| **Postcondizioni** | Tutte le occorrenze future o in corso della serie sono rimosse dall'archivio; le occorrenze passate restano invariate. Sia l'aula sia il docente tornano disponibili nelle date e fasce orarie liberate. Il flusso torna a `UC-21` per la notifica via e-mail (`UC-23`). |
| **Flusso normale** | 1. Il sistema individua tutte le occorrenze della serie ricorrente che risultano future o in corso rispetto alla data e all'ora correnti della postazione (*NFC-4*).<br>2. Il sistema mostra una finestra di conferma che riepiloga la serie e le occorrenze che verranno rimosse (*UI-10*, *NFC-7*).<br>3. L'utente conferma.<br>4. Il sistema rimuove dall'archivio tutte le occorrenze future o in corso della serie, lasciando invariate quelle passate, e salva su file (*NFC-16*).<br>5. Il sistema mostra un messaggio di conferma (*UI-2*).<br>6. Il flusso torna a `UC-21`. |
| **Flussi alternativi** | **1a. Nessuna occorrenza futura o in corso nella serie:**<br>1. Tutte le occorrenze della serie risultano già passate; il sistema segnala l'impossibilità di procedere (*UI-2*) e l'archivio resta invariato.<br>**3a. Annullamento:**<br>1. L'utente sceglie «Annulla» nella finestra di conferma e l'archivio resta invariato (*NFC-7*).<br>**4a. Salvataggio non riuscito:**<br>1. Il sistema annulla l'operazione, lascia invariati i file e i dati in memoria e mostra un messaggio di errore (*NFC-17*).<br>2. Nessuna ricevuta viene inviata. |
| **Requisiti correlati** | IF-3.5, DF-13, DF-17, NFC-4, NFC-7, NFC-16, NFC-17, UI-2, UI-5 e UI-10. |

---
### UC-23 – Notifica docente via e-mail

| Campo | Descrizione |
|---|---|
| **Attori partecipanti** | Mail Server (sistema) |
| **Precondizioni** | Un'operazione di inserimento (`UC-15`), modifica (`UC-20`) o cancellazione (`UC-21`, eventualmente esteso da `UC-22`) di una prenotazione è stata completata e salvata su file (*NFC-16*, *NFC-25*). L'archivio dei docenti è caricato in memoria (*DF-17*). |
| **Postcondizioni** | La ricevuta (*NFC-5*) è stata affidata al Mail Server per il recapito al docente, oppure all'utente è stato mostrato un avviso di mancato invio (*NFC-25*). L'archivio resta invariato. |
| **Flusso normale** | 1. Il sistema legge i dati della prenotazione interessata (*DF-13*) e recupera dall'archivio l'e-mail istituzionale del docente associato (*DF-1*).<br>2. Il sistema legge i parametri di connessione al Mail Server dal file di configurazione esterno (*NFC-28*) e prepara la ricevuta in lingua italiana (*NFC-5*) con il riepilogo dell'operazione effettuata.<br>3. Il sistema avvia l'invio dell'e-mail tramite il Mail Server (*IS-1*) su canale cifrato (*NFC-27*) senza bloccare l'interfaccia grafica (*NFC-26*).<br>4. Il Mail Server accetta la comunicazione entro 10 secondi (*NFC-25*).<br>5. Il sistema mostra all'utente un messaggio di conferma dell'avvenuto invio (*UI-2*). |
| **Flussi alternativi** | **2a. File di configurazione del Mail Server assente o incompleto:**<br>1. Il sistema non avvia l'invio e mostra un avviso che indica che il docente non è stato notificato (*NFC-25*, *NFC-28*, *UI-2*).<br>2. L'operazione sulla prenotazione resta salvata in archivio.<br>**4a. Invio fallito o scadenza del timeout di 10 secondi (server non raggiungibile o invio rifiutato):**<br>1. Il sistema interrompe l'invio senza effettuare nuovi tentativi automatici e mostra un avviso privo di dettagli tecnici che informa l'utente del mancato recapito (*NFC-6*, *NFC-25*, *UI-2*).<br>2. L'operazione sulla prenotazione resta salvata in archivio. |
| **Requisiti correlati** | IF-3.9, DF-1, DF-13, DF-17, IS-1, NFC-5, NFC-6, NFC-25, NFC-26, NFC-27, NFC-28 e UI-2. |

---

### UC-24 – Configura periodo attività accademiche

| Campo | Descrizione |
|---|---|
| **Attori partecipanti** | Segretario |
| **Precondizioni** | L'utente è autenticato, l'archivio delle configurazioni e delle prenotazioni è caricato in memoria ed è visibile la schermata di configurazione del periodo accademico (UI-6). |
| **Postcondizioni** | Le date di inizio e fine del periodo delle attività accademiche e l'elenco delle giornate festive sono aggiornati in archivio e salvati in modo persistente su file locale (DF-17). |
| **Flusso normale** | 1. L'utente accede alla sezione di configurazione del periodo delle attività accademiche (UI-6).<br>2. L'utente inserisce o modifica la data di inizio, la data di fine delle attività accademiche e le date delle giornate festive.<br>3. L'utente conferma il salvataggio.<br>4. Il sistema valida i dati verificando il formato delle date (*DF-19*), che la data di fine sia successiva a quella di inizio (DF-16.1) e che nessuna prenotazione futura o in corso cada al di fuori del nuovo periodo o in una giornata festiva.<br>5. Il sistema aggiorna le configurazioni in archivio, salva i dati su file locale (DF-17) e mostra un messaggio di conferma (UI-2). |
| **Flussi alternativi** | **4a. Formato data non valido o data di fine non successiva alla data di inizio:**<br>1. Il sistema rifiuta il salvataggio segnalando l'errore specifico a video (*UI-2*).<br>2. L'archivio resta invariato e l'utente può correggere le date o annullare l'operazione.<br>**4b. Prenotazioni future o in corso incompatibili con il nuovo periodo:**<br>1. Il sistema rileva che almeno una prenotazione non ancora passata ricade fuori dal nuovo intervallo o in una data festiva e blocca il salvataggio segnalando la causa (*UI-2*).<br>2. L'archivio resta invariato. |
| **Requisiti correlati** | IF-4.1, DF-16, DF-16.1, DF-17, DF-19, UI-2 e UI-6. |
---

### UC-25 – Visualizza account
 
| Campo | Descrizione |
|---|---|
| **Attori partecipanti** | Segretario Amministratore |
| **Precondizioni** | L'utente è autenticato come Segretario Amministratore (`UC-01`) e l'archivio degli account è caricato in memoria (*DF-17*). |
| **Postcondizioni** | L'elenco dei nomi utente degli account registrati è visibile a schermo. L'archivio resta invariato. |
| **Flusso normale** | 1. L'amministratore accede alla schermata di gestione degli account (*UI-9*).<br>2. Il sistema accede all'archivio (*DF-17*) e legge gli account lì registrati (*DF-18*).<br>3. Il sistema mostra l'elenco dei relativi nomi utente, senza mostrare le password né i loro hash (*NFC-22*, *NFC-23*). |
| **Flussi alternativi** | Nessuno. L'elenco contiene sempre almeno un account: quello del Segretario Amministratore autenticato. |
| **Requisiti correlati** | IF-0.3, DF-17, DF-18, A-8, NFC-22, NFC-23, NFC-24 e UI-9. |
 
---

 
### UC-26 – Rimuovi account
 
| Campo | Descrizione |
|---|---|
| **Attori partecipanti** | Segretario Amministratore |
| **Precondizioni** | L'utente è autenticato come Segretario Amministratore (`UC-01`), si trova nella schermata di gestione degli account (*UI-9*) e l'account da rimuovere è presente in archivio. |
| **Postcondizioni** | L'account selezionato non è più presente in archivio e la modifica è salvata su file (*DF-17*). |
| **Flusso normale** | 1. L'amministratore seleziona un account dall'elenco degli account *Segretari* registrati nel sistema.<br>2. L'amministratore seleziona il pulsante di rimozione.<br>3. Il sistema verifica che l'account non sia quello del Segretario Amministratore.<br>4. Il sistema mostra la finestra di conferma con il riepilogo dell'account da rimuovere (*UI-10*).<br>5. L'amministratore conferma.<br>6. Il sistema rimuove l'account e salva l'archivio (*NFC-16*).<br>7. Il sistema mostra un messaggio di conferma (*UI-2*). |
| **Flussi alternativi** | **3a. Account del Segretario Amministratore selezionato:**<br>1. Il sistema rifiuta la rimozione indicando il vincolo violato (*UI-2*).<br>2. L'archivio resta invariato.<br>**5a. Operazione annullata:**<br>1. L'amministratore sceglie di annullare.<br>2. L'archivio resta invariato.<br>**6a. Salvataggio non riuscito:**<br>1. Il sistema annulla l'operazione e mostra un messaggio di errore (*NFC-17*). |
| **Requisiti correlati** | IF-0.4, DF-17, DF-18, DF-18.3, A-8, NFC-16, NFC-17, NFC-24, UI-2, UI-9 e UI-10. |
 
---

### UC-27 – Ripristina password account
 
| Campo | Descrizione |
|---|---|
| **Attori partecipanti** | Segretario Amministratore |
| **Precondizioni** | L'utente è autenticato come Segretario Amministratore (`UC-01`) e si trova nella schermata di gestione degli account (*UI-9*). L'account interessato è presente in archivio, ha ruolo Segretario ed è stata fatta richiesta di ripristino all'amministratore. |
| **Postcondizioni** | L'archivio contiene l'hash della nuova password per l'account selezionato; nome utente e ruolo restano invariati. |
| **Flusso normale** | 1. L'amministratore seleziona l'account del Segretario.<br>2. L'amministratore seleziona il pulsante di ripristino della password.<br>3. L'amministratore inserisce la nuova password; i caratteri sono mascherati (*NFC-23*).<br>4. L'amministratore conferma l'inserimento.<br>5. Il sistema verifica che la password rispetti i valori ammessi (*DF-18.1*).<br>6. Il sistema calcola l'hash della nuova password (*NFC-22*) e lo salva in archivio (*NFC-16*).<br>7. Il sistema mostra un messaggio di conferma (*UI-2*). |
| **Flussi alternativi** | **4a. Operazione annullata:**<br>1. L'amministratore annulla l'inserimento.<br>2. L'archivio resta invariato.<br>**5a. Password non conforme:**<br>1. Il sistema indica il vincolo violato (*UI-2*) e l'archivio resta invariato.<br>2. L'amministratore può inserire un'altra password.<br>**6a. Salvataggio non riuscito:**<br>1. Il sistema annulla l'operazione e mostra un messaggio di errore (*NFC-17*). |
| **Requisiti correlati** | IF-0.5, DF-17, DF-18, DF-18.1, A-8, NFC-16, NFC-17, NFC-22, NFC-23, NFC-24, UI-2 e UI-9. |
 
---

### UC-28 – Esci dal sistema (logout)
 
| Campo | Descrizione |
|---|---|
| **Attori partecipanti** | Segretario (o Segretario Amministratore) |
| **Precondizioni** | L'utente è autenticato e la sessione è attiva (`UC-01`). |
| **Postcondizioni** | La sessione è terminata, è visibile la schermata di accesso (*UI-7*) e le funzionalità non sono accessibili fino a un nuovo accesso. L'archivio resta invariato. |
| **Flusso normale** | 1. L'utente seleziona il comando di disconnessione.<br>2. Il sistema termina la sessione corrente.<br>3. Il sistema mostra la schermata di accesso (*UI-7*).<br>4. Il sistema mostra un messaggio di avvenuta disconnessione (*UI-2*). |
| **Flussi alternativi** | Nessuno. |
| **Requisiti correlati** | IF-0.6, A-8, UI-2 e UI-7. |
 
---
### UC-29 – Cerca prenotazioni

| Campo | Descrizione |
|---|---|
| **Attori partecipanti** | Segretario (o Segretario Amministratore); incluso anche da `UC-19` |
| **Precondizioni** | L'utente è autenticato (`UC-01`) e l'archivio delle prenotazioni è caricato in memoria (*DF-17*). |
| **Postcondizioni** | L'elenco delle prenotazioni che soddisfano il criterio di ricerca è visibile in sola lettura. L'archivio resta invariato. |
| **Flusso normale** | 1. Dalla schermata di riepilogo delle prenotazioni (*UI-3*), l'utente sceglie un criterio di ricerca tra aula prenotata, docente richiedente, tipo di attività, data di inizio prenotazione e fascia oraria (*IF-3.8*).<br>2. L'utente inserisce o seleziona il valore da cercare.<br>3. L'utente avvia la ricerca.<br>4. Se il criterio scelto riguarda una data o una fascia oraria, il sistema ne verifica il formato (*DF-19*).<br>5. Il sistema confronta il valore inserito con le prenotazioni presenti in archivio (*DF-13*) e seleziona quelle corrispondenti al criterio indicato.<br>6. Il sistema mostra in sola lettura l'elenco delle prenotazioni trovate. |
| **Flussi alternativi** | **4a. Valore di ricerca non valido (es. data o fascia oraria non conforme a *DF-19*):**<br>1. Il sistema segnala l'errore (*UI-2*) e l'utente può correggere il valore inserito.<br>**5a. Nessuna prenotazione corrisponde al criterio:**<br>1. Il sistema mostra un messaggio che attesta l'esito nullo della ricerca (*UI-2*). |
| **Requisiti correlati** | IF-3.8, DF-13, DF-17, DF-19, NFC-11, UI-2 e UI-3. |

---
 
### UC-30 – Configura dominio e-mail istituzionale
 
| Campo | Descrizione |
|---|---|
| **Attori partecipanti** | Segretario (o Segretario Amministratore) |
| **Precondizioni** | L'utente è autenticato (`UC-01`) e l'archivio delle configurazioni è caricato in memoria (*DF-17*). |
| **Postcondizioni** | Il dominio dell'e-mail istituzionale è aggiornato in archivio e salvato su file; da questo momento i controlli di *DF-5* usano il nuovo dominio. |
| **Flusso normale** | 1. L'utente apre la schermata di configurazione (*UI-6*).<br>2. Il sistema mostra il dominio attualmente configurato.<br>3. L'utente inserisce il nuovo dominio (es. `unisa.it`).<br>4. L'utente richiede il salvataggio.<br>5. Il sistema verifica la correttezza del dominio secondo le regole della parte dopo la `@` di *DF-4*: non vuoto, senza spazi, con almeno un punto, senza punti iniziali, finali o consecutivi (*IF-4.2*).<br>6. Il sistema salva il dominio su file (*NFC-16*).<br>7. Il sistema mostra un messaggio di conferma (*UI-2*). |
| **Flussi alternativi** | **5a. Dominio non valido:**<br>1. Il sistema indica l'errore (*UI-2*).<br>2. L'archivio resta invariato e l'utente può correggere il dominio.<br>**6a. Salvataggio non riuscito:**<br>1. Il sistema annulla l'operazione, lascia invariati i file e i dati in memoria e mostra un messaggio di errore (*NFC-17*). |
| **Requisiti correlati** | IF-4.2, DF-4, DF-5, DF-17, A-1, NFC-16, NFC-17, UI-2 e UI-6. |
 
---
## 5. Tracciabilità

[↩ Torna al sommario](#sommario-rapido)

La matrice di tracciabilità collega ogni requisito alla sua **fonte** (tracciabilità all'indietro) e ai **casi d'uso** che lo realizzano (tracciabilità in avanti, sezione 4). 
 
**Come leggere la matrice**
 
- C'è una riga per ogni requisito delle sezioni 2 e 3, raggruppate per tipo (5.1–5.5).
- Nella colonna *Casi d'uso* dei requisiti funzionali compare prima il caso d'uso principale e, tra parentesi, quelli inclusi o estesi che servono a completarlo. Ad esempio, *IF-1.3* è realizzato da `UC-05`, che include `UC-13`. Le relazioni sono le stesse del diagramma in 4.1.
- I requisiti non funzionali sono collegati a tutti i casi d'uso in cui si applicano, anche quando la scheda del caso d'uso non li cita esplicitamente (ad esempio *NFC-11* per tutte le consultazioni e *NFC-12*, *NFC-16*, *NFC-17* e *NFC-20* per tutte le operazioni che modificano l'archivio).
- **Trasversale** indica un requisito che vale per un intero gruppo di casi d'uso e non per uno solo (ad esempio *UI-2* e *DF-17*).
- **Avvio dell'applicazione** indica un requisito che si verifica prima di qualunque caso d'uso (ad esempio *NFC-13*, *NFC-15* e *NFC-19*).
- **— (vincolo di piattaforma / di processo)** indica i requisiti che riguardano *come* il sistema è sviluppato (Java 8, portabilità, Maven, git, JUnit, Doxygen) e non *che cosa* fa l'utente. Non hanno un caso d'uso e si verificano con il metodo indicato nella colonna *Verifica* della sezione 3.
- La colonna *Fonte* riporta la fonte indicata nella definizione del requisito.

**Convenzione sui nomi (colonne «Package / Classi / Metodi» e «Casi di test»)**

- I nomi sono relativi al package `it.unisa.diem.softeng`. Una classe senza prefisso sta nel package radice (ad esempio `GestoreAccount`); le altre riportano il sotto-package (ad esempio `Persistenza.RegistroPrenotazioni`).
- `Classe#metodo` indica un metodo pubblico. Nella colonna dei test compaiono le classi JUnit di `src/test/java`.
- «Verifica manuale», «Ispezione» e «Test di sistema manuale» indicano requisiti verificati provando l'applicazione o esaminando il codice, senza un test JUnit dedicato. «Rinviato» indica un requisito *SHOULD* rimandato alla versione successiva (vedi 5.6).

### 5.1 Business Flow
 
| Requisito | Nome | Casi d'uso | Package / Classi / Metodi | Casi di test | Fonte |
|---|---|---|---|---|---|
| BF-1 | Gestione anagrafica aule | UC-03, UC-04, UC-05, UC-06, UC-07, UC-13 | `Esterno.ArchivioAule`, `AulaController`, `AulaView` | Vedi IF-1.1–IF-1.5 | Documentale: P. 17 e 19 |
| BF-2 | Gestione anagrafica docenti | UC-08, UC-09, UC-10, UC-11, UC-12, UC-13 | `Esterno.ArchivioDocenti`, `DocenteController`, `DocenteView` | Vedi IF-2.1–IF-2.5 | Documentale: P. 19 |
| BF-3 | Prenotazione di un'aula | UC-14, UC-15, UC-16, UC-17, UC-23 | `Controller.FormPrenotazioneController`, `Persistenza.RegistroPrenotazioni`, `Validazione.ValidatorePrenotazione` | Vedi IF-3.1, IF-3.2 | Documentale: P. 18 e 20 |
| BF-4 | Consultazione e eliminazione di una prenotazione | UC-17, UC-18, UC-19, UC-20, UC-21, UC-22, UC-23, UC-29 | `Controller.PrenotazioneController`, `Persistenza.RegistroPrenotazioni` | Vedi IF-3.4–IF-3.8 | Documentale: P. 20 |
| BF-5 | Autenticazione di un account | UC-01, UC-28 | `GestoreAccount`, `LoginController` | Vedi IF-0.1, IF-0.6 | Deduzione |
| BF-6 | Registrazione di un account | UC-02 | `GestoreAccount`, `RegistrazioneController` | Vedi IF-0.2 | Deduzione |
| BF-7 | Gestione degli account | UC-25, UC-26, UC-27 | `GestoreAccount`, `AccountController` | Vedi IF-0.3–IF-0.5 | Deduzione |
| BF-8 | Impostazione dei dati di configurazione | UC-24, UC-30 | `GestoreConfigurazione`, `ConfigurazioneController` | Vedi IF-4.1, IF-4.2 | Deduzione |
 
### 5.2 Funzionalità individuali
 
| Requisito | Nome | Casi d'uso | Package / Classi / Metodi | Casi di test | Fonte |
|---|---|---|---|---|---|
| IF-0.1 | Accesso al sistema | UC-01 | `GestoreAccount#accedi`, `LoginController#onAccedi` | `GestoreAccountTest`, `AccountTest`, `HashPasswordTest` | Deduzione |
| IF-0.2 | Creazione account | UC-02 | `GestoreAccount#registra`, `RegistrazioneController#onRegistra` | `GestoreAccountTest` | Deduzione |
| IF-0.3 | Visualizzazione degli account | UC-25 | `GestoreAccount#getElencoAccount`, `AccountController` | `GestoreAccountTest` | Deduzione |
| IF-0.4 | Rimozione account | UC-26 | `GestoreAccount#rimuovi`, `AccountController#onRimuoviAccount` | `GestoreAccountTest` | Deduzione |
| IF-0.5 | Ripristino password account | UC-27 | `GestoreAccount#ripristinaPassword`, `AccountController#onRipristinaPassword`, `LoginController#onPasswordDimenticata` | `GestoreAccountTest` | Deduzione |
| IF-0.6 | Disconnessione account | UC-28 | `GestoreAccount#esci`, `AccountController#onEsci` | `GestoreAccountTest` | Deduzione |
| IF-1.1 | Creazione aula | UC-03 | `Esterno.ArchivioAule``#aggiungiAula`, `AulaController#onSalva` | Test di sistema manuale | Documentale: P. 17 e 19 |
| IF-1.2 | Modifica aula | UC-04 | `Esterno.ArchivioAule``#modificaAula`, `AulaController#onSalva` | Test di sistema manuale | Documentale: P. 19 |
| IF-1.3 | Cancellazione aula | UC-05 (include UC-13) | `Esterno.ArchivioAule``#rimuoviAula`, `Persistenza.RegistroPrenotazioni#rimuoviPrenotazioniPerAula`, `#haPrenotazioniAttivePerAula`, `AulaController#onElimina` | `RegistroPrenotazioniTest` (solo la parte sulle prenotazioni) | Documentale: P. 19 |
| IF-1.4 | Visualizzazione lista aule | UC-06 | `Esterno.ArchivioAule``#getTutteLeAule`, `AulaController` | Test di sistema manuale | Documentale: P. 17 e 19 |
| IF-1.5 | Ricerca aula | UC-07 | `Esterno.ArchivioAule``#cercaAule`, `Esterno.CriterioRicercaAule`, `AulaController#onCerca` | Test di sistema manuale | Documentale: P. 17 e 19 |
| IF-1.6 | Ricerca aule disponibili | UC-14 | `Esterno.ArchivioAule``#cercaAuleDisponibili`, `AulaController#onDisponibili` | Test di sistema manuale | Documentale: P. 20 |
| IF-2.1 | Creazione docente | UC-08 | `Esterno.ArchivioDocenti``#aggiungiDocente`, `DocenteController` | Test di sistema manuale | Documentale: P. 19 |
| IF-2.2 | Modifica docente | UC-09 | `Esterno.ArchivioDocenti``#modificaDocente`, `DocenteController` | Test di sistema manuale | Documentale: P. 19 |
| IF-2.3 | Cancellazione docente | UC-10 (include UC-13) | `Esterno.ArchivioDocenti``#rimuoviDocente`, `Persistenza.RegistroPrenotazioni#rimuoviPrenotazioniPerDocente`, `DocenteController` | `RegistroPrenotazioniTest` (solo la parte sulle prenotazioni) | Documentale: P. 19 |
| IF-2.4 | Visualizzazione lista docenti | UC-11 | `Esterno.ArchivioDocenti``#getListaDocenti`, `Esterno.CriterioOrdinamento` | Test di sistema manuale | Documentale: P. 19 |
| IF-2.5 | Ricerca docente | UC-12 | `Esterno.ArchivioDocenti``#cercaPerCognome`, `#cercaPerEmail` | Test di sistema manuale | Documentale: P. 19 |
| IF-3.1 | Inserimento prenotazione singola | UC-15 (include UC-17, UC-23) | `Controller.FormPrenotazioneController#onSalva`, `Persistenza.RegistroPrenotazioni#aggiungiPrenotazione`, `Validazione.ValidatorePrenotazione#valida`, `Prenotazione.PrenotazioneSingola` | `RegistroPrenotazioniTest`, `ValidatorePrenotazioneTest`, `PrenotazioneSingolaTest`, `FasciaOrariaTest` | Documentale: P. 20 |
| IF-3.2 | Inserimento prenotazione ricorrente | UC-16 (estende UC-15), UC-17 | `Controller.FormPrenotazioneController#onSalva`, `Persistenza.RegistroPrenotazioni#aggiungiPrenotazione`, `Validazione.ValidatorePrenotazione#valida`, `Prenotazione.PrenotazioneRicorrente` | `RegistroPrenotazioniTest`, `ValidatorePrenotazioneTest`, `PrenotazioneRicorrenteTest` | Documentale: P. 20 |
| IF-3.3 | Modifica prenotazione | UC-20 (include UC-17, UC-23) | `Controller.FormPrenotazioneController#avviaModifica`, `#onSalva`, `Persistenza.RegistroPrenotazioni#modifica`, `Controller.PrenotazioneController#onModificaPrenotazione` | `RegistroPrenotazioniTest` (modifica) | Deduzione |
| IF-3.4 | Cancellazione prenotazione singola | UC-21 (include UC-23) | `Persistenza.RegistroPrenotazioni#rimuoviPrenotazioneSingola`, `Controller.PrenotazioneController#onRimuoviPrenotazione` | `RegistroPrenotazioniTest` | Documentale: P. 20 |
| IF-3.5 | Cancellazione prenotazione ricorrente | UC-22 (estende UC-21) | `Persistenza.RegistroPrenotazioni#rimuoviPrenotazioneOccorrenza`, `#rimuoviOccorrenzeNonPassate`, `Controller.PrenotazioneController#onRimuoviOccorrenza` | `RegistroPrenotazioniTest` | Documentale: P. 20 |
| IF-3.6 | Visualizzazione prenotazioni | UC-18 | `Persistenza.RegistroPrenotazioni#getElencoPrenotazioniOrdinate`, `PrenotazioneView`, `RiepilogoGiornata` | `RegistroPrenotazioniTest`, `RiepilogoGiornataTest` | Documentale: P. 20 |
| IF-3.7 | Visualizzazione prenotazioni filtrate | UC-19 (include UC-29) | `Filtri.FiltroAula`, `FiltroDocente`, `FiltroDataInizio`, `FiltroFasciaOraria`, `FiltroTipoAttivita`, `Controller.PrenotazioneController#onCerca` | `FiltroAulaTest`, `FiltroDocenteTest`, `FiltroDataInizioTest`, `FiltroFasciaOrariaTest`, `FiltroTipoAttivitaTest` | Documentale: P. 20 |
| IF-3.8 | Ricerca prenotazioni | UC-29 (incluso da UC-19) | `Persistenza.RegistroPrenotazioni#cerca`, `Controller.PrenotazioneController#onCerca` | `RegistroPrenotazioniTest` (cerca) | Deduzione |
| IF-3.9 | Invio e-mail di conferma prenotazione | UC-23 (incluso da UC-15, UC-20, UC-21) | `Notifica.NotificaEmail#inviaRicevuta`, `Notifica.NotificatoreAsincrono` | `NotificaEmailTest` (costruttore e configurazione nulla; l'invio reale è disattivato con `@Disabled`, vedi 5.6) | Deduzione |
| IF-4.1 | Configurazione del periodo delle attività accademiche | UC-24 | `GestoreConfigurazione#salvaPeriodo`, `Configurazione#impostaPeriodo`, `Persistenza.RegistroPrenotazioni#isCompatibile` | `GestoreConfigurazioneTest`, `ConfigurazioneTest`, `RegistroPrenotazioniTest` (isCompatibile) | Deduzione |
| IF-4.2 | Configurazione dominio e-mail istituzionale | UC-30 | `GestoreConfigurazione#salvaDominioEmail`, `Configurazione#impostaDominioEmail`, `ConfigurazioneController#onSalvaDominio` | `GestoreConfigurazioneTest`, `ConfigurazioneTest` | Deduzione |
 
### 5.3 Requisiti sui dati e sui formati
 
| Requisito | Nome | Casi d'uso | Package / Classi / Metodi | Casi di test | Fonte |
|---|---|---|---|---|---|
| DF-1 | Dati del docente | UC-08, UC-09, UC-10, UC-11, UC-12, UC-19, UC-23 | `Esterno.Docente` | Test di sistema manuale | Documentale: P. 17 |
| DF-2 | Obbligatorietà dei dati del docente | UC-08, UC-09 | `Esterno.ArchivioDocenti``#validaDocente` | Test di sistema manuale | Documentale: P. 17 |
| DF-3 | Unicità dell'e-mail del docente | UC-08, UC-09 | `Esterno.ArchivioDocenti``#aggiungiDocente`, `#modificaDocente` | Test di sistema manuale | Documentale: P. 17; A-2 |
| DF-4 | Formato dell'e-mail | UC-08, UC-09, UC-30 | `Configurazione#isEmailIstituzionale`, `Esterno.ArchivioDocenti#validaDocente` | `ConfigurazioneTest` | Documentale: P. 17 |
| DF-5 | Dominio istituzionale dell'e-mail | UC-08, UC-09, UC-30 | `Configurazione#isDominioValido`, `#isEmailIstituzionale` | `ConfigurazioneTest`, `GestoreConfigurazioneTest` | A-1 |
| DF-6 | Caratteri ammessi in nome e cognome | UC-08, UC-09 | Rinviato (SHOULD, vedi 5.6) | — | Analisi (slide 17) |
| DF-7 | Dati dell'aula | UC-03, UC-04, UC-05, UC-06, UC-07, UC-14, UC-19 | `Esterno.Aula` | Test di sistema manuale | Documentale: P. 17 |
| DF-8 | Obbligatorietà dei dati dell'aula | UC-03, UC-04 | `Esterno.Aula` (costruttore), `Esterno.ArchivioAule``#aggiungiAula` | Test di sistema manuale | Documentale: P. 17 |
| DF-9 | Unicità del codice aula | UC-03, UC-04 | `Esterno.ArchivioAule``#aggiungiAula`, `#modificaAula` | Test di sistema manuale | Documentale: P. 17; A-2 |
| DF-10 | Valori ammessi per la capienza | UC-03, UC-04 | `Esterno.Aula` (costruttore) | Test di sistema manuale | Documentale: P. 17 |
| DF-11 | Valori ammessi per il piano | UC-03, UC-04 | `Esterno.Aula` (costruttore) | Test di sistema manuale | Analisi (slide 17) |
| DF-12 | Cancellazione con prenotazioni associate | UC-05, UC-10, UC-13 | `Persistenza.RegistroPrenotazioni#haPrenotazioniAttivePerAula`, `#haPrenotazioniAttivePerDocente`, `#rimuoviPrenotazioniPerAula`, `#rimuoviPrenotazioniPerDocente` | `RegistroPrenotazioniTest` | Analisi (slide 17–18) e A-5 |
| DF-13 | Dati della prenotazione | UC-13, UC-15, UC-16, UC-17, UC-18, UC-19, UC-20, UC-21, UC-22, UC-23, UC-29 | `Prenotazione.Prenotazione`, `PrenotazioneSingola`, `PrenotazioneRicorrente`, `StatoPrenotazione` | `PrenotazioneSingolaTest`, `PrenotazioneRicorrenteTest` | Documentale: P. 18 |
| DF-14 | Obbligatorietà dei dati della prenotazione | UC-15, UC-16, UC-20 | `Validazione.ValidatorePrenotazione#valida`, `Controller.FormPrenotazioneController#onSalva` | `ValidatorePrenotazioneTest`, `PrenotazioneSingolaTest` | Documentale: P. 18 |
| DF-15 | Valori ammessi per i dati della prenotazione | UC-15, UC-16, UC-20 | `Validazione.ValidatorePrenotazione#valida` | `ValidatorePrenotazioneTest` | Deduzione |
| DF-15.1 | Valori ammessi per tipo di attività nelle prenotazioni | UC-15, UC-20 | `Prenotazione.TipoAttivita`, `FiltroTipoAttivita` | `FiltroTipoAttivitaTest` | Deduzione |
| DF-15.2 | Valori ammessi per la data nelle prenotazioni | UC-14, UC-15, UC-16, UC-20, UC-24 | `Validazione.ValidatorePrenotazione#valida`, `Configurazione#isGiornoPrenotabile`, `#isFestivo` | `ValidatorePrenotazioneTest`, `ConfigurazioneTest` | Deduzione |
| DF-15.3 | Valori ammessi per l'ora nelle prenotazioni | UC-14, UC-15, UC-20 | `Prenotazione.FasciaOraria` | `FasciaOrariaTest` | Deduzione |
| DF-16 | Dati circa le norme generali dell'accademia | UC-16, UC-24 | `Configurazione` (periodo, festività, dominio) | `ConfigurazioneTest` | Deduzione |
| DF-16.1 | Valori ammessi per il periodo accademico | UC-24 | `Configurazione#impostaPeriodo`, `GestoreConfigurazione#salvaPeriodo` | `ConfigurazioneTest`, `GestoreConfigurazioneTest` | Deduzione |
| DF-17 | Persistenza dell'archivio | Trasversale: tutti i casi d'uso che leggono o salvano l'archivio (tutti tranne UC-23, UC-28) | `Persistenza.Archivio*File`, `SupportoFile#scriviInSicurezza`, `#leggi` | `ArchivioFileTest`, `ArchivioPrenotazioniFileTest` | Documentale: P. 20 |
| DF-18 | Dati dell'account | UC-01, UC-02, UC-25, UC-26, UC-27 | `Account`, `Ruolo` | `AccountTest` | Deduzione |
| DF-18.1 | Valori ammessi per i dati dell'account | UC-02, UC-27 | `GestoreAccount#isPasswordValida`, `#getRequisitiPassword` | `GestoreAccountTest` | Deduzione |
| DF-18.2 | Nomina del segretario amministratore | UC-02, UC-26 | `GestoreAccount#registra`, `#rimuovi`, `Ruolo` | `GestoreAccountTest` | Deduzione |
| DF-18.3 | Unicità del nome utente | UC-02, UC-27 | `GestoreAccount#registra` | `GestoreAccountTest` | Deduzione |
| DF-19 | Formato della data e dell'ora | UC-14, UC-15, UC-20, UC-24, UC-29 | `Formati` (`DATA`, `formatta`, `convertitoreData`) | Nessun test dedicato (indirettamente in `ValidatorePrenotazioneTest`) | Deduzione |
 
### 5.4 Interfaccia utente e interfacce con altri sistemi
 
| Requisito | Nome | Casi d'uso | Package / Classi / Metodi | Casi di test | Fonte |
|---|---|---|---|---|---|
| UI-1 | Modulo di inserimento di una prenotazione | UC-15, UC-16 | `FormPrenotazioneView`, `Controller.FormPrenotazioneController` | Nessun test automatico (verifica manuale) | Documentale: P. 18 |
| UI-2 | Presentazione degli esiti delle operazioni | Trasversale: tutti i casi d'uso tranne UC-13, UC-17 (verifiche interne) | `Dialoghi`, `Controller.*Controller` | Nessun test automatico (verifica manuale) | Deduzione |
| UI-3 | Riepilogo e Ricerca delle prenotazioni | UC-18, UC-19, UC-29 | `PrenotazioneView`, `Controller.PrenotazioneController` | Nessun test automatico (verifica manuale) | Deduzione |
| UI-4 | Modifica delle prenotazioni | UC-20 | `FormPrenotazioneView`, `FormPrenotazioneController#avviaModifica` | Nessun test automatico (verifica manuale) | Deduzione |
| UI-5 | Cancellazione delle prenotazioni | UC-21, UC-22 | `PrenotazioneView`, `PrenotazioneController#onRimuoviPrenotazione`, `#onRimuoviOccorrenza` | Nessun test automatico (verifica manuale) | Documentale: P. 20 |
| UI-6 | Modulo dei dati sulle norme generali dell'accademia | UC-24, UC-30 | `ConfigurazioneView`, `ConfigurazioneController` | Nessun test automatico (verifica manuale) | Deduzione |
| UI-7 | Schermata di accesso | UC-01, UC-28 | `LoginView`, `LoginController` | Nessun test automatico (verifica manuale) | Deduzione |
| UI-8 | Schermata di registrazione | UC-02 | `RegistrazioneView`, `RegistrazioneController` | Nessun test automatico (verifica manuale) | Deduzione |
| UI-9 | Schermata di gestione degli account | UC-25, UC-26, UC-27 | `AccountView`, `AccountController` | Nessun test automatico (verifica manuale) | Deduzione |
| UI-10 | Finestra di richiesta conferma operazione | UC-05, UC-10, UC-21, UC-22, UC-26 | `Dialoghi#chiediConferma` | Nessun test automatico (verifica manuale) | Deduzione |
| UI-11 | Modulo di inserimento di un'aula | UC-03 | `AulaView`, `AulaController#onNuova`, `#onSalva` | Nessun test automatico (verifica manuale) | Documentale: P. 19 |
| UI-12 | Modifica delle aule | UC-04 | `AulaView`, `AulaController#onSalva` | Nessun test automatico (verifica manuale) | Documentale: P. 19 |
| UI-13 | Cancellazione delle aule | UC-05 | `AulaView`, `AulaController#onElimina` | Nessun test automatico (verifica manuale) | Documentale: P. 19 |
| UI-14 | Riepilogo e ricerca delle aule | UC-06, UC-07, UC-14 | `AulaView`, `AulaController#onCerca`, `#onDisponibili` | Nessun test automatico (verifica manuale) | Documentale: P. 19 |
| UI-15 | Modulo di inserimento dei docenti | UC-08 | `DocenteView`, `DocenteController` | Nessun test automatico (verifica manuale) | Documentale: P. 19 |
| UI-16 | Modifica dei docenti | UC-09 | `DocenteView`, `DocenteController` | Nessun test automatico (verifica manuale) | Documentale: P. 19 |
| UI-17 | Riepilogo, ricerca e cancellazione dei docenti | UC-10, UC-11, UC-12 | `DocenteView`, `DocenteController` | Nessun test automatico (verifica manuale) | Documentale: P. 19 |
| IS-1 | Interfacciamento del sistema con un Mail Server | UC-23 (incluso da UC-15, UC-20, UC-21) | `Notifica.NotificaEmail`, `Notifica.ConfigurazioneMail`, `Notifica.NotificatoreAsincrono` | `NotificaEmailTest`, `ScriviConfigurazioneMailTest`; invio reale verificato in demo | Deduzione |
 
### 5.5 Requisiti non funzionali e vincoli
 
| Requisito | Nome | Casi d'uso | Package / Classi / Metodi | Casi di test | Fonte |
|---|---|---|---|---|---|
| NFC-1 | Interfaccia grafica | Trasversale: tutti i casi d'uso | `Main`, `*View` (JavaFX) | Verifica manuale: uso dell'app senza terminale | Documentale: P. 18 |
| NFC-2 | Integrità – Non sovrapposizione aula | UC-14, UC-17 (incluso da UC-15, UC-20) | `Persistenza.RegistroPrenotazioni#verificaConflitti`, `Prenotazione.FasciaOraria#siSovrappone` | `RegistroPrenotazioniTest`, `FasciaOrariaTest` | Documentale: P. 20 |
| NFC-3 | Integrità – Non sovrapposizione docente | UC-17 (incluso da UC-15, UC-20) | `Persistenza.RegistroPrenotazioni#verificaConflitti` | `RegistroPrenotazioniTest` | Documentale: P. 20 |
| NFC-4 | Integrità – Data e ora correnti | UC-13, UC-14, UC-15, UC-16, UC-20, UC-22 | `Clock` iniettato in `ValidatorePrenotazione`, `Prenotazione`, `StatoPrenotazione` | `ValidatorePrenotazioneTest`, `PrenotazioneSingolaTest` | Analisi del gruppo |
| NFC-5 | Usabilità – Lingua | Trasversale: tutti i casi d'uso, in particolare UC-23 | Testi di `*View`, `Dialoghi`, `Controller.*` | Verifica manuale (revisione dei messaggi) | Analisi del gruppo |
| NFC-6 | Usabilità – Messaggi senza dettagli tecnici | Trasversale: tutti i casi d'uso | `Controller.*` (cattura delle eccezioni), `Dialoghi` | Verifica manuale | Analisi del gruppo (UI-2) |
| NFC-7 | Usabilità – Conferma delle cancellazioni | UC-05, UC-10, UC-21, UC-22 | `Dialoghi#chiediConferma`, `AulaController#onElimina`, `DocenteController`, `PrenotazioneController`, `AccountController` | Verifica manuale | Analisi del gruppo (A-5) |
| NFC-8 | Usabilità – Risoluzione minima | Trasversale: tutte le schermate | `Main` (`LARGHEZZA_MINIMA` = 960, `ALTEZZA_MINIMA` = 640) | Verifica manuale | Analisi del gruppo |
| NFC-9 | Usabilità – Facilità di apprendimento | UC-15 | `FormPrenotazioneView` | Verifica manuale (prova con utente nuovo) | Analisi del gruppo |
| NFC-10 | Capacità | Trasversale: tutti i casi d'uso | Collezioni dinamiche in `GestoreAccount`, `Persistenza.RegistroPrenotazioni`, `Esterno.ArchivioAule`, `Esterno.ArchivioDocenti`; file di testo letti riga per riga (`SupportoFile`) | Verifica per analisi del codice (nessun limite fisso) | Analisi del gruppo |
| NFC-11 | Prestazioni – Consultazione | UC-06, UC-07, UC-11, UC-12, UC-14, UC-18, UC-19, UC-25, UC-29 | Rinviato (SHOULD, vedi 5.6) | — | Analisi del gruppo |
| NFC-12 | Prestazioni – Aggiornamento | UC-02, UC-03, UC-04, UC-05, UC-08, UC-09, UC-10, UC-15, UC-16, UC-20, UC-21, UC-22, UC-24, UC-26, UC-27, UC-30 | Rinviato (SHOULD, vedi 5.6) | — | Analisi del gruppo |
| NFC-13 | Prestazioni – Avvio | Avvio dell'applicazione (prima di UC-01) | `Main#start`, `#caricaArchivio` | Verifica manuale | Analisi del gruppo |
| NFC-14 | Persistenza – Posizione dell'archivio | Trasversale: archivio (DF-17) | `CartellaArchivio#predefinita` (`~/UniSpace`) | `CartellaArchivioTest` | Analisi del gruppo |
| NFC-15 | Affidabilità – Istanza unica | Avvio dell'applicazione | Rinviato (SHOULD, vedi 5.6) | — | Analisi del gruppo |
| NFC-16 | Persistenza – Salvataggio immediato | UC-02, UC-03, UC-04, UC-05, UC-08, UC-09, UC-10, UC-15, UC-16, UC-20, UC-21, UC-22, UC-24, UC-26, UC-27, UC-30 | `Persistenza.Archivio*File#salva`, `SupportoFile#scriviInSicurezza` | `ArchivioFileTest`, `ArchivioPrenotazioniFileTest` | Documentale: P. 20; Analisi del gruppo |
| NFC-17 | Affidabilità – Salvataggio senza effetti parziali | UC-02, UC-03, UC-04, UC-05, UC-08, UC-09, UC-10, UC-15, UC-16, UC-20, UC-21, UC-22, UC-24, UC-26, UC-27, UC-30 | `SupportoFile#scriviInSicurezza`; rollback nei gestori/registro | `ArchivioFileTest`, `GestoreAccountTest`, `RegistroPrenotazioniTest` (con `ArchivioInMemoria.fallisce`) | Analisi del gruppo (DF-17) |
| NFC-18 | Persistenza – Primo avvio | UC-02 al primo avvio, poi UC-01 | `CartellaArchivio#preparaAvvio`, `GestoreAccount#isPrimoAvvio` | `CartellaArchivioTest`, `GestoreAccountTest` | Analisi del gruppo (A-7) |
| NFC-19 | Affidabilità – Archivio danneggiato o incompleto | Avvio dell'applicazione | `Main#caricaArchivio`, `ArchivioException`, `CartellaArchivio#preparaAvvio` | `CartellaArchivioTest`, `ArchivioFileTest`, `ArchivioPrenotazioniFileTest` | Analisi del gruppo |
| NFC-20 | Affidabilità – Copia di sicurezza | UC-02, UC-03, UC-04, UC-05, UC-08, UC-09, UC-10, UC-15, UC-16, UC-20, UC-21, UC-22, UC-24, UC-26, UC-27, UC-30 | `SupportoFile` (file `.bak`) | `ArchivioFileTest`, `ArchivioPrenotazioniFileTest` (backup) | Analisi del gruppo |
| NFC-21 | Persistenza – Codifica dei caratteri | Trasversale: archivio (DF-17) | `Persistenza.ArchivioAccountFile`, `ArchivioConfigurazioneFile` (UTF-8) | `ArchivioFileTest` (UTF-8) | Analisi del gruppo (DF-6) |
| NFC-22 | Sicurezza – Memorizzazione delle password degli account | UC-01, UC-02, UC-27 | `HashPassword` (PBKDF2WithHmacSHA256, 10000 iterazioni, salt 16 byte) | `HashPasswordTest` | Analisi del gruppo (DF-18) |
| NFC-23 | Sicurezza – Inserimento mascherato | UC-01, UC-02, UC-25, UC-27 | `LoginView`, `RegistrazioneView`, `AccountView`, `ConfigurazioneView` (`PasswordField`) | Verifica manuale | Analisi del gruppo |
| NFC-24 | Sicurezza – Controllo dei privilegi | UC-01, UC-02, UC-25, UC-26, UC-27 | `GestoreAccount`, `AccessoNegatoException` | `GestoreAccountTest` | Analisi del gruppo (A-8) |
| NFC-25 | Mail – Esito indipendente dall'invio | UC-23 (incluso da UC-15, UC-20, UC-21) | `Notifica.NotificatoreAsincrono`, `NotificaEmail` (timeout 10 s) | Verifica manuale con host inesistente | Analisi del gruppo (IS-1) |
| NFC-26 | Mail – Interfaccia reattiva durante l'invio | UC-23 | `NotificatoreAsincrono`, `ServiceInvioEmail`, `TaskInvioEmail` | Nessun test automatico | Analisi del gruppo |
| NFC-27 | Mail – Connessione cifrata | UC-23 | `NotificaEmail` (STARTTLS) | Ispezione del codice; invio reale verificato in demo | Analisi del gruppo |
| NFC-28 | Mail – Parametri esterni al codice | UC-23 | `Notifica.ConfigurazioneMail`, `ScriviConfigurazioneMail`, file `mailSettings.bin` in `~/UniSpace` | `ScriviConfigurazioneMailTest`; ricerca della password nel repository | Analisi del gruppo |
| NFC-29 | Piattaforma – Linguaggio e GUI | — (vincolo di piattaforma) | `pom.xml` (`maven.compiler.source/target` = 1.8), JavaFX | Verifica del `pom.xml` | Documentale: P. 4; Analisi del gruppo |
| NFC-30 | Portabilità | — (vincolo di piattaforma) | Percorsi con `System.getProperty("user.home")`, `Path` | Verifica manuale su Windows e Linux/macOS | Analisi del gruppo |
| NFC-31 | Sviluppo – Build automatica | — (vincolo di processo) | `pom.xml` (packaging `jar`, JUnit 5, javax.mail) | `mvn clean package` → BUILD SUCCESS | Documentale: P. 4, P. 16 |
| NFC-32 | Sviluppo – Controllo di versione | — (vincolo di processo) | Repository GitHub (storico commit, PR) | Verifica sullo storico del repository | Documentale: P. 4, P. 5, P. 16 |
| NFC-33 | Sviluppo – Test automatici | — (vincolo di processo) | Cartella `src/test/java` (JUnit 5) | `mvn test`: 0 fallimenti; anagrafica aule/docenti verificata con test di sistema (UC-03–UC-12) | Documentale: P. 8, P. 16 |
| NFC-34 | Sviluppo – Documentazione del codice | — (vincolo di processo) | `Doxyfile` in `UniSpace`; commenti Doxygen in `src/main/java` | `doxygen Doxyfile` → `Doxygen/html` e `Doxygen/latex` | Documentale: P. 7, P. 16 |
 

### 5.6 Verifica della copertura
 
- **Ogni requisito è tracciato.** La matrice contiene tutti i requisiti definiti: *BF-1*–*BF-8*, *IF-0.1*–*IF-4.2*, *DF-1*–*DF-19* (compresi i sotto-requisiti), *UI-1*–*UI-17*, *IS-1* e *NFC-1*–*NFC-34*.
- **Nessun requisito funzionale è senza caso d'uso.** Ogni BF e ogni IF è realizzato da almeno un caso d'uso.
- **Nessun caso d'uso è senza requisito.** Ognuno dei casi d'uso `UC-01`–`UC-30` compare in almeno un BF e in almeno un IF. I casi d'uso di supporto `UC-13` e `UC-17` sono tracciati tramite i requisiti dei casi d'uso che li includono (*IF-1.3*, *IF-2.3*, *IF-3.1*–*IF-3.3*) e tramite *DF-12*, *NFC-2* e *NFC-3*.
- **Le assunzioni non compaiono come righe.** Le assunzioni *A-1*–*A-8* non sono requisiti ma decisioni di analisi. Sono tracciate attraverso i requisiti e le schede dei casi d'uso che le applicano (ad esempio *A-5* in *DF-12* e in `UC-13`).
- **Esito dei test.** `mvn test` termina senza fallimenti. Il caso `NotificaEmailTest.inviaRicevuta2`, che invia una mail reale tramite `smtp.gmail.com`, è disattivato con `@Disabled`: richiede la password del mittente, che per *NFC-28* non è presente nel repository. L'invio reale (*IF-3.9*, *IS-1*, *NFC-27*) si verifica in demo con la configurazione salvata in `~/UniSpace/mailSettings.bin`.
- **Requisiti rinviati.** Per la definizione di *SHOULD* (sezione 1, «Priorità»), i requisiti *DF-6*, *NFC-11*, *NFC-12* e *NFC-15* sono rinviati alla versione successiva del sistema. Restano nel documento e nella matrice, ma non sono realizzati in questa versione.
- **Verifiche senza test JUnit.** L'anagrafica di aule e docenti (*IF-1.x*, *IF-2.x*, *DF-1*–*DF-3*, *DF-7*–*DF-11*) e le schermate (*UI-x*) si verificano con test di sistema manuali sui casi d'uso. *NFC-10* si verifica per analisi del codice.


---

## Appendice A – Mock-up dell’interfaccia utente

[↩ Torna al sommario](#sommario-rapido)

La seguente tabella elenca le schermate previste per l'interfaccia grafica dell'applicazione UniSpace. I mock-up sono realizzati con **JavaFX Scene Builder** garantendo la compatibilità con il target Java 8.
| Schermata | Descrizione | File FXML (Scene Builder) |
|---|---|---|
| **00 – Autenticazione (Login)** | Schermata di accesso con credenziali (nome utente e password) per l'abilitazione delle funzionalità del profilo operatore. | [`00_login.fxml`](../../UniSpace/resources/00_login.fxml) |
| **01 – Dashboard Home** | Panoramica del sistema, contatori di riepilogo delle attività odierne, orario giornaliero e barra di monitoraggio utilizzo aule. | [`01_home.fxml`](../../UniSpace/resources/01_home.fxml) |
| **02 – Prenotazioni e Disponibilità** | Visualizzazione dell'elenco prenotazioni ordinate per data e ora, filtri di ricerca disponibilità aule e categorizzazione colorata delle attività. | [`02_prenotazioni.fxml`](../../UniSpace/resources/02_prenotazioni.fxml)|
| **03 – Nuova Prenotazione** | Modulo per l'inserimento di prenotazioni singole o ricorrenti settimanali, con selezione di aula e docente e controllo sovrapposizioni. | [`03_nuova_prenotazione.fxml`](../../UniSpace/resources/03_nuova_prenotazione.fxml) |
| **04 – Gestione Aule** | Anagrafica e consultazione delle aule del dipartimento, con filtri per codice o capienza minima e pannello di modifica. | [`04_gestione_aule.fxml`](../../UniSpace/resources/04_gestione_aule.fxml)|
| **05 – Gestione Docenti** | Elenco docenti ordinato per cognome e nome, ricerca per e-mail istituzionale e pannello di inserimento/modifica anagrafica. | [`05_gestione_docenti.fxml`](../../UniSpace/resources/05_gestione_docenti.fxml)|
| **06 – Il mio account** | Riepilogo dei dati dell'account con cui si è effettuato l'accesso e comando di disconnessione. | [`06_account.fxml`](../../UniSpace/resources/06_account.fxml) |
| **07 – Configurazione** | Impostazioni valide per tutti gli utenti, modificabili solo dal Segretario Amministratore: periodo delle attività accademiche, orari e calendario, dati e backup. | [`07_configurazione.fxml`](../../UniSpace/resources/07_configurazione.fxml) |
| **08 – Registrazione** | Modulo per la creazione di un nuovo account, con conferma della password e verifica dei requisiti di sicurezza. | [`08_registrazione.fxml`](../../UniSpace/resources/08_registrazione.fxml) |


### Figura A.0
![Demo della Schermata di Accesso](img/00_login.gif)

*Figura A.0 – Schermata di Accesso: inserimento credenziali operatore, mascheramento password e controllo accessi.*


### Figura A.1
![Demo della Dashboard Home](img/01_home.gif)

*Figura A.1 – Dashboard Home: contatori di riepilogo, aggiornamento dell'orario giornaliero, azioni rapide e navigazione.*

### Figura A.2
![Demo di Prenotazioni e Disponibilità](img/02_prenotazioni.gif)

*Figura A.2 – Prenotazioni e Disponibilità: filtro per data, fascia oraria e tipologia, eliminazione con conferma e reset dei filtri.*

### Figura A.3
![Demo di Nuova Prenotazione](img/03_nuova_prenotazione.gif)

*Figura A.3 – Nuova Prenotazione: inserimento di una ricorrenza settimanale, rilevamento di un conflitto sull'aula e salvataggio dopo la correzione.*

### Figura A.4
![Demo di Gestione Aule](img/04_gestione_aule.gif)

*Figura A.4 – Gestione Aule: filtro per capienza minima, modifica di un'aula e inserimento di una nuova aula con codice univoco.*

### Figura A.5
![Demo di Gestione Docenti](img/05_gestione_docenti.gif)

*Figura A.5 – Gestione Docenti: ricerca, controllo di univocità dell'e-mail istituzionale, inserimento ed eliminazione di un docente.*

### Figura A.6
![Demo di Il mio account](img/06_account.gif)

*Figura A.6 – Il mio account: visualizzazione dei dati dell'account autenticato e disconnessione.*

### Figura A.7
![Demo di Configurazione](img/07_configurazione.gif)

*Figura A.7 – Configurazione: impostazione del periodo delle attività accademiche e salvataggio delle modifiche.*

### Figura A.8
![Demo di Registrazione](img/08_registrazione.gif)

*Figura A.8 – Registrazione: compilazione del modulo di creazione account e controllo dei requisiti della password.*

