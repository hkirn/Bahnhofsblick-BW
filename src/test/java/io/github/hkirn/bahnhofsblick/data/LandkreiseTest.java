package io.github.hkirn.bahnhofsblick.data;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;

import org.junit.jupiter.api.Test;

public class LandkreiseTest {
  static {
    JUnitModuleAccess.ensureReadable();
  }

  @Test
  public void districtFromStopId() {
    assertEquals("Heilbronn (Land)", Landkreise.fromId("de:08125:1438"));
    assertEquals("Heilbronn (Stadt)", Landkreise.fromId("de:08121:12"));
    assertEquals("Mannheim", Landkreise.fromId("de:08222:2417"));
    assertEquals("Stuttgart", Landkreise.fromId("de:08111:6115:1:1")); // platform id
    assertEquals("Neu-Ulm", Landkreise.fromId("de:09775:9301"));
  }

  @Test
  public void swissAndUnknownIds() {
    assertEquals("Schweiz", Landkreise.fromId("ch:23005:827"));
    assertNull(Landkreise.fromId("de:99999:1"));
    assertNull(Landkreise.fromId("Haltestelle"));
    assertNull(Landkreise.fromId(null));
  }
}
