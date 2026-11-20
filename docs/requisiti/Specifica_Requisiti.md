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

L’applicazione UniSpace ha lo scopo di gestire i docenti, le aule e le relative prenotazioni di un dipartimento universitario, offrendo uno strumento unico e affidabile per l’organizzazione dell’uso degli spazi didattici.

Il sistema, dotato di interfaccia grafica, consente di gestire l’anagrafica delle aule e dei docenti, con funzioni di inserimento, modifica, cancellazione, visualizzazione e ricerca. 

Consente inoltre di ricercare le aule disponibili in una data e fascia oraria, di inserire prenotazioni singole o periodiche, con cadenza settimanale, di visualizzare le prenotazioni ordinate per data e ora filtrandole per aula o per docente e di cancellare una singola prenotazione oppure tutte le prenotazioni future di una serie ricorrente.

Il sistema garantisce l’assenza di sovrapposizioni: un’aula non può essere occupata contemporaneamente da più docenti e un docente non può trovarsi contemporaneamente in più aule. Il sistema garantisce la persistenza dei dati.

### Criterio di redazione dei requisiti

I requisiti sono stati affinati a partire dalla documentazione fornita. Sono stati separati secondo il criterio di atomicità.

Le funzionalità individuali sono specificate con un template di linguaggio naturale strutturato; le altre categorie sono riportate in tabelle compatte. Ogni requisito dispone di identificatore, categoria, priorità e fonte.

| Prefisso | Categoria | Uso nel documento |
|---|---|---|
| BF | Business Flow |Processi completi che portano a un obiettivo dell’utente/azienda.|
| IF | Individual Functionality |Singole funzioni o azioni offerte dal sistema.|
| DF | Dati e formati |Dati acquisiti, memorizzati, elaborati o prodotti.|
| UI | Interfaccia utente |Dispositivi, usabilità e informazioni mostrate all’utente.|
| IS | Interfacce con altri sistemi |Integrazioni e scambi con sistemi esistenti/esterni.|
| FC | Requisiti non funzionali e vincoli |Prestazioni, disponibilità, scadenze, capacità e altri vincoli.|

### Priorità

- **MUST**: requisito necessario; la sua assenza compromette l’utilizzabilità o un’esigenza essenziale espressa dal cliente.
- **SHOULD**: requisito importante ma rinviabile senza rendere inutilizzabile il sistema.

### Attori e stakeholder

| Attore / stakeholder | Tipo | Ruolo |
|---|---|---|
| Operatore di dipartimento | Attore primario | Utente che usa l'interfaccia grafica per gestire aule, docenti e prenotazioni (es. personale della segreteria didattica). |
| Docente | Stakeholder (non attore) | È registrato nel sistema come responsabile delle prenotazioni, ma non interagisce direttamente con l'applicazione. |
| Dipartimento universitario | Stakeholder (committente) | Ente per cui il sistema è realizzato; i suoi spazi didattici e i suoi docenti costituiscono l'archivio gestito. |

### Funzionalità previste

- gestione delle aule: inserimento, modifica, cancellazione e visualizzazione della lista;
- ricerca di un’aula per nome, codice identificativo o capienza minima;
- gestione dei docenti: inserimento, modifica, cancellazione e visualizzazione della lista ordinata per cognome e nome;
- ricerca di un docente per cognome o codice identificativo (e-mail istituzionale, cfr. assunzione A-1);
- ricerca delle aule disponibili in una data e fascia oraria;
- inserimento di prenotazioni singole o ricorrenti con cadenza settimanale e relativa data di termine;
- visualizzazione delle prenotazioni ordinate per data e ora, con filtro per aula o per docente;
- cancellazione di una singola prenotazione oppure di tutte le prenotazioni future di una serie ricorrente;
- controllo delle sovrapposizioni tra prenotazioni, sia per l’aula sia per il docente;
- salvataggio e caricamento dell’archivio (aule, docenti, prenotazioni) su file;
- interfaccia grafica (GUI) per l’accesso a tutte le funzionalità.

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
|Prenotazione (prenotazione singola)| Prenotazione con una sola occorrenza (valida una tantum)|
|Prenotazione ricorrente (serie)| Prenotazione contenente delle occorrenze settimanali, dalla data di inizio alla data di termine (inclusa), nello stesso giorno della settimana, con stessa fascia oraria, aula, docente, tipo e denominazione dell'attività|
|Occorrenza| Data di svolgimento di una prenotazione|
|Id (Identificatore)| Codice assegnato ad un'entità dello spazio dello soluzione |

