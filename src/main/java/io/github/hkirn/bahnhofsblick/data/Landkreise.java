package io.github.hkirn.bahnhofsblick.data;

import java.util.Map;

/**
 * District (Land- or Stadtkreis) of a stop from its id. Stop ids (DHID) contain the official
 * district key, e.g. "de:08125:1438" lies in 08125 = Landkreis Heilbronn. Names as known from
 * the NVBW stop list: a city and a rural district of the same name are told apart by "(Stadt)"
 * and "(Land)".
 */
public final class Landkreise {

  private static final Map<String, String> NAMES = Map.ofEntries(
      // Baden-Württemberg: 9 Stadtkreise, 35 Landkreise
      Map.entry("08111", "Stuttgart"),
      Map.entry("08115", "Böblingen"),
      Map.entry("08116", "Esslingen"),
      Map.entry("08117", "Göppingen"),
      Map.entry("08118", "Ludwigsburg"),
      Map.entry("08119", "Rems-Murr-Kreis"),
      Map.entry("08121", "Heilbronn (Stadt)"),
      Map.entry("08125", "Heilbronn (Land)"),
      Map.entry("08126", "Hohenlohekreis"),
      Map.entry("08127", "Schwäbisch Hall"),
      Map.entry("08128", "Main-Tauber-Kreis"),
      Map.entry("08135", "Heidenheim"),
      Map.entry("08136", "Ostalbkreis"),
      Map.entry("08211", "Baden-Baden"),
      Map.entry("08212", "Karlsruhe (Stadt)"),
      Map.entry("08215", "Karlsruhe (Land)"),
      Map.entry("08216", "Rastatt"),
      Map.entry("08221", "Heidelberg"),
      Map.entry("08222", "Mannheim"),
      Map.entry("08225", "Neckar-Odenwald-Kreis"),
      Map.entry("08226", "Rhein-Neckar-Kreis"),
      Map.entry("08231", "Pforzheim"),
      Map.entry("08235", "Calw"),
      Map.entry("08236", "Enzkreis"),
      Map.entry("08237", "Freudenstadt"),
      Map.entry("08311", "Freiburg im Breisgau"),
      Map.entry("08315", "Breisgau-Hochschwarzwald"),
      Map.entry("08316", "Emmendingen"),
      Map.entry("08317", "Ortenaukreis"),
      Map.entry("08325", "Rottweil"),
      Map.entry("08326", "Schwarzwald-Baar-Kreis"),
      Map.entry("08327", "Tuttlingen"),
      Map.entry("08335", "Konstanz"),
      Map.entry("08336", "Lörrach"),
      Map.entry("08337", "Waldshut"),
      Map.entry("08415", "Reutlingen"),
      Map.entry("08416", "Tübingen"),
      Map.entry("08417", "Zollernalbkreis"),
      Map.entry("08421", "Ulm"),
      Map.entry("08425", "Alb-Donau-Kreis"),
      Map.entry("08426", "Biberach"),
      Map.entry("08435", "Bodenseekreis"),
      Map.entry("08436", "Ravensburg"),
      Map.entry("08437", "Sigmaringen"),
      // neighbouring districts with stops in the NVBW data
      Map.entry("07334", "Germersheim"),
      Map.entry("09774", "Günzburg"),
      Map.entry("09775", "Neu-Ulm"),
      Map.entry("09776", "Lindau (Bodensee)"));

  private Landkreise() {
  }

  /** District of a stop id like "de:08125:1438"; "Schweiz" for Swiss stops; null if unknown. */
  public static String fromId(String id) {
    if (id == null) {
      return null;
    }
    String[] parts = id.split(":");
    if (parts.length < 2) {
      return null;
    }
    if (parts[0].equals("ch")) {
      return "Schweiz";
    }
    return parts[0].equals("de") ? NAMES.get(parts[1]) : null;
  }
}
