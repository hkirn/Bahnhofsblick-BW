package io.github.hkirn.bahnhofsblick.data;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;

import org.junit.jupiter.api.Test;

public class ValueLabelsTest {
  static {
    JUnitModuleAccess.ensureReadable();
  }

  @Test
  public void translatesKnownCodedValues() {
    assertEquals("Vorderradhalter ohne Bügelzusatz",
        ValueLabels.readable("VorderradhalterOhneBuegelzusatz"));
    assertEquals("Anlehnbügel", ValueLabels.readable("Anlehnbuegel"));
    assertEquals("keine Angaben", ValueLabels.readable("keineAngaben"));
    assertEquals("validierte Position", ValueLabels.readable("validierte-Position"));
  }

  @Test
  public void replacesUnderscoresBetweenWords() {
    assertEquals("Vitrine mit Licht", ValueLabels.readable("Vitrine_mit_Licht"));
    assertEquals("keine Beleuchtung", ValueLabels.readable("keine_Beleuchtung"));
  }

  @Test
  public void leavesOtherValuesAlone() {
    assertNull(ValueLabels.readable(null));
    assertEquals("Lauffen (Neckar)", ValueLabels.readable("Lauffen (Neckar)"));
    assertEquals("_", ValueLabels.readable("_"));
    assertEquals("www.adfc-bw.de/boeblingen-sindelfingen",
        ValueLabels.readable("www.adfc-bw.de/boeblingen-sindelfingen"));
    assertEquals("Objekt-Rohposition", ValueLabels.readable("Objekt-Rohposition"));
  }
}
