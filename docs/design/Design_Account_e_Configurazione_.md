# UniSpace: le scelte di design per «Account e Configurazione»

*Gruppo 4, Ingegneria del Software, A.A. 2026/2027*

---

## Introduzione

Questa parte del progetto UniSpace riguarda due aree distinte. La prima è la gestione degli account dei segretari, che comprende l'accesso al sistema e i relativi privilegi, la visualizzazione e la rimozione degli account, il ripristino delle password e la chiusura della sessione. La seconda è la configurazione, che comprende il periodo delle attività accademiche, le festività e il dominio e-mail istituzionale dei docenti. Nell'interfaccia le due aree corrispondono alle schermate «Il mio account» e «Configurazione».

Il documento commenta i diagrammi che guideranno lo sviluppo: tre diagrammi delle classi (Model, View e Controller) e sei diagrammi di sequenza (UC-24, UC-25, UC-26, UC-27, UC-28, UC-30). Ogni scelta è motivata indicando il problema che risolve, le alternative scartate e il livello di coesione e accoppiamento che ne deriva, secondo i livelli e i principi presentati a lezione (slide delle Lezioni 09 e 15). Gli identificativi dei requisiti (per esempio NFC-17) rimandano al documento Specifica.

---

## L'architettura: MVC

Adottiamo il pattern Model-View-Controller perché separa tre componenti che mutano per ragioni diverse: il dominio con le sue regole (Model), l'interfaccia utente (View) e il coordinamento tra le due (Controller). La persistenza è di competenza del Model, ma resta astratta grazie all'interfaccia `Archivio<T>`.

![MVC della parte](../resources/diagrammiClassi/mvc_account_configurazione.svg)

Nel diagramma 1.1 le frecce continue indicano che un elemento conosce l'altro e ne invoca i metodi. Le frecce tratteggiate indicano invece una notifica, in cui chi la invia non conosce chi la riceve (nei diagrammi delle classi, al contrario, il tratteggio indica una dipendenza «usa»).

| Freccia | Come è realizzata |
| :---- | :---- |
| Controller → View | Il Controller riceve la View nel costruttore e, nei metodi `bindings()` e `setBehaviours()`, ne collega azioni, condizioni di abilitazione e testi |
| Controller → Model | Il Controller riceve il gestore e ne invoca le operazioni (`rimuovi()`, `salvaPeriodo()`, …) |
| View → Model | La View conosce soltanto i tipi che deve mostrare (`Account`, `Ruolo`) e non i gestori |
| View ⇢ Controller | Alla pressione di un pulsante la View esegue l'`EventHandler` fornito dal Controller, senza mantenere alcun riferimento al Controller stesso |
| Model ⇢ View | Quando lo stato cambia, il Model lo segnala tramite le proprietà osservabili di JavaFX (`accountCorrenteProperty()`, `ObservableList`); i collegamenti con la View sono creati dal Controller in `bindings()` |

Dal Model non parte alcuna freccia continua verso View o Controller: il Model ignora chi riceve le sue notifiche e pertanto non ne dipende. Utilizza le proprietà osservabili dei package `javafx.beans` e `javafx.collections`, che non richiedono la parte grafica, e per il resto dipende da due sole astrazioni, `Archivio<T>` e `ControlloCompatibilitaPeriodo`. Di conseguenza il Model può essere collaudato con JUnit senza avviare l'interfaccia (NFC-33). Esiste una sola eccezione, che dichiariamo tra i limiti: `Configurazione.toString()` utilizza `Formati`, una utility di presentazione. Al di fuori del triangolo si colloca `Main`, che fornisce a ogni Controller la propria View e il proprio gestore tramite il costruttore (UC-25) e reagisce alla variazione di `accountCorrenteProperty()` (UC-28). `Main` non compare nei diagrammi delle classi.

I diagrammi delle classi seguono la stessa suddivisione, con un diagramma per ciascun elemento del pattern.

---

## Il Model: account e accessi

![Model](../resources/diagrammiClassi/classi_account_configurazione_model.svg)

### Account, Ruolo e HashPassword

La classe `Account` rappresenta l'identità dell'utente (nome utente e ruolo) e le sue credenziali (sale e hash). Poiché tutti i suoi metodi operano sullo stesso account, la **coesione è funzionale**; dipendendo unicamente da `Ruolo`, l'**accoppiamento è per dati**. Le decisioni di progetto rilevanti sono tre.

