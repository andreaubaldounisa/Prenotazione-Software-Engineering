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
| Segretario | Attore primario | Utente della segreteria didattica che, dopo l'autenticazione, consulta aule e docenti e gestisce le prenotazioni. |
| Segretario Amministratore | Attore primario (specializzazione del Segretario) | Segretario con privilegi aggiuntivi: oltre alle funzioni del Segretario, gestisce le anagrafiche di aule e docenti (inserimento, modifica, cancellazione), il periodo delle attività accademiche e gli account dei segretari. |
| Mail Server | Attore secondario («sistema») | Sistema di posta elettronica esterno che recapita al docente la ricevuta di inserimento, modifica o cancellazione di una prenotazione. |
| Docente | Stakeholder (non attore) | Responsabile delle prenotazioni; non accede all'applicazione, ma riceve le ricevute via e-mail. |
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
| Data e ora | Le date sono espresse nel formato `AAAA-MM-GG`, gli orari nel formato `HH:MM` su 24 ore. |
| Segretario | Utente autenticato che consulta le anagrafiche e gestisce le prenotazioni. |
| Segretario Amministratore | Segretario con privilegi aggiuntivi su anagrafiche, periodo accademico e account. |
| Account | Credenziali (username e password) e ruolo associati a un segretario. |
| Ricevuta | Messaggio e-mail inviato al docente con il riepilogo della prenotazione inserita, modificata o cancellata. |

#### Assunzioni