#### Assunzioni

| ID | Questione | Opzioni valutate | Scelta e motivazione | Impatto |
|---|---|---|---|---|
| A-1 | La traccia prevede la ricerca del docente «per codice identificativo», ma tra i dati del docente non figura alcun codice. | (a) Introdurre un campo matricola; (b) interpretare il codice come l'e-mail istituzionale. | (b): la traccia elenca come dati del docente la sola e-mail univoca, nome e cognome; introdurre una matricola significherebbe aggiungere un dato non richiesto dal committente. | DF-1, DF-3 |
| A-2 | La traccia qualifica l'e-mail come «istituzionale» senza definire il criterio. | (a) Nessun controllo sul dominio; (b) verifica del dominio di ateneo. | (b) con dominio configurabile (es. `unisa.it`): rende verificabile l'aggettivo «istituzionale» senza legare il sistema a un solo ateneo. | DF-5 |
| A-3 | Trattamento di maiuscole/minuscole e spazi nel confronto degli identificativi. | (a) Confronto esatto; (b) confronto che ignora maiuscole/minuscole e spazi esterni. | (b): evita duplicati apparenti come `Mario.Rossi@unisa.it` e `mario.rossi@unisa.it`, che il committente considererebbe lo stesso docente. | DF-3, DF-9 |
| A-4 | Univocità del nome dell'aula. | (a) Nome univoco; (b) nome non univoco. | (b): la traccia impone l'unicità al solo codice identificativo; aule di edifici diversi possono legittimamente avere lo stesso nome. | DF-7, DF-9 |
| A-5 | Modificabilità degli identificativi (e-mail del docente, codice dell'aula). | (a) Identificativi immutabili; (b) modificabili se resta garantita l'unicità. | (b): la traccia richiede la modifica dei dati senza escludere gli identificativi; l'immutabilità sarebbe un vincolo non espresso dal committente. | DF-12 |
| A-6 | Cancellazione di un'aula o di un docente con prenotazioni associate. | (a) Cancellazione a cascata delle prenotazioni associate; (b) blocco della cancellazione finché esistono prenotazioni associate. | (b): preserva l'integrità dell'archivio ed evita eliminazioni accidentali di attività già pianificate, segnalando all'operatore il motivo del rifiuto. | DF-13, IF-1.3, IF-2.3 |
| A-7 | Gestione dei conflitti durante l'inserimento di una prenotazione ricorrente. | (a) Inserimento atomico (rifiuto dell'intera serie se almeno una data è in conflitto); (b) inserimento parziale delle sole date libere. | (a): garantisce la coerenza della pianificazione settimanale ed evita la creazione involontaria di serie incomplete. | IF-3.3 |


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
##### [IF-4.4](#if-44--cancellazione-prenotazioni-ricorrente-1) – Cancellazione prenotazioni ricorrente
---

#### IF-1.1 – *Creazione aula*

| Identificatore |  Priorità | Fonte |
|---|---|---|
| IF-1.1 |MUST |Traccia slide 17 e 19

| Campo | Descrizione |
|---|---|
| **Nome**|Creazione aula|
| **Descrizione** |Il sistema permette la creazione di nuove aule attraverso l'inserimento dei relativi dati|
| **Input** |Codice identificativo, nome, edificio, piano e capienza dell'aula|
| **Output** |Il sistema restituisce un messaggio di conferma se la creazione dell'aula è avvenuta con successo, altrimenti restituisce un messaggio di errore con relativa specifica del vincolo violato|
| **Elaborazione** |Verifica che tutti i campi obbligatori siano valorizzati (DF-8), che il codice identificativo non sia già presente in archivio secondo A-3 (DF-9), che la capienza sia un intero >= 1 (DF-10) e che il piano sia un intero valido (DF-11). Se tutti i controlli hanno esito positivo, aggiunge l'aula all'archivio|
| **Precondizioni** |Il sistema è attivo e l'archivio delle aule è caricato in memoria|
| **Postcondizioni** |In caso di successo, la nuova aula è presente nell'archivio; in caso di errore, l'archivio resta invariato|
| **Effetti collaterali** |Aggiornamento persistente del file locale di archivio (DF-15)|
| **Requisiti/Dati necessari** |DF-7, DF-8, DF-9, DF-10, DF-11, DF-15, A-4|
| **Casi d'uso correlati** |**da collegare**|


