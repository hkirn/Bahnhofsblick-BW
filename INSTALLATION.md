# Bahnhofsblick BW installieren

Alle Dateien liegen beim [neuesten Release](https://github.com/hkirn/Bahnhofsblick-BW/releases/latest) unter „Assets“.
Die Installer enthalten Java bereits, es muss nichts weiter installiert werden.

| System | Datei | Anleitung |
|---|---|---|
| Windows | `…-windows.msi` | [Windows](#windows) |
| Mac mit Apple-Prozessor (M1 oder neuer) | `…-macos-apple-silicon.dmg` | [Mac](#mac) |
| Mac mit Intel-Prozessor | `…-macos-intel.jar` | [JAR-Datei](#jar-datei-mit-eigenem-java) |
| Linux: Debian, Ubuntu, Mint | `…-linux.deb` | [Linux](#linux) |
| Linux: Fedora, openSUSE | `…-linux.rpm` | [Linux](#linux) |

Welcher Prozessor im Mac steckt, steht im Apple-Menü unter *Über diesen Mac*.

## Warum warnen Windows und macOS?

**Kurz gesagt:** Die Warnung bedeutet nicht, dass Schadsoftware gefunden wurde. Sie bedeutet, dass das System den
Herausgeber der App nicht kennt.

- **Es fehlt eine Signatur.** Hersteller können ihre Programme digital unterschreiben. Daran erkennt das System, von wem
  ein Programm stammt und dass es nicht verändert wurde. Bahnhofsblick BW ist nicht auf diese Weise signiert.
- **Apple** verlangt dafür eine kostenpflichtige Mitgliedschaft im Entwicklerprogramm (99 US-Dollar im Jahr) und prüft
  jede Version automatisch auf Schadsoftware („Notarisierung“). Ohne diese Prüfung meldet macOS, dass es die App nicht
  verifizieren kann.
- **Windows** und der Browser Edge bewerten zusätzlich, wie oft eine Datei schon heruntergeladen wurde. Eine wenig
  verbreitete App gilt deshalb zunächst als unbekannt.
- **Bahnhofsblick BW ist ein kostenloses Freizeitprojekt.** Deshalb gibt es bisher keine Signatur.

**Woran kann ich mich stattdessen orientieren?** Der [Quellcode](https://github.com/hkirn/Bahnhofsblick-BW) ist
öffentlich, und GitHub baut die Installer automatisch daraus. Bitte die App nur von der
[Release-Seite](https://github.com/hkirn/Bahnhofsblick-BW/releases) laden und die Warnung nur bei Programmen übergehen,
deren Quelle man vertraut. Wer möchte, kann die [Prüfsumme vergleichen](#prüfsumme-vergleichen).

## Mac

1. Die `.dmg`-Datei laden und per Doppelklick öffnen. Erscheint der Lizenztext, diesen bestätigen.
2. **Bahnhofsblick BW** in den Ordner **Programme** ziehen.
3. Die App im Ordner „Programme“ öffnen. macOS blockiert sie beim ersten Mal. Das Fenster mit **Fertig** schließen,
   nicht mit „In den Papierkorb legen“.
4. **Systemeinstellungen → Datenschutz & Sicherheit** öffnen und nach unten bis zum Abschnitt **Sicherheit** scrollen.
   Neben „‚Bahnhofsblick BW‘ wurde blockiert, um deinen Mac zu schützen“ auf **Dennoch öffnen** klicken:

   ![Systemeinstellungen, Datenschutz & Sicherheit: Knopf „Dennoch öffnen“ neben dem Hinweis zu Bahnhofsblick BW](Screenshots/install-macos-einstellungen.png)

5. Im nächsten Fenster noch einmal **Dennoch öffnen** wählen und, falls gefragt, mit Passwort oder Touch ID bestätigen:

   ![Rückfrage „Bahnhofsblick BW öffnen?“ mit den Knöpfen „In den Papierkorb legen“, „Dennoch öffnen“ und „Fertig“](Screenshots/install-macos-bestaetigen.png)

Danach startet die App normal. Nach einem Update kann macOS noch einmal nachfragen.

**Der Knopf „Dennoch öffnen“ fehlt?** Er erscheint erst nach einem blockierten Startversuch. Dann die App noch einmal
öffnen (Schritt 3) und die Einstellungen erneut ansehen. Je nach macOS-Version heißt der Knopf auch
„Trotzdem öffnen“.

## Windows

1. Die `.msi`-Datei laden. Andere Browser als Microsoft Edge zeigen die Warnung aus Schritt 2 und 3 eventuell nicht,
   dann weiter mit Schritt 4.
2. **Microsoft Edge** meldet, dass die Datei nicht häufig heruntergeladen wird. In der Download-Liste mit der Maus auf
   die Datei zeigen, auf die drei Punkte (**…**) klicken und **Beibehalten** wählen:

   <img src="Screenshots/install-windows-edge-beibehalten.png" width="560" alt="Download-Liste in Edge: Menü der drei Punkte mit den Einträgen Löschen und Beibehalten">

3. Im nächsten Fenster auf den kleinen **Pfeil neben „Löschen“** klicken und **Trotzdem beibehalten** wählen:

   <img src="Screenshots/install-windows-edge-trotzdem-beibehalten.png" width="340" alt="Edge-Rückfrage: aufgeklapptes Menü neben dem Knopf Löschen mit dem Eintrag Trotzdem beibehalten">

4. Die Datei per Doppelklick öffnen. Erscheint „Der Computer wurde durch Windows geschützt“, auf
   **Weitere Informationen** klicken:

   <img src="Screenshots/install-windows-smartscreen-weitere-informationen.png" width="400" alt="Meldung „Der Computer wurde durch Windows geschützt“ mit dem Link Weitere Informationen">

5. Erst jetzt erscheint der Knopf **Trotzdem ausführen**. „Unbekannter Herausgeber“ steht dort, weil die App
   [nicht signiert](#warum-warnen-windows-und-macos) ist:

   <img src="Screenshots/install-windows-smartscreen-trotzdem-ausfuehren.png" width="400" alt="Dieselbe Meldung mit App-Name, unbekanntem Herausgeber und dem Knopf Trotzdem ausführen">

6. Dem Installationsprogramm folgen. Administratorrechte sind nicht nötig.

Danach steht **Bahnhofsblick BW** im Startmenü und auf dem Desktop.

**„Trotzdem ausführen“ fehlt?** Auf Firmen- und Schulrechnern kann die Verwaltung unbekannte Programme ganz sperren.
Auch die „Intelligente App-Steuerung“ von Windows 11 lässt keine Ausnahme für einzelne Programme zu. Sie sollte
wegen dieser App nicht abgeschaltet werden.

## Linux

Im Ordner mit der heruntergeladenen Datei ein Terminal öffnen und `<Datei>` durch den Dateinamen ersetzen.

Debian, Ubuntu, Mint:

```bash
sudo apt install ./<Datei>.deb
```

Fedora:

```bash
sudo dnf install ./<Datei>.rpm
```

openSUSE (die Rückfrage zur fehlenden Signatur mit „Ignorieren“ beantworten):

```bash
sudo zypper install ./<Datei>.rpm
```

Danach steht **Bahnhofsblick-BW** im Anwendungsmenü.

## JAR-Datei mit eigenem Java

Für Macs mit Intel-Prozessor und alle, die ihr eigenes Java verwenden möchten. Nötig ist **Java 17 oder neuer**, z. B.
von [Adoptium](https://adoptium.net/). Die JAR-Datei passend zum System laden und im Terminal starten:

```bash
java -jar <Datei>.jar
```

## Prüfsumme vergleichen

Freiwillig: Die Prüfsumme zeigt, ob die Datei vollständig und unverändert angekommen ist. Das Ergebnis muss mit der Zeile
in `SHA256SUMS.txt` beim selben Release übereinstimmen.

| System | Befehl |
|---|---|
| Mac | `shasum -a 256 <Datei>` |
| Windows (PowerShell) | `Get-FileHash <Datei>` |
| Linux | `sha256sum <Datei>` |

## Es klappt trotzdem nicht?

Bitte ein [Issue](https://github.com/hkirn/Bahnhofsblick-BW/issues) anlegen, am besten mit Betriebssystem, Version und
einem Screenshot der Meldung.
