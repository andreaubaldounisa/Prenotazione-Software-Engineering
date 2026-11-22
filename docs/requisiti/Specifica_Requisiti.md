# Documento di Specifica dei Requisiti

## Prenotazione aule

**Progetto di gruppo — Ingegneria del Software**

| | |
|---|---|
| **Data** | 30 novembre 2026 |
| **Gruppo** | 4 |
| **Stato** | Specifica consolidata dopo la lettura del documento|

*Base documentale: documentazione PDF di descrizione del progetto;
 Ingegneria del Software.*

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

| Prefisso | Categoria | Uso nel documento |
|---|---|---|
| BF | Business Flow (scenario) |Processi (composti da una sequenza di attività) che portano a un obiettivo dell’utente/azienda.|
| IF | Functional Requirements (requisiti funzionali) |Singole funzioni o azioni offerte dal sistema.|
| DF | Data & Format (dati e formati) |Dati acquisiti, memorizzati, elaborati o prodotti.|
| UI | User interface (interfaccia utente) |Dispositivi, usabilità e informazioni mostrate all’utente.|
| IS | Systems interfaces (interfacce con altri sistemi) |Integrazioni e scambi con sistemi esistenti/esterni.|
| FC | Non Functional Requirements (requisiti non funzionali)|Vincoli sui servizi offerti dal sistema: prestazioni, disponibilità, scadenze, capacità, etc.|

### Priorità

- **MUST**: requisito necessario; la sua assenza compromette l’utilizzabilità del sistema o un’esigenza essenziale espressa dal cliente.
- **SHOULD**: requisito importante ma rinviabile a successive iterazioni o versioni del sistema.
- **NICE TO HAVE**: requisito non necessario (e pertanto rinviabile a successive versione del sistema) ai fini dell'utilizzabilità del sistema ma che il cliente apprezzerebbe.

### Attori e stakeholder

| Attore / stakeholder | Tipo | Ruolo |
|---|---|---|
| Segretario | Attore primario | Utente della segreteria didattica che, dopo l'autenticazione, consulta aule e docenti e gestisce le prenotazioni. |
| Segretario Amministratore | Attore primario (specializzazione del Segretario) | Segretario con privilegi aggiuntivi: oltre alle funzioni del Segretario, gestisce le anagrafiche di aule e docenti (inserimento, modifica, cancellazione), il periodo delle attività accademiche e gli account dei segretari. |
| Mail Server | Attore secondario («sistema») | Sistema di posta elettronica esterno che recapita al docente la ricevuta di inserimento, modifica o cancellazione di una prenotazione. |
| Docente | Stakeholder (non attore) | Responsabile delle prenotazioni; non accede all'applicazione, ma riceve le ricevute via e-mail. |
| Dipartimento universitario | Stakeholder (committente) | Ente per cui il sistema è realizzato; i suoi spazi didattici, i suoi docenti e le sua aule costituiscono l'archivio gestito. |

### Ambito, glossario e assunzioni

Il sistema gestisce l'archivio di **un singolo dipartimento universitario**: tutte le aule, i docenti e le prenotazioni registrati appartengono allo stesso dipartimento, pertanto le entità non prevedono un attributo «dipartimento».

Sono **fuori ambito**: la gestione di più dipartimenti, l'autenticazione degli utenti e l'accesso diretto dei docenti all'applicazione.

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
| Data e ora | Le date sono espresse nel formato `AAAA-MM-GG`, gli orari nel formato `HH:MM` su 24 ore. |
| Segretario | Utente autenticato che consulta le anagrafiche e gestisce le prenotazioni. |
| Segretario Amministratore | Segretario con privilegi aggiuntivi su anagrafiche, periodo accademico e account. |
| Account | Credenziali (username e password) e ruolo associati a un segretario. |
| Ricevuta | Messaggio e-mail inviato al docente con il riepilogo della prenotazione inserita, modificata o cancellata. |
|Prenotazione (prenotazione singola) | Prenotazione con una sola occorrenza (valida una tantum)|
|Prenotazione ricorrente (serie) | Prenotazione contenente delle occorrenze settimanali, dalla data di inizio alla data di termine (inclusa), nello stesso giorno della settimana, con stessa fascia oraria, aula, docente, tipo e denominazione dell'attività|
|Occorrenza | Data di svolgimento di una prenotazione|
|Id prenotazione | Codice identificativo assegnato ad una prenotazione |

