# Documento di Specifica dei Requisiti

## Prenotazione aule

**Progetto di gruppo — Ingegneria del Software**

| | |
|---|---|
| **Data** | 30 novembre 2026 |
| **Gruppo** | 4 |
| **Stato** | Specifica consolidata post-intervista |

*Base documentale: verbale dell’intervista del 25/09/2026; Ingegneria del Software.*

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
| BF | Business Flow |Processi completi che portano a un obiettivo dell’utente/azienda. |
| IF | Individual Functionality | |
| DF | Dati e formati | |
| UI | Interfaccia utente | |
| IS | Interfacce con altri sistemi | |
| FC | Requisiti non funzionali e vincoli | |

### Priorità

- **MUST**: requisito necessario; la sua assenza compromette l’utilizzabilità o un’esigenza essenziale espressa dal cliente.
- **SHOULD**: requisito importante ma rinviabile senza rendere inutilizzabile il sistema.

### Attori e stakeholder

| Attore / stakeholder | Ruolo |
|---|---|
| | |
| | |
| | |

### Funzionalità previste

- gestione delle aule: inserimento, modifica, cancellazione e visualizzazione della lista;
- ricerca di un’aula per nome, codice identificativo o capienza minima;
- gestione dei docenti: inserimento, modifica, cancellazione e visualizzazione della lista ordinata per cognome e nome;
- ricerca di un docente per cognome o codice identificativo;
- ricerca delle aule disponibili in una data e fascia oraria;
- inserimento di prenotazioni singole o ricorrenti con cadenza settimanale e relativa data di termine;
- visualizzazione delle prenotazioni ordinate per data e ora, con filtro per aula o per docente;
- cancellazione di una singola prenotazione oppure di tutte le prenotazioni future di una serie ricorrente;
- controllo delle sovrapposizioni tra prenotazioni, sia per l’aula sia per il docente;
- salvataggio e caricamento dell’archivio (aule, docenti, prenotazioni) su file;
- interfaccia grafica (GUI) per l’accesso a tutte le funzionalità.


---

## 2. Requisiti funzionali

