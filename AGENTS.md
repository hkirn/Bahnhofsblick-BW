# AGENTS.md – Hinweise für KI-Agenten und neue Entwickler

Bahnhofsblick BW ist eine JavaFX-Desktop-App, die die offenen NVBW-Datensätze "Barrierefreiheit an BW-Bahnhöfen" und
"Barrierefreiheit an BW-Haltestellen" (umschaltbar)
(je eine ZIP-Datei mit CSV-Dateien, zur Laufzeit von nvbw.de geladen) anzeigt. Nutzerdoku: [README.md](README.md).

## Bauen und Testen

- **JDK 17** verwenden (Zielplattform; neuere JDKs bauen auch, verdecken aber Java-17-Inkompatibilitäten).
- `mvn clean package` – kompiliert, führt alle Tests aus (aktuell 63), baut
  `target/Bahnhofsblick-BW-<Version>-jar-with-dependencies.jar` (lauffähig, inkl. JavaFX für die aktuelle Plattform).
- `mvn test` – nur Tests. `mvn javafx:run` – App auf dem Modulpfad starten (so wie IntelliJ).
- `java -jar target/Bahnhofsblick-BW-<Version>-jar-with-dependencies.jar` – App auf dem Classpath starten.
- Die App lädt beim Start die ZIP-Datei mit allen CSV-Dateien des Datensatzes (`NvbwDataset`, ca. 3 MB; fehlt sie
  oder eine Datei darin, werden die Dateien einzeln geladen) und speichert sie lokal (`DatasetCache`); danach fragt sie nur per `If-Modified-Since` nach Änderungen, ohne Netz nimmt sie die gespeicherten
  Daten. Ohne Netz und ohne gespeicherte Daten bleibt die Liste leer.
- Tests brauchen kein Netz und keine Anzeige. Änderungen an der Oberfläche zusätzlich durch Starten der App prüfen –
  am besten mit JDK 17 und einem kleinen Skript, das die Szene per `Scene.snapshot` als PNG speichert.

## Aufbau

Ein Java-Modul `io.github.hkirn.bahnhofsblick` ([module-info.java](src/main/java/module-info.java)):

| Paket | Inhalt |
|---|---|
| `io.github.hkirn.bahnhofsblick` | `Main` – Startklasse für das JAR (ruft `BahnhofsblickApp.main`) |
| `….ui` | `BahnhofsblickApp` (Theme, Fenster), `MainController` (FXML-Controller, Laden im Hintergrund), `ObjectLoader` (Detailanzeige, `toWebViewUrl`), `TableViewCreator` (Tabellen, Linkliste), `Settings` (gespeicherte Einstellungen über `java.util.prefs`), `UpdateCheck` (fragt GitHub nach neuerem Release) |
| `….model` | `InfoObject`, `LinkObject` – Zeilen für Tabellen/Listen (per `PropertyValueFactory` gelesen, daher exportiert) |
| `….data` | `CsvRow` (CSV-Parser), `StationManager` (lädt und hält alle Objekte), `ObjectTemplate` + je eine `*Object`-Klasse pro Objektart, `ValueLabels` (Rohwerte lesbar machen), `StationSummary` (Kurzübersicht „Auf einen Blick“), `Dataset` (die zwei NVBW-Datensätze: Bahnhöfe und Haltestellen, mit URLs und Bezeichnungen), `NvbwDataset` (CSV-Dateien aus der ZIP-Datei, sonst einzeln), `DatasetCache` (Downloads lokal speichern), `Landkreise` (Landkreis aus dem Kreisschlüssel der Stations-ID, z. B. `de:08125:…`) |

Ressourcen: `src/main/resources/io/github/hkirn/bahnhofsblick/ui/` (`main-view.fxml`, `app.css`),
`startscreen.html`, `license.html`, `page.css` (Stil beider HTML-Seiten), `map/` (Leaflet-Karte). `src/main/resources-filtered/…/version.properties` wird von Maven mit der
Projektversion gefüllt (für den Update-Hinweis).

## Wichtige Eigenheiten – nicht versehentlich "aufräumen"

- **CSV über Spaltennamen lesen:** Die NVBW fügt immer wieder Spalten ein oder benennt sie um. Felder werden mit
  `row.get("Spaltenname")` gelesen, nie über die Position. Bei Umbenennungen beide Namen angeben:
  `row.get("NeuerName", "AlterName")`. Fehlende Spalten liefern `null`, ungültige Zahlen 0 – nicht abstürzen.
- **Testdaten sind echte Auszüge** in `src/test/resources/io/github/hkirn/bahnhofsblick/data/`, teils mit BOM und
  Windows-Zeilenenden. `.gitattributes` setzt dafür `-text`; diese Dateien nicht normalisieren.
- **Tests im Modul:** IntelliJ führt JUnit auf dem Modulpfad aus. Deshalb sind Testklassen und -methoden `public` und
  rufen in einem `static`-Block `JUnitModuleAccess.ensureReadable()` auf. Neue Testklassen genauso anlegen.
- **Positionen** sind `geo:lat,lon`-Links (`ObjectTemplate.getPosLink`). `ObjectLoader.toWebViewUrl` macht daraus
  `map/map.html#lat,lon` (gebündeltes Leaflet 1.9.4 mit OSM-Kacheln).
- **WebView-Workarounds** (JavaFX 17): `BahnhofsblickApp` setzt `com.sun.webkit.useHTTP2Loader=false` (sonst bleiben
  Kartenkacheln nach abgebrochenen Ladevorgängen aus), `map.html` setzt `L_DISABLE_3D = true` (sonst bleiben Kacheln
  grau). Beide nicht entfernen. Die OSM-Einbettungsseite funktioniert nicht (braucht WebGL).
