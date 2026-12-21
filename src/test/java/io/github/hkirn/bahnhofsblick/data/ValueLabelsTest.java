package io.github.hkirn.bahnhofsblick.data;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;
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

  @Test
  public void numbersInGermanFormat() {
    assertEquals("2,5", ValueLabels.display("2.50"));
    assertEquals("12", ValueLabels.display("12.0"));
    assertEquals("-1,25", ValueLabels.display("-1.25"));
    assertEquals("76", ValueLabels.display("76"));
    // not a plain number: unchanged
    assertEquals("49.0764694 : 9.146202", ValueLabels.display("49.0764694 : 9.146202"));
    assertEquals("Gl. 2.3", ValueLabels.display("Gl. 2.3"));
  }

  @Test
  public void booleansAsJaNein() {
    assertEquals("Ja", ValueLabels.display("true"));
    assertEquals("Nein", ValueLabels.display("false"));
  }

  @Test
  public void zeroAndEmptyAreMissing() {
    assertTrue(ValueLabels.isMissing(null));
    assertTrue(ValueLabels.isMissing(" "));
    assertTrue(ValueLabels.isMissing("0"));
    assertTrue(ValueLabels.isMissing("0.0"));
    assertFalse(ValueLabels.isMissing("0.5"));
    assertFalse(ValueLabels.isMissing("10"));
    assertFalse(ValueLabels.isMissing("Nein"));
  }
}