La prima concerne la gestione della password. La classe `Account` non memorizza il segreto in chiaro, bensì esclusivamente il sale e l'hash (NFC-22). Una regola di sicurezza che dipende dalla corretta implementazione da parte degli sviluppatori risulta vulnerabile a errori umani; l'adozione di tale struttura dati impedisce invece a livello strutturale la memorizzazione involontaria del segreto in chiaro, poiché non esiste alcun attributo in cui conservarlo. I metodi getter di sale e hash sono pubblici in quanto necessari a `ArchivioAccountFile` per la scrittura su file; la tabella degli account, tuttavia, non li legge (UC-25).

La seconda concerne il ruolo. Abbiamo rappresentato il ruolo con un `enum Ruolo` anziché con un booleano `amministratore`, perché i ruoli costituiscono un insieme chiuso e nominato, estendibile senza modificare il tipo dell'attributo, e l'enum custodisce anche l'etichetta mostrata nell'interfaccia. I controlli sui privilegi sono concentrati nel metodo `isAmministratore()`.

La terza concerne l'ereditarietà. Dai casi d'uso emerge che il Segretario Amministratore specializza il Segretario, ma tale relazione descrive le autorizzazioni e non la struttura delle classi: gli attributi sono identici (DF-18), nessun metodo verrebbe ridefinito e l'ereditarietà non offrirebbe alcun beneficio di polimorfismo. Il ruolo, inoltre, viene assegnato alla registrazione in base allo stato del sistema (il primo account è amministratore, A-7), per cui sarebbe comunque necessaria una condizione `if` sia nella creazione sia nella deserializzazione. Infine, l'ereditarietà impone il rispetto del contratto della classe base (Lezione 15) senza apportare vantaggi al modello.

Gli attributi `nomeUtente` e `ruolo` sono dichiarati `final`. Le credenziali possono variare solo tramite `impostaCredenziali()`, impiegato nel ripristino della password: il metodo ha visibilità di package, ma poiché tutte le classi risiedono nello stesso package la restrizione rappresenta una convenzione e non una barriera effettiva (limite 7). Il comparatore `PER_NOME_UTENTE`, che ordina alfabeticamente senza distinguere le maiuscole (A-2), è una costante `static`: pur essendo affine a una variabile globale, essendo immutabile non genera accoppiamento per aree comuni.

Il calcolo dell'hash è affidato alla classe `HashPassword`. Se fosse incluso in `Account`, la classe di dominio dipenderebbe da `javax.crypto`, in violazione del principio di singola responsabilità (SRP); con la soluzione adottata, invece, `GestoreAccount` ignora i dettagli crittografici e un eventuale cambio di algoritmo resta confinato in un solo modulo. `HashPassword` è priva di stato (coesione funzionale, accoppiamento per dati). Le 10.000 iterazioni rappresentano un costo voluto, ma l'hash viene calcolato soltanto in fase di accesso, registrazione e ripristino, quindi la latenza risulta trascurabile. Il confronto tramite `MessageDigest.isEqual` protegge dai timing attack.

### GestoreAccount

