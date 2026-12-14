# Scelte progettuali e valutazione del diagramma delle classi – Gestione delle prenotazioni

## Finalità del documento
Quanto scritto in questo testo è da intendersi come una descrizione delle scelte progettuali prese durante la stesura del diagramma delle classi per quanto riguarda la gestione delle prenotazioni. Perciò, qui non verranno riportate le descrizioni delle singole componenti ed i loro contratti: ciò è rintracciabili sia nel diagramma delle classi (codice puml incluso) sia nella documentazione che accompagna il codice Java. E' possibile, però, notare la presenza di riferimenti all'SRS (*Software Specification Requirements*) laddove ciò possa motivare alcune scelte.

## 1. Organizzazione architetturale e separazione delle responsabilità
Il modello architetturale seguito per la stesura dei diagrammi delle classi è coerente col dominio del problema. Infatti, trattandosi di un sistema con interfaccia utente, l'uso del modello MVC (*Model-View-Controller*) consente non solo una più semplice implementazione del sistema, ma è anche concorde col principio di *separazione delle responsabilità*. Dividendo, dunque, il problema, in 3 macro-aree: modello, view e controller, è possibile ridurre la ridondanza del codice e favorire la manutenibilità dello stesso. Esempio di ciò è la possibilità di modificare l'interfaccia utente senza dover apportare alcuna modifica al model.

Il controller è l'entità la cui responsabilità è l'interfacciamento tra la view ed il model, in esso vengono realizzati i bindings ed impostati i comportamenti degli elementi grafici. Il modello comprende le entità del dominio: il registro che coordina le operazioni sulle prenotazioni e i servizi di supporto alla validazione, alla ricerca, alla persistenza e alle notifiche. Le viste sono pensate per la presentazione e l'acquisizione dei dati.

Le classi comprese nel package `Esterno` fanno riferimento ad elementi definiti dagli altri membri del gruppo e, pertanto, sono al di fuori dalla seguente discussione.
Sempre sulla scia del principio di *separazione delle responsabilità* si è deciso di dividere i diagrammi del model in 6 gruppi: `Prenotazioni`, `Persistenza`, `Validazione`, `Filtri`, `Notifica` ed `Eccezioni`. Ognuno di essi è presentato singolarmente (con le necessarie dipendenze) ed in viste (aree funzionali). Ciò è in accordo con lo spirito dei diagrammi UML che piuttosto che alla completezza (criterio cui si è badato con particolare attenzione durante la progettazione dei diagrammi), mirano alla *semplicità* e all'intuitività della visione.   

## 2. Modellazione del dominio