#### IF-1.2 – *Modifica aula*

| Identificatore |  Priorità | Fonte |
|---|---|---
| IF-1.2 |MUST |Traccia slide 17 e 19

| Campo | Descrizione |
|---|---|
| **Nome**|Modifica aula|
| **Descrizione** |Il sistema permette la modifica delle aule attraverso l'inserimento di dati aggiornati|
| **Input** |Dato/i da aggiornare|
| **Output** |Il sistema restituisce un messaggio di conferma se la modifica dell'aula è avvenuta con successo, altrimenti restituisce un messaggio di errore con relativa specifica del vincolo violato|
| **Elaborazione** |Verifica che tutti i campi obbligatori siano valorizzati (DF-8), che il codice identificativo non sia già presente in archivio secondo A-3 (DF-9), che la capienza sia un intero >= 1 (DF-10) e che il piano sia un intero valido (DF-11). Se tutti i controlli hanno esito positivo, modifica l'aula nell'archivio|
| **Precondizioni** |Il sistema è attivo e l'archivio delle aule è caricato in memoria|
| **Postcondizioni** |In caso di successo, l'aula viene aggiornata nell'archivio; in caso di errore, l'archivio resta invariato|
| **Effetti collaterali** |Aggiornamento persistente del file locale di archivio (DF-15)|
| **Requisiti/Dati necessari** |DF-7, DF-8, DF-9, DF-10, DF-11, DF-13, DF-15, A-4|
| **Casi d'uso correlati** |**da collegare**|

#### IF-1.3 – *Cancellazione aula*

| Identificatore | Categoria | Fonte |
|---|---|---|
| IF-1.3 | MUST |Traccia slide 17 e 19

| Campo | Descrizione |
|---|---|
| **Nome**|Cancellazione aula|
| **Descrizione** |Il sistema permette la cancellazione delle aule|
| **Input** |Codice aula da cancellare|
| **Output** |Il sistema restituisce un messaggio di conferma se la cancellazione dell'aula è avvenuta con successo, altrimenti restituisce un messaggio di errore con relativa specifica del vincolo violato|
| **Elaborazione** |Verifica che nell'aula specificata non ci siano prenotazioni relative (DF-13), nel caso in cui questa verifica ha esito positivo il sistema procede con la cancellazione dei dati all'interno dell'archivio|
| **Precondizioni** |Il sistema è attivo e l'archivio delle aule è caricato in memoria|
| **Postcondizioni** |In caso di successo, l'aula viene cancellata dall'archivio; in caso di errore, l'archivio resta invariato|
| **Effetti collaterali** |Aggiornamento persistente del file locale di archivio (DF-15)|
| **Requisiti/Dati necessari** |DF-7, DF-8, DF-9, DF-10, DF-11, DF-15, A-6|
| **Casi d'uso correlati** |**da collegare**|
#### IF-1.4 – *Visualizzazione lista aule*

| Identificatore |  Priorità | Fonte |
|---|---|---|
| IF-1.4 |MUST |Traccia slide 17 e 19

| Campo | Descrizione |
|---|---|
| **Nome**|Visualizzazione lista aule|
| **Descrizione** |Il sistema permette la visualizzazione della lista delle aule all'interno dell'archivio|
| **Input** |Specificare nel sistema la volontà di visualizzare la lista delle aule|
| **Output** |Lista delle aule aggiornate contenute nell'archivio|
| **Elaborazione** |Il sistema accede all'archiviio e mostra la lista delle aule con relativi dati (DF-7)|
| **Precondizioni** |Il sistema è attivo e l'archivio delle aule è caricato in memoria|
| **Postcondizioni** |La lista delle aule, visibile a schermo per la sola visualizzazione|
| **Effetti collaterali** |Nessuno|
| **Requisiti/Dati necessari** |DF-7, DF-15|
| **Casi d'uso correlati** |**da collegare**|
#### IF-1.5 – *Ricerca aula*