| ID | Questione | Opzioni valutate | Scelta e motivazione | Impatto |
|---|---|---|---|---|
| A-1 | La traccia prevede la ricerca del docente «per codice identificativo», ma tra i dati del docente non figura alcun codice. | (a) Introdurre un campo matricola; (b) interpretare il codice come l'e-mail istituzionale. | (b): la traccia elenca come dati del docente la sola e-mail univoca, nome e cognome; introdurre una matricola significherebbe aggiungere un dato non richiesto dal committente. | DF-2, DF-10 |
| A-2 | La traccia qualifica l'e-mail come «istituzionale» senza definire il criterio. | (a) Nessun controllo sul dominio; (b) verifica del dominio di ateneo. | (b) con dominio configurabile (es. `unisa.it`): rende verificabile l'aggettivo «istituzionale» senza legare il sistema a un solo ateneo. | DF-12 |
| A-3 | Trattamento di maiuscole/minuscole e spazi nel confronto degli identificativi. | (a) Confronto esatto; (b) confronto che ignora maiuscole/minuscole e spazi esterni. | (b): evita duplicati apparenti come `Mario.Rossi@unisa.it` e `mario.rossi@unisa.it`, che il committente considererebbe lo stesso docente. | DF-6, DF-10 |
| A-4 | Univocità del nome dell'aula. | (a) Nome univoco; (b) nome non univoco. | (b): la traccia impone l'unicità al solo codice identificativo; aule di edifici diversi possono legittimamente avere lo stesso nome. | DF-1, DF-6 |
| A-5 | Modificabilità degli identificativi (e-mail del docente, codice dell'aula). | (a) Identificativi immutabili; (b) modificabili se resta garantita l'unicità. | (b): la traccia richiede la modifica dei dati senza escludere gli identificativi; l'immutabilità sarebbe un vincolo non espresso dal committente. | DF-6, DF-10, DF-14 |
| A-6 | Postazione condivisa e differenziazione dei ruoli. | (a) Nessuna autenticazione, tutti gli utenti con gli stessi permessi; (b) autenticazione locale con due ruoli: Segretario e Segretario Amministratore. | (b): il committente ha indicato un PC condiviso tra segretari con funzioni diverse; le credenziali garantiscono che solo l'amministratore modifichi anagrafiche, periodo accademico e account. | IF-0.1, IF-0.2, UC-01, UC-02 |
| A-7 | Accesso dei docenti alle prenotazioni effettuate. | (a) Accesso diretto dei docenti all'applicazione; (b) invio automatico di una ricevuta tramite Mail Server. | (b): soluzione indicata dal committente; mantiene l'applicazione standalone e dà al docente una prova di quanto richiesto. | IS-1, UC-23 |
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
| BF-1 | | | | |
| BF-2 | | | | |

### 2.2 Individual Functionality (IF) — schede strutturate

#### IF-1.1 – *(nome del requisito)*

| Identificatore | Categoria | Priorità | Fonte |
|---|---|---|---|
| IF-1.1 || | |

| Campo | Descrizione |
|---|---|
| **Nome** | |
| **Descrizione** | |
| **Input** | |
| **Output** | |
| **Elaborazione** | |
| **Precondizioni** | |
| **Postcondizioni** | |
| **Effetti collaterali** | |
| **Requisiti/Dati necessari** | |
| **Casi d'uso correlati** | |

### 2.3 Requisiti relativi ai dati e ai formati (DF)

| Codice | Requisito | Categoria | Priorità | Descrizione | Fonte |
|---|---|---|---|---|---|
| DF-1 |Anagrafica Aula |Dati |MUST |Il sistema memorizza per ogni aula: C.I. univo, nome, edificio, piano e capienza (n. posti). |Documentazione PDF |
| DF-2 |Anagrafica Docente |Dati |MUST |Il sistema memorizza per ogni dcoente: e-mail istituzionale univoca, nome e cognome. | Documentazione PDF|
| DF-3 |Dati Prenotazione |Dati |MUST |Il sistema deve memorizzare per ogni prenotazione: aula, docente, orario inizio/fine, e se la prenotazione è ricorrente anche una data di terminazione della ricorrenza. |Documentazione PDF
| DF-4 |Formati Archivio | Formati|MUST |Il sistema deve salvare in modo persistente l'intero archivio(aule,docenti e prenotazioni) su un file locale |Documentazione PDF |
| DF-5 | | | | | |

### 2.4 Requisiti dell’interfaccia utente (UI)

| Codice | Requisito | Categoria | Priorità | Descrizione | Fonte |
|---|---|---|---|---|---|
| UI-1 | | | | | |
| UI-2 | | | | | |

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
| FC-1 | | | | | |
| FC-2 | | | | | |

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
' Incolla qui il tuo codice PlantUML
title Diagramma dei casi d'uso - UniSpace (Gruppo 4)
left to right direction
skinparam shadowing false
skinparam defaultFontName Arial
skinparam actorStyle awesome

actor "Segretario" as SEG
actor "Segretario\nAmministratore" as ADM
actor "Mail Server" as MAIL <<sistema>>

SEG <|-- ADM
...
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
   - `UC-15 Inserisci prenotazione` e `UC-20 Modifica prenotazione` includono `UC-17 Verifica sovrapposizioni`, che controlla che né l'aula né il docente siano già impegnati nella stessa fascia oraria. Per una prenotazione ricorrente il controllo riguarda ogni occorrenza della serie (A-7). Nella modifica, la prenotazione originale è esclusa dal controllo.
   - `UC-15`, `UC-20` e `UC-21 Cancella prenotazione` includono `UC-23 Notifica docente via e-mail`, così la ricevuta del docente resta sempre coerente con l'archivio.
   - `UC-05 Cancella aula` e `UC-10 Cancella docente` includono `UC-13 Verifica prenotazioni collegate`: la cancellazione viene rifiutata se all'aula o al docente è associata almeno una prenotazione (A-6, DF-13).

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
| **Requisiti correlati** | IF-0.1, A-6 |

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
| | | | | |
| | | | | |

---

## Appendice A – Mock-up dell’interfaccia utente

[↩ Torna al sommario](#sommario-rapido)

La seguente tabella elenca le schermate previste per l'interfaccia grafica dell'applicazione UniSpace. I mock-up sono realizzati con **JavaFX Scene Builder** garantendo la compatibilità con il target Java 8.
| Schermata | Descrizione | File FXML (Scene Builder) |
|---|---|---|
| **01 – Dashboard Home** | Panoramica del sistema, contatori di riepilogo delle attività odierne, orario giornaliero e barra di monitoraggio utilizzo aule. | [`01_home.fxml`](../../prenotazioniSw/src/main/resources/01_home.fxml) |
| **02 – Prenotazioni e Disponibilità** | Visualizzazione dell'elenco prenotazioni ordinate per data e ora, filtri di ricerca disponibilità aule e categorizzazione colorata delle attività. | *In definizione* |
| **03 – Nuova Prenotazione** | Modulo per l'inserimento di prenotazioni singole o ricorrenti settimanali, con selezione di aula e docente e controllo sovrapposizioni. | *In definizione* |
| **04 – Gestione Aule** | Anagrafica e consultazione delle aule del dipartimento, con filtri per codice o capienza minima e pannello di modifica. | *In definizione* |
| **05 – Gestione Docenti** | Elenco docenti ordinato per cognome e nome, ricerca per e-mail istituzionale e pannello di inserimento/modifica anagrafica. | *In definizione* |

<!-- ![Mock-up della pagina principale](img/mockup.png) -->

*Figura A.1 – Mock-up esemplificativo della pagina principale*