La classe `GestoreAccount` costituisce l'unico punto di accesso all'elenco degli account e allo stato della sessione. I suoi metodi (`accedi`, `esci`, `registra`, `rimuovi`, `ripristinaPassword`) operano su `elencoAccount` e `accountCorrente`: la **coesione è comunicazionale**, perché i metodi condividono gli stessi dati senza tuttavia servire un unico compito (`esci()` interviene solo sulla sessione, `registra()` solo sull'elenco). L'**accoppiamento è per dati e verso astrazioni**.

Abbiamo valutato di separare la sessione dal registro introducendo una classe `Sessione`, ma `registra`, `rimuovi` e `ripristinaPassword` devono comunque verificare l'utente connesso (NFC-24): il gestore finirebbe per dipendere da `Sessione` e `Main` dovrebbe creare e collegare un numero maggiore di oggetti, senza alcuna riduzione dell'accoppiamento (KISS, YAGNI). Qualora i requisiti sulla sessione dovessero ampliarsi (per esempio con un timeout), la scelta andrà riesaminata.

Per la persistenza, `GestoreAccount` dipende da `Archivio<List<Account>>`, che viene fornito al costruttore insieme ai dati iniziali. Nei test è così possibile iniettare un archivio in memoria, oppure uno che solleva `ArchivioException` (NFC-17), senza toccare il file system. Il metodo `getElencoAccount()` restituisce una lista osservabile non modificabile: il Controller può collegarla alla tabella ma non può aggirare le regole di business, evitando l'accoppiamento per contenuti. La proprietà `accountCorrenteProperty()` è esposta in sola lettura.

I privilegi (NFC-24) sono verificati su due livelli: l'interfaccia disabilita i comandi riservati, ma il gestore controlla comunque `isAmministratoreAutenticato()`, in modo che la protezione resti valida anche se una futura View lasciasse per errore un pulsante abilitato. Il metodo `isPasswordValida()` è pubblico e statico per garantire un'unica implementazione di DF-18.1, condivisa da registrazione e ripristino. Il messaggio di accesso fallito, «Nome utente o password errati», non indica quale dei due campi sia errato e non contiene dettagli tecnici (NFC-6). Il metodo `cerca()` scorre la lista in tempo O(n), accettabile per qualche decina di account: l'uso di una `HashMap` richiederebbe di mantenerla allineata alla lista osservabile della tabella, un costo non giustificato.

---

## Il Model: la configurazione e il legame con le prenotazioni

### Configurazione e GestoreConfigurazione

La classe `Configurazione` contiene il periodo, le festività e il dominio e-mail (DF-16, DF-5), insieme ai controlli `isGiornoPrenotabile()` e `isEmailIstituzionale()`. La coesione è **comunicazionale** per quanto riguarda periodo e festività; il dominio e-mail costituisce invece un gruppo di dati e metodi indipendente. Abbiamo riunito i due gruppi perché entrambi rientrano nella «configurazione del dipartimento», un criterio affine alla coesione logica. Accettiamo questa scelta perché i metodi sono pochi e un secondo gestore non offrirebbe vantaggi. L'accoppiamento verso i client è per dati.

La regola «giorno lavorativo, compreso nel periodo e non festivo» è definita in un unico punto (DRY): `ValidatorePrenotazione` passa una data e riceve un valore booleano, senza conoscere l'organizzazione interna della configurazione (information hiding). Tuttavia, i getter pubblici di periodo e festività consentono ai client di ricostruire autonomamente la regola.

Il metodo `getFestivita()` restituisce una lista non modificabile, mentre `impostaPeriodo()` e `impostaDominioEmail()` hanno visibilità di package (con la stessa riserva espressa nel limite 7). Al primo avvio il periodo non è impostato: `isPeriodoImpostato()` consente di evitare eccezioni, e `isEmailIstituzionale()` restituisce `true` se il dominio manca, perché in tal caso il controllo non è applicabile. Le festività vengono ricercate per scansione lineare, adeguata alla loro quantità.

La classe `GestoreConfigurazione` valida i dati, verifica la compatibilità con le prenotazioni e salva (NFC-16, NFC-17). La **coesione è funzionale** e l'accoppiamento è per dati e verso astrazioni. La teniamo separata da `Configurazione` per il principio di singola responsabilità (SRP): `Configurazione` è un modello dati condiviso e stabile, mentre il gestore racchiude la procedura di modifica. Il metodo `salvaPeriodo(inizio, fine, festivita)` riceve unicamente i parametri necessari.

### Il vincolo che richiede le prenotazioni

Il requisito IF-4.1 b vieta di salvare un periodo se esistono prenotazioni che resterebbero esterne al periodo oppure cadrebbero su una nuova festività: la configurazione deve dunque interrogare le prenotazioni. La prima versione del diagramma prevedeva una freccia diretta da `GestoreConfigurazione` a `RegistroPrenotazioni`, che presentava due difetti: creava un ciclo di dipendenze (poiché `ValidatorePrenotazione` utilizza già `isGiornoPrenotabile()`) e vincolava la configurazione a una classe concreta, sviluppata da un altro membro del gruppo e ancora in evoluzione.

Abbiamo risolto il problema introducendo l'interfaccia `ControlloCompatibilitaPeriodo.isCompatibile(inizio, fine, festivita)`, definita dalla parte che ne ha bisogno e implementata da `RegistroPrenotazioni`. In questo modo il gestore dipende da un'astrazione e `RegistroPrenotazioni` la implementa (inversione delle dipendenze); il ciclo scompare, poiché le dipendenze procedono unicamente dalle prenotazioni verso la configurazione. Il gestore vede un solo metodo (segregazione delle interfacce) e può essere collaudato con uno stub che risponde `true` o `false`. Passare a `salvaPeriodo` l'intero elenco delle prenotazioni avrebbe comportato un accoppiamento per timbro, poiché si trasmetterebbe un insieme completo di dati quando è sufficiente una risposta affermativa o negativa.

---

## Salvare i dati: `Archivio<T>`

I gestori delegano l'accesso ai dati all'interfaccia `Archivio<T>` (coesione funzionale: espone solo `salva` e `carica`). Questa scelta li separa dal file system e dal formato di memorizzazione (principio aperto/chiuso), mentre l'uso dei generics evita di duplicare l'interfaccia (DRY). Le implementazioni sono `ArchivioAccountFile` e `ArchivioConfigurazioneFile`.

Per il principio di sostituzione di Liskov, ogni implementazione deve rispettare il contratto di `salva`: se la scrittura fallisce, solleva `ArchivioException` e il file originale rimane intatto. L'atomicità si ottiene scrivendo su un file temporaneo, che sostituisce l'originale solo a scrittura completata, dopo aver conservato una copia `.bak`; il tutto avviene in codifica UTF-8 (NFC-17, NFC-20, NFC-21). La riscrittura integrale ha costo O(n), adeguato ai volumi previsti (NFC-16).

---

## Le eccezioni

Le eccezioni coprono tre situazioni: dati non validi, accesso negato e guasti della persistenza. `AccountNonValidoException` e `ConfigurazioneNonValidaException` ereditano da `ValidazioneException`, in modo che il Controller possa intercettare la classe base e ogni sottoclasse risulti sostituibile (Liskov). `AccessoNegatoException` è mantenuta separata, perché dipende da chi compie l'operazione e non dai dati inseriti. Tutte e tre le gerarchie estendono `RuntimeException`.

Preferiamo le eccezioni ai valori di ritorno booleani perché conservano il motivo del rifiuto. Le abbiamo rese unchecked per non imporre la clausola `throws` nelle interfacce condivise (`Archivio`) e nelle firme dei gestori; il Controller le intercetta comunque all'interno del gestore dell'evento. Poiché il compilatore non ne impone la gestione, le documentiamo con `@throws` e nei diagrammi di sequenza.

---

## View e Controller

![View](../resources/diagrammiClassi/classi_account_configurazione_view.svg)

### Le View

Le View sono passive: si limitano a costruire l'interfaccia e hanno coesione funzionale. Non conoscono né i Controller né i gestori, ma soltanto i tipi `Account` e `Ruolo` che devono mostrare. Verso il Controller espongono proprietà osservabili (`getLbNomeUtenteTextProperty()`, `getDpInizioValueProperty()`) e accettano `EventHandler` e condizioni di abilitazione (`btXSetOnAction(...)`, `btXSetDisableProperty(...)`). Il fatto di non esporre i nodi grafici (`Label`, `Button`) riduce l'accoppiamento al solo scambio di dati e isola i Controller dalla struttura del layout. Le regole del dominio rimangono nel Model.

I dati complessi vengono modificati su copie locali: le festività sono elaborate nella View prima del salvataggio nel Model (NFC-17). Il campo della nuova password viene svuotato tramite `pulisciNuovaPassword()` dopo un ripristino riuscito (NFC-23).

`AccountView` riceve l'oggetto `Account` completo, ma la tabella ne utilizza soltanto nome utente e ruolo: si tratta di accoppiamento per timbro. Abbiamo preferito questa soluzione all'introduzione di un DTO (per esempio `RigaAccount`) per evitare di mantenere sincronizzate due strutture parallele. Nei metodi `rimuovi` e `ripristinaPassword`, invece, l'oggetto `Account` serve effettivamente al gestore (identità e ruolo), quindi in tali casi l'accoppiamento è per dati.

### I Controller

![Controller](../resources/diagrammiClassi/classi_account_configurazione_controller.svg)

I Controller svolgono il ruolo di mediatori: leggono l'input dalla View, invocano i gestori e traducono i risultati in messaggi per l'utente, lasciando le regole di dominio al Model. In questo modo riducono al minimo il codice non collaudabile con JUnit (NFC-33). L'unica manipolazione di dati si trova in `onAggiungiFestivita()`, che evita i duplicati e ordina la lista di lavoro della View; il Model provvede poi a normalizzarla nuovamente in `impostaPeriodo()`. La **coesione è comunicazionale**: ogni Controller serve una sola schermata, ma raggruppa più azioni che operano sugli stessi dati. I metodi `bindings()` e `setBehaviours()` separano i flussi di dati dalla gestione degli eventi. Le dipendenze uscenti sono numerose (View, gestori, `Dialoghi`, eccezioni), ma l'accoppiamento resta per dati e avviene sempre attraverso le interfacce pubbliche.

Alcune scelte permettono di disaccoppiare i Controller da `Main`. `AccountController` apre la schermata di registrazione tramite un `Runnable` ricevuto nel costruttore. Il logout si basa su un osservatore: `Main` monitora `accountCorrenteProperty()` e cambia scena quando `esci()` la azzera. Sul lato dell'interfaccia, i comandi non validi sono disabilitati in anticipo (NFC-24). L'ordinamento della tabella (A-2) viene applicato nel Controller mediante una `SortedList` costruita sulla lista osservabile del Model, senza duplicare i dati; il criterio `PER_NOME_UTENTE` rimane comunque definito in `Account`.

### Le utilità condivise

`Dialoghi` e `Formati` sono utility dell'interfaccia grafica. In `Dialoghi` avevamo temuto una coesione soltanto logica, ma tutti i metodi svolgono la medesima funzione (aprire un `Alert`) e riutilizzano `crea()`: la coesione è dunque funzionale. La classe garantisce testi e pulsanti in italiano (NFC-5), messaggi privi di dettagli tecnici (NFC-6) e la conferma prima delle operazioni distruttive (NFC-7). `Formati` definisce il formato `dd-MM-uuuu` con `ResolverStyle.STRICT`, utilizzato da etichette e `DatePicker`. Entrambe contengono solo membri statici immutabili, quindi non generano accoppiamento per aree comuni; l'assenza di un'interfaccia le rende poco sostituibili nei test, un limite accettabile trattandosi di codice di presentazione.

---

## Le sequenze: verificare che il progetto regga

![UC-24](../resources/diagrammiSequenza/sequenza_UC24_configura_periodo.svg) ![UC-25](../resources/diagrammiSequenza/sequenza_UC25_visualizza_account.svg) ![UC-26](../resources/diagrammiSequenza/sequenza_UC26_rimuovi_account.svg) ![UC-27](../resources/diagrammiSequenza/sequenza_UC27_ripristina_password.svg) ![UC-28](../resources/diagrammiSequenza/sequenza_UC28_logout.svg) ![UC-30](../resources/diagrammiSequenza/sequenza_UC30_configura_dominio.svg)

I diagrammi di sequenza verificano che la struttura delle classi sia in grado di realizzare i casi d'uso. I messaggi corrispondono ai metodi presenti nei diagrammi delle classi, con le sole eccezioni dei messaggi di `Main` (assente dai diagrammi), dei metodi della libreria standard e di JavaFX (`SortedList`, `ArrayList`, `fine.isAfter()`, `onChanged`) e della notifica di variazione di `accountCorrenteProperty()` (UC-28). I flussi normali, alternativi (errore) ed eccezionali sono rappresentati rispettivamente in verde, blu e arancione. UC-01 e UC-02 (`accedi()`, `registra()`) sono trattati nella documentazione relativa ad accesso e registrazione. Per brevità, UC-26 e UC-27 non mostrano il ramo `AccessoNegatoException` né il caso dell'account amministratore (`AccountNonValidoException`), che il Controller gestisce comunque.

Il Controller gestisce il flusso della presentazione, mentre il gestore coordina Model e persistenza. Nessun Controller comunica direttamente con un `Archivio` e nessuna View con un gestore, come previsto dal pattern.

I controlli poco onerosi precedono quelli costosi: in UC-24 `fine.isAfter(inizio)` è eseguito prima di `isCompatibile()`, che scorre le prenotazioni; in UC-30 `isDominioValido()` precede la creazione della copia; in UC-27 `isPasswordValida()` precede il calcolo PBKDF2. In presenza di input non valido, quindi, non si sostengono costi inutili né si producono effetti collaterali.

Per rispettare NFC-16 e NFC-17 adottiamo due strategie. In UC-24, UC-26 e UC-30 si lavora su una copia (configurazione candidata o lista copiata) e lo stato in memoria viene modificato solo se il salvataggio riesce: in caso di `ArchivioException` il Model rimane intatto. In UC-27, invece, l'`Account` è condiviso tra tabella ed elenco e non può essere sostituito (identità dell'oggetto): si aggiornano quindi le credenziali e, se il salvataggio fallisce, si ripristinano sale e hash precedenti. Verificheremo entrambe le strategie con test che simulano un guasto dell'archivio.