| Identificatore | Priorità | Fonte |
|---|---|---|
| IF-1.5 |MUST |Traccia slide 17 e 19

| Campo | Descrizione |
|---|---|
| **Nome**|Ricerca aula|
| **Descrizione** |Il sistema permette di cercare una o più aule specificando un criterio a scelta|
| **Input** |Inserimento nel sistema il criterio selezionato per filtrare la lista delle aule|
| **Output** |Lista delle aule filtrate per il criterio specificato, mostrata a video|
| **Elaborazione** |Il sistema prendendo in input il criterio specificato, analizza nell'archivio tutte le aule corrispondenti a tale criterio|
| **Precondizioni** |Il sistema è attivo e l'archivio delle aule è caricato in memoria|
| **Postcondizioni** |La lista delle aule filtrata, visibile a schermo per la sola visualizzazione|
| **Effetti collaterali** |Nessuno|
| **Requisiti/Dati necessari** |DF-7, DF-15|
| **Casi d'uso correlati** |**da collegare**|
---
#### IF-2.1 – *Creazione docente*

| Identificatore |  Priorità | Fonte |
|---|---|---|
| IF-2.1 |MUST |

| Campo | Descrizione |
|---|---|
| **Nome**|Creazione docente|
| **Descrizione** |Il sistema permette l'aggiunta di nuovi docenti attraverso l'inserimento dei relativi dati|
| **Input** |E-mail istituzionale, nome e cognome del docente|
| **Output** |Il sistema restituisce un messaggio di conferma se la aggiunta del docente è avvenuta con successo, altrimenti restituisce un messaggio di errore con relativa specifica del vincolo violato|
| **Elaborazione** |Verifica che tutti i campi obbligatori siano valorizzati (DF-2), che il codice identificativo non sia già presente in archivio secondo A-3 (DF-3), che il formato della e-mail sia corretto (DF-4), rispettando i caratteri ammessi (DF-6) e che il dominio istituzionale sia rispettato (DF-5). Se tutti i controlli hanno esito positivo, aggiunge il docente all'archivio|
| **Precondizioni** |Il sistema è attivo e l'archivio dei docenti è caricato in memoria|
| **Postcondizioni** |In caso di successo, il nuovo docente è presente nell'archivio; in caso di errore, l'archivio resta invariato|
| **Effetti collaterali** |Aggiornamento persistente del file locale di archivio (DF-15)|
| **Requisiti/Dati necessari** |DF-1, DF-2, DF-3, DF-4, DF-5, DF-6, DF-15, A-1, A-2, A-3|
| **Casi d'uso correlati** |**da collegare**|

#### IF-2.2 – *Modifica docente*

| Identificatore | Priorità | Fonte |
|---|---|---
| IF-2.2 |MUST |

| Campo | Descrizione |
|---|---|
| **Nome**|Modifica docente|
| **Descrizione** |Il sistema permette la modifica dei docenti attraverso l'inserimento di dati aggiornati|
| **Input** |Dato/i da aggiornare|
| **Output** |Il sistema restituisce un messaggio di conferma se la modifica del docente è avvenuta con successo, altrimenti restituisce un messaggio di errore con relativa specifica del vincolo violato|
| **Elaborazione** |Verifica che tutti i campi obbligatori siano valorizzati (DF-2), che il codice identificativo non sia già presente in archivio secondo A-3 (DF-3), che il formato della e-mail sia corretto (DF-4), rispettando i caratteri ammessi (DF-6) e che il dominio istituzionale sia rispettato (DF-5). Se tutti i controlli hanno esito positivo, aggiunge il docente all'archivio|
| **Precondizioni** |Il sistema è attivo e l'archivio dei docenti è caricato in memoria|
| **Postcondizioni** |In caso di successo, il docente viene aggiornato nell'archivio; in caso di errore, l'archivio resta invariato|
| **Effetti collaterali** |Aggiornamento persistente del file locale di archivio (DF-15)|
| **Requisiti/Dati necessari** |DF-1, DF-2, DF-3, DF-4, DF-5, DF-6, DF-13, DF-15, A-1, A-2, A-3|
| **Casi d'uso correlati** |**da collegare**|

