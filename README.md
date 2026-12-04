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

Sie wollen als Bahnnutzer in Baden-Württemberg sehen, wie der Bahnhof an Ihrem Zielort aussieht? Sie sind vielleicht in der Mobilität
eingeschränkt und auf einen Aufzug und einen stufenfreien Zugang angewiesen? Oder Sie interessieren sich als Bahnfan für Bahnhöfe? 
Sind Sie sogar Mitarbeiter der Bahn oder eines Verkehrsverbundes und wollen kurz nachschauen, wie jeder einzelne Bahnhof
aussieht? Oder Sie sind Pendler und wollen wissen, wo Sie ihr Fahrrad oder ihr Auto abstellen können? Oder wo Sie
unterwegs an ein Leihrad kommen?

Auf MobiDataBW existiert dafür ein vollständiger Datensatz, dieser liegt aber in Tabellenform als CSV-Datei vor, und ist 
für interessierte Menschen, die ihn kurz anschauen wollen, nur eingeschränkt geeignet. Diese Daten müssen also für den
Menschen aufbereitet und gefiltert werden.

Bei der Software "Bahnhofsblick BW" handelt es sich um eine Software, die den Datensatz "Barrierefreiheit an BW-Bahnhöfen" 
(https://www.mobidata-bw.de/dataset/bfrk-barrierefreiheit-an-bw-bahnhoefen) von "MobiData BW" herunterlädt und diesen visualisiert.

Die Daten werden bei jedem Start der Software neu synchronisiert und die Bilder werden bei Bedarf nachgeladen, die Software ist also 
auf eine dauerhafte Onlineverbindung angewiesen. Die Daten werden direkt von "MobiDataBW" heruntergeladen, es werden keine zusätzlichen
Server oder Clouddienste eingesetzt.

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

1. Rechts im Suchfeld einen Ort oder Bahnhof eingeben, z. B. "Stuttgart" oder "Schwabstraße". Die Liste wird beim Tippen
   gefiltert.
2. Den Bahnhof auswählen und "Bahnhof anzeigen" klicken (oder den Bahnhof doppelt anklicken). Beim ersten Bahnhof lädt
   die Software die Daten herunter (ca. 2 MB); das dauert je nach Verbindung einige Sekunden, eine Ladeanzeige zeigt den
   Fortschritt.
3. Unter "Ausstattung des Bahnhofs" die gewünschte Kategorie wählen, z. B. Aufzug oder Parkplatz, und rechts einen Eintrag
   anklicken. Links erscheint das Foto, rechts die Angaben und die Liste der verfügbaren Fotos und Positionen.

Nicht zu jedem Objekt enthält der Datensatz Fotos. Die Software zeigt dann eine Karte von OpenStreetMap mit der Position
des gewählten Objekts an.

Diese Software und der genutzte Datensatz können Fehler enthalten. Ich möchte darauf hinweisen, dass ich keinerlei Haftung übernehme.
Diese Software ist noch in einem sehr frühen Stadium, es können noch Fehler vorhanden sein!

Entstanden ist das Ganze 2022 als Lernprojekt, als ich mich als Software Engineer weitergebildet habe. Ende 2026 hat das
Projekt mit Unterstützung von KI ein Facelift bekommen: Anpassung an das aktuelle Datenformat der NVBW, neue Kartenanzeige,
modernere Oberfläche, Tests und automatische Releases. Diese Software kann
selbstverständlich auch angepasst werden, es wäre beispielsweise eine Version speziell für Radfahrer möglich, die nur 
B+R und Leihradanlagen enthält.

Da diese Software komplett in Java entwickelt ist, wäre ein Großteil des Codes auch für Android nutzbar.

Bei Fragen können Sie mich unter github@kirn-net.de erreichen. Weitere Projekte von mir: https://hkirn.github.io

## Screenshots

Start mit Bahnhofssuche:

![Startseite mit Bahnhofsliste und Suchfeld](Screenshots/startscreen.png)

Bahnhof gewählt (hier Lauffen (Neckar)):

![Bahnhof Lauffen (Neckar) mit Foto und Angaben](Screenshots/bahnhofSelected.png)

Bahnsteig mit Foto:

![Bahnsteig mit Foto und Angaben](Screenshots/haltesteigSelected.png)

Aufzug mit Foto:

![Aufzug mit Foto und Angaben](Screenshots/aufzugSelected.png)

Position eines Aufzugs auf der Karte:

![Kartenansicht mit Position des Aufzugs](Screenshots/positionSelected.png)

Fahrradabstellanlage (B+R):

![Fahrradabstellanlage mit Foto und Angaben](Screenshots/BuRSelected.png)

Fotos: NVBW, Datensatz "Barrierefreiheit an BW-Bahnhöfen" (dl-de/by-2-0); Karte © OpenStreetMap-Mitwirkende.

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
java -jar target/Bahnhofsblick-BW-1.0.0-jar-with-dependencies.jar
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

1. Version in der `pom.xml` setzen, z. B. `1.1.0`.
2. Release-Notes anlegen: `.github/release-notes/v1.1.0.md` (erste Zeile = Titel des Releases).
3. Committen und pushen, dann den Tag setzen und pushen:

   ```bash
   git tag v1.1.0
   git push origin v1.1.0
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
packaging/build-installer.sh 1.0.0 installer
```

## Lizenzen

Bahnhofsblick BW steht unter der [MIT-Lizenz](LICENSE).

Die verwendeten Daten und mitgelieferten Bibliotheken haben eigene Lizenzen. Eine vollständige Übersicht mit allen
Lizenztexten steht in [THIRD-PARTY-NOTICES.md](THIRD-PARTY-NOTICES.md); dieselben Dateien liegen in der JAR-Datei unter
`META-INF/`. Kurzfassung:

| Was | Lizenz |
|---|---|
| Datensätze "Barrierefreiheit an BW-Bahnhöfen" und "Haltestellen" der NVBW (inkl. Bildmaterial) | [Datenlizenz Deutschland – Namensnennung – Version 2.0](https://www.govdata.de/dl-de/by-2-0) |
| Kartendaten © OpenStreetMap-Mitwirkende | [ODbL](https://opendatacommons.org/licenses/odbl/) |
| OpenJFX / JavaFX 17.0.2 (im JAR enthalten) | GPL-2.0 mit Classpath Exception; enthaltene Komponenten u. a. LGPL-2.1 |
| Leaflet 1.9.4 (im JAR enthalten) | BSD-2-Clause |
| AtlantaFX 2.0.1 (im JAR enthalten) | MIT |

In der App zeigt der Button "Lizenzen" dieselben Informationen an.
