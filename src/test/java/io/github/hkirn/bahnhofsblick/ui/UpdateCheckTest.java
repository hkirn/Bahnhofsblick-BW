package io.github.hkirn.bahnhofsblick.ui;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import io.github.hkirn.bahnhofsblick.data.JUnitModuleAccess;
import java.util.Optional;
import org.junit.jupiter.api.Test;

public class UpdateCheckTest {
  static {
    JUnitModuleAccess.ensureReadable();
  }

  @Test
  public void versionsAreComparedNumerically() {
    assertTrue(UpdateCheck.isNewer("1.10.0", "1.9.2"));
    assertTrue(UpdateCheck.isNewer("1.2", "1.1.9"));
    assertFalse(UpdateCheck.isNewer("1.1.0", "1.1.0"));
    assertFalse(UpdateCheck.isNewer("1.1", "1.1.0"));
    assertFalse(UpdateCheck.isNewer("1.0.9", "1.1.0"));
  }

  @Test
  public void tagIsReadFromReleaseJson() {
    String json = "{\"url\":\"x\",\"tag_name\": \"v1.2.0\",\"name\":\"Version 1.2.0\"}";
    assertEquals(Optional.of("1.2.0"), UpdateCheck.latestVersion(json));
    assertEquals(Optional.empty(), UpdateCheck.latestVersion("{\"message\":\"Not Found\"}"));
    assertEquals(Optional.empty(), UpdateCheck.latestVersion(null));
  }

  @Test
  public void runningVersionComesFromMaven() {
    String version = UpdateCheck.currentVersion();
    assertTrue(version != null && version.matches("\\d+\\.\\d+\\.\\d+.*"), "Version: " + version);
  }
}