#### IF-2.3 – *Cancellazione docente*

| Identificatore |  Priorità | Fonte |
|---|---|---|
| IF-2.3 |MUST |

| Campo | Descrizione |
|---|---|
| **Nome**|Cancellazione docente|
| **Descrizione** |Il sistema permette la cancellazione dei docenti|
| **Input** |Codice docente (e-mail istituzionale) da cancellare|
| **Output** |Il sistema restituisce un messaggio di conferma se la cancellazione del docente è avvenuta con successo, altrimenti restituisce un messaggio di errore con relativa specifica del vincolo violato|
| **Elaborazione** |Verifica che nel docente specificato non ci siano prenotazioni relative (DF-13), nel caso in cui questa verifica ha esito positivo il sistema procede con la cancellazione dei dati all'interno dell'archivio|
| **Precondizioni** |Il sistema è attivo e l'archivio dei docenti è caricato in memoria|
| **Postcondizioni** |In caso di successo, il docente viene cancellato dall'archivio; in caso di errore, l'archivio resta invariato|
| **Effetti collaterali** |Aggiornamento persistente del file locale di archivio (DF-15)|
| **Requisiti/Dati necessari** |DF-1, DF-2, DF-3, DF-5, DF-15, A-6|
| **Casi d'uso correlati** |**da collegare**|

#### IF-2.4 – *Visualizzazione lista docenti*

| Identificatore  | Priorità | Fonte |
|---|---|---|
| IF-2.4  |MUST |

| Campo | Descrizione |
|---|---|
| **Nome**|Visualizzazione lista docenti|
| **Descrizione** |Il sistema permette la visualizzazione della lista dei docenti all'interno dell'archivio|
| **Input** |Specificare nel sistema la volontà di visualizzare la lista dei docenti|
| **Output** |Lista dei docenti aggiornate contenute nell'archivio|
| **Elaborazione** |Il sistema accede all'archiviio e mostra la lista dei docenti con relativi dati (DF-1)|
| **Precondizioni** |Il sistema è attivo e l'archivio dei docenti è caricato in memoria|
| **Postcondizioni** |La lista dei docenti, visibile a schermo per la sola visualizzazione|
| **Effetti collaterali** |Nessuno|
| **Requisiti/Dati necessari** |DF-1, DF-15|
| **Casi d'uso correlati** |**da collegare**|

#### IF-2.5 – *Ricerca docente*

| Identificatore | Priorità | Fonte |
|---|---|---|
| IF-2.5  |MUST |

| Campo | Descrizione |
|---|---|
| **Nome**|Ricerca docente|
| **Descrizione** |Il sistema permette di cercare uno o più docenti specificando un criterio a scelta|
| **Input** |Inserimento nel sistema il criterio selezionato per filtrare la lista dei docenti|
| **Output** |Lista dei docenti filtrata per il criterio specificato, mostrata a video|
| **Elaborazione** |Il sistema prendendo in input il criterio specificato, analizza nell'archivio tutti i docenti corrispondenti a tale criterio|
| **Precondizioni** |Il sistema è attivo e l'archivio dei docenti è caricato in memoria|
| **Postcondizioni** |La lista dei docenti filtrata, visibile a schermo per la sola visualizzazione|
| **Effetti collaterali** |Nessuno|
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
| **Nome**|Inserimento prenotazione singola|
| **Descrizione** |Il sistema permette di creare una prenotazione singola di un'aula|
| **Input** |Dati del docente sovrintendente, dati dell'aula prenotata, data ed ora della prenotazione|
| **Output** |Il sistema restituisce un messaggio di conferma se la prenotazione dell'aula è avvenuta con successo, altrimenti restituisce un messaggio di errore con relativa specifica del vincolo violato|
| **Elaborazione** |Il sistema prende in input i dati dati della prenotazione (DF-14), accede all'archivio delle prenotazioni e dei relativi dati (DF-16.1, DF-16.2), dopo aver verificato che: docente ed aula non hanno prentazione nell'orario specificato, procede nella creazione della nuova prenotazione|
| **Precondizioni** |Il sistema è attivo e l'archivio delle aule, docenti e prenotazioni sono caricati in memoria|
| **Postcondizioni** |In caso di successo, il la prenotazione viene aggiunta nell'archivio; in caso di errore, l'archivio resta invariato|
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
| **Descrizione** ||
| **Input** ||
| **Output** ||
| **Elaborazione** ||
| **Precondizioni** ||
| **Postcondizioni** ||
| **Effetti collaterali** ||
| **Requisiti/Dati necessari** |.|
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
| **Descrizione** ||
| **Input** ||
| **Output** ||
| **Elaborazione** ||
| **Precondizioni** ||
| **Postcondizioni** ||
| **Effetti collaterali** ||
| **Requisiti/Dati necessari** |.|
| **Casi d'uso correlati** |**da collegare**|