[↩ Torna al sommario](#sommario-rapido)

Questa sezione applica la categorizzazione seguendo la documentazione fornita:

 I Business Flow descrivono i processi aziendali, ovvero le macro-operazioni che uniscono più funzioni elementari per raggiungere un obiettivo finale. 
 
 Le Individual Functionality sono state scomposte in requisiti atomici e descritte con il template strutturato. 
 
 Dati, interfacce utente e integrazioni sono riportati separatamente per evitare accorpamenti e duplicazioni.

### 2.1 Business Flow (BF)

| Codice | Nome | Priorità | Descrizione | Casi d’uso |
|---|---|---|---|---|
| BF-1 | | | | |
| BF-2 | | | | |

### 2.2 Individual Functionality (IF) — schede strutturate

#### IF-1.1 – *Inserimento di una prenotazione*

| Identificatore | Categoria | Priorità | Fonte |
|---|---|---|---|
| IF-1.1 |Individual Functionality (IF)|MUST|Documentale: P.18|

| Campo | Descrizione |
|---|---|
| **Nome** | Inserimento di una prenotazione|
| **Descrizione** | Il sistema deve permettere all'utente, su richiesta di un docente, la registrazione di una prenotazione per un'aula. La prenotazione può avere valenza singola o periodica; ciò può essere definito tramite apposita checkbox. La periodicità di una prenotazione è da intendersi con periodo settimanale rispetto alla data di inizio attività (es. la data di inizio corrisponde ad un Lunedì, perciò tutti i Lunedì fino alla data di termine (inclusa) sono da considerarsi prenotati)|
| **Input** | Aula richiesta<br>Docente responsabile della richiesta<br>Tipo di attività da svolgere<br>Denominazione dell'attività<br>Data e ora di inizio e fine occupazione<br>Flag di ricorrenza settimanale<br>Nel caso di attività periodica, sarà necessaria anche la sua data di termine|
| **Output** | In caso di successo, verrà mostrato all'utente un messaggio di conferma della registrazione; in caso di fallimento verrà mostrato un messaggio che ne indicherà la causa che potrà essere: 1. l'esito negativo dalla validazione prodotta da *IF-1.2*<br> 2. un errore durante il salvataggio dei dati come descritto dalla *DF-1.2*<br> 2.1. in tale circostanza verrà mostrato "Errore di salvataggio: la prenotazione non è stata registrata"|
| **Elaborazione** | Acquisizione dei dati; applicazione dei controlli di validità come descritto nella *IF-1.2*; registrazione della prenotazione nell'archivio del sistema|
| **Precondizioni** | Il docente e l'aula devono essere già presenti nell'archivio del sistema; il periodo accademico deve essere stato configurato con *IF-1.3*|
| **Postcondizioni** | In caso di successo verrà istanziata una nuova prenotazione (singola o periodica) nel sistema; in caso di fallimento, l'archivio rimarrà invariato: nessuna prenotazione verrà dunque registrata|
| **Effetti collaterali** |Visualizzazione della rappresentazione grafica (*UI-3*) della prenotazione nell'apposita sezione definita dall'interfaccia grafica|
| **Requisiti/Dati necessari** | DF-1.1, DF-1.2, DF-1.3, IF-1.2, IF-1.3|
| **Casi d'uso correlati** | **da definire**|


#### IF-1.2 – *Validazione dei dati della prenotazione*

| Identificatore | Categoria | Priorità | Fonte |
|---|---|---|---|
| IF-1.2 |Individual Functionality (IF)|MUST|Documentale: P.18; Intervista|

| Campo | Descrizione |
|---|---|
| **Nome** | Validazione dei dati di una prenotazione|
| **Descrizione** | Il sistema deve verificare la correttezza formale e sostanziale dei dati inseriti durante la fase di registrazione di una prenotazione.|
| **Input** | Aula richiesta<br>Docente responsabile della richiesta<br>Tipo di attività da svolgere<br>Denominazione dell'attività<br>Data e ora di inizio e fine occupazione<br>Flag di ricorrenza settimanale<br>Nel caso di attività periodica, sarà necessaria anche la sua data di termine|
| **Output** |Verrà prodotto, in uscita, l'esito della validazione (successo/fallimento); in caso di fallimento, all'esito, ne verrà allegata la motivazione, una tra: campo non compilato, formato del campo errato, aula già occupata, docente già impegnato in altre attività, data di inizio o di termine al di fuori del calendario accademico, data di inizio attività nel passato, intervallo orario non valido, giorno non valido|
| **Elaborazione** | a. I campi di input (fuorché *data di termine*) devono essere non nulli; il campo *data di termine* non deve essere nullo nel caso di prenotazione periodica<br>b. Tutti i campi devono essere espressi nel formato corretto, come descritto in *DF-1.5*<br>c. L'aula, nella fascia oraria specificata, deve risultare libera; due intervalli che hanno un estremo in comune non si considerano sovrapposti<br>d. Il docente, nella fascia oraria specificata, non deve avere nessun'altra aula prenotata a suo nome<br>e. La data di inizio occupazione non può essere antecedente a quella di inizio delle attività accademiche, e quella di fine occupazione  non può essere successiva a quella di fine delle attività accademiche<br>f. La data di inizio occupazione non può precedere quella corrente<br>g. La data e l'ora di inizio occupazione devono precedere quelle di fine occupazione<br>h. Il giorno in cui verrà svolta l'attività deve essere compreso tra il Lunedì ed il Venerdì (inclusi)<br>i. Nel caso di prenotazioni periodiche, i punti *c* e *d* devono essere verificati per ogni occorrenza|
| **Precondizioni** | E'  stata avviata la procedura di registrazione di una prenotazione; è stato configurato il periodo accademico con la *IF-1.3*|
| **Postcondizioni** | L'archivio non viene modificato. L'esito della validazione è reso disponibile alla *IF-1.1*|
| **Effetti collaterali** | Nessuno |
| **Requisiti/Dati necessari** | DF-1.1, DF-1.2, DF-1.4, DF-1.5|
| **Casi d'uso correlati** | **Da definire**|

#### IF-1.3 – *Configurazione del periodo delle attività accademiche*

| Identificatore | Categoria | Priorità | Fonte |
|---|---|---|---|
| IF-1.3 | Individual Functionality (IF) | MUST | Intervista |

| Campo | Descrizione |
|---|---|
| **Nome** | Configurazione del periodo delle attività accademiche |
| **Descrizione** | Il sistema deve permettere all'utente di definire e modificare la data di inizio e la data di fine delle attività accademiche (necessarie ad *IF-1.2* per validare i dati ricevuti in input)|
| **Input** | Data di inizio delle attività accademiche<br>Data di fine delle attività accademiche |
| **Output** | In caso di successo, un messaggio di conferma; in caso di fallimento, un messaggio con la causa (formato errato, data di inizio successiva a quella di fine, prenotazioni esistenti fuori dal nuovo periodo, errore di salvataggio) |
| **Elaborazione** | a. Le due date devono essere presenti e in accordo al formato descritto in *DF-1.5*<br>b. La data di inizio deve precedere (o coincidere con) quella di fine<br>c. Nessuna prenotazione esistente deve cadere fuori dal nuovo periodo<br>d. Salvataggio delle date in modo persistente (come da *DF-1.2*) |
| **Precondizioni** | Nessuna |
| **Postcondizioni** | In caso di successo, per le successive validazioni delle date verranno usate quelle aggiornate; in caso di fallimento, il periodo memorizzato rimarrà invariato |
| **Effetti collaterali** | Nessuno |
| **Requisiti/Dati necessari** | DF-1.1, DF-1.2, DF-1.4, DF-1.5 |
| **Casi d'uso correlati** | Nessuno |

### 2.3 Requisiti relativi ai dati e ai formati (DF)

| Codice | Requisito | Categoria | Priorità | Descrizione | Fonte |
|---|---|---|---|---|---|
| DF-1.1 | Dati di una prenotazione | Data & Format| MUST | Il sistema deve memorizzare, in merito ad una prenotazione: l'aula richiesta, il docente richiedente, il tipo di attività da svolgere, la denominazione dell'attività, la data e l'ora di inizio e fine attività, l'eventuale periodicità settimanale della stessa e, nel caso di prenotazione con ricorrenza settimanale, la data di termine della ricorrenza|Documentale: P.18|
| DF-1.2| Persistenza dei dati di una prenotazione| Data & Format| MUST| Il sistema deve memorizzare i dati di una prenotazione in un file allocato nella memoria secondaria| Documentale: P.18|
| **DF-1.3**| Livello di protezione dei dati della prenotazione| Data & Format| Should| Il sistema dovrebbe salvare i dati di una prenotazione in chiaro, senza applicare ad essi alcuna cifratura| Intervista|
| **DF-1.4**| Dati circa le attività accademiche| Data & Format| MUST| Il sistema deve disporre dei dati di inizio e fine attività accademiche, memorizzati in maniera persistente| Intervista|
|**DF-1.5**| Formati dei dati della prenotazione | Data & Format| MUST| Aula: in accordo con la **aggiungere riferimento al DF dell'aula (slide 16)**<br> Docente: **aggiungere riferimento al DF del docente(slide 16)**<br> Tipo di attività: *lezione*, *esame*, *seminario*,*altro*<br> Denominazione attività: *testo non vuoto*<br> Data:*gg/mm/aaaa*<br> Ora:*hh:mm (formato a 24 ore)*<br>| Intervista|

### 2.4 Requisiti dell’interfaccia utente (UI)

| Codice | Requisito | Categoria | Priorità | Descrizione | Fonte |
|---|---|---|---|---|---|
| UI-1 | Modulo di inserimento di una prenotazione| User Interface| MUST | La GUI deve fornire all'utente un modulo per l'inserimento di una prenotazione (*IF-1.1*). Essa deve permettere la scelta del docente, dell'aula e del tipo di attività da un elenco di voci provenienti da quelle precedetemente immessi nel sisteme, dei campi di testo per la specifica del nome dell'attività, delle aree per la selezione della date di inizio e delle ore nelle quali si svolgeranno le attività, ed una checkbox per definire la periodicità della prenotazione. Se la checkbox non è selezionata non deve essere possibile selezionare una data di termine| Documentale: P.18 |
| UI-2 | Presentazione degli esiti delle operazioni| User Interface| MUST | La GUI deve presentare all'utente attraverso dei Pop-up dei messaggi circa l'esito dell'operazione che è stata completata | Intervista |
| UI-3| Riepilogo delle prenotazioni | User Interface | MUST | Il sistema deve disporre di una schermata nella quale sono rappresentate tutte le prenotazioni registrate| Intervista |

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
| FC-1 |Interfaccia grafica | MUST | Il sistema deve fornire all'utente un'interfaccia grafica attraverso la quale l'utente possa interagire con le funzionalità IF descritte nell'SRS | Documentale: P.18 | Ogni IF è eseguibili attraverso l'interfaccia utente|

---

## 4. Casi d’uso — descrizione testuale

[↩ Torna al sommario](#sommario-rapido)

<!-- Inserire il diagramma: salvare l'immagine in docs/requisiti/img/ e togliere il commento alla riga seguente -->
<!-- ![Diagramma dei casi d’uso](img/diagramma-casi-uso.png) -->

*Figura 4.1 – Diagramma dei casi d’uso*

*(Il codice relativo si trova nella cartella condivisa)*

### Descrizione del diagramma dei casi d’uso

*(da completare)*

### UC-01 – *(nome del caso d’uso)*

| Campo | Descrizione |
|---|---|
| **Attori partecipanti** | |
| **Precondizioni** | |
| **Postcondizioni** | |
| **Flusso normale** | |
| **Flussi alternativi** | |
| **Requisiti correlati** | |

---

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

La seguente schermata costituisce una rappresentazione illustrativa e non vincolante dell’interfaccia. Il mock-up è stato realizzato a supporto della comprensione dei requisiti di interfaccia e non introduce requisiti ulteriori rispetto a quelli specificati nel presente documento.

<!-- ![Mock-up della pagina principale](img/mockup.png) -->

*Figura A.1 – Mock-up esemplificativo della pagina principale*
