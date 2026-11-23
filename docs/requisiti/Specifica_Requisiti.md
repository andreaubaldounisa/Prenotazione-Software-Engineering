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
  <img src="https://img.shields.io/badge/Stato-Bozza_in_lavorazione-yellow" />
  <img src="https://img.shields.io/badge/Gruppo-04-green" />
  <img src="https://img.shields.io/badge/Target-Java_8_/_JavaFX-orange" />
</p>
<br>


### Informazioni sul documento

| Proprietà | Dettaglio |
|:---|:---|
| **Titolo Progetto** | UniSpace — Sistema Prenotazione Aule |
| **Committente** | Dipartimento Universitario (DIEM) |
| **Gruppo di Lavoro** | Gruppo 4 |
| **Data di Riferimento** | 30 Novembre 2026 |
| **Stato Specifica** | Bozza in corso di redazione *(documento non definitivo)* |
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

Il sistema garantisce l’assenza di sovrapposizioni: un’aula non può essere occupata contemporaneamente da più docenti e un docente non può trovarsi contemporaneamente in più aule. Il sistema garantisce la persistenza dei dati (aule, docenti, prenotazioni ed informazioni di configurazione).

### Criterio di redazione dei requisiti

I requisiti sono stati affinati a partire dalla documentazione fornita. Sono stati redatti secondo i criteri di atomicità, completezza, coerenza, univocità e verificabilità.

Le funzionalità individuali sono specificate con un template di linguaggio naturale strutturato; le altre categorie sono riportate in tabelle compatte. Ogni requisito dispone di identificatore, categoria, priorità (intesa come business value) e fonte.

| Prefisso | Categoria | Natura | Uso nel documento |
|---|---|---|---|
| BF | Business Flow (scenari) | Funzionale | Processi (composti da una sequenza di attività) che portano a un obiettivo dell’utente/azienda; aggregano più funzionalità individuali. |
| IF | Individual Functionality (funzionalità individuali) | Funzionale | Singoli servizi (funzioni o azioni) che il sistema deve offrire. |
| DF | Data & Format (dati e formato dei dati) | Funzionale | Dati acquisiti, memorizzati, elaborati o prodotti dal sistema e relativi formati. |
| UI | User Interface (interfaccia utente) | Funzionale | Dispositivi, usabilità e informazioni mostrate all’utente. |
| IS | System Interfaces (interfacce con altri sistemi) | Funzionale | Integrazioni e scambi con sistemi esistenti/esterni. |
| FC | Further Constraints (ulteriori vincoli) | Non funzionale | Vincoli che qualificano i requisiti funzionali o il progetto nel suo complesso: prestazioni, affidabilità, disponibilità, capacità, sicurezza, piattaforma e tecnologie, scadenze, ecc. |

### Priorità

- **MUST**: requisito necessario; la sua assenza compromette l’utilizzabilità del sistema o un’esigenza essenziale espressa dal cliente.
- **SHOULD**: requisito importante ma rinviabile a successive iterazioni o versioni del sistema.
- **NICE TO HAVE**: requisito non necessario (e pertanto rinviabile a successive versione del sistema) ai fini dell'utilizzabilità del sistema ma che il cliente apprezzerebbe.

### Attori e stakeholder

| Attore / stakeholder | Tipo | Ruolo |
|---|---|---|
| Segretario | Attore primario | Utente della segreteria didattica che, dopo l'autenticazione, gestisce le anagrafiche di aule, docenti e prenotazioni (inserimento, modifica, cancellazione, visualizzazione e ricerca) e il periodo delle attività accademiche.|
| Segretario Amministratore | Attore primario (specializzazione del Segretario) | Segretario con privilegi aggiuntivi: è responsabile della gestione (inserimento, rimozione, visualizzazione) degli account dei segretari. |
| Mail Server | Attore secondario («sistema») | Sistema di posta elettronica esterno che recapita al docente la ricevuta di inserimento, modifica o cancellazione di una prenotazione. |
| Docente | Stakeholder (non attore) | Responsabile delle prenotazioni; non accede all'applicazione, ma riceve le ricevute via e-mail. |
| Dipartimento universitario | Stakeholder (committente) | Ente per cui il sistema è realizzato; i suoi spazi didattici, i suoi docenti e le sua aule costituiscono l'archivio gestito. |

### Ambito, glossario e assunzioni

Il sistema gestisce l'archivio di **un singolo dipartimento universitario**: tutte le aule, i docenti e le prenotazioni registrati appartengono allo stesso dipartimento, pertanto le entità non prevedono un attributo «dipartimento».

L'applicazione è **standalone**: è installata su un'unica postazione condivisa tra più segretari. Per questo il sistema include l'**autenticazione locale degli utenti**, che distingue il Segretario dal Segretario Amministratore e abilita le funzioni consentite a ciascun ruolo (A-8).