#### IF-4.4 – *Cancellazione prenotazione ricorrente*

| Identificatore |  Priorità | Fonte |
|---|---|---|
| IF-4.4 |MUST |

| Campo | Descrizione |
|---|---|
| **Nome**|Cancellazione prenotazioni ricorrente.|
| **Descrizione** ||
| **Input** ||
| **Output** ||
| **Elaborazione** ||
| **Precondizioni** ||
| **Postcondizioni** ||
| **Effetti collaterali** ||
| **Requisiti/Dati necessari** |.|
| **Casi d'uso correlati** |**da collegare**|


---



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
| DF-5 | Dominio istituzionale dell'e-mail | Dati – Docente | SHOULD | Il dominio dell'e-mail coincide con il dominio istituzionale configurato (es. `unisa.it`). | A-2 |
| DF-6 | Caratteri ammessi in nome e cognome | Dati – Docente | SHOULD | Nome e cognome ammettono lettere accentate, apostrofi, spazi e trattini (es. «D'Amico», «De Luca», «Nicolò»). | Analisi (slide 17) |
| DF-7 | Dati dell'aula | Dati – Aula | MUST | Per ogni aula il sistema memorizza: codice identificativo, nome, edificio, piano e capienza. | Traccia, slide 17 |
| DF-8 | Obbligatorietà dei dati dell'aula | Dati – Aula | MUST | Il sistema non registra un'aula se codice, nome o edificio sono vuoti o composti solo da spazi, oppure se piano o capienza non sono valorizzati. | Traccia, slide 17 |
| DF-9 | Unicità del codice aula | Dati – Aula | MUST | Non possono esistere due aule con lo stesso codice identificativo (confronto secondo A-3). Un inserimento o una modifica che violi il vincolo viene rifiutato e l'archivio resta invariato. | Traccia, slide 17; A-3 |
| DF-10 | Valori ammessi per la capienza | Dati – Aula | MUST | La capienza è un numero intero maggiore o uguale a 1. | Traccia, slide 17 |
| DF-11 | Valori ammessi per il piano | Dati – Aula | SHOULD | Il piano è un numero intero; 0 indica il piano terra e i valori negativi i piani interrati. | Analisi (slide 17) |
| DF-12 | Associazione stabile alle prenotazioni | Dati – Integrità | SHOULD | La modifica dei dati di un docente o di un'aula, inclusi e-mail e codice (A-5), non altera le prenotazioni associate, che restano riferite allo stesso docente o alla stessa aula. | Analisi (slide 17–18); A-5 |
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
| **Requisiti correlati** |DF-7, DF-8, DF-9,DF-10,A-4,A-5 DF-11 **e altro da aggiungere** |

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

La seguente schermata costituisce una rappresentazione illustrativa e non vincolante dell’interfaccia. Il mock-up è stato realizzato a supporto della comprensione dei requisiti di interfaccia e non introduce requisiti ulteriori rispetto a quelli specificati nel presente documento.

<!-- ![Mock-up della pagina principale](img/mockup.png) -->

*Figura A.1 – Mock-up esemplificativo della pagina principale*