- **User-Agent:** `MainController` hängt einen App-Namen mit Repo-URL an (OSM Tile Usage Policy) – beibehalten.
- **Theme:** AtlantaFX **2.0.1** ist die letzte Version für Java 17 (2.1+ braucht Java 21). Farben in `app.css` über
  die Theme-Variablen (`-color-fg-muted`, `-color-border-default`, …).
- **Zwei Datensätze:** Beide haben dasselbe Dateiformat. Die App hält pro Datensatz einen `StationManager`
  (`MainController.managers`); der Haltestellen-Datensatz wird erst beim ersten Umschalten geladen. Dateien, die ein
  Datensatz nicht hat (z. B. Rolltreppen bei Haltestellen), stehen in `Dataset` und werden nicht angefragt.
  Texte wie „Bahnhof“/„Haltestelle“ setzt `MainController.applyDatasetTexts`.
- **Laden im Hintergrund:** `MainController.openStation` lädt alle Objektarten in einem `Task`. Währenddessen sind
  die Knöpfe gesperrt, weil `StationManager` nicht threadsicher ist. Nichts einbauen, was während des Ladens auf
  `StationManager` zugreift.
- **Einstellungen in Tests und Testläufen:** `Settings` schreibt in die echten Benutzereinstellungen. Tests nutzen
  ein `Preferences`-Objekt im Speicher; Testläufe der App mit `-Djava.util.prefs.userRoot=<tmp>` und `-Dbahnhofsblick.cacheDir=<tmp>` starten, damit
  echte Einstellungen und der echte Daten-Cache unberührt bleiben.
- **Dunkles Design der HTML-Seiten:** `MainController.applyWebTheme` setzt nach jedem Laden die Klasse `dark` am
  `html`-Element; die Farben dafür stehen in `page.css`.
- `googlebb76cddcf05f88b3.html` im Wurzelverzeichnis ist eine Google-Verifikationsdatei – nicht löschen.

## Neue Objektart oder neues Feld

- **Neues Feld:** in der `*Object`-Klasse mit `row.get(...)` lesen, in `getInfo()` bzw. `getLink()` ausgeben, in
  `DatasetParsingTest` absichern (bei Bedarf Fixture-Zeile aus der echten CSV ergänzen).
- **Neue Objektart:** `*Object extends ObjectTemplate` mit Konstruktor `(CsvRow row)`; in `StationManager` Liste,
  `create*`, `search*ById` und einen `case` in `getObjekteList`; in `ObjectLoader` einen `case` und eine
  `refresh*`-Methode; in `MainController` Eintrag in `OBJECT_TYPES`, `@FXML`-Button, `onActionBtnDisplay*`,
  `createButtonList` und `checkObjectListAndActivateButtons`; Button in `main-view.fxml`.

## Konventionen

- Oberflächentexte und Nutzerdoku auf **Deutsch**; Code-Kommentare und Commit-Nachrichten auf **Englisch**.
- Neue Abhängigkeiten nur mit Lizenzprüfung: Lizenztext nach `licenses/<name>-<version>/`, Eintrag in
  [THIRD-PARTY-NOTICES.md](THIRD-PARTY-NOTICES.md), [license.html](src/main/resources/license.html) und der
  Lizenztabelle der README. `LICENSE`, `THIRD-PARTY-NOTICES.md` und `licenses/` landen über die `pom.xml` im JAR.
- Nicht ins Repository: `.idea/`, `*.iml`, `target/` (siehe `.gitignore`).
- Datenquellen sind unter dl-de/by-2-0 (Namensnennung NVBW, Änderungen kennzeichnen) bzw. ODbL (OSM) lizenziert;
  Fotos/Screenshots mit NVBW-Fotos entsprechend kennzeichnen.

## CI und Releases

- `.github/workflows/maven.yml`: Build und Tests bei jedem Push auf `main`.
- `.github/workflows/release.yml`: bei einem Tag `v*`. Ablauf: Version in `pom.xml` erhöhen, Release-Notes
  `.github/release-notes/<tag>.md` anlegen (erste Zeile = Titel), committen, pushen, dann Tag pushen
  (z. B. `v1.1.0`). Der Workflow prüft Tag gegen Version, baut je ein JAR für Linux, Windows, macOS Intel und
  macOS Apple Silicon (`-Djavafx.platform=…`) sowie native Installer und legt den Release an; Tags mit `-` werden
  Pre-Releases. *Run workflow* (workflow_dispatch) baut alles nur als Artefakte, ohne Release.
- **Installer:** `packaging/build-installer.sh` ruft `jpackage` auf (.msi/.dmg/.deb/.rpm, mit per `jlink`
  abgespeckter Java-17-Laufzeit). `jpackage` baut nur für das laufende System, daher ein Job pro OS. Eigenheiten:
  Windows braucht WiX Toolset 3; macOS lehnt Versionen mit führender 0 ab; das `.deb` wird auf Ubuntu 22.04 gebaut,
  damit die Paketabhängigkeiten auch auf älteren Systemen passen; die `--win-upgrade-uuid` nie ändern (sonst
  installieren Updates doppelt). Braucht die App ein weiteres JDK-Modul, muss es in `MODULES` im Skript ergänzt
  werden – sonst fehlt es nur in den Installern, nicht beim Start per JAR.
- **Installationsanleitung:** [INSTALLATION.md](INSTALLATION.md) (Schritte, Gründe für die Warnungen, Screenshots
  `Screenshots/install-*.png`). README und Release-Notes enthalten nur die Kurzfassung und verlinken darauf.
- Icon: `packaging/icon.{png,ico,icns}`, Fenster-Icon unter `src/main/resources/…/ui/icon-*.png`.
- Windows- und macOS-Dateien werden nur gebaut, nicht automatisch getestet.
