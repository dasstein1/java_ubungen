# Die Aufgabe: "Das digitale Staffellauf-Rennen"

Stelle dir ein Rennen mit drei Läufern (Threads) vor. Die Schwierigkeit besteht darin, dass die Threads zwar gleichzeitig "existieren", aber durch geschicktes Timing eine bestimmte Logik abbilden müssen, ohne dass du fortgeschrittene Befehle wie `join()` oder `synchronized` verwendest.

**Deine Anforderungen:**

1. **Drei Threads:** Erstelle drei Klassen (oder eine Klasse, die dreimal instanziiert wird), die `Thread` erweitern oder `Runnable` implementieren.
2. **Der Stab (Die Variable):** Es gibt eine statische Variable `istStabUebergabeBereit` (boolean).
3. **Läufer 1 (Der Starter):**
* Soll 2 Sekunden "laufen" (nutze `Thread.sleep(2000)`).
* Nachdem er fertig ist, gibt er eine Meldung aus: "Läufer 1 übergibt den Stab!" und setzt die statische Variable auf `true`.


4. **Läufer 2 (Der Wartende):**
* Dieser Thread wird gleichzeitig mit Läufer 1 gestartet.
* **Die Herausforderung:** Er darf seine Arbeit (3 Sekunden schlafen) erst beginnen, *nachdem* Läufer 1 den Stab übergeben hat. Da du kein `join()` nutzen darfst, musst du in der `run()`-Methode eine `while`-Schleife nutzen, die die statische Variable prüft (Busy Waiting).
* Sobald er fertig ist, gibt er aus: "Läufer 2 ist am Ziel!".


5. **Läufer 3 (Der Störer):**
* Dieser Thread startet ebenfalls sofort.
* Er soll alle 500 Millisekunden eine Nachricht ausgeben: "Publikum jubelt...".
* Er soll aufhören zu jubeln, sobald Läufer 2 fertig ist (auch hier über eine Flagge/Variable lösen).