### Generalizzazione e rappresentazione delle ricorrenze
Il nucleo del modello, ovverosia la prenotazione, è stato progettato mediante generalizzazione di una classe astratta (*Prenotazione*). Ciò, sebbene rappresenti una dipendenza aggiuntiva, permette un trattamento uniforme dei dati senza doverne conoscere la reale tipologia (*Singola o Ricorrente*) e, allo stesso tempo, migliora il codice secondo il principio *DRY* (*Don't Repeat Yourself*), in quanto la struttura comune alle due specializzazioni viene indicata una sola volta, lasciando alle sottoclassi la libertà di estenderla aggiungendo campi o operazioni. Vantaggi di tale scelta sono riscontrabili nella maggior parte delle operazioni descritte nei diagrammi, dove si nota l'assenza di funzionalità duplicate dedicate a svolgere le medesime operazioni ma su dati specifi (*prenotazione singola* e *prenotazione ricorrente*). In aggiunta, si è tenuto conto, durante la progettazione, del *principio di Liskov*.

Per le prenotazioni ricorrenti si è scelto di definire un univo oggetto generale piuttosto che un oggetto per ogni occorrenza. Ciò, oltre che avere positive ripercussioni per quanto riguarda la gestione della memoria (si ha un oggetto anziché una molteplicità), è in accordo col principio *KISS* (*Keep It Simple, Stupid*).
Ciò, però, non è da intendersi come l'impossibilità di operare con le singole occorrenze: poiché una prenotazione ricorrente riguarda un singolo giorno della settimana, è possibile riferirsi ad una sua occorrenza specificandone la data. Proprio per questo motivo la rappresentazione delle date escluse (utile per la cancellazione delle occorrenze) è realizzata mediante un'interfaccia di tipo `Set`.


### Identità e versionamento delle serie
Per poter identificare una serie ed applicare su di essa operazioni di confronto si è scelto di non basarsi sul suo contenuto ma su un codice *UUID*. Trattandosi di un dettaglio tecnico non è stato inserito ciò all'interno dell'SRS che continua a far riferimento alle operazioni di confronto senza specificare il criterio di uguaglianza.
La scelta di non basarsi sul contenuto di una prenotazione è legata alla sua instabilità; è infatti possibile modificare lo stato di una prenotazione mediante le opportune operazioni.

Per le prenotazioni ricorrenti, in aggiunta, è stato introdotto un identificativo di serie. Ciò perché, a seguito di operazioni di modifica e cancellazione, è necessario che lo storico rimanga in memoria senza alterazioni e che le date future cambino. Per rappresentare ciò senza dover eseguire complesse operazioni sugli archivi, si è scelto di preservare lo storico facendo rimanere in vita la prenotazione in esame (alle cui date escluse si aggiungono quelle non ancora passate), e di modificarne il comportamento futuro creandone una nuova. La nuova prenotazione avrà un *id* diverso dalla prenotazione originale ma un *id di serie* coincidente con esso (ciò è possibile perché è stato pensato un *overload* del costruttore). 
Per le operazioni di modifica, nel caso in cui la prenotazione sià già iniziata, si è prevista, in accordo con l'*SRS*, l'impossibilità di agire sulla data di inizio.

### Relazioni tra gli elementi del dominio
La relazione con aule e docente è modellata come aggregazione: si suppone, dunque, che tali entità siano indipendenti dalla prenotazione (è dunque possibile associarle a più prenotazioni). Sorte diversa ha avuto la fascia oraria, che è modellata come composizione: ciò vuol dire che, nel nostro modello, una fascia oraria non è considerata come un'entità con un ciclo di vita autonomo (la rimozione della prenotazione comporta la rimozione della fascia oraria). 

Il tipo di attività e lo stato di una prenotazione sono modellati mediante enumerazioni, ciò permette la definizione di un insieme di possibilità (dominio) finite.
In particolar modo, per le attività ciò è coerente col *DF-15.1*; mentre per lo stato ciò è coerente con quanto indicato nel *Glossario* dell'SRS.

Per i dati temporali si è scelto di utilizzare `LocalDate` per rappresentare i giorni e `LocalTime` per rappresentare gli orari. Ciò riduce la quantità di informazioni non necessarie che le entità devono trattare. La sorgente temporale corrente è espressa, in accordo con quanto indicato negli NFC, da `Clock`.

### Responsabilità della fascia oraria
La classe `FasciaOraria` concentra a sé la responsabilità della rappresentazione dell'intervallo giornaliero. In essa è rappresentato l'orario di inizio e di fine attività. Ciò è in accordo coi principi di *Single Responsibility* e *DRY* (*Don't Repeat Yourself*) in quanto il controllo per la sovrapposizione oraria avviene solo qui anziché essere disseminata in più punti del codice.

Sempre in merito al controllo delle sovrapposizione è oppportuno evidenziarne la logica di funzionamento e di relazioni: il controllo orario è responsabilità di `FasciaOraria`, il controllo giornaliero (che comprende quello orario) è a carico di `Prenotazione`. Per entrambi la logica seguita è coerente con *NFC-2* e *NFC-3* il cui caso limite è il seguente: due intervalli che condividono un estremo di cui per l'uno è il finale mentre per l'altro è l'iniziale, non sono da considerare come sovrapposti.

## 3. Coordinamento delle operazioni e servizi applicativi

### Registro delle prenotazioni
`RegistroPrenotazioni` è il punto di coordinamento delle operazioni sulle operazioni: esso ha accesso all'archivio permenente e gestisce la collezione, aggiornata, delle prenotazioni. La motivazione per la quale si è scelto di inserire in un'unica classe molteplici operazioni non legate (almeno non strettamente) da una diretta necessità funzionale è la riduzione della riscrittura dei medesimi controlli e funzioni in luoghi diversi del sistema (es. controller) in accordo col principio *DRY*. Il prezzo di tale consistenza è una coesione di livello quantomeno (è vero che sebbene diverse, le operazioni mirano ad un unico obiettivo: la consistenza dell'archivio) *comunicazionale*: in una stessa classe sono presenti operazioni che agiscono su una stessa tipologia di dati.

Il controllo sulle sovrapposizioni qui presente è da intendersi come un'ulteriore livello di generalizzazione di quello già descritto nella classe `Prenotazione`. Lì, infatti, il controllo avveniva tra due prenotazioni, qui, invece, il controllo avviene su tutte le prenotazioni salvate in archivio. Ciò non viola il principio *DRY* in quanto le 3 implementazioni ricoprono ambiti diversi con controlli diversi.

Può essere interessante notare che in un'operazione di modifica la prenotazione originale non può essere inclusa nel confronto con la nuova struttura, altrimenti il sistema percepirebbe un possibile sostituto come un conflitto con sé stesso. Proprio per questo motivo si è pensato di ricorrere allo schema di *prenotazione candidata* e *prenotazione da ignorare*

Nel caso di serie ricorrenti, tutte le istanze coinvolte vengono prese in considerazione durante la verifica delle sovrapposizioni. Seguendo quanto espresso in *A-6*, un conflitto che coinvolge solo un'istanza porta al rifiuto dell'intera operazione, escludendo la possibilità di registrare la serie parzialmente. In questa situazione, l'integrità dell'operazione ha la priorità sulla sua esecuzione parziale.

### Validazione
La validazione sostanziale dei dati di una prenotazione avviene nell'area di validazione. In particolar modo, il validatore delle prenotazione è un'implementazione dell'interfaccia generica `Validatore<T>`. Si è scelto qui ed altrove di ricorrere alle interfacce per il principio di *inversione delle dipendenze*: le dipendenze tra i moduli sono mediate da interfacce piuttosto che da classi, con ovvi vantaggi sulla manutenibilità del sistema (le dipendenze sono rispetto ad un contratto e non rispetto alla sua implementazione). L'uso dei tipi generici è, inoltre, concorde al principio *DRY* (*Don't repeat yourself*).

### Ricerca tramite filtri
Le stesse considerazioni fatte per la validazione sono da applicare alla ricerca le cui classi sono implementazioni dell'interfaccia `Filtrabile`. Ogni filtro (implementazione dell'interfaccia) incapsula un solo criterio di confronto, ad esempio aula, docente, tipo di attività, fascia oraria o data d'inizio. Questa organizzazione favorisce la coesione funzionale delle singole classi e permette di aggiungere nuovi criteri senza modificare la logica generale del registro.

### Persistenza
La persistenza è separata dalla gestione in memoria. L'interfaccia generica `Archivio<T>` definisce un contratto essenziale per il salvataggio e il caricamento, senza imporre una particolare tecnologia o un formato (*inversione delle dipendenze*). Il tipo generico, come nei casi già visti, permette il riuso dell'interfaccia per diverse tipologie di dati.

La presenza di tale modulo è in accordo coi requisiti sulla persistenza difiniti dall'SRS e, in particolare, si svolge secondo le modalità stabilite in *NFC-16*, *NFC-17*, *NFC-20* e *NFC-21*.

## 4. Presentazione e coordinamento tramite MVC

### Separazione tra viste e logica applicativa
Le viste usate per la gestione della prenotazioni sono due: una per la consultazione, in forma tabellare, delle prenotazioni, ed una per l'inserimento e la modifica delle prenotazioni. L'uso di viste separate per svolgere attività diverse è in accordo con le buone pratiche di sviluppo di un'interfaccia utente che mirano a non sovraccaricare di stimoli l'utente del sistema.

Le viste incapsulano i componenti JavaFX e ne espongono, mediante metodi, soltanto le funzionalità necessarie al controller (proprietà e setter degli handler). In questo modo si riduce il livello di accoppiamento tra i moduli e si enfatizza il principio dell'*incapsulamento*. 
La presenza di proprietà osservabili e di metodi per impostare il comportamento dei pulsanti è in accordo col pattern *MVC*: è possibile impostare le azioni di un pulsante in maniera indipendente dalla view.

### Responsabilità dei controller
Così come le view, sono stati progettati 2 controller:
- `PrenotazioneController`, assegnata alla schermata di consulatazione delle prenotazioni
- `FormPrenotazioneController`, assegnata alla schermata di inserimento e modifica delle prenotazioni.

## 5. Notifiche ed effetti esterni
L'interfaccia `Notificatore` definisce il comportamento per l'invio di una notifica, mentre `NotificaEmail` ne fornisce un'implementazione concreta mediante e-mail; le proprietà del mail server sono lette da file mediante `ConfigurazioneMail`. 
Per evitare il *freezing* dell'interfaccia utente si è scelto di usare un meccanismo di invio **asincrono** mediante la *concurrent* api di JavaFX. In particolar modo, sono stati definiti il Task `TaskInvioEmail` ed il servizio `ServiceInvioEmail`. Tale meccanismo è usato dai controller per comunicare ai docenti l'inserimento e la cancellazione di prenotazioni.

La configurazione del mail server, come prescritto dalle buone pratiche di progettazione, è a sua volta separata dalla logica di invio: `ConfigurazioneMail` raccoglie i parametri necessari e permette di verificarne la completezza. Per far fronte al caso di configurazione invalida/incompleta, è stata ideata la classe `NotificatoreDisabilitato`, una versione *vuota* del NotificatoreEmail.

Come stabilito in *NF-25*, l'invio con successo delle notifiche è indipendente dal corretto compimento dell'operazione richiesta dall'utente.

## 6. Coesione e accoppiamento

### Valutazione della coesione
- **Modello del dominio**. La coesione è funzionale: dati e operazioni sono raccolti intorno alla rappresentazione della prenotazione, delle sue occorrenze e dell'intervallo orario. La specializzazione concentra nelle sottoclassi soltanto le differenze tra prenotazione singola e ricorrente.

- **`RegistroPrenotazioni`.** La coesione è soprattutto comunicazionale. Le operazioni sono diverse, ma agiscono sullo stesso insieme di prenotazioni e concorrono a mantenerne la consistenza dell'archivio.

- **Validazione e filtri.** Le classi hanno una coesione funzionale.

- **Persistenza.** Le classi hanno una coesione funzionale.

- **Viste.** La coesione è funzionale.

- **Controller.** Hanno una coesione funzionale dovuta alla presenza di due controller con conseguente *separazione delle responsabilità*. Infatti, ogni controller gestisce soltanto le operazioni inerenti la view cui sono associati senza curarsi di altro.

- **Notifiche ed eccezioni.** La coesione è funzionale.

### Valutazione dell'accoppiamento
L'accoppiamento tra le classi assume varie sfaccettature a seconda degli elementi presi in esame. Senza dubbio, però, si può affermare che laddove richiesto, l'accoppiamento è stato delineato per essere il più basso possibile (es. accoppiamento per Dati per quanto riguarda la comunicazione all'interno del package di notifica).

Un punto di forza dei diagrammi qui modellati è l'uso delle interfacce generiche, in accordo col principio di *inversione delle dipendenze*: ciò riduce le dipendenze ai contratti e non alle implementazioni.

I controller sono accoppiati col `RegistroPrenotazioni` senza l'uso delle interfacce: ciò è dovuto alla dimensione del sistema che, dovendo trattare solo prenotazioni, non richiede, almeno per il momento, la definizione di un'interfaccia; resta però possibile la sua aggiunta in future versioni del sistema. 

### Ulteriori note
L'uso di molteplici interfacce (`Filtrable`,`Archivio`,`Validatore`) è in accordo col principio di *segregazione delle interfacce*.
Esaminando con attenzione i diagrammi di sequenza e il codice, è possibile notare la volontà di perseguire anche il principio di *robustezza*: garantire, anche nel caso di violazione del contratto da parte del chiamante, la validità delle invarianti.

Esaminando i diagrammi delle classi, di sequenza, e i codici Java, è possibile verificare anche l'aderenza al principio della *minima sorpresa*: laddove non presente una convenzione standard (o presenti convenzioni dissonanti, ad esempio nella definizione delle chiamate sincrone/asincrone nei diagrammi di sequenza), è stata specificata la convenzione adoperata e la si è seguita; laddove già presente una convenzione standard (nomi dei getter, dei setter, ect), ci si è attenuti ad essa. 