#### Assunzioni

| ID | Questione | Opzioni valutate | Scelta e motivazione | Impatto |
|---|---|---|---|---|
| A-1| La traccia qualifica l'e-mail come «istituzionale» senza definire il criterio. | (a) Nessun controllo sul dominio; (b) verifica del dominio di ateneo. | (b) con dominio configurabile (es. `unisa.it`): rende verificabile l'aggettivo «istituzionale» senza legare il sistema a un solo ateneo. | DF-5 |
| A-2 | Trattamento di maiuscole/minuscole e spazi nel confronto degli identificativi. | (a) Confronto esatto; (b) confronto che ignora maiuscole/minuscole e spazi esterni. | (b): evita duplicati apparenti come `Mario.Rossi@unisa.it` e `mario.rossi@unisa.it`, che il committente considererebbe lo stesso docente. | DF-3, DF-9 |
| A-3 | Univocità del nome dell'aula. | (a) Nome univoco; (b) nome non univoco. | (b): la traccia impone l'unicità al solo codice identificativo; aule di edifici diversi possono avere lo stesso nome. | DF-7, DF-9 |
| A-4 | Modificabilità degli identificativi (e-mail del docente, codice dell'aula). | (a) Identificativi immutabili; (b) modificabili se resta garantita l'unicità. | (b): la traccia richiede la modifica dei dati senza escludere gli identificativi; l'immutabilità sarebbe un vincolo non espresso dal committente. | DF-12 |
| A-5 | Cancellazione di un'aula o di un docente con prenotazioni associate. | (a) Cancellazione a cascata delle prenotazioni associate; (b) blocco della cancellazione finché esistono prenotazioni associate. | (b): preserva l'integrità dell'archivio ed evita eliminazioni accidentali di attività già pianificate, segnalando all'operatore il motivo del rifiuto. | DF-13, IF-1.3, IF-2.3 |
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
| BF-1 |Gestione anagrafica aule |MUST |L'operatore mantiene aggiornato l'elenco delle aule di dipartimento, attraverso le funzioni di ricerca, modifica,cancellazione e creazione, per renderle disponibili alle prenotazioni  | |
| BF-2 |Gestione anagrafica docenti |MUST |L'operatore mantiene aggiornato l'elenco dei docenti di dipartimento attraverso, le funzioni di ricerca, modifica,cancellazione e creazione, per poterli associare alle prenotazioni| |
| BF-3 |Prenotazione di un'aula |MUST |L'operatore di dipartimento verifica le aule disponibili in una data e fascia oraria, inserisce prenotazioni singole o ricorrenti (con controllo delle sovrapposizioni). | |
| BF-4 |Consultazione e eliminazione di una prenotazione |MUST |L'operatore di dipartimento attraverso l'elenco delle prenotazioni, consulta tutte le prenotazioni attive (ordinate per data e ora e filtrabili per aula o docente), e all'occorrenza cancellare una singola prenotazione o un'intera ricorrenza.  | |
| BF-5 |Persistenza dell'archivio | MUST | Il sistema salva e carica automaticamente dal file locale l'intero archivio (aule, docenti e prenotazioni) per garantire la continuità dei dati tra una sessione e l'altra.| |
| BF-6 | | | | |
| BF-7 | | | | |
| BF-8 | | | | |
| BF-9 | | | | |

### 2.2 Individual Functionality (IF) — schede strutturate

#### 1.1/1.2/1.3 - Funzionalità Aule
#### 2.1/2.2 - Funzionalità Docenti
#### 3.1/3.2 - Funzionalità Utenti
#### 4.1/4.2/4.3 – Funzionalità Prenotazione
---


#### IF-1.1 – *Gestione modifiche relative alle Aule*

| Identificatore | Categoria | Priorità | Fonte |
|---|---|---|---|
| IF-1.1 |Individual Functionality (IF) |MUST |Documentazione Fornita

| Campo | Descrizione |
|---|---|
| **Nome**|Modifica stato delle aule inserite nel sistema|
| **Descrizione** |Il sistema rende disponibili le funzioni di AGGIORNAMENTO, INSERIMENTO e CANCELLAZIONE delle aule|
| **Input** |Nuovi dati relativi all'inserimento di un'aula/e o alla modifica di aula/e presenti|
| **Output** |Il sistema restituisce lo stato dell'aula/e aggiornato|
| **Elaborazione** |Modificare i dati all'interno del sistema|
| **Precondizioni** |Sistema pienamente funzionante|
| **Postcondizioni** |Sistema aggionato con le relative modifiche apportate in merito ai dati dell'aula/e modificata|
| **Effetti collaterali** |Avviso di modifica andata a buon fine|
| **Requisiti/Dati necessari** |Apporto di modifiche è strettamente riservato a chi gode dell'autorità di Amministratore di Sistema|
| **Casi d'uso correlati** ||

#### IF-1.2 – *Visualizzazione Lista delle Aule*

| Identificatore | Categoria | Priorità | Fonte |
|---|---|---|---|
| IF-1.2 |Individual Functionality (IF) |MUST |Documentazione Fornita

| Campo | Descrizione |
|---|---|
| **Nome**|Visualizza la lista delle aule prenseti nel sistema|
| **Descrizione** |Il sistema rende possibile la visualizzazione dei dati relativi a tutte le aule|
| **Input** |Lista delle aule presenti nel sistema|
| **Output** |Insieme delle aule prensenti nel sistema|
| **Elaborazione** |Cercare nel sistema tutte le aule presenti e renderle disponibili alla sola visualizzazione da parte dell'utente|
| **Precondizioni** |Tutti i dati delle aule perfettamente aggiornati e inseriti nel sistema|
| **Postcondizioni** |Visualizzazione delle aule all'interno del sistema|
| **Effetti collaterali** |Nessuno|
| **Requisiti/Dati necessari** |Account registrato al sistema|
| **Casi d'uso correlati** ||

#### IF-1.3 – *Ricerca Aule per Criterio*

| Identificatore | Categoria | Priorità | Fonte |
|---|---|---|---|
| IF-1.3 |Individual Functionality (IF) |MUST |Documentazione Fornita

| Campo | Descrizione |
|---|---|
| **Nome**|Funzione di Ricerca delle aule|
| **Descrizione** |Il sistema rende disponibile una funzione che permette di cercare una o più aule filtrandole per criteri di ricerca, quali: NOME, CODICE e CAPIENZA MASSIMA|
| **Input** |Termine o criterio di ricerca inserito dall’utente|
| **Output** |Insieme delle aule corrispondenti alla ricerca|
| **Elaborazione** |Confrontare il criterio inserito con i dati presenti nel sistema e restituire i risultati pertinenti|
| **Precondizioni** |Sistema pienamente funzionante|
| **Postcondizioni** |Sono visualizzati i soli risultati della ricerca|
| **Effetti collaterali** |Nessuno|
| **Requisiti/Dati necessari** |Account registrato al sistema|
| **Casi d'uso correlati** ||

#### IF-2.1 – *Gestione modifiche relative ai Docenti*

| Identificatore | Categoria | Priorità | Fonte |
|---|---|---|---|
| IF-2.1 |Individual Functionality (IF) |MUST |Documentazione Fornita

| Campo | Descrizione |
|---|---|
| **Nome**|Modifica i dati dei docenti presenti nel sistema|
| **Descrizione** |Il sistema rende disponibili le funzioni di AGGIORNAMENTO, INSERIMENTO e CANCELLAZIONE dei docenti|
| **Input** |Nuovi dati relativi all'inserimento di un docente/i, o modifica relativa ad un docente/i presenti|
| **Output** |Il sistema restituisce lo stato del docente/i aggiornato|
| **Elaborazione** |Modificare i dati all'interno del sistema|
| **Precondizioni** |Sistema pienamente funzionante|
| **Postcondizioni** |Sistema aggionato con le relative modifiche apportate in merito ai dati del docente/i modificati|
| **Effetti collaterali** |Avviso di modifica andata a buon fine|
| **Requisiti/Dati necessari** |Apporto di modifiche è strettamente riservato a chi gode dell'autorità di Amministratore di Sistema|
| **Casi d'uso correlati** ||

#### IF-2.2 – *Visualizzazione lista Docenti*

| Identificatore | Categoria | Priorità | Fonte |
|---|---|---|---|
| IF-2.2 |Individual Functionality (IF) |MUST |Documentazione Fornita

| Campo | Descrizione |
|---|---|
| **Nome**|Visualizza la lista dei docenti prenseti nel sistema|
| **Descrizione** |Il sistema rende possibile la visualizzazione dei dati di tutti i docenti presenti per sistema, ordinando i risultati per nome e cognome|
| **Input** |Lista dei docenti presenti nel sistema|
| **Output** |Insieme dei docenti prensenti nel sistema, ordinati per criterio stabilito|
| **Elaborazione** |Cercare nel sistema tutte i docenti presenti e rende i dati ad essi relativi disponibili alla sola visualizzazione da parte dell'utente|
| **Precondizioni** |Tutti i dati dei docenti perfettamente aggiornati e inserite-i nel sistema|
| **Postcondizioni** |Visualizzazione dei docenti all'interno del sistema, in ordine alfabetico dettato da nome e cognome|
| **Effetti collaterali** |Nessuno|
| **Requisiti/Dati necessari** |Account registrato al sistema|
| **Casi d'uso correlati** ||

#### IF-3.1 – *Registrazione Account Utente*

| Identificatore | Categoria | Priorità | Fonte |
|---|---|---|---|
| IF-3.1 |Individual Functionality (IF) |MUST |Documentazione Fornita

| Campo | Descrizione |
|---|---|
| **Nome**|Registrazione account utente|
| **Descrizione** |Il sistema permette di creare un account di tipo "Utente", per poter accedere alle funzionalità del sistema|
| **Input** |Dati da inserire nel profilo: Nome, Cognome e Codice Identificativo|
| **Output** |Creazione del profilo|
| **Elaborazione** |Il sistema acquisisce i dati forniti creando il profilo|
| **Precondizioni** |Il visitatore accede alla funzione di registrazione|
| **Postcondizioni** |Creazione dell'account|
| **Effetti collaterali** |Memorizzazione dei dati all'interno del sistema|
| **Requisiti/Dati necessari** |Nessuno|
| **Casi d'uso correlati** ||

#### IF-3.2 – *Ricerca Utente per Criterio*

| Identificatore | Categoria | Priorità | Fonte |
|---|---|---|---|
| IF-3.2 |Individual Functionality (IF) |MUST |Documentazione Fornita

| Campo | Descrizione |
|---|---|
| **Nome**|Funzione di Ricerca degli utenti|
| **Descrizione** |Il sistema rende disponibile una funzione che permette di cercare uno o più utenti, filtrandoli per: NOME, COGNOME e CODICE IDENTIFICATIVO|
| **Input** |Termine o criterio di ricerca inserito dall’utente|
| **Output** |Insieme degli utenti corrispondenti alla ricerca|
| **Elaborazione** |Confrontare il criterio inserito con i dati presenti nel sistema e restituire i risultati pertinenti|
| **Precondizioni** |Sistema pienamente funzionante|
| **Postcondizioni** |Sono visualizzati i soli risultati della ricerca|
| **Effetti collaterali** |Nessuno|
| **Requisiti/Dati necessari** |Account registrato al sistema|
| **Casi d'uso correlati** ||


#### IF-4.1 – *Inserimento di una prenotazione*

| Identificatore | Categoria | Priorità | Fonte |
|---|---|---|---|
| IF-4.1 |Individual Functionality (IF)|MUST|Documentale: P.18|

| Campo | Descrizione |
|---|---|
| **Nome** | Inserimento di una prenotazione|
| **Descrizione** | Il sistema deve permettere all'utente, su richiesta di un docente, la registrazione di una prenotazione per un'aula. La prenotazione può avere valenza singola o periodica; ciò può essere definito tramite apposita checkbox. La periodicità di una prenotazione è da intendersi con periodo settimanale rispetto alla data di inizio attività (es. la data di inizio corrisponde ad un Lunedì, perciò tutti i Lunedì fino alla data di termine (inclusa) sono da considerarsi prenotati)|
| **Input** | Aula richiesta<br>Docente responsabile della richiesta<br>Tipo di attività da svolgere<br>Denominazione dell'attività<br>Data di inizio occupazione<br>Fascia oraria per la quale si vuole prenotare l'aula <br>Flag di ricorrenza settimanale<br>Nel caso di attività periodica, sarà necessaria anche la sua data di termine|
| **Output** | In caso di successo, verrà mostrato all'utente un messaggio di conferma della registrazione; in caso di fallimento verrà mostrato un messaggio che ne indicherà la causa che potrà essere:<br> 1. l'esito negativo della validazione prodotta da *IF-4.2*<br> 2. un errore durante il salvataggio (*DF-16.2*). In tale circostanza verrà mostrato "Errore di salvataggio: la prenotazione non è stata registrata"|
| **Elaborazione** | Acquisizione dei dati; applicazione dei controlli di validità come descritto nella *IF-4.2*; generazione dell'identificativo per le prenotazioni (per occorrenze multiple, esse avranno tutte lo stesso id); registrazione della prenotazione (col suo id) nell'archivio del sistema|
| **Precondizioni** | Il docente e l'aula devono essere già presenti nell'archivio del sistema|
| **Postcondizioni** | In caso di successo verrà istanziata una nuova prenotazione (singola o periodica) nel sistema; in caso di fallimento, l'archivio rimarrà invariato: nessuna prenotazione verrà dunque registrata|
| **Effetti collaterali** |Visualizzazione della rappresentazione grafica (*UI-3*) della prenotazione nell'apposita sezione definita dall'interfaccia grafica|
| **Requisiti/Dati necessari** | DF-16.1, DF-16.2, DF-16.3, DF-16.4, DF-16.5, IF-4.2, IF-4.3|
| **Casi d'uso correlati** | **da definire**|


#### IF-4.2 – *Validazione dei dati della prenotazione*

| Identificatore | Categoria | Priorità | Fonte |
|---|---|---|---|
| IF-4.2 |Individual Functionality (IF)|MUST|Documentale: P.18; Intervista|

| Campo | Descrizione |
|---|---|
| **Nome** | Validazione dei dati di una prenotazione (requisito per usi interni, non accessibile direttamente all'utente)|
| **Descrizione** | Il sistema deve verificare la correttezza formale e sostanziale dei dati inseriti durante la fase di registrazione o di modifica di una prenotazione.|
| **Input** | Aula richiesta<br>Docente responsabile della richiesta<br>Tipo di attività da svolgere<br>Denominazione dell'attività<br>Data di inizio occupazione<br>Fascia oraria per la quale si vuole prenotare l'aula<br>Flag di ricorrenza settimanale<br>Nel caso di attività periodica, sarà necessaria anche la sua data di termine|
| **Output** |Verrà prodotto, in uscita, l'esito della validazione (successo/fallimento); in caso di fallimento, all'esito, ne verrà allegata la motivazione (legata al primo controllo fallito):<br>&bull; Campo non compilato<br>&bull; Formato del campo errato<br>&bull; Aula già occupata<br>&bull; Docente già impegnato in altre attività<br>&bull; Data di inizio o di termine al di fuori del calendario accademico<br>&bull; Data di inizio attività nel passato<br>&bull; Data di inizio successiva alla data di termine (per prenotazioni ricorrenti)<br>&bull; Intervallo orario non valido, se l'ora di fine attività precede quella di inizio attività<br>&bull; Giorno non valido|
| **Elaborazione** | a. I campi di input (fuorché *data di termine*) devono essere non nulli; il campo *data di termine*  deve essere valorizzato nel caso di prenotazione periodica<br>b. Tutti i campi devono essere espressi nel formato corretto, come descritto in *DF-16.5*<br>c. L'aula, nella fascia oraria specificata, deve risultare libera; due intervalli che hanno un estremo in comune di cui uno indica l'ora di fine attività e l'altro l'ora di inizio attività, non si considerano sovrapposti<br>d. Il docente, nella fascia oraria specificata, non deve avere nessun'altra aula prenotata a suo nome (valgono le stesse considerazioni del punto *c*)<br>e. La data di inizio attività non può essere antecedente a quella di inizio delle attività accademiche, e quella di fine occupazione  non può essere successiva a quella di fine delle attività accademiche<br>f. La data di inizio occupazione non può precedere quella corrente<br>g. La data e l'ora di inizio occupazione devono precedere quelle di fine occupazione<br>h. Il giorno in cui verrà svolta l'attività deve essere compreso tra il Lunedì ed il Venerdì (inclusi)<br>i. Nel caso di prenotazioni periodiche, i punti *c* e *d* devono essere verificati per ogni occorrenza|
| **Precondizioni** | E'  stata avviata la procedura di registrazione di una prenotazione (*IF-4.1*) o di modifica di una prenotazione(*IF-4.4*); è stato configurato il periodo accademico con la *IF-4.3*|
| **Postcondizioni** | L'archivio non viene modificato. L'esito della validazione è reso disponibile alle altre funzionalità|
| **Effetti collaterali** | Nessuno |
| **Requisiti/Dati necessari** | DF-16.1, DF-16.2, DF-16.4, DF-16.5|
| **Casi d'uso correlati** | **Da definire**|

#### IF-4.3 – *Configurazione del periodo delle attività accademiche*

| Identificatore | Categoria | Priorità | Fonte |
|---|---|---|---|
| IF-4.3 | Individual Functionality (IF) | MUST | Intervista |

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

#### IF-4.4 – *Modifica di una prenotazione*

| Identificatore | Categoria | Priorità | Fonte |
|---|---|---|---|
| IF-4.4 |Individual Functionality (IF)| SHOULD| Intervista |

| Campo | Descrizione |
|---|---|
| **Nome** | Modifica di una prenotazione|
| **Descrizione** | Il sistema deve permettere all'utente la modifica di una prenotazione. Nello specifico, data una prenotazione già registrata nel sistema sarà possibile modificarne: il tipo di attività da svolgere e la sua denominazione, la data di occupazione e la fascia oraria nella quale si svolgeranno le attività; per una prenotazione ricorrente, sarà possibile modificarne anche la data di termine. La modifica di una prenotazione ricorrente si applica solo alle occorrenze con data non precedente quella corrente. Resteranno invece invariati: l'aula selezionata, il docente responsabile della prenotazione e la ricorrenza della prenotazione (singola / ricorrente)|
| **Input** | Prenotazione da modificare<br> Nuovo tipo attività<br> Nuova denominazione attività<br> Nuova data di inizio attività (solo per le prenotazioni singole e per quelle ricorrenti per le quali la prima occorrenza non è precedente la data corrente)<br> Nuova fascia oraria<br> Nuova data di termine (solo se la prenotazione è ricorrente) |
| **Output** | In caso di successo, verrà mostrato all'utente un messaggio di conferma della modifica richiesta; in caso di fallimento verrà mostrato un messaggio che ne indicherà la causa che potrà essere:<br> 1. l'esito negativo della validazione prodotta da *IF-4.2*<br> 2. un errore durante il salvataggio dei dati (*DF-16.2*). In tale circostanza verrà mostrato "Errore di salvataggio: la prenotazione non è stata modificata"|
| **Elaborazione** | Acquisizione dei dati;  applicazione dei controlli di validità sui dati aggiornati come descritto nella *IF-4.2*, escludendo la prenotazione originale (e, per una prenotazione ricorrente, tutte le sue occorrenze) dal confronto dei punti *c* e *d* <!-- Se non escludessimo la prenotazione originale potrebbero verificarsi delle collisioni con quella aggiornata -->; modifica della prenotazione nell'archivio del sistema|
| **Precondizioni** | La prenotazione da modificare deve essere stata precedentemente registrata nel sistema; la prenotazione non deve avere data precedente quella corrente. Per le prenotazioni ricorrenti deve esserci almeno un'occorrenza con data non precedente a quella corrente|
| **Postcondizioni** | In caso di successo verrà modificata la prenotazione selezionata, in caso di prenotazioni con ricorrenza verranno modificate solo le occorrenze future rispetto la data attuale; in caso di fallimento, l'archivio rimarrà invariato: nessuna modifica verrà dunque apportata alla prenotazione in input|
| **Effetti collaterali** |Aggiornamento dei campi della rappresentazione grafica (*UI-3*) della prenotazione nell'apposita sezione definita dall'interfaccia grafica|
| **Requisiti/Dati necessari** | DF-16.1, DF-16.2, DF-16.3, DF-16.4, DF-16.5, IF-4.2, IF-4.3, UI-3, UI-4|
| **Casi d'uso correlati** | **da definire**|


#### IF-4.5 – *Cancellazione di una prenotazione*

| Identificatore | Categoria | Priorità | Fonte |
|---|---|---|---|
| IF-4.5 |Individual Functionality (IF)| MUST| Documentale: P.20 |

| Campo | Descrizione |
|---|---|
| **Nome** | Cancellazione di una prenotazione|
| **Descrizione** |Il sistema deve offrire all'utente la possibilità di cancellare una prenotazione dall'archivio. Nel caso di prenotazioni ricorrenti sarà possibile specificare la cancellazione di una sola o di tutte le sue occorrenze future a partire dalla data corrente.|
| **Input** | Prenotazione da cancellare<br> Per una prenotazione ricorrente: ambito della cancellazione (occorrenza selezionata o tutte le occorrenze future partendo dalla data corrente)|
| **Output** | In caso di successo, verrà mostrato un messaggio di conferma dell'operazione; in caso di fallimento (*DF-16.2*) verrà mostrato il messaggio: "Errore di salvataggio: la prenotazione non è stata cancellata"|
| **Elaborazione** | Acquisizione dei dati in input, accesso all'archivio delle prenotazioni, cancellazione della prenotazione indicata; nel caso di prenotazione ricorrente, verrà rimossa una sola occorrenza o tutte le sue occorrenze future secondo quanto riportato in input. Salvataggio delle modifiche secondo quanto specificato dalla *DF-16.2*|
| **Precondizioni** |La prenotazione da cancellare deve essere stata precedentemente registrata nel sistema<br> L'elemento da cancellare, se singolo, deve avere una data non precedente a quella corrente; se associato alla rimozione di tutte le occorrenze future di una prenotazione, deve avere almeno una occorrenza che non preceda la data corrente |
| **Postcondizioni** | In caso di successo, l'archivio verrà alterato in maniera tale da non contenere più la prenotazione (o le occorrenze) di cui è stata richiesta la cancellazione; in caso di fallimento, l'archivio rimarrà inalterato|
| **Effetti collaterali** | La schermata di riepilogo delle prenotazioni (*UI-3*) non mostrerà più le occorrenze cancellate. Le aule influenzate dalla cancellazione verranno riconsiderate *libere* (sarà dunque possibile prenotarle senza che i controlli di sovrapposizione falliscano); lo stesso vale per i docenti che potranno, dunque, richiedere altre prenotazioni per le fasce orarie prima occupate. |
| **Requisiti/Dati necessari** | DF-16.1, DF-16.2, DF-16.3, UI-5|
| **Casi d'uso correlati** | **Da definire** |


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

---

## 4. Casi d’uso — descrizione testuale

[↩ Torna al sommario](#sommario-rapido)

<!-- Inserire il diagramma: salvare l'immagine in docs/requisiti/img/ e togliere il commento alla riga seguente -->
<!-- ![Diagramma dei casi d’uso](img/diagramma-casi-uso.png) -->

*Figura 4.1 – Diagramma dei casi d’uso*

*(Il codice relativo si trova nella cartella condivisa)*

### Descrizione del diagramma dei casi d’uso

*(da completare)*

### UC-01 – *Gestione Aule*

| Campo | Descrizione |
|---|---|
| **Attori partecipanti** | Operatore di dipartimento |
| **Precondizioni** |L'applicazione è avviata e il file dell'archivio è funzionante. |
| **Postcondizioni** |l'aggiunta o la modifica di una o più aule è memorizzata nell'archivio e di conseguenza nel file locale  |
| **Flusso normale** |1. L'operatore di dipartimento accede alla sezione "Gestione Aule".<br>2. Il sistema mostra l'elenco delle aule presenti in archivio.<br>3. L'operatore di dipartimento seleziona l'operazione di inserimento di una nuova aula.<br>4. L'operatore di dipartimento inserisce codice identificativo, nome, edificio, piano e capienza e conferma.<br>5. Il sistema valida i dati, aggiunge l'aula all'archivio, salva su file e mostra un messaggio di conferma. |
| **Flussi alternativi** | |
| **Requisiti correlati** |DF-7, DF-8, DF-9,DF-10,A-3,A-4 DF-11 **e altro da aggiungere** |

---

### UC-02 – *(nome del caso d’uso)*

| Campo | Descrizione |
|---|---|
| **Attori partecipanti** | |
| **Precondizioni** | |
| **Postcondizioni** | |
| **Flusso normale** | |
| **Flussi alternativi** | |
| **Requisiti correlati** | |

## 5. Tracciabilità

[↩ Torna al sommario](#sommario-rapido)

La matrice collega i requisiti ai casi d’uso. Le colonne relative a package/classi/metodi e casi di test restano volutamente vuote in questa fase e dovranno essere compilate durante progettazione, implementazione e test.

| Requisito | Casi d’uso / ambito | Package / Classi / Metodi | Casi di test | Fonte |
|---|---|---|---|---|
| DF-1 | Inserisci docente, Modifica docente, Visualizza docenti | | | Traccia, slide 17 |
| DF-2 | Inserisci docente, Modifica docente | | | Traccia, slide 17 |
| DF-3 | Inserisci docente, Modifica docente | | | Traccia, slide 17; A-3 |
| DF-4 | Inserisci docente, Modifica docente | | | Traccia, slide 17 |
| DF-5 | Inserisci docente, Modifica docente | | | A-1 |
| DF-6 | Inserisci docente, Modifica docente | | | Analisi (slide 17) |
| DF-7 | Inserisci aula, Modifica aula, Visualizza aule | | | Traccia, slide 17 |
| DF-8 | Inserisci aula, Modifica aula | | | Traccia, slide 17 |
| DF-9 | Inserisci aula, Modifica aula | | | Traccia, slide 17; A-3 |
| DF-10 | Inserisci aula, Modifica aula, Cerca aula | | | Traccia, slide 17 |
| DF-11 | Inserisci aula, Modifica aula | | | Analisi (slide 17) |
| DF-12 | Modifica docente, Modifica aula | | | Analisi (slide 17–18); A-4 |
| DF-13 | Cancella docente, Cancella aula | | | Analisi (slide 17–18) |
| DF-14 | Inserisci prenotazione, Visualizza prenotazioni | | | Traccia, slide 18 |
| DF-15 | Salvataggio e caricamento archivio | | | Traccia, slide 20 |

---

## Appendice A – Mock-up dell’interfaccia utente

[↩ Torna al sommario](#sommario-rapido)

La seguente schermata costituisce una rappresentazione illustrativa e non vincolante dell’interfaccia. Il mock-up è stato realizzato a supporto della comprensione dei requisiti di interfaccia e non introduce requisiti ulteriori rispetto a quelli specificati nel presente documento.

<!-- ![Mock-up della pagina principale](img/mockup.png) -->

*Figura A.1 – Mock-up esemplificativo della pagina principale*