Le sequenze mostrano inoltre che `mostraInfo(...)` segue sempre un `salva(...)` riuscito (NFC-16) e che, con «Annulla» (UC-26, 5a), il Model non riceve alcun messaggio. UC-25 e UC-28 evidenziano il disaccoppiamento ottenuto tramite osservabilità: il gestore aggiorna le proprietà, mentre `Main` si occupa di scene e dipendenze.

---

## Bilancio: coesione, accoppiamento e limiti

Le classi presentano coesione funzionale o comunicazionale (una sola, `Configurazione`, si avvicina alla coesione logica). L'accoppiamento è per dati o verso interfacce. Non vi sono accoppiamenti per controllo, per aree comuni o per contenuti; l'unico accoppiamento per timbro riguarda la tabella degli account. Le classi da cui dipendono molte altre (`Configurazione`, `Account`) hanno poche dipendenze proprie, mentre i Controller, che ne hanno di più, contengono meno logica.

| Classe | Coesione | Accoppiamento prevalente |
| :---- | :---- | :---- |
| Account, Ruolo, HashPassword | Funzionale | Per dati |
| GestoreAccount | Comunicazionale | Per dati, verso interfacce |
| Configurazione | Comunicazionale/logica | Per dati (più `Formati`, vedi limite 7) |
| GestoreConfigurazione | Funzionale | Per dati, verso interfacce |
| Archivio, ControlloCompatibilitaPeriodo, Archivio*File | Funzionale | Interfacce con un solo scopo |
| AccountView, ConfigurazioneView | Funzionale | Per dati; `AccountView` per timbro con `Account` |
| AccountController, ConfigurazioneController | Comunicazionale | Per dati, come mediatori |
| Dialoghi, Formati | Funzionale | Per dati |

