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

#### 1.1/1.2/1.3 - Funzionalità Aule
#### 2.1/2.2 - Funzionalità Docenti
#### 3.1/3.2 - Funzionalità Utenti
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


### 2.3 Requisiti relativi ai dati e ai formati (DF)

| Codice | Requisito | Categoria | Priorità | Descrizione | Fonte |
|---|---|---|---|---|---|
| DF-1 | | | | | |
| DF-2 | | | | | |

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
