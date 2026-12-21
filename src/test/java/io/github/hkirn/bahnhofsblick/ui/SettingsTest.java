package io.github.hkirn.bahnhofsblick.ui;

import static org.junit.jupiter.api.Assertions.assertEquals;

import io.github.hkirn.bahnhofsblick.data.JUnitModuleAccess;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.prefs.AbstractPreferences;
import org.junit.jupiter.api.Test;

public class SettingsTest {
  static {
    JUnitModuleAccess.ensureReadable();
  }

  /** Keeps the values in memory, so the test does not touch the user's real settings. */
  private static class MemoryPreferences extends AbstractPreferences {
    private final Map<String, String> values = new HashMap<>();

    MemoryPreferences() {
      super(null, "");
    }

    @Override protected void putSpi(String key, String value) { values.put(key, value); }
    @Override protected String getSpi(String key) { return values.get(key); }
    @Override protected void removeSpi(String key) { values.remove(key); }
    @Override protected void removeNodeSpi() { }
    @Override protected String[] keysSpi() { return values.keySet().toArray(new String[0]); }
    @Override protected String[] childrenNamesSpi() { return new String[0]; }
    @Override protected AbstractPreferences childSpi(String name) { return null; }
    @Override protected void syncSpi() { }
    @Override protected void flushSpi() { }
  }

  @Test
  public void recentStationsNewestFirstWithoutDuplicates() {
    Settings settings = new Settings(new MemoryPreferences());
    for (String id : new String[] {"a", "b", "c", "b", "d", "e", "f"}) {
      settings.addRecentStation(id);
    }
    assertEquals(List.of("f", "e", "d", "b", "c"), settings.getRecentStations());
    settings.removeRecentStation("d");
    assertEquals(List.of("f", "e", "b", "c"), settings.getRecentStations());
  }

  @Test
  public void fontSizeStaysInRange() {
    Settings settings = new Settings(new MemoryPreferences());
    assertEquals(Settings.DEFAULT_FONT_SIZE, settings.getFontSize());
    settings.setFontSize(100);
    assertEquals(Settings.MAX_FONT_SIZE, settings.getFontSize());
    settings.setFontSize(1);
    assertEquals(Settings.MIN_FONT_SIZE, settings.getFontSize());
  }
}
