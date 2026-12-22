package io.github.hkirn.bahnhofsblick.ui;

import static org.junit.jupiter.api.Assertions.assertEquals;

import io.github.hkirn.bahnhofsblick.data.JUnitModuleAccess;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

public class TableViewCreatorTest {
  static {
    JUnitModuleAccess.ensureReadable();
  }

  private static List<String> sorted(String... values) {
    List<String> list = new ArrayList<>(List.of(values));
    list.sort(TableViewCreator::naturalCompare);
    return list;
  }

  @Test
  public void numbersAreSortedByValue() {
    assertEquals(List.of("INFRA-de:08125:1438-TREPPE-2", "INFRA-de:08125:1438-TREPPE-10"),
        sorted("INFRA-de:08125:1438-TREPPE-10", "INFRA-de:08125:1438-TREPPE-2"));
    assertEquals(
        List.of("Steig 1, Nr. 3: Bahnsteigende", "Steig 2, Nr. 2: H-Tafel",
            "Steig 2, Nr. 10: Bahnsteigende", "Steig 10, Nr. 1: Bahnsteiganfang"),
        sorted("Steig 10, Nr. 1: Bahnsteiganfang", "Steig 2, Nr. 10: Bahnsteigende",
            "Steig 1, Nr. 3: Bahnsteigende", "Steig 2, Nr. 2: H-Tafel"));
  }

  @Test
  public void textIgnoresCaseAndNullComesFirst() {
    assertEquals(0, TableViewCreator.naturalCompare("Aufzug", "aufzug"));
    assertEquals(0, TableViewCreator.naturalCompare("Nr. 02", "Nr. 2"));
    assertEquals(-1, Integer.signum(TableViewCreator.naturalCompare(null, "a")));
    assertEquals(-1, Integer.signum(TableViewCreator.naturalCompare("Steig", "Steig 1")));
  }
}
