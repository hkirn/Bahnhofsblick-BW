# Drittanbieter-Hinweise

Bahnhofsblick BW selbst steht unter der [MIT-Lizenz](LICENSE).
Dieses Dokument listet alles, was nicht von diesem Projekt stammt: mitgelieferte
Bibliotheken, zur Laufzeit geladene Daten und Kartendienste.

Die Datei liegt im Repository und – zusammen mit `LICENSE` und dem Ordner `licenses/` –
im ausgelieferten JAR unter `META-INF/`.

## Im JAR enthaltene Bibliotheken

| Komponente | Version | Lizenz | Lizenztext |
|---|---|---|---|
| [OpenJFX / JavaFX](https://openjfx.io/) (`javafx-base`, `-graphics`, `-controls`, `-fxml`, `-web`, `-media`, jeweils mit den nativen Bibliotheken der Zielplattform: Linux, Windows oder macOS) | 17.0.2 | GPL-2.0 mit Classpath Exception | [licenses/javafx-17.0.2/LICENSE](licenses/javafx-17.0.2/LICENSE) |
| [Leaflet](https://leafletjs.com/) (Kartenanzeige) | 1.9.4 | BSD-2-Clause | [src/main/resources/map/leaflet/LICENSE](src/main/resources/map/leaflet/LICENSE) |
| [AtlantaFX](https://github.com/mkpaz/atlantafx) (`atlantafx-base`, Theme der Oberfläche) | 2.0.1 | MIT | [licenses/atlantafx-2.0.1/LICENSE](licenses/atlantafx-2.0.1/LICENSE) |

JavaFX enthält seinerseits Komponenten mit eigenen Lizenzen. Ihre Hinweise stammen
unverändert aus dem Quellcode von JavaFX 17.0.2
([openjdk/jfx17u, Tag `17.0.2+3`](https://github.com/openjdk/jfx17u/tree/17.0.2%2B3)):

| Komponente | in JavaFX-Modul | Lizenz (Kurzform) | Hinweis |
|---|---|---|---|
| WebKit | javafx.web | LGPL-2.1 | [webkit.md](licenses/javafx-17.0.2/webkit.md) |
| ICU | javafx.web | ICU-Lizenz | [icu_web.md](licenses/javafx-17.0.2/icu_web.md) |
| libxml2 | javafx.web | MIT | [libxml2.md](licenses/javafx-17.0.2/libxml2.md) |
| libxslt | javafx.web | MIT | [libxslt.md](licenses/javafx-17.0.2/libxslt.md) |
| GStreamer | javafx.media | LGPL-2.1 | [gstreamer.md](licenses/javafx-17.0.2/gstreamer.md) |
| GLib | javafx.media | LGPL-2.1 | [glib.md](licenses/javafx-17.0.2/glib.md) |
| libffi | javafx.media | MIT | [libffi.md](licenses/javafx-17.0.2/libffi.md) |
| Independent JPEG Group | javafx.graphics | IJG-Lizenz | [jpeg_fx.md](licenses/javafx-17.0.2/jpeg_fx.md) |
| Mesa 3D | javafx.graphics | MIT | [mesa3d.md](licenses/javafx-17.0.2/mesa3d.md) |
| Microsoft DirectShow Samples (nur Windows) | javafx.media | MIT | [directshow.md](licenses/javafx-17.0.2/directshow.md) |
| Microsoft Visual C++ Runtime / Universal CRT (`msvcp140.dll`, `vcruntime140*.dll`, `ucrtbase.dll`, `api-ms-win-*.dll`, nur Windows) | javafx.graphics | von Microsoft zur Weitergabe mit Anwendungen freigegebene Laufzeitbibliotheken | – |

Der Quellcode von JavaFX 17.0.2 einschließlich dieser Komponenten ist unter
<https://github.com/openjdk/jfx17u/tree/17.0.2%2B3> verfügbar. JavaFX wird unverändert
über Maven Central (`org.openjfx`) bezogen.

Nicht im JAR enthalten ist die Java-Laufzeitumgebung (JDK/JRE 17), sie muss separat
installiert sein. Nur für die Tests verwendet und nicht ausgeliefert wird
[JUnit 5](https://junit.org/junit5/) (EPL-2.0).

## Daten

### Barrierefreiheit an BW-Bahnhöfen (BFRK)

- Bereitsteller: NVBW – Nahverkehrsgesellschaft Baden-Württemberg mbH, über
  [MobiData BW](https://www.mobidata-bw.de)
- Datensatz: <https://www.mobidata-bw.de/dataset/bfrk-barrierefreiheit-an-bw-bahnhoefen>
- Lizenz: [Datenlizenz Deutschland – Namensnennung – Version 2.0](https://www.govdata.de/dl-de/by-2-0) (dl-de/by-2-0)
- Laut Datensatzbeschreibung gehört das Bildmaterial zum offenen Datensatz.
- Verwendung: Die CSV-Dateien (als ZIP-Datei) und Fotos werden zur Laufzeit vom Server der
  NVBW bzw. von MobiData BW geladen; die CSV-Dateien werden lokal gespeichert. Die App wählt
  Felder aus, filtert nach Bahnhof und bereitet sie für die Anzeige auf (lesbare Bezeichnungen,
  Zahlen im deutschen Format). Den Landkreis ermittelt sie aus dem amtlichen Kreisschlüssel
  in der Kennung der Station.

### Barrierefreiheit an BW-Haltestellen (BFRK, ÖPNV)

- Bereitsteller: NVBW – Nahverkehrsgesellschaft Baden-Württemberg mbH, über
  [MobiData BW](https://www.mobidata-bw.de)
- Datensatz: <https://www.mobidata-bw.de/dataset/bfrk-barrierefreiheit-an-bw-haltestellen>
- Lizenz: [Datenlizenz Deutschland – Namensnennung – Version 2.0](https://www.govdata.de/dl-de/by-2-0) (dl-de/by-2-0)
- Laut Datensatzbeschreibung gehört das Bildmaterial zum offenen Datensatz.
- Verwendung: wie beim Datensatz für die Bahnhöfe; geladen wird er erst, wenn in der App auf
  „Haltestellen (Bus, Stadtbahn)“ umgeschaltet wird.

### Testdaten

`src/test/resources/io/github/hkirn/bahnhofsblick/data/` enthält kurze Auszüge aus den
BFRK-Dateien (siehe oben, dl-de/by-2-0, NVBW). **Verändert:** Es sind jeweils nur wenige
Zeilen; `Aufzug_ohne_Pseudoobjekt.csv` ist zusätzlich künstlich in ein älteres Format
umgebaut (Spalte entfernt, Spalte umbenannt, Windows-Zeilenenden).

## Karte

- Kartendaten: © [OpenStreetMap](https://www.openstreetmap.org/copyright)-Mitwirkende,
  [Open Database License (ODbL)](https://opendatacommons.org/licenses/odbl/). Die
  Namensnennung wird auf jeder Karte angezeigt.
- Kartenkacheln: `tile.openstreetmap.org` der OpenStreetMap Foundation, genutzt gemäß der
  [Tile Usage Policy](https://operations.osmfoundation.org/policies/tiles/). Die App
  identifiziert sich dafür im User-Agent. Bei stärkerer Nutzung (z. B. viele Nutzer) muss
  auf einen eigenen oder kommerziellen Kachelanbieter gewechselt werden.
