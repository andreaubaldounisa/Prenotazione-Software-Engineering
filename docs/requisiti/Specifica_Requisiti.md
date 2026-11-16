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

L’applicazione ha lo scopo di gestire i docenti, le aule e le relative prenotazioni di un dipartimento universitario, offrendo uno strumento unico e affidabile per l’organizzazione dell’uso degli spazi didattici. Il sistema, dotato di interfaccia grafica (GUI), consente di gestire l’anagrafica delle aule (codice identificativo univoco, nome, edificio, piano e capienza) e dei docenti (e-mail istituzionale univoca, nome e cognome), con funzioni di inserimento, modifica, cancellazione, visualizzazione e ricerca. Consente inoltre di ricercare le aule disponibili in una data e fascia oraria, di inserire prenotazioni singole o ricorrenti con cadenza settimanale, di visualizzare le prenotazioni ordinate per data e ora filtrandole per aula o per docente e di cancellare una singola prenotazione oppure tutte le prenotazioni future di una serie ricorrente. Obiettivo primario del sistema è garantire l’assenza di sovrapposizioni: un’aula non può essere occupata contemporaneamente da più docenti e un docente non può trovarsi contemporaneamente in più aule. L’intero archivio (aule, docenti e prenotazioni) è salvato in modo persistente su file.

### Criterio di redazione dei requisiti

I requisiti sono stati affinati a partire dallo scenario e dalle risposte dell’intervista. Sono stati separati secondo il criterio di atomicità: ogni requisito di dettaglio descrive una sola funzione, caratteristica o vincolo. Le funzionalità individuali sono specificate con un template di linguaggio naturale strutturato; le altre categorie sono riportate in tabelle compatte. Ogni requisito dispone di identificatore, categoria, priorità e fonte.

| Prefisso | Categoria | Uso nel documento |
|---|---|---|
| BF | Business Flow | |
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

### Ambito incluso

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

### Fuori dallo scopo corrente

- autenticazione degli utenti, gestione di account e di ruoli o permessi differenziati;
- gestione di studenti, corsi di studio, orari didattici e piani di studio;
- invio di notifiche (e-mail o altro) a docenti o ad altri soggetti;
- ricorrenze diverse da quella settimanale (ad esempio giornaliere o mensili);
- gestione di più dipartimenti e accesso concorrente da più postazioni in rete;
- utilizzo di un database: la persistenza è realizzata esclusivamente su file;
- scelte implementative specifiche di linguaggio, framework o architettura, non imposte dalla traccia di progetto.

---

## 2. Requisiti funzionali

[↩ Torna al sommario](#sommario-rapido)

Questa sezione applica la categorizzazione usata durante l’intervista. I Business Flow descrivono i processi; le Individual Functionality sono state scomposte in requisiti atomici e descritte con il template strutturato; dati, interfacce utente e integrazioni sono riportati separatamente per evitare accorpamenti e duplicazioni.

### 2.1 Business Flow (BF)

| Codice | Nome | Priorità | Descrizione | Casi d’uso |
|---|---|---|---|---|
| BF-1 | | | | |
| BF-2 | | | | |

### 2.2 Individual Functionality (IF) — schede strutturate

Le schede seguenti usano un template fisso per rendere ogni requisito chiaro, indipendente, verificabile e tracciabile. Le fonti riportano scenario e/o codice della domanda di intervista da cui il requisito è stato ricavato.

#### IF-1.1 – *(nome del requisito)*

| Identificatore | Categoria | Priorità | Fonte |
|---|---|---|---|
| IF-1.1 | | | |

| Campo | Descrizione |
|---|---|
| **Descrizione** | |
| **Input** | |
| **Elaborazione** | |
| **Output** | |
| **Vincoli** | |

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