Dichiariamo i seguenti limiti:

1. **`GestoreAccount` unisce sessione e registro.** È una scelta consapevole, adeguata ai requisiti attuali (comporta una minore coesione, non un maggiore accoppiamento); se la gestione della sessione dovesse crescere, andrà separata.
2. **Eccezioni unchecked.** Il compilatore non ne verifica la gestione; il vincolo è affidato ai `@throws` e ai diagrammi di sequenza.
3. **Messaggi d'errore nel Model.** Sono coerenti con il vincolo monolingua (NFC-5) ma costituiscono testo di presentazione; con più lingue sarebbero necessari codici d'errore tradotti dalla View.
4. **Persistenza integrale a ogni salvataggio.** È adeguata ai volumi attuali; per insiemi di dati di grandi dimensioni occorrerebbe una persistenza parziale.
5. **`AccessoNegatoException` unica.** Copre sia le credenziali errate sia i privilegi insufficienti; per trattarli in modo differenziato andrebbe suddivisa.
6. **Tabella per timbro.** Se `Account` avesse attributi da non mostrare, servirebbe un DTO; sale e hash sono già raggiungibili dai getter pubblici, anche se la tabella non li legge.
7. **Package unico.** Tutte le classi risiedono in un solo package: la visibilità di package di `impostaCredenziali()`, `impostaPeriodo()` e `impostaDominioEmail()` non impedisce ad altre classi di invocarli, e `Configurazione.toString()` utilizza `Formati`, una dipendenza da eliminare. La suddivisione in package distinti per model, view e controller rimedierebbe a entrambe le criticità.