Sono **fuori ambito**:
- la gestione di più dipartimenti;
- l'accesso diretto dei docenti all'applicazione: i docenti ricevono soltanto le ricevute via e-mail (A-9).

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
| Segretario | Utente autenticato che consulta le anagrafiche e gestisce le prenotazioni. |
| Segretario Amministratore | Segretario con privilegi aggiuntivi su anagrafiche, periodo accademico e account. |
| Account | Credenziali (username e password) e ruolo associati a un segretario. |
| Ricevuta | Messaggio e-mail inviato al docente con il riepilogo della prenotazione inserita, modificata o cancellata. |
|Prenotazione (prenotazione singola) | Prenotazione con una sola occorrenza (valida una tantum)|
|Prenotazione ricorrente (serie) | Prenotazione contenente delle occorrenze settimanali, dalla data di inizio alla data di termine (inclusa), nello stesso giorno della settimana, con stessa fascia oraria, aula, docente, tipo e denominazione dell'attività|
|Occorrenza | Data di svolgimento di una prenotazione|
|Id prenotazione | Codice identificativo assegnato ad una prenotazione |
|Prenotazione passata| Indica una prenotazione (o un'occorrenza di una serie periodica) la cui ora di termine è trascorsa. Per le prenotazioni ricorrenti, laddove non specificato l'occorrenza, ci si riferisce all'esaurimento della serie.|
|Prenotazione futura| Indica una prenotazione la cui ora di inizio non è ancora trascorsa|
|Prenotazione in corso| Indica una prenotazione che non è passata e non è futura|

#### Assunzioni

| ID | Questione | Opzioni valutate | Scelta e motivazione | Impatto |
|---|---|---|---|---|
| A-1| La traccia qualifica l'e-mail come «istituzionale» senza definire il criterio. | (a) Nessun controllo sul dominio; (b) verifica del dominio di ateneo. | (b) con dominio configurabile (es. `unisa.it`): rende verificabile l'aggettivo «istituzionale» senza legare il sistema a un solo ateneo. | DF-5 |
| A-2 | Trattamento di maiuscole/minuscole e spazi nel confronto degli identificativi e dei dati soggetti a potenziali ricerche. | (a) Confronto esatto; (b) confronto che ignora maiuscole/minuscole e spazi esterni. | (b): evita duplicati apparenti come `Mario.Rossi@unisa.it` e `mario.rossi@unisa.it`, che il committente considererebbe lo stesso docente. | DF-3, DF-9 |
| A-3 | Univocità del nome dell'aula. | (a) Nome univoco; (b) nome non univoco. | (b): la traccia impone l'unicità al solo codice identificativo; aule di edifici diversi possono avere lo stesso nome. | DF-7, DF-9 |
| A-4 | Modificabilità degli identificativi (e-mail del docente, codice dell'aula). | (a) Identificativi immutabili; (b) modificabili se resta garantita l'unicità. | (b): la traccia richiede la modifica dei dati senza escludere gli identificativi; l'immutabilità sarebbe un vincolo non espresso dal committente. | DF-12 |
| A-5 | Cancellazione di un'aula o di un docente con prenotazioni associate. | (a) Cancellazione a cascata delle prenotazioni associate; (b) blocco della cancellazione finché esistono prenotazioni future (o in corso). | (b): preserva l'integrità dell'archivio ed evita eliminazioni accidentali di attività già pianificate, segnalando all'operatore il motivo del rifiuto. | DF-13, IF-1.3, IF-2.3 |
| A-6 | Gestione dei conflitti durante l'inserimento di una prenotazione ricorrente. | (a) Inserimento atomico (rifiuto dell'intera serie se almeno una data è in conflitto); (b) inserimento parziale delle sole date libere. | (a): garantisce la coerenza della pianificazione settimanale ed evita la creazione involontaria di serie incomplete. | IF-3.3 |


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
| BF-1 |Gestione anagrafica aule |MUST |L'operatore mantiene aggiornato l'elenco delle aule di dipartimento, attraverso le funzioni di ricerca, modifica,visualizzazione, cancellazione e creazione, per renderle disponibili alle prenotazioni.  | |
| BF-2 |Gestione anagrafica docenti |MUST |L'operatore mantiene aggiornato l'elenco dei docenti di dipartimento attraverso, le funzioni di ricerca, modifica, visualizzazione, cancellazione e creazione, per poterli associare alle prenotazioni.| |
| BF-3 |Prenotazione di un'aula |MUST |L'operatore di dipartimento verifica le aule disponibili in una data e fascia oraria, inserisce prenotazioni singole o ricorrenti (con controllo delle sovrapposizioni). | |
| BF-4 |Consultazione e eliminazione di una prenotazione |MUST |L'operatore di dipartimento attraverso l'elenco delle prenotazioni, consulta tutte le prenotazioni attive (ordinate per data e ora e filtrabili per aula o docente), e all'occorrenza cancella una singola prenotazione o tutte le prenotazioni future di un'intera ricorrenza.  | |


### 2.2 Individual Functionality (IF) — schede strutturate

#### 2.2.1 Funzionalità Aule (BF-1)
##### [IF-1.1](#if-11--creazione-aula-1) – Creazione aula
##### [IF-1.2](#if-12--modifica-aula-1) – Modifica aula
##### [IF-1.3](#if-13--cancellazione-aula-1) – Cancellazione aula
##### [IF-1.4](#if-14--visualizzazione-lista-aule-1) – Visualizzazione lista aule
##### [IF-1.5](#if-15--ricerca-aula) – Ricerca aula
---
#### 2.2.2 Funzionalità Docenti (BF-2)
##### [IF-2.1](#if-21--creazione-docente-1) – Creazione docente
##### [IF-2.2](#if-22--modifica-docente-1) – Modifica docente
##### [IF-2.3](#if-23--cancellazione-docente-1) – Cancellazione docente
##### [IF-2.4](#if-24--visualizzazione-lista-docenti-1) – Visualizzazione lista docenti
##### [IF-2.5](#if-25--ricerca-docente-1) – Ricerca docente
---
#### 2.2.3 Funzionalità Prenotazioni (BF-3, BF-4)
##### [IF-3.1](#if-31--ricerca-aule-disponibili-1) – Ricerca aule disponibili
##### [IF-3.2](#if-32--inserimento-prenotazione-singola-1) – Inserimento prenotazione singola
##### [IF-3.3](#if-33--inserimento-prenotazione-ricorrente-1) – Inserimento prenotazione ricorrente
##### [IF-4.1](#if-41--visualizzazione-prenotazioni-1) – Visualizzazione prenotazioni
##### [IF-4.2](#if-42---ricerca-prenotazioni) – Ricerca prenotazioni
##### [IF-4.3](#if-43--cancellazione-prenotazione-singola) - Cancellazione prenotazione singola
##### [IF-4.4](#if-44--cancellazione-prenotazione-ricorrente) – Cancellazione prenotazioni ricorrente
##### [IF-4.5](#if-45--modifica-prenotazione-1) – Modifica prenotazione
---

#### IF-1.1 – *Creazione aula*

| Identificatore |  Priorità | Fonte |
|---|---|---|
| IF-1.1 |MUST |Traccia, slide 17 e 19|

| Campo | Descrizione |
|---|---|
| **Nome**|Creazione aula.|
| **Descrizione** |Il sistema permette all'utente la creazione di nuove aule attraverso l'inserimento dei relativi dati.|
| **Input** |Codice identificativo, nome, edificio, piano e capienza dell'aula (DF-7).|
| **Output** |Il sistema restituisce un messaggio di conferma se la creazione dell'aula è avvenuta con successo, altrimenti restituisce un messaggio di errore con relativa specifica del vincolo violato.|
| **Elaborazione** |Verifica che tutti i campi obbligatori siano valorizzati (DF-8), che il codice identificativo non sia già presente in archivio secondo A-3 (DF-9), che la capienza sia un intero >= 1 (DF-10) e che il piano sia un intero valido (DF-11). Se tutti i controlli hanno esito positivo, aggiunge l'aula all'archivio.|
| **Precondizioni** |Il sistema è attivo e l'archivio delle aule è caricato in memoria.|
| **Postcondizioni** |In caso di successo, la nuova aula è presente nell'archivio; in caso di errore, l'archivio resta invariato.|
| **Effetti collaterali** |Aggiornamento persistente del file locale di archivio (DF-15).|
| **Requisiti/Dati necessari** |DF-7, DF-8, DF-9, DF-10, DF-11, DF-15, A-3.|
| **Casi d'uso correlati** |**da collegare**|


#### IF-1.2 – *Modifica aula*

| Identificatore |  Priorità | Fonte |
|---|---|---
| IF-1.2 |MUST |Traccia, slide 19|

| Campo | Descrizione |
|---|---|
| **Nome**|Modifica aula.|
| **Descrizione** |Il sistema permette all'utente la modifica delle aule specificandone i dati aggiornati.|
| **Input** |Aula selezionata dall'archivio e nuovi valori per uno o più dei seguenti campi: codice identificativo, nome, edificio, piano e capienza.|
| **Output** |Il sistema restituisce un messaggio di conferma se la modifica dell'aula è avvenuta con successo, altrimenti restituisce un messaggio di errore con relativa specifica del vincolo violato.|
| **Elaborazione** |Verifica che tutti i campi obbligatori siano valorizzati (DF-8), che il codice identificativo non sia già presente in archivio per un'altra aula secondo A-3 (DF-9), che la capienza sia un intero >= 1 (DF-10) e che il piano sia un intero valido (DF-11). Se tutti i controlli hanno esito positivo, modifica l'aula nell'archivio.|
| **Precondizioni** |Il sistema è attivo, l'archivio delle aule è caricato in memoria e l'aula da modificare è stata precedentemente registrata nel sistema.|
| **Postcondizioni** |In caso di successo, l'aula e le prenotazioni ad essa associata vengono aggiornate nell'archivio; in caso di errore, l'archivio resta invariato.|
| **Effetti collaterali** |Aggiornamento persistente del file locale di archivio (DF-15) e, in caso di modifica del codice identificativo, suo aggiornamento anche tra i dati delle prenotazioni (passate, in corso e future) legate all'aula selezionata **DA aggiungere riferimento**.|
| **Requisiti/Dati necessari** |DF-7, DF-8, DF-9, DF-10, DF-11, DF-12, DF-15, A-3, A-4.|
| **Casi d'uso correlati** |**da collegare**|

#### IF-1.3 – *Cancellazione aula*

| Identificatore | Priorità | Fonte |
|---|---|---|
| IF-1.3 | MUST |Traccia, slide 19|

| Campo | Descrizione |
|---|---|
| **Nome**|Cancellazione aula.|
| **Descrizione** |Il sistema permette all'utente la cancellazione di un'aula dall'archivio, identificata dal relativo codice identificativo, a condizione che non vi siano prenotazioni future (o in corso) associate (A-5).|
| **Input** |Aula selezionata dall'archivio (identificata dal relativo codice identificativo).|
| **Output** |Il sistema restituisce un messaggio di conferma se la cancellazione dell'aula è avvenuta con successo, altrimenti restituisce un messaggio di errore con relativa specifica del vincolo violato.|
| **Elaborazione** |Il sistema verifica che non ci siano prenotazioni future (o in corso) associate all'aula (DF-13, A-5) e procede con la cancellazione dell'aula dall'archivio.|
| **Precondizioni** |Il sistema è attivo, l'archivio delle aule è caricato in memoria e l'aula da cancellare è stata precedentemente registrata nel sistema.|
| **Postcondizioni** |In caso di successo, l'aula viene cancellata dall'archivio e vengono rimosse anche le prenotazioni (che per la A-5 devono essere già tutte passate) ad essa associate **Da aggiungere riferimento**; in caso di errore, l'archivio resta invariato.|
| **Effetti collaterali** |Aggiornamento persistente del file locale di archivio (DF-15) e cancellazione delle prenotazioni associate all'aula.|
| **Requisiti/Dati necessari** |DF-7, DF-13, DF-15, A-5.|
| **Casi d'uso correlati** |**da collegare**|

#### IF-1.4 – *Visualizzazione lista aule*

| Identificatore |  Priorità | Fonte |
|---|---|---|
| IF-1.4 |MUST |Traccia slide 17 e 19|

| Campo | Descrizione |
|---|---|
| **Nome**|Visualizzazione lista aule.|
| **Descrizione** |Il sistema permette all'utente la visualizzazione dell'elenco completo delle aule presenti in archivio.|
| **Input** |Richiesta di visualizzazione dell'elenco delle aule.|
| **Output** |Viene mostrato in sola lettura l'elenco delle aule presenti in archivio. Se non ce ne sono, il sistema mostra un messaggio che indica l'assenza di aule registrate.|
| **Elaborazione** |Il sistema accede all'archivio, legge le aule ivi memorizzate (DF-7) e le presenta all'utente|
| **Precondizioni** |Il sistema è attivo e l'archivio delle aule è caricato in memoria|
| **Postcondizioni** |L'archivio resta invariato.|
| **Effetti collaterali** |Nessuno.|
| **Requisiti/Dati necessari** |DF-7, DF-15|
| **Casi d'uso correlati** |**da collegare**|

#### IF-1.5 – *Ricerca aula*

| Identificatore | Priorità | Fonte |
|---|---|---|
| IF-1.5 |MUST |Traccia slide 17 e 19|

| Campo | Descrizione |
|---|---|
| **Nome**|Ricerca aula.|
| **Descrizione** |Il sistema permette all'utente di cercare una o più aule in base a un parametro scelto tra:<br>&bull; Nome<br>&bull; Codice identificativo<br>&bull; Capienza minima|
| **Input** |Criterio di ricerca e relativo valore per il quale cercare delle corrispondenze.|
| **Output** |Elenco delle aule che verificano la corrispondenza secondo il criterio specificato. Se l'elenco è vuoto viene mostrato un messaggio che attesti l'esito nullo della ricerca.|
| **Elaborazione** |Il sistema confronta il valore inserito con le aule presenti in archivio (DF-7) e seleziona quelle per cui:<br>&bull; Il nome corrisponde al valore inserito;<br>&bull; Il codice identificativo corrisponde al valore inserito;<br>&bull; La capienza è maggiore o uguale al valore inserito.|
| **Precondizioni** |Il sistema è attivo e l'archivio delle aule è caricato in memoria.|
| **Postcondizioni** |L'archivio resta invariato.|
| **Effetti collaterali** |L'elenco delle aule filtrate dal criterio di ricerca e dal valore da cercare è visibile a schermo in sola lettura.|
| **Requisiti/Dati necessari** |DF-7, DF-15|
| **Casi d'uso correlati** |**da collegare**|

---

#### IF-2.1 – *Creazione docente*

| Identificatore |  Priorità | Fonte |
|---|---|---|
| IF-2.1 |MUST | Documentale: P.19|

| Campo | Descrizione |
|---|---|
| **Nome**|Creazione docente.|
| **Descrizione** |Il sistema permette all'utente l'aggiunta di nuovi docenti attraverso l'inserimento dei relativi dati.|
| **Input** |E-mail istituzionale, nome e cognome del docente.|
| **Output** |Il sistema restituisce un messaggio di conferma se l'aggiunta del docente è avvenuta con successo, altrimenti restituisce un messaggio di errore con relativa specifica del vincolo violato.|
| **Elaborazione** |Verifica che tutti i campi obbligatori siano valorizzati (DF-2), che l'e-mail non sia già presente in archivio secondo DF-3 (cfr. A-3), che il formato della e-mail sia corretto (DF-4), che i caratteri usati per il nome ed il cognome rientrino tra quelli ammessi (DF-6) e che il dominio istituzionale coincida con quello configurato (DF-5). Se tutti i controlli hanno esito positivo, aggiunge il docente all'archivio.|
| **Precondizioni** |Il sistema è attivo e l'archivio dei docenti è caricato in memoria.|
| **Postcondizioni** |In caso di successo, il nuovo docente è presente nell'archivio; in caso di errore, l'archivio resta invariato.|
| **Effetti collaterali** |Aggiornamento persistente del file locale di archivio (DF-15).|
| **Requisiti/Dati necessari** |DF-1, DF-2, DF-3, DF-4, DF-5, DF-6, DF-15, A-1, A-2 e A-3.|
| **Casi d'uso correlati** |**da collegare**|

#### IF-2.2 – *Modifica docente*

| Identificatore | Priorità | Fonte |
|---|---|---|
| IF-2.2 |MUST | Documentale: P.19|

| Campo | Descrizione |
|---|---|
| **Nome**|Modifica docente.|
| **Descrizione** |Il sistema permette all'utente la modifica dei docenti specificandone i dati aggiornati.|
| **Input** |Docente selezionato dall'archivio e nuovi valori per uno o più dei seguenti campi: e-mail istituzionale, nome e cognome.|
| **Output** |Il sistema restituisce un messaggio di conferma se la modifica del docente è avvenuta con successo, altrimenti restituisce un messaggio di errore con relativa specifica del vincolo violato.|
| **Elaborazione** |Verifica che tutti i campi obbligatori siano valorizzati (DF-2), che l'e-mail istituzionale non sia già presente in archivio (se non per il docente selezionato) in accordo con DF-3 (A-3), che il formato della e-mail sia corretto (DF-4), che i caratteri usati per nome e cognome rientrino tra quelli ammessi (DF-6) e che il dominio istituzionale coincida con quello configurato (DF-5). Se tutti i controlli hanno esito positivo, modifica il docente registrato nell'archivio.|
| **Precondizioni** |Il sistema è attivo, l'archivio dei docenti è caricato in memoria e il docente da modificare è stato precedentemente registrato nel sistema.|
| **Postcondizioni** |In caso di successo, il docente e le prenotazioni a lui associate vengono aggiornate nell'archivio; in caso di errore, l'archivio resta invariato.|
| **Effetti collaterali** |Aggiornamento persistente del file locale di archivio (DF-15) e modifica delle prenotazioni associate al docente.|
| **Requisiti/Dati necessari** |DF-1, DF-2, DF-3, DF-4, DF-5, DF-6, DF-15, A-1, A-2 e A-3.|
| **Casi d'uso correlati** |**da collegare**|

#### IF-2.3 – *Cancellazione docente*

| Identificatore |  Priorità | Fonte |
|---|---|---|
| IF-2.3 |MUST | Documentale: P.19|

| Campo | Descrizione |
|---|---|
| **Nome**|Cancellazione docente.|
| **Descrizione** |Il sistema permette all'utente la cancellazione di un docente dall'archivio, a condizione che non vi siano prenotazioni future (o in corso) associate.|
| **Input** | Docente da cancellare (identificato univocamente dalla sua e-mail).|
| **Output** |Il sistema restituisce un messaggio di conferma se la cancellazione del docente è avvenuta con successo, altrimenti restituisce un messaggio di errore con relativa specifica del vincolo violato.|
| **Elaborazione** |Verifica che il docente non sia associato a prenotazioni future o in corso (DF-13) e, nel caso favorevole, procede con la cancellazione dei dati all'interno dell'archivio.|
| **Precondizioni** |Il sistema è attivo, l'archivio dei docenti è caricato in memoria e il docente da cancellare è stato precedentemente registrato nell'archivio.|
| **Postcondizioni** |In caso di successo, il docente viene cancellato dall'archivio e vengono rimosse anche le prenotazioni (che per la A-5 devono essere già tutte passate) associate **Da aggiungere riferimento**; in caso di errore, l'archivio resta invariato|
| **Effetti collaterali** |Aggiornamento persistente del file locale di archivio (DF-15) e rimozione delle prenotazioni associate al docente.|
| **Requisiti/Dati necessari** |DF-1, DF-3, DF-5, DF-13, DF-15, e A-5.|
| **Casi d'uso correlati** |**da collegare**|

#### IF-2.4 – *Visualizzazione lista docenti*

| Identificatore  | Priorità | Fonte |
|---|---|---|
| IF-2.4  |MUST | Documentale: P.19|

| Campo | Descrizione |
|---|---|
| **Nome**|Visualizzazione lista docenti.|
| **Descrizione** |Il sistema permette all'utente la visualizzazione ordinata per cognome o per nome dell'elenco completo dei docenti  registrati in archivio.|
| **Input** |Richiesta di visualizzazione dell'elenco dei docenti e criterio di ordinamento.|
| **Output** |Viene mostrata in sola lettura la lista dei docenti presenti in archivio. Se non ce ne sono, il sistema mostra un messaggio che indica l'assenza di docenti registrati.|
| **Elaborazione** |Il sistema accede all'archivio, legge i docenti ivi memorizzati (DF-1) e li presenta all'utente secondo l'ordinamento stabilito in input.|
| **Precondizioni** |Il sistema è attivo e l'archivio dei docenti (DF-15) è caricato in memoria.|
| **Postcondizioni** |L'archivio resta invariato.|
| **Effetti collaterali** |Nessuno.|
| **Requisiti/Dati necessari** |DF-1, DF-15|
| **Casi d'uso correlati** |**da collegare**|

#### IF-2.5 – *Ricerca docente*

| Identificatore | Priorità | Fonte |
|---|---|---|
| IF-2.5  |MUST | Documentale: P.19

| Campo | Descrizione |
|---|---|
| **Nome**|Ricerca docente.|
| **Descrizione** |Il sistema permette all'utente di cercare uno o più docenti in base a un parametro scelto tra:<br>&bull; Cognome<br>&bull; Codice identificativo (e-mail istituzionale)|
| **Input** |Criterio di ricerca e valore per il quale cercare delle corrispondenze nell'archivio dei docenti.|
| **Output** |Elenco dei docenti che verificano la corrispondenza secondo il criterio specificato. Se l'elenco è vuoto viene mostrato un messaggio che attesti l'esito nullo della ricerca.|
| **Elaborazione** |Il sistema confronta il valore inserito con i docenti presenti in archivio (DF-1) e seleziona quelli per cui:<br>&bull; Il cognome coincide col valore inserito (in accordo con A-2);<br>&bull; Il codice identificativo (e-mail) corrisponde al valore inserito (in accordo con A-2).|
| **Precondizioni** |Il sistema è attivo e l'archivio dei docenti è caricato in memoria.|
| **Postcondizioni** |L'archivio resta invariato.|
| **Effetti collaterali** |L'elenco dei docenti filtrato dal criterio di ricerca e dal valore da cercare è visibile a schermo in sola lettura.|
| **Requisiti/Dati necessari** |DF-1, DF-15|
| **Casi d'uso correlati** |**da collegare**|
---

#### IF-3.1 – *Ricerca aule disponibili*

| Identificatore  | Priorità | Fonte |
|---|---|---|
| IF-3.1 |MUST |

| Campo | Descrizione |
|---|---|
| **Nome**|Ricerca aule disponibili|
| **Descrizione** |Il sistema permette la ricerca delle aule diponibili, ovvero senza prenotazione in una specifica data e/o ora|
| **Input** |Data e/o ora in cui si vuole verificare la disponibilità dell'aula|
| **Output** |Lista delle aule diponibili in quella data e/o ora|
| **Elaborazione** |Il sistema prendendo in input la data e/o l'ora specificata (DF-16.1, DF-16.2), procede nel filtrare le aule contenute nell'archivio in chiaro (DF-16.3), mostrando a schermo le aule disponibili|
| **Precondizioni** |Il sistema è attivo e l'archivio delle aule è caricato in memoria|
| **Postcondizioni** |La lista delle aule filtrata, visibile a schermo per la sola visualizzazione|
| **Effetti collaterali** |Nessuno|
| **Requisiti/Dati necessari** |DF-7, DF-16.1, DF-16.2, DF-16.3|
| **Casi d'uso correlati** |**da collegare**|

#### IF-3.2 – *Inserimento prenotazione singola*

| Identificatore |  Priorità | Fonte |
|---|---|---|
| IF-3.2 |MUST |

| Campo | Descrizione |
|---|---|
| **Nome**|Inserimento prenotazione singola.|
| **Descrizione** |Il sistema permette all'operatore di dipartimento di registrare una singola prenotazione per una specifica fascia oraria.|
| **Input** |Dati aula, dati docente responsabile, tipo di attività, denominazione dell'attività, data di inizio, data di termine della ricorrenza, ora di inizio e ora di fine.|
| **Output** |Il sistema restituisce un messaggio di conferma se la prenotazione dell'aula è avvenuta con successo, altrimenti restituisce un messaggio di errore con relativa specifica del vincolo violato o dato in conflitto.|
| **Elaborazione** |Il sistema verifica che tutti i campi obbligatori siano valorizzati e nel formato previsto (DF-14), che l'ora di inizio preceda l'ora di fine, che l'aula risulti libera nella data e fascia oraria indicate e che il docente non abbia altre prenotazioni sovrapposte (due fasce con il solo estremo in comune non si considerano sovrapposte). Se tutti i controlli hanno esito positivo, aggiunge la prenotazione all'archivio.|
| **Precondizioni** |Il sistema è attivo, l'archivio è caricato in memoria e l'aula e il docente selezionati esistono in archivio.|
| **Postcondizioni** |In caso di successo, la prenotazione viene aggiunta nell'archivio; in caso di errore, l'archivio resta invariato.|
| **Effetti collaterali** |Aggiornamento persistente del file locale di archivio (DF-15)|
| **Requisiti/Dati necessari** |DF-14, DF-16.2, 16.3|
| **Casi d'uso correlati** |**da collegare**|
#### IF-3.3 – *Inserimento prenotazione ricorrente*

| Identificatore |  Priorità | Fonte |
|---|---|---|
| IF-3.3 |MUST |

| Campo | Descrizione |
|---|---|
| **Nome**|Inserimento prenotazione ricorrente.|
| **Descrizione** |Il sistema permette all'operatore di dipartimento di registrare una serie di prenotazioni con cadenza settimanale, a partire da una data di inizio fino a una data di termine inclusa.|
| **Input** |Dati aula, dati docente responsabile, tipo di attività, denominazione dell'attività, data di inizio, data di termine della ricorrenza, ora di inizio e ora di fine.|
| **Output** |Il sistema restituisce un messaggio di conferma se la prenotazione dell'aula è avvenuta con successo, altrimenti restituisce un messaggio di errore con relativa specifica del vincolo violato o dato in conflitto.|
| **Elaborazione** |Verifica la validità di tutti i campi obbligatori (DF-14), che l'ora di inizio preceda l'ora di fine e che la data di termine sia successiva alla data di inizio. Genera tutte le occorrenze settimanali fino alla data di termine inclusa e verifica per ciascuna occorrenza l'assenza di sovrapposizioni sia per l'aula sia per il docente (due fasce con il solo estremo in comune non si considerano sovrapposte). In base ad A-6, registra l'intera serie collegando le occorrenze tra loro solo se tutte le date risultano libere; in presenza anche di un solo conflitto, rifiuta l'intera operazione.|
| **Precondizioni** |Il sistema è attivo, l'archivio è caricato in memoria e l'aula e il docente selezionati esistono in archivio.|
| **Postcondizioni** |In caso di successo, la prenotazione viene aggiunta nell'archivio; in caso di errore, l'archivio resta invariato.|
| **Effetti collaterali** |Aggiornamento persistente del file locale di archivio (DF-15)|
| **Requisiti/Dati necessari** |DF-1, DF-7, DF-14, DF-15, A-6.|
| **Casi d'uso correlati** |**da collegare**|
#### IF-4.1 – *Visualizzazione prenotazioni*

| Identificatore |  Priorità | Fonte |
|---|---|---|
| IF-4.1 |MUST |

| Campo | Descrizione |
|---|---|
| **Nome**|Visualizzazione prenotazioni.|
| **Descrizione** ||
| **Input** ||
| **Output** ||
| **Elaborazione** ||
| **Precondizioni** ||
| **Postcondizioni** ||
| **Effetti collaterali** ||
| **Requisiti/Dati necessari** |.|
| **Casi d'uso correlati** |**da collegare**|
#### IF-4.2 – *Ricerca prenotazioni*

| Identificatore |  Priorità | Fonte |
|---|---|---|
| IF-4.2  |MUST |

| Campo | Descrizione |
|---|---|
| **Nome**|Ricerca prenotazioni.|
| **Descrizione** ||
| **Input** ||
| **Output** ||
| **Elaborazione** ||
| **Precondizioni** ||
| **Postcondizioni** ||
| **Effetti collaterali** ||
| **Requisiti/Dati necessari** |.|
| **Casi d'uso correlati** |**da collegare**|

#### IF-4.3 – *Cancellazione prenotazione singola*

| Identificatore |  Priorità | Fonte |
|---|---|---|
| IF-4.3 |MUST |

| Campo | Descrizione |
|---|---|
| **Nome**|Cancellazione prenotazione singola.|
| **Descrizione** |Il sistema permette all'operatore di dipartimento di cancellare dall'archivio una singola prenotazione (oppure una singola occorrenza di una serie ricorrente).|
| **Input** |Prenotazione selezionata dall'archivio.|
| **Output** |Il sistema restituisce un messaggio di conferma se la cancellazione è avvenuta con successo; altrimenti restituisce un messaggio di errore specificando la causa (prenotazione non presente o errore di salvataggio).|
| **Elaborazione** |Verifica che la prenotazione selezionata esista in archivio e la rimuove. Se la prenotazione fa parte di una serie ricorrente, elimina esclusivamente l'occorrenza indicata lasciando invariate tutte le altre.|
| **Precondizioni** |Il sistema è attivo, l'archivio è caricato in memoria e la prenotazione selezionata è presente in archivio.|
| **Postcondizioni** |In caso di successo, la prenotazione non è più presente nell'archivio e sia l'aula sia il docente tornano disponibili nella data e fascia oraria liberate; in caso di errore, l'archivio resta invariato.|
| **Effetti collaterali** |Aggiornamento persistente del file locale di archivio (DF-15).|
| **Requisiti/Dati necessari** |**da collegare**|
| **Casi d'uso correlati** |**da collegare**|

#### IF-4.4 – *Cancellazione prenotazione ricorrente*

| Identificatore |  Priorità | Fonte |
|---|---|---|
| IF-4.4 |MUST |

| Campo | Descrizione |
|---|---|
| **Nome**|Cancellazione prenotazioni ricorrente.|
| **Descrizione** |Il sistema permette all'operatore di dipartimento di cancellare tutte le occorrenze future di una serie di prenotazioni ricorrenti a partire dalla data corrente.|
| **Input** |Serie ricorrente (o una sua occorrenza) selezionata dall'archivio.|
| **Output** |Il sistema restituisce un messaggio di conferma se la cancellazione è avvenuta con successo; altrimenti restituisce un messaggio di errore specificando la causa (nessuna occorrenza futura presente o errore di salvataggio).|
| **Elaborazione** |Individua tutte le occorrenze appartenenti alla serie ricorrente con data uguale o successiva alla data corrente e le rimuove dall'archivio, mantenendo invariate eventuali occorrenze passate.|
| **Precondizioni** | Il sistema è attivo, l'archivio è caricato in memoria e la serie ricorrente selezionata presenta almeno un'occorrenza con data uguale o successiva a quella corrente. |
| **Postcondizioni** | In caso di successo, tutte le occorrenze future della serie non sono più presenti nell'archivio e sia l'aula sia il docente tornano disponibili nelle relative date e fasce orarie; in caso di errore, l'archivio resta invariato. |
| **Effetti collaterali** |Aggiornamento persistente del file locale di archivio (DF-15).|
| **Requisiti/Dati necessari** |**da collegare**|
| **Casi d'uso correlati** |**da collegare**|


---


#### IF-4.x – *Configurazione del periodo delle attività accademiche*

| Identificatore | Priorità | Fonte |
|---|---|---|
| IF-4.3 | MUST | Intervista |

| Campo | Descrizione |
|---|---|
| **Nome** | Configurazione del periodo delle attività accademiche |
| **Descrizione** | Il sistema deve permettere all'utente di definire e modificare la data di inizio e la data di fine delle attività accademiche (necessarie ad *IF-4.2* per validare i dati ricevuti in input)|
| **Input** | Data di inizio delle attività accademiche<br>Data di fine delle attività accademiche |
| **Output** | In caso di successo, un messaggio di conferma; in caso di fallimento, un messaggio con la causa: <br>&bull; Formato errato<br>&bull; Data di inizio successiva a quella di fine<br>&bull; Prenotazioni esistenti fuori dal nuovo periodo<br>&bull; Errore di salvataggio |
| **Elaborazione** | a. Le due date devono essere in accordo al formato descritto in *DF-16.6*<br>b. La data di inizio deve precedere (o coincidere con) quella di fine<br>c. Nessuna prenotazione esistente (almeno che non sia già passata) deve cadere fuori dal nuovo periodo<br>d. Salvataggio delle date in modo persistente (come da *DF-16.7*) |
| **Precondizioni** | Nessuna |
| **Postcondizioni** | In caso di successo, per le successive validazioni delle date verranno usate quelle aggiornate; in caso di fallimento, il periodo memorizzato rimarrà invariato |
| **Effetti collaterali** | Nessuno |
| **Requisiti/Dati necessari** | DF-16.1, DF-16.2, DF-16.4, DF-16.5, DF-16.6, DF-16.7, UI-6|
| **Casi d'uso correlati** | Nessuno |

#### IF-4.5 – *Modifica prenotazione*

| Identificatore | Priorità | Fonte |
|---|---|---|
| IF-4.4 | SHOULD| Intervista |

| Campo | Descrizione |
|---|---|
| **Nome** | Modifica prenotazione. |
| **Descrizione** | Il sistema permette all'operatore di dipartimento di modificare i dati di una prenotazione già registrata (tipo di attività, denominazione, data, fascia oraria e, se ricorrente, data di termine), mantenendo invariati aula, docente responsabile e natura della prenotazione (singola o ricorrente). Per le prenotazioni ricorrenti la modifica si applica esclusivamente alle occorrenze con data uguale o successiva a quella corrente. |
| **Input** | Prenotazione selezionata dall'archivio e nuovi valori per tipo di attività, denominazione, data (o data di inizio per serie ricorrenti non ancora iniziate), ora di inizio, ora di fine ed eventuale data di termine. |
| **Output** | Il sistema restituisce un messaggio di conferma se la modifica è avvenuta con successo; altrimenti restituisce un messaggio di errore specificando il vincolo violato (campo mancante o formato errato, intervallo orario non valido, sovrapposizione con altre prenotazioni o errore di salvataggio). |
| **Elaborazione** | Verifica la validità dei nuovi dati (DF-14), che l'ora di inizio preceda quella di fine e l'assenza di sovrapposizioni per aula e docente escludendo dal controllo la prenotazione originale (e, se ricorrente, le sue occorrenze future oggetto di modifica). In caso di serie ricorrente applica il criterio atomico (A-6). Se tutti i controlli hanno esito positivo, aggiorna la prenotazione in archivio. |
| **Precondizioni** | Il sistema è attivo, l'archivio è caricato in memoria e la prenotazione selezionata esiste in archivio con data uguale o successiva a quella corrente (o, se ricorrente, ha almeno un'occorrenza futura). |
| **Postcondizioni** | In caso di successo, la prenotazione (o le sue occorrenze future) è aggiornata nell'archivio; in caso di errore, l'archivio resta invariato. |
| **Effetti collaterali** | Aggiornamento persistente del file locale di archivio (DF-15). |
| **Requisiti/Dati necessari** | DF-14, DF-15, A-6. |
| **Casi d'uso correlati** | **da collegare** |



