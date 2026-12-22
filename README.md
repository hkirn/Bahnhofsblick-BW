# Bahnhofsblick BW

[![Build](https://github.com/hkirn/Bahnhofsblick-BW/actions/workflows/maven.yml/badge.svg)](https://github.com/hkirn/Bahnhofsblick-BW/actions/workflows/maven.yml)
[![Release](https://img.shields.io/github/v/release/hkirn/Bahnhofsblick-BW?include_prereleases&label=Release)](https://github.com/hkirn/Bahnhofsblick-BW/releases)
[![Lizenz: MIT](https://img.shields.io/github/license/hkirn/Bahnhofsblick-BW?label=Lizenz)](LICENSE)
[![Java 17+](https://img.shields.io/badge/Java-17%2B-blue)](https://adoptium.net/)

Bahnhöfe in Baden-Württemberg vorab ansehen: Fotos, Lage und Barrierefreiheit aus dem offenen Datensatz
"Barrierefreiheit an BW-Bahnhöfen" der NVBW / MobiData BW.

**Website:** https://hkirn.github.io

> **In English:** Bahnhofsblick BW is a desktop app (Java/JavaFX) for exploring the accessibility of railway stations in
> Baden-Württemberg, Germany. It visualises the open dataset
> ["Barrierefreiheit an BW-Bahnhöfen"](https://www.mobidata-bw.de/dataset/bfrk-barrierefreiheit-an-bw-bahnhoefen)
> published by NVBW / MobiData BW: photos, positions on an OpenStreetMap map and details of platforms, elevators,
> ramps, toilets, parking and bike facilities. Search for a town or station, pick a category and see what the station
> offers before you travel. The user interface is in German. Installers for Windows, macOS and Linux (Java included)
> are on the [releases page](https://github.com/hkirn/Bahnhofsblick-BW/releases). Website: https://hkirn.github.io

*Bis Version 0.9.0 hieß das Projekt "SimpleOpenDataViewerFx".*

Gibt es am Zielbahnhof einen Aufzug? Ist der Bahnsteig stufenfrei? Wo kann ich mein Fahrrad abstellen? Bahnhofsblick
BW beantwortet diese Fragen für alle Bahnhöfe in Baden-Württemberg – mit Fotos, Kartenposition und den Angaben aus
der offiziellen Erhebung der NVBW.

Die NVBW veröffentlicht diese Daten vollständig als Open Data auf
[MobiData BW](https://www.mobidata-bw.de/dataset/bfrk-barrierefreiheit-an-bw-bahnhoefen), allerdings als
CSV-Tabellen, die sich zum schnellen Nachschauen kaum eignen. Bahnhofsblick lädt die Daten, verknüpft sie und macht
sie in einer übersichtlichen Oberfläche durchsuchbar.

**Für wen?**

- Reisende mit eingeschränkter Mobilität, die vorher wissen müssen, ob Aufzug und stufenfreier Zugang vorhanden sind
- Pendler, die einen Parkplatz, eine Fahrradabstellanlage oder ein Leihrad am Bahnhof suchen
- Mitarbeitende von Bahn und Verkehrsverbünden, die die Ausstattung einer Station schnell nachschlagen wollen
- Bahninteressierte, die die Bahnhöfe des Landes erkunden möchten

**Funktionen:**

- Umschalter über der Liste: **Bahnhöfe** (rund 1.100) oder **Haltestellen (Bus, Stadtbahn)** (rund 14.000, aus dem
  NVBW-Datensatz „Barrierefreiheit an BW-Haltestellen“)
- Suche nach Ort, Bahnhof oder Landkreis mit Filterung beim Tippen; die zuletzt geöffneten Bahnhöfe stehen über der
  Liste
- Kurzübersicht „Auf einen Blick“ für jeden Bahnhof: Bahnsteige, Aufzüge, Rampen, Treppen, Toilette, Ansagen
- Bahnsteige, Aufzüge, Rampen, Treppen, Zugänge, Toiletten, Fahrkartenautomaten, Parkplätze, Fahrradanlagen u. v. m.
  mit allen Angaben des Datensatzes
- Bei jedem Bahnsteig die Elemente entlang der Kante: Haltepunkte (H-Tafeln), Abschnitte, Treppenzugänge, Überdachung
  und Höhenwechsel in ihrer Reihenfolge, meist mit Foto und teils mit Abstand vom Bahnsteiganfang
- Fotos der NVBW, und für jedes Objekt die Position auf einer OpenStreetMap-Karte
- Ort und Landkreis jeder Station (Ort aus dem Datensatz, Landkreis aus dem Kreisschlüssel der Stations-ID)
- Schriftgröße einstellbar (Strg + / Strg −) und dunkles Design, beides im Menü „Ansicht“

Die Daten kommen direkt von der NVBW. Nach dem ersten Download speichert die App sie lokal und fragt bei späteren
Starts nur nach, ob es neuere gibt; ohne Internet startet sie mit den gespeicherten Daten. Fotos und Karten werden
bei Bedarf nachgeladen und brauchen eine Internetverbindung. Die App benötigt keine Anmeldung und verwendet keine eigenen Server,
Clouddienste oder Tracking. Beim Start fragt sie bei GitHub nach, ob es eine neuere Version gibt; das lässt sich unter
„Ansicht“ abschalten. Schriftgröße, Design und die zuletzt geöffneten Bahnhöfe speichert sie nur lokal; die heruntergeladenen Daten
liegen unter `~/.cache/bahnhofsblick` (Linux), `%LOCALAPPDATA%\Bahnhofsblick\Cache` (Windows) bzw.
`~/Library/Caches/Bahnhofsblick` (macOS) und dürfen jederzeit gelöscht werden.

**Download:** https://github.com/hkirn/Bahnhofsblick-BW/releases – beim neuesten Release gibt es Installer, die Java
bereits enthalten:

| System | Datei | Installation |
|---|---|---|
| Windows | `…-windows.msi` | Doppelklick, Installation ohne Administratorrechte |
| macOS (Apple-Prozessor) | `…-macos-apple-silicon.dmg` | Öffnen und die App in den Ordner „Programme“ ziehen |
| Linux (Debian, Ubuntu) | `…-linux.deb` | `sudo apt install ./<Datei>.deb` |
| Linux (Fedora, openSUSE) | `…-linux.rpm` | `sudo dnf install ./<Datei>.rpm` |

Die Installer sind nicht signiert. Deshalb warnen Windows und macOS beim Download bzw. ersten Start:

- **Download mit Microsoft Edge:** Edge blockiert die `.msi` mit dem Hinweis, dass sie selten heruntergeladen wird,
  und bietet zunächst nur *Löschen* an. Abhilfe: in der Download-Liste auf die drei Punkte (*…*) neben der Datei
  klicken, *Beibehalten* wählen, dann *Mehr anzeigen* und *Trotzdem beibehalten*. Mit einem anderen Browser
  (z. B. Firefox) tritt das nicht auf.
- **Windows:** Bei „Der Computer wurde durch Windows geschützt“ auf *Weitere Informationen* und dann
  *Trotzdem ausführen* klicken.
- **macOS:** Die App einmal öffnen; wenn sie blockiert wird, unter *Systemeinstellungen → Datenschutz & Sicherheit*
  auf *Trotzdem öffnen* klicken.

Alternativ gibt es für jedes System (auch Macs mit Intel-Prozessor) eine JAR-Datei. Dafür muss Java 17 oder neuer
installiert sein; starten mit `java -jar <Dateiname>.jar`.

Die Versionen bis 0.8.0 (2022) können die aktuellen Datensätze der NVBW nicht mehr lesen.

**Bedienung:**

1. Oben rechts "Bahnhöfe" oder "Haltestellen (Bus, Stadtbahn)" wählen. Die Haltestellen werden beim ersten Umschalten
   geladen (ca. 4,5 MB) und danach ebenfalls lokal gespeichert.
2. Rechts im Suchfeld einen Ort, Bahnhof oder Landkreis eingeben, z. B. "Stuttgart" oder "Schwabstraße". Die Liste wird beim Tippen
   gefiltert.
3. Den Bahnhof auswählen und "Bahnhof anzeigen" klicken (oder den Bahnhof doppelt anklicken). Beim ersten Start lädt
   die Software die Daten herunter (ca. 3 MB) und speichert sie; das dauert je nach Verbindung einige Sekunden.
4. Unter "Ausstattung des Bahnhofs" die gewünschte Kategorie wählen, z. B. Aufzug oder Parkplatz, und rechts einen Eintrag
   anklicken. Links erscheint das Foto, rechts die Angaben und die Liste der verfügbaren Fotos und Positionen.

Mit der Tastatur: ↑/↓ wechselt in der Liste rechts zum vorherigen/nächsten Objekt, ←/→ zum vorherigen/nächsten Foto
bzw. zur Position, Strg+F (macOS: Cmd+F) springt in die Bahnhofssuche, Esc wechselt den Bahnhof bzw. leert die Suche, Strg + / Strg − / Strg 0
ändern die Schriftgröße.

Nicht zu jedem Objekt enthält der Datensatz Fotos. Die Software zeigt dann eine Karte von OpenStreetMap mit der Position
des gewählten Objekts an.

**Hinweise zu den Daten:** Alle Angaben und Fotos stammen unverändert aus den Datensätzen der NVBW. Sie geben den
Stand der jeweiligen Erhebung wieder; vor Ort kann sich inzwischen etwas geändert haben, etwa durch Umbauten oder
einen defekten Aufzug. Für die Richtigkeit der Daten kann daher keine Gewähr übernommen werden. Die Software selbst wird
gemäß der [MIT-Lizenz](LICENSE) ohne Gewährleistung bereitgestellt.

**Hintergrund:** Bahnhofsblick entstand 2022 während meiner Weiterbildung zum Software Engineer. Mit Version 1.0
(Dezember 2026) habe ich das Projekt KI-gestützt grundlegend überarbeitet: Anpassung an das aktuelle Datenformat der
NVBW mit robustem Einlesen über Spaltennamen, neue Kartenanzeige mit Leaflet, modernisierte Oberfläche, automatisierte
Tests sowie ein Release-Prozess, der Installer für Windows, macOS und Linux baut.

**Anpassungen:** Die Datenverarbeitung ist von der Oberfläche getrennt und lässt sich für andere Anwendungen
wiederverwenden, etwa für eine Variante speziell für Radfahrer (nur B+R- und Leihradanlagen), eine Web- oder
Android-Version oder andere Open-Data-Quellen. Bei Interesse oder Fragen erreichen Sie mich unter github@kirn-net.de;
Fehler und Vorschläge gern auch als [Issue](https://github.com/hkirn/Bahnhofsblick-BW/issues). Weitere Projekte:
https://hkirn.github.io

## Screenshots

Start mit Bahnhofssuche:

![Startseite mit Bahnhofsliste und Suchfeld](Screenshots/startscreen.png)

Bahnhof gewählt (hier Lauffen (Neckar)):

![Bahnhof Lauffen (Neckar) mit Foto und Angaben](Screenshots/bahnhofSelected.png)

Bahnsteig mit Foto und den Elementen entlang der Bahnsteigkante:

![Bahnsteig mit Foto und Angaben](Screenshots/haltesteigSelected.png)

Bushaltestelle (Umschalter „Haltestellen (Bus, Stadtbahn)“) mit Foto des Steigs:

![Bushaltestelle mit Foto und Angaben](Screenshots/haltestelleSelected.png)

Aufzug mit Foto:

![Aufzug mit Foto und Angaben](Screenshots/aufzugSelected.png)

Position eines Aufzugs auf der Karte:

![Kartenansicht mit Position des Aufzugs](Screenshots/positionSelected.png)

Fahrradabstellanlage (B+R):

![Fahrradabstellanlage mit Foto und Angaben](Screenshots/BuRSelected.png)

Fotos: NVBW, Datensätze "Barrierefreiheit an BW-Bahnhöfen" und "Barrierefreiheit an BW-Haltestellen" (dl-de/by-2-0);
Karte © OpenStreetMap-Mitwirkende.

## Build aus dem Quellcode

Technische Hinweise für Entwickler und KI-Agenten (Aufbau, Eigenheiten, Konventionen) stehen in [AGENTS.md](AGENTS.md).

### Voraussetzungen

- JDK 17 (z. B. [OpenJDK 17](https://jdk.java.net/17/) oder Eclipse Temurin 17)
- [Maven](https://maven.apache.org/) 3.9 oder neuer; die in IntelliJ IDEA eingebaute Maven-Version reicht ebenfalls
- Internetzugang beim ersten Build (Maven lädt JavaFX und die übrigen Abhängigkeiten von Maven Central)

### Bauen, testen, starten

```bash
mvn clean package
```

Das führt alle Tests aus und erzeugt zwei Dateien in `target/`:

| Datei | Inhalt |
|---|---|
| `Bahnhofsblick-BW-<Version>-jar-with-dependencies.jar` | lauffähiges Programm inkl. JavaFX (ca. 44 MB) |
| `Bahnhofsblick-BW-<Version>.jar` | nur der eigene Code, ohne Abhängigkeiten |

Starten:

```bash
java -jar target/Bahnhofsblick-BW-1.3.0-jar-with-dependencies.jar
```

Die Warnung `Unsupported JavaFX configuration: classes were loaded from 'unnamed module'` ist bei dieser
Startart normal und kann ignoriert werden.

Alternativ direkt aus dem Quellcode, ohne JAR:

```bash
mvn javafx:run
```

Nur die Tests:

```bash
mvn test
```

**Plattform:** JavaFX enthält native Bibliotheken. Maven nimmt standardmäßig die für das Betriebssystem, auf dem
gebaut wird; eine unter Linux gebaute JAR-Datei läuft also nur unter Linux. Für ein anderes System lässt sich die
Plattform angeben (`linux`, `win`, `mac` für Intel-Macs, `mac-aarch64` für Macs mit Apple-Prozessor):

```bash
mvn clean package -Djavafx.platform=win
```

### Entwicklung mit IntelliJ IDEA

- Projekt über die `pom.xml` öffnen. Die IntelliJ-Projektdateien (`.idea/`, `*.iml`) werden aus der
  `pom.xml` erzeugt und sind deshalb nicht im Repository.
- Wenn der Build mit `module not found: javafx.graphics` o. ä. fehlschlägt, ist der Maven-Import unvollständig:
  im Maven-Fenster **Reload All Maven Projects** ausführen.
- Startklasse: `io.github.hkirn.bahnhofsblick.ui.BahnhofsblickApp` (oder `io.github.hkirn.bahnhofsblick.Main`, die auch für die
  JAR-Datei verwendet wird).
- Die Tests lassen sich direkt in IntelliJ starten. Weil das Projekt ein Java-Modul ist (`module-info.java`),
  legt IntelliJ JUnit auf den Modulpfad; dafür sind die Testklassen `public` und rufen
  `JUnitModuleAccess.ensureReadable()` auf.

### Aufbau

| Pfad | Inhalt |
|---|---|
| `src/main/java/io/github/hkirn/bahnhofsblick/data` | Einlesen der NVBW-CSV-Dateien (`CsvRow`, `StationManager`) und je eine Klasse pro Objektart |
| `src/main/java/io/github/hkirn/bahnhofsblick/model` | Zeilen für Tabellen und Linklisten (`InfoObject`, `LinkObject`) |
| `src/main/java/io/github/hkirn/bahnhofsblick/ui` | JavaFX-Oberfläche (`BahnhofsblickApp`, `MainController`, `main-view.fxml`) |
| `src/main/resources/map` | Kartenseite (`map.html`) mit Leaflet |
| `src/test` | Tests mit Auszügen der echten NVBW-Daten |

Die CSV-Spalten werden über ihren Namen in der Kopfzeile gelesen. Ändert die NVBW das Format (neue oder umsortierte
Spalten), bricht das Einlesen nicht ab; die Tests in `DatasetParsingTest` zeigen, welche Felder betroffen sind.

### Continuous Integration und Releases

Bei jedem Push auf `main` baut [GitHub Actions](.github/workflows/maven.yml) das Projekt mit `mvn -B clean package`,
führt die Tests aus und stellt eine Linux-JAR-Datei als Artefakt bereit.

Ein Release entsteht automatisch über [release.yml](.github/workflows/release.yml), sobald ein Versions-Tag
gepusht wird:

1. Version in der `pom.xml` setzen, z. B. `1.3.0`.
2. Release-Notes anlegen: `.github/release-notes/v1.3.0.md` (erste Zeile = Titel des Releases).
3. Committen und pushen, dann den Tag setzen und pushen:

   ```bash
   git tag v1.3.0
   git push origin v1.3.0
   ```

Der Workflow prüft, ob Tag und Version zusammenpassen, und führt die Tests aus. Dann baut er:

- **Installer mit eingebautem Java** über `jpackage` ([packaging/build-installer.sh](packaging/build-installer.sh)):
  `.msi` für Windows, `.dmg` für macOS (Apple-Prozessor), `.deb` und `.rpm` für Linux. `jpackage` kann nur für das
  System bauen, auf dem es läuft; deshalb läuft je ein Job auf einem Windows-, macOS- und Linux-Runner.
- **JAR-Dateien** für Linux, Windows, macOS (Intel) und macOS (Apple-Prozessor).

Daraus legt er den Release mit einer `SHA256SUMS.txt` an. Tags mit Bindestrich (z. B. `-beta`) werden als
Pre-Release markiert. Über *Actions → Release → Run workflow* lassen sich alle Dateien zum Testen bauen, ohne dass
ein Release entsteht (sie liegen dann als Artefakte am Workflow-Lauf).

Installer lokal bauen (nur für das eigene System, mit JDK 17):

```bash
mvn clean package
packaging/build-installer.sh 1.3.0 installer
```

## Lizenzen

Bahnhofsblick BW steht unter der [MIT-Lizenz](LICENSE).

Die verwendeten Daten und mitgelieferten Bibliotheken haben eigene Lizenzen. Eine vollständige Übersicht mit allen
Lizenztexten steht in [THIRD-PARTY-NOTICES.md](THIRD-PARTY-NOTICES.md); dieselben Dateien liegen in der JAR-Datei unter
`META-INF/`. Kurzfassung:

| Was | Lizenz |
|---|---|
| Datensätze "Barrierefreiheit an BW-Bahnhöfen" und "Barrierefreiheit an BW-Haltestellen" der NVBW (inkl. Bildmaterial) | [Datenlizenz Deutschland – Namensnennung – Version 2.0](https://www.govdata.de/dl-de/by-2-0) |
| Kartendaten © OpenStreetMap-Mitwirkende | [ODbL](https://opendatacommons.org/licenses/odbl/) |
| OpenJFX / JavaFX 17.0.2 (im JAR enthalten) | GPL-2.0 mit Classpath Exception; enthaltene Komponenten u. a. LGPL-2.1 |
| Leaflet 1.9.4 (im JAR enthalten) | BSD-2-Clause |
| AtlantaFX 2.0.1 (im JAR enthalten) | MIT |

In der App zeigt der Button "Lizenzen" dieselben Informationen an.