---

## Modifiche emerse in implementazione: accesso, registrazione e Home

Durante l'implementazione abbiamo dato una forma concreta a `Main`, che nei diagrammi precedenti (UC-25, UC-28) compariva solo come partecipante. Sono state implementate le scene di accesso (UI-7), di registrazione (UI-8) e la Home (mock-up 01). Le scelte seguono lo stesso schema MVC delle altre scene.

![View e Controller di accesso, registrazione e Home](../resources/diagrammiClassi/classi_accesso_navigazione.svg)

![Avvio dell'applicazione](../resources/diagrammiClassi/classi_avvio_main.svg)

**`Main` come punto di composizione.** `Main` è l'unica classe che conosce tutte le parti: crea archivi e gestori, poi crea View e Controller quando servono. I Controller non dipendono da `Main`. L'accesso e la disconnessione si basano sull'osservatore già previsto per UC-28: `Main` ascolta `accountCorrenteProperty()` e mostra la Home quando un account si connette e l'accesso quando si disconnette. Così `LoginController` si limita a chiamare `accedi()`, e il flusso di UC-01 è simmetrico a quello di UC-28.

**La Home non conosce le sezioni.** `HomeController` riceve da `Main` una fabbrica (`Supplier<Parent>`) per ogni `Sezione` e la invoca quando l'utente sceglie la voce di menu. Aggiungere le sezioni Prenotazioni, Aule e Docenti non richiede di modificare la Home (principio aperto/chiuso), e la Home dipende solo da un'astrazione (inversione delle dipendenze). Una sezione non ancora registrata mostra un avviso invece di bloccare l'applicazione. Ogni apertura crea una scena nuova, coerentemente con il diagramma di UC-25, quindi i dati mostrati sono sempre aggiornati. L'enum `Sezione` raccoglie in un solo punto titolo, gruppo e descrizione delle voci (coesione funzionale).

**La dashboard riproduce il mock-up senza dipendere dalle prenotazioni.** I numeri della giornata (prenotazioni di oggi e variazione rispetto a ieri, aule occupate e libere in questo momento, percentuale di utilizzo, docenti coinvolti) li calcola `RiepilogoGiornata`. È un oggetto immutabile senza JavaFX, coperto da `RiepilogoGiornataTest`, che conta le occorrenze tramite `getDateOccorrenze()`: in questo modo valgono anche le prenotazioni ricorrenti e le date escluse. Un'aula è «occupata ora» con l'ora di fine esclusa, come in `FasciaOraria`. `HomeController` legge i dati da un'interfaccia, `FonteDashboard`, che `Main` implementa sopra `RegistroPrenotazioni` e `ArchivioAule`. La Home non conosce quindi le classi concrete delle prenotazioni (inversione delle dipendenze), e la View si limita a formattare un `RiepilogoGiornata` già calcolato. Il riepilogo si ricalcola all'apertura, con «Aggiorna» e ogni 30 secondi tramite una `Timeline`, che `Main` ferma con `ferma()` quando l'utente si disconnette. Le icone del mock-up sono emoji, che JavaFX 8 non disegna: le abbiamo sostituite con percorsi vettoriali (`Icona`). 

**Una sola scena di registrazione, due modalità.** `RegistrazioneController` legge `isPrimoAvvio()` alla creazione. Al primo avvio la scena occupa tutta la finestra e, al termine, porta all'accesso (UC-02 e poi UC-01, come chiede NFC-18). Per l'amministratore la scena è mostrata dentro la Home e riporta a «Il mio account». La destinazione finale la sceglie `Main` tramite il `Runnable alTermine`, come già avviene per `apriRegistrazione` in `AccountController`. Il testo dei requisiti della password viene da `GestoreAccount.getRequisitiPassword()`, composto dalle stesse costanti di `isPasswordValida()`, così la View non ripete i valori.

**Controlli all'avvio separati e collaudati.** La verifica di NFC-14, NFC-18 e NFC-19 (cartella, primo avvio, archivio incompleto) è in `CartellaArchivio`, che non dipende da JavaFX ed è coperta da `CartellaArchivioTest`. Al primo avvio `Main` salva subito tutti i file vuoti: in questo modo l'avvio successivo trova un archivio completo, e la sola mancanza di un file viene riconosciuta come archivio danneggiato invece di far ripartire la creazione dell'amministratore.

**Scostamenti dal mock-up.** Rispetto al mock-up mancano il pulsante «mostra password», escluso da NFC-23, e la casella «Ricordami», non prevista dai requisiti. «Password dimenticata?» (UI-7) spiega che la password non è recuperabile, perché è salvata solo come hash (NFC-22), e indica di chiedere il ripristino all'amministratore (UC-27). La registrazione contiene solo i campi di UI-8: il ruolo lo assegna il sistema (DF-18.2).


![UC-01 Accedi](../resources/diagrammiSequenza/sequenza_UC01_accedi.svg)

![UC-02 Registra account](../resources/diagrammiSequenza/sequenza_UC02_registra_account.svg)