### 2.3 Requisiti relativi ai dati e ai formati (DF)

| Codice | Requisito | Categoria | Priorità | Descrizione | Fonte |
|---|---|---|---|---|---|
| DF-1 | Dati del docente | Dati – Docente | MUST | Per ogni docente il sistema memorizza: e-mail istituzionale, nome e cognome. | Traccia, slide 17 |
| DF-2 | Obbligatorietà dei dati del docente | Dati – Docente | MUST | Il sistema non registra un docente se e-mail, nome o cognome sono vuoti o composti solo da spazi. | Traccia, slide 17 |
| DF-3 | Unicità dell'e-mail del docente | Dati – Docente | MUST | Non possono esistere due docenti con la stessa e-mail istituzionale (confronto secondo A-3). Un inserimento o una modifica che violi il vincolo viene rifiutato e l'archivio resta invariato. | Traccia, slide 17; A-3 |
| DF-4 | Formato dell'e-mail | Dati – Docente | MUST | L'e-mail ha la forma `parte-locale@dominio`: contiene esattamente un carattere `@`, parte locale e dominio non vuoti, nessuno spazio interno e almeno un punto nel dominio. | Traccia, slide 17 |
| DF-5 | Dominio istituzionale dell'e-mail | Dati – Docente | SHOULD | Il dominio dell'e-mail coincide con il dominio istituzionale configurato (es. `unisa.it`). | A-1 |
| DF-6 | Caratteri ammessi in nome e cognome | Dati – Docente | SHOULD | Nome e cognome ammettono lettere accentate, apostrofi, spazi e trattini (es. «D'Amico», «De Luca», «Nicolò»). | Analisi (slide 17) |
| DF-7 | Dati dell'aula | Dati – Aula | MUST | Per ogni aula il sistema memorizza: codice identificativo, nome, edificio, piano e capienza. | Traccia, slide 17 |
| DF-8 | Obbligatorietà dei dati dell'aula | Dati – Aula | MUST | Il sistema non registra un'aula se codice, nome o edificio sono vuoti o composti solo da spazi, oppure se piano o capienza non sono valorizzati. | Traccia, slide 17 |
| DF-9 | Unicità del codice aula | Dati – Aula | MUST | Non possono esistere due aule con lo stesso codice identificativo (confronto secondo A-3). Un inserimento o una modifica che violi il vincolo viene rifiutato e l'archivio resta invariato. | Traccia, slide 17; A-3 |
| DF-10 | Valori ammessi per la capienza | Dati – Aula | MUST | La capienza è un numero intero maggiore o uguale a 1. | Traccia, slide 17 |
| DF-11 | Valori ammessi per il piano | Dati – Aula | SHOULD | Il piano è un numero intero; 0 indica il piano terra e i valori negativi i piani interrati. | Analisi (slide 17) |
| DF-12 | Associazione stabile alle prenotazioni | Dati – Integrità | SHOULD | La modifica dei dati di un docente o di un'aula, inclusi e-mail e codice (A-4), non altera le prenotazioni associate, che restano riferite allo stesso docente o alla stessa aula. | Analisi (slide 17–18); A-4 |
| DF-13 | Cancellazione con prenotazioni associate | Dati – Integrità | SHOULD | Il sistema non consente di cancellare un docente o un'aula a cui è associata almeno una prenotazione e segnala all'operatore il motivo del rifiuto. | Analisi (slide 17–18) |
| DF-14 | Dati della prenotazione | Dati – Prenotazione | MUST | Per ogni prenotazione il sistema memorizza: aula prenotata, docente responsabile, tipo di attività, denominazione attività, data, ora di inizio, ora di fine ed eventuale ricorrenza con relativa data termine. | Traccia, slide 18 |
| DF-15 | Formato e persistenza dell'archivio | Formati | MUST | Il sistema salva in modo persistente l'intero archivio (aule, docenti e prenotazioni) su file locale. | Traccia, slide 20 |
| DF-16.1 | Dati di una prenotazione | Data & Format| MUST | Il sistema deve memorizzare, in merito ad una prenotazione: l'aula richiesta, il docente richiedente, il tipo di attività da svolgere, la denominazione dell'attività, la data e l'ora di inizio e fine attività, l'eventuale periodicità settimanale della stessa e, nel caso di prenotazione con ricorrenza settimanale, la data di termine della ricorrenza. Ogni prenotazione ha un'identificativo automaticamente assegnato dal sistema e non modificabile dall'utente|Documentale: P.18|
| DF-16.2| Persistenza dei dati di una prenotazione| Data & Format| MUST| Il sistema deve memorizzare i dati di una prenotazione in un file allocato nella memoria secondaria| Documentale: P.18|
| DF-16.3| Livello di protezione dei dati della prenotazione| Data & Format| SHOULD| Il sistema dovrebbe salvare i dati di una prenotazione in chiaro, senza applicare ad essi alcuna cifratura| Intervista|
| DF-16.4| Dati circa le norme generali dell'accademia| Data & Format| MUST| Il sistema deve disporre dei dati di inizio e fine attività accademiche| Intervista|
|DF-16.5| Formati dei dati della prenotazione | Data & Format| MUST| Aula: in accordo con la *DF-7*, *DF-8*, *DF-9*, *DF-10*, *DF-11*<br> Docente: in accordo con *DF-1*, *DF-4* e *DF-6*<br> Tipo di attività: *lezione*, *esame*, *seminario*,*altro*<br> Denominazione attività: *testo non vuoto*<br> Data: *gg/mm/aaaa*<br> Ora: *hh:mm (formato a 24 ore)*<br>| Intervista|
|DF-16.6| Formato delle norme generali dell'accademia | Data & Format| MUST| Le date delle attività accademiche devono essere espresse nel seguente formato: Data: *gg/mm/aaaa*| Intervista|
|DF-16.7| Persistenza dei dati circa le norme generali dell'accademia| Data & Format| MUST| Il sistema deve memorizzare i dati circa le norme generali dell'accademia (vedesi *DF-16.4*) in un file allocato nella memoria secondaria|Intervista|

### 2.4 Requisiti dell’interfaccia utente (UI)

| Codice | Requisito | Categoria | Priorità | Descrizione | Fonte |
|---|---|---|---|---|---|
| UI-1 | Modulo di inserimento di una prenotazione| User Interface| MUST | La GUI deve fornire all'utente un modulo per l'inserimento di una prenotazione (*IF-4.1*). Essa deve permettere:<br>&bull; La scelta del docente, dell'aula e del tipo di attività da un elenco di voci provenienti da quelle precedentemente immesse nel sistema<br>&bull; Dei campi di testo per la specifica del nome dell'attività <br>&bull; Delle aree per la selezione della data di inizio occupazione e della fascia oraria interessata<br>&bull; Una checkbox per definire la periodicità della prenotazione. Se la checkbox è selezionata è possibile indicare la data di termine per le attività; altrimenti il campo non è modificabile| Documentale: P.18 |
| UI-2 | Presentazione degli esiti delle operazioni| User Interface| MUST | La GUI deve presentare all'utente dei messaggi circa l'esito dell'operazione che è stata completata | Intervista |
| UI-3| Riepilogo delle prenotazioni | User Interface | MUST | Il sistema deve disporre di una schermata nella quale sono rappresentate tutte le prenotazioni registrate| Intervista |
| UI-4| Modifica delle prenotazioni | User Interface | SHOULD | Il sistema deve disporre di una schermata nella quale sia possibile modificare i campi di una prenotazione in accordo con *IF-4.4*| Intervista |
| UI-5| Cancellazione delle prenotazioni | User Interface | MUST | Il sistema deve disporre di una schermata nella quale sia possibile cancellare una prenotazione singola o, per una ricorrente, una sua occorrenza o tutte quelle future a partire dalla data corrente in accordo con *IF-4.5*| Documentale: P.20 |
| UI-6 | Modulo di inserimento dei dati circa le norme generali dell'accademia| User Interface| MUST | La GUI deve fornire all'utente un modulo per inserire nel sistema le informazioni circa le norme generali dell'accademia. In particolar modo, deve fornire un'area per la selezione delle date di inizio e fine attività accademiche.| Intervista |

### 2.5 Interfacce con altri sistemi (IS)

| Codice | Requisito | Categoria | Priorità | Descrizione | Fonte |
|---|---|---|---|---|---|
| IS-1 | | | | | |

---

## 3. Requisiti non funzionali e vincoli

[↩ Torna al sommario](#sommario-rapido)

I requisiti FC qualificano il funzionamento del sistema o il progetto nel suo complesso. Sono formulati con criteri di verifica espliciti quando le informazioni raccolte lo consentono.

| Codice | Categoria | Priorità | Requisito / vincolo | Fonte | Criterio di verifica |
|---|---|---|---|---|---|
| FC-1 |Interfaccia grafica | MUST | Il sistema deve fornire all'utente un'interfaccia grafica attraverso la quale eseguire tutte le funzionalità IF che richiedono la sua interazione | Documentale: P.18 | Ogni IF è eseguibile attraverso l'interfaccia grafica|
| FC-2 | Non sovrapposizione aula | MUST | Un'aula non può essere occupata contemporaneamente da più prenotazioni: per la stessa aula e la stessa data, le fasce orarie di due prenotazioni (o occorrenze di una serie) non possono intersecarsi; due fasce con il solo estremo in comune, di cui un estremo è di termine e l'altro di inizio, non sono sovrapposte. Un inserimento o una modifica che violerebbe il vincolo viene rifiutato per intero e l'archivio resta invariato. | Traccia, slide 20 | Test automatici (JUnit) con esito atteso:<br>&bull; stessa aula, stessa data, fascia sovrapposta (anche con docente diverso) → rifiutata;<br>&bull; stessa aula, fasce adiacenti (10:00–12:00 e 12:00–14:00) → accettata;<br>&bull; serie ricorrente con una sola occorrenza in conflitto sull'aula → rifiutata per intero, archivio invariato;<br>&bull; modifica di una prenotazione che mantiene la propria fascia → accettata. |
| FC-3 | Non sovrapposizione docenti | MUST | Un docente non può essere responsabile contemporaneamente di più prenotazioni: per lo stesso docente e la stessa data, le fasce orarie di due prenotazioni (o occorrenze di una serie) non possono intersecarsi, anche se in aule diverse; due fasce con il solo estremo in comune , di cui un estremo è di termine e l'altro di inizio, non sono sovrapposte. Un inserimento o una modifica che violerebbe il vincolo viene rifiutato per intero e l'archivio resta invariato. | Traccia, slide 20 | Test automatici (JUnit) con esito atteso:<br>&bull; stesso docente, stessa data, aula diversa, fascia sovrapposta → rifiutata;<br>&bull; stesso docente, fasce adiacenti in aule diverse → accettata;<br>&bull; serie ricorrente con una sola occorrenza in conflitto sul docente → rifiutata per intero, archivio invariato;<br>&bull; modifica di una prenotazione che mantiene la propria fascia → accettata. |
---

## 4. Casi d’uso — descrizione testuale

[↩ Torna al sommario](#sommario-rapido)

### 4.1 Diagramma dei casi d'uso

![Diagramma dei casi d'uso](img/casi_uso_prenotazione_aule.svg)

*Figura 4.1 – Diagramma dei casi d'uso complessivo (UniSpace)*

<details>
<summary><b>▶ Clicca qui per visualizzare / nascondere il codice sorgente PlantUML (.puml)</b></summary>

```plantuml
@startuml casi_uso_prenotazione_aule
' Diagramma dei casi d'uso - UniSpace, Sistema di Prenotazione Aule (versione definitiva)
' Allineato al Documento di Specifica dei Requisiti (Gruppo 4).
' Applicazione standalone su PC condiviso; unici attori umani: i segretari.
' Scelte del gruppo: ruolo Amministratore (con login) e notifica e-mail (IS-1).

title Diagramma dei casi d'uso - UniSpace (Gruppo 4)
left to right direction
skinparam shadowing false
skinparam defaultFontName Arial
skinparam actorStyle awesome
skinparam packageStyle rectangle
skinparam usecase {
  BackgroundColor #FFFFFF
  BorderColor #3B5998
  ArrowColor #333333
}
skinparam rectangle {
  BorderColor #555555
}
skinparam ArrowFontSize 11

actor "Segretario" as SEG
actor "Segretario\nAmministratore" as ADM
actor "Mail Server" as MAIL <<sistema>>

' Specializzazione: freccia verso l'elemento piu' generale
SEG <|-- ADM

rectangle "UniSpace - Sistema Prenotazione Aule" {

  usecase "UC-01 Accedi al sistema" as UC01

  package "Amministrazione (solo Segretario Amministratore)" {
    package "Anagrafica aule" {
      usecase "UC-03 Inserisci aula" as UC03
      usecase "UC-04 Modifica aula" as UC04
      usecase "UC-05 Cancella aula" as UC05
    }
    usecase "UC-13 Verifica prenotazioni\ncollegate" as UC13
    package "Anagrafica docenti" {
      usecase "UC-10 Cancella docente" as UC10
      usecase "UC-09 Modifica docente" as UC09
      usecase "UC-08 Inserisci docente" as UC08
    }
    package "Configurazione" {
      usecase "UC-02 Gestisci account\nsegretari" as UC02
      usecase "UC-24 Configura periodo\nattivita' accademiche" as UC24
    }
  }

  package "Gestione Prenotazioni" {
    usecase "UC-14 Cerca aule disponibili\n(data e fascia oraria)" as UC14
    usecase "UC-15 Inserisci prenotazione" as UC15
    usecase "UC-16 Definisci ricorrenza\nsettimanale" as UC16
    usecase "UC-20 Modifica prenotazione" as UC20
    usecase "UC-17 Verifica sovrapposizioni\n(aula e docente)" as UC17
    usecase "UC-18 Visualizza prenotazioni\n(ordinate per data e ora)" as UC18
    usecase "UC-19 Cerca prenotazioni\n(per aula o docente)" as UC19
    usecase "UC-21 Cancella prenotazione" as UC21
    usecase "UC-22 Cancella prenotazioni\nfuture della serie" as UC22
    usecase "UC-23 Notifica docente\nvia e-mail" as UC23
  }

  package "Consultazione Anagrafiche" {
    usecase "UC-06 Visualizza lista aule" as UC06
    usecase "UC-07 Cerca aula\n(nome, codice, capienza min.)" as UC07
    usecase "UC-11 Visualizza lista docenti\n(ordinata per cognome e nome)" as UC11
    usecase "UC-12 Cerca docente\n(cognome o e-mail)" as UC12
  }
}

' --- Segretario (ereditato anche dall'Amministratore) ---
SEG -- UC01
SEG -- UC14
SEG -- UC15
SEG -- UC20
SEG -- UC18
SEG -- UC19
SEG -- UC21
SEG -- UC06
SEG -- UC07
SEG -- UC11
SEG -- UC12

' --- Solo Segretario Amministratore ---
ADM -- UC02
ADM -- UC03
ADM -- UC04
ADM -- UC05
ADM -- UC08
ADM -- UC09
ADM -- UC10
ADM -- UC24

' --- include: sempre eseguito (freccia verso il caso incluso) ---
UC15 ..> UC17 : <<include>>
UC20 ..> UC17 : <<include>>
UC15 ..> UC23 : <<include>>
UC20 ..> UC23 : <<include>>
UC21 ..> UC23 : <<include>>
UC05 ..> UC13 : <<include>>
UC10 ..> UC13 : <<include>>

' --- extend: solo sotto condizione (freccia verso il caso esteso) ---
UC15 <.. UC16 : <<extend>>
UC21 <.. UC22 : <<extend>>

' --- Attore secondario ---
UC23 -- MAIL

@enduml

```

📁 **File sorgente:** [casi_uso_prenotazione_aule.puml](casi_uso_prenotazione_aule.puml)
</details>

*(Il codice relativo si trova nella cartella condivisa)*

### Descrizione del diagramma dei casi d’uso

Il diagramma (Figura 4.1) rappresenta le funzionalità che UniSpace offre ai suoi attori. I casi d'uso sono raggruppati in tre aree: *Gestione Prenotazioni*, *Consultazione Anagrafiche* e *Amministrazione*. Il caso d'uso `UC-01 Accedi al sistema` è separato dalle tre aree, perché l'autenticazione è una precondizione di tutti gli altri casi d'uso.

1. **Attori primari.**
   - Il **Segretario** si autentica (`UC-01`), consulta le anagrafiche di aule e docenti (`UC-06`, `UC-07`, `UC-11`, `UC-12`) e gestisce le prenotazioni: ricerca delle aule disponibili (`UC-14`), inserimento (`UC-15`), modifica (`UC-20`), visualizzazione (`UC-18`), ricerca (`UC-19`) e cancellazione (`UC-21`).
   - Il **Segretario Amministratore** è una specializzazione del Segretario. La relazione di specializzazione è rappresentata dalla freccia con punta a triangolo rivolta verso il Segretario, cioè verso l'attore più generale. L'Amministratore eredita quindi tutti i casi d'uso del Segretario senza che sia necessario ricollegarli. In più, ha accesso esclusivo a: gestione degli account dei segretari (`UC-02`), inserimento, modifica e cancellazione delle aule (`UC-03`, `UC-04`, `UC-05`) e dei docenti (`UC-08`, `UC-09`, `UC-10`), configurazione del periodo delle attività accademiche (`UC-24`).

2. **Attore secondario.** Il **Mail Server** («sistema») partecipa soltanto a `UC-23 Notifica docente via e-mail`, attraverso il quale il sistema invia al docente la ricevuta dell'operazione eseguita. Se l'invio fallisce, l'operazione sulla prenotazione resta valida e il segretario viene avvisato (IS-1).

3. **Relazioni «include».** Si usano quando il caso d'uso incluso viene eseguito *sempre* come passo del caso d'uso che lo include; la freccia è rivolta verso il caso d'uso incluso.
   - `UC-15 Inserisci prenotazione` e `UC-20 Modifica prenotazione` includono `UC-17 Verifica sovrapposizioni`, che controlla che né l'aula né il docente siano già impegnati nella stessa fascia oraria. Per una prenotazione ricorrente il controllo riguarda ogni occorrenza della serie (A-6). Nella modifica, la prenotazione originale è esclusa dal controllo.
   - `UC-15`, `UC-20` e `UC-21 Cancella prenotazione` includono `UC-23 Notifica docente via e-mail`, così la ricevuta del docente resta sempre coerente con l'archivio.
   - `UC-05 Cancella aula` e `UC-10 Cancella docente` includono `UC-13 Verifica prenotazioni collegate`: la cancellazione viene rifiutata se all'aula o al docente è associata almeno una prenotazione (A-5, DF-13).

4. **Relazioni «extend».** Si usano quando il caso d'uso che estende viene eseguito *solo al verificarsi di una condizione*; la freccia è rivolta verso il caso d'uso esteso.
   - `UC-16 Definisci ricorrenza settimanale` estende `UC-15 Inserisci prenotazione` quando il segretario sceglie di ripetere l'attività ogni settimana fino a una data di termine.
   - `UC-22 Cancella prenotazioni future della serie` estende `UC-21 Cancella prenotazione` quando la prenotazione selezionata fa parte di una serie ricorrente e il segretario sceglie di eliminare tutte le occorrenze dalla data corrente in poi. Le occorrenze passate restano invariate. Poiché `UC-22` estende `UC-21`, anche in questo caso il docente riceve la notifica tramite `UC-23`.



### UC-01 – Accedi al sistema

| Campo | Descrizione |
|---|---|
| **Attori partecipanti** | Segretario, Segretario Amministratore |
| **Precondizioni** | L'applicazione è avviata ed è visibile la finestra di accesso. |
| **Postcondizioni** | L'utente è autenticato con il profilo e i privilegi operativi associati al proprio ruolo. |
| **Flusso normale** | 1. L'utente inserisce il proprio username e la password.<br>2. L'utente seleziona il pulsante di conferma accesso.<br>3. Il sistema verifica la correttezza delle credenziali.<br>4. Il sistema apre la schermata principale dell'applicazione abilitando le voci di menu appropriate per il ruolo. |
| **Flussi alternativi** | **3a. Credenziali errate o account disattivato:**<br>1. Il sistema segnala l'errore con un messaggio a video.<br>2. L'utente può reinserire i dati corretti o annullare l'operazione. |
| **Requisiti correlati** | IF-0.1, A-5 |

---

### UC-03 – Inserisci aula

| Campo | Descrizione |
|---|---|
| **Attori partecipanti** | Segretario Amministratore |
| **Precondizioni** | L'utente è autenticato come Amministratore e si trova nella sezione "Gestione Aule". |
| **Postcondizioni** | La nuova aula è registrata nell'archivio e salvata in modo persistente su file locale. |
| **Flusso normale** | 1. L'amministratore seleziona il comando "+ Nuova Aula".<br>2. L'utente compila i campi: codice identificativo, nome, edificio, piano e capienza.<br>3. L'utente conferma il salvataggio.<br>4. Il sistema valida i dati (formati, campi obbligatori e unicità del codice identificativo).<br>5. Il sistema aggiunge l'aula all'archivio, aggiorna il file su disco e mostra un messaggio di conferma. |
| **Flussi alternativi** | **4a. Codice identificativo aula già esistente:**<br>1. Il sistema rifiuta l'inserimento segnalando la violazione dell'unicità.<br>2. L'archivio resta invariato e l'utente può correggere il codice.<br>**4b. Dati incompleti o non validi (capienza < 1, campi vuoti):**<br>1. Il sistema evidenzia i campi non conformi e non procede con il salvataggio. |
| **Requisiti correlati** | DF-1, DF-4 |

---

### UC-15 – Inserisci prenotazione

| Campo | Descrizione |
|---|---|
| **Attori partecipanti** | Segretario (o Segretario Amministratore), Mail Server («sistema») |
| **Precondizioni** | L'utente è autenticato. L'aula e il docente selezionati sono registrati in archivio. |
| **Postcondizioni** | La prenotazione è salvata in archivio e su file. Viene inviata la ricevuta al Mail Server. |
| **Flusso normale** | 1. Il segretario seleziona "+ Nuova Prenotazione".<br>2. L'utente sceglie l'aula, il docente, la tipologia di attività, la data e la fascia oraria (ora inizio e ora fine).<br>3. L'utente conferma l'inserimento.<br>4. Il sistema esegue `UC-17 Verifica sovrapposizioni` verificando che né l'aula né il docente siano già impegnati nella fascia oraria.<br>5. Il sistema memorizza la prenotazione nell'archivio e salva su file locale.<br>6. Il sistema include `UC-23 Notifica docente via e-mail` inoltrando la ricevuta al Mail Server.<br>7. Il sistema notifica l'avvenuto inserimento all'operatore con un messaggio a video. |
| **Flussi alternativi** | **4a. Sovrapposizione rilevata (aula occupata o docente impegnato):**<br>1. Il sistema segnala il conflitto indicando la prenotazione già esistente.<br>2. L'inserimento viene bloccato e l'archivio rimane invariato.<br>**5a. Estensione ricorrenza settimanale:**<br>1. Si attiva `UC-16 Definisci ricorrenza settimanale` e il controllo di sovrapposizione viene applicato a tutte le date della serie fino alla data di termine. |
| **Requisiti correlati** | DF-3, DF-4, UC-16, UC-17, UC-23, IS-1 |

## 5. Tracciabilità

[↩ Torna al sommario](#sommario-rapido)

La matrice collega i requisiti ai casi d’uso. Le colonne relative a package/classi/metodi e casi di test restano volutamente vuote in questa fase e dovranno essere compilate durante progettazione, implementazione e test.

| Requisito | Casi d’uso / ambito | Package / Classi / Metodi | Casi di test | Fonte |
|---|---|---|---|---|
| DF-1 | Inserisci docente, Modifica docente, Visualizza docenti | | | Traccia, slide 17 |
| DF-2 | Inserisci docente, Modifica docente | | | Traccia, slide 17 |
| DF-3 | Inserisci docente, Modifica docente | | | Traccia, slide 17; A-3 |
| DF-4 | Inserisci docente, Modifica docente | | | Traccia, slide 17 |
| DF-5 | Inserisci docente, Modifica docente | | | A-2 |
| DF-6 | Inserisci docente, Modifica docente | | | Analisi (slide 17) |
| DF-7 | Inserisci aula, Modifica aula, Visualizza aule | | | Traccia, slide 17 |
| DF-8 | Inserisci aula, Modifica aula | | | Traccia, slide 17 |
| DF-9 | Inserisci aula, Modifica aula | | | Traccia, slide 17; A-3 |
| DF-10 | Inserisci aula, Modifica aula, Cerca aula | | | Traccia, slide 17 |
| DF-11 | Inserisci aula, Modifica aula | | | Analisi (slide 17) |
| DF-12 | Modifica docente, Modifica aula | | | Analisi (slide 17–18); A-5 |
| DF-13 | Cancella docente, Cancella aula | | | Analisi (slide 17–18) |
| DF-14 | Inserisci prenotazione, Visualizza prenotazioni | | | Traccia, slide 18 |
| DF-15 | Salvataggio e caricamento archivio | | | Traccia, slide 20 |

---

## Appendice A – Mock-up dell’interfaccia utente

[↩ Torna al sommario](#sommario-rapido)

La seguente tabella elenca le schermate previste per l'interfaccia grafica dell'applicazione UniSpace. I mock-up sono realizzati con **JavaFX Scene Builder** garantendo la compatibilità con il target Java 8.
| Schermata | Descrizione | File FXML (Scene Builder) |
|---|---|---|
| **01 – Dashboard Home** | Panoramica del sistema, contatori di riepilogo delle attività odierne, orario giornaliero e barra di monitoraggio utilizzo aule. | [`01_home.fxml`](../../prenotazioniSw/src/main/resources/01_home.fxml) |
| **02 – Prenotazioni e Disponibilità** | Visualizzazione dell'elenco prenotazioni ordinate per data e ora, filtri di ricerca disponibilità aule e categorizzazione colorata delle attività. | [`02_prenotazioni.fxml`](../../prenotazioniSw/src/main/resources/02_prenotazioni.fxml)|
| **03 – Nuova Prenotazione** | Modulo per l'inserimento di prenotazioni singole o ricorrenti settimanali, con selezione di aula e docente e controllo sovrapposizioni. | [`03_nuova_prenotazione.fxml`](../../prenotazioniSw/src/main/resources/03_nuova_prenotazione.fxml) |
| **04 – Gestione Aule** | Anagrafica e consultazione delle aule del dipartimento, con filtri per codice o capienza minima e pannello di modifica. | *In definizione* |
| **05 – Gestione Docenti** | Elenco docenti ordinato per cognome e nome, ricerca per e-mail istituzionale e pannello di inserimento/modifica anagrafica. | *In definizione* |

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
![Demo di Gestione Aule]()

*Figura A.4 – Gestione Aule: filtro per capienza minima, modifica di un'aula e inserimento di una nuova aula con codice univoco.*

### Figura A.5
![Demo di Gestione Docenti]()

*Figura A.5 – Gestione Docenti: ricerca, controllo di univocità dell'e-mail istituzionale, inserimento ed eliminazione di un docente.*


