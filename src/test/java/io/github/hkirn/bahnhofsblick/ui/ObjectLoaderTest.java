package io.github.hkirn.bahnhofsblick.ui;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import io.github.hkirn.bahnhofsblick.data.JUnitModuleAccess;
import org.junit.jupiter.api.Test;

public class ObjectLoaderTest {
  static {
    JUnitModuleAccess.ensureReadable();
  }

  @Test
  public void positionOpensBundledMap() {
    String url = ObjectLoader.toWebViewUrl("geo:49.2021596,9.2288334");
    assertTrue(url.endsWith("/map/map.html#49.2021596,9.2288334"), url);
  }

  @Test
  public void bundledMapAndLeafletArePackaged() {
    for (String file :
        new String[] {
          "/map/map.html",
          "/map/leaflet/leaflet.js",
          "/map/leaflet/leaflet.css",
          "/map/leaflet/images/marker-icon.png"
        }) {
      assertTrue(ObjectLoader.class.getResource(file) != null, "fehlt: " + file);
    }
  }

  @Test
  public void missingLinkShowsEmptyPage() {
    assertEquals("about:blank", ObjectLoader.toWebViewUrl(null));
    assertEquals("about:blank", ObjectLoader.toWebViewUrl(" "));
  }

  @Test
  public void internalHostIsReplacedByPublicOne() {
    assertEquals(
        "https://mobidata-bw.de/bfrk/haltestelle/bilder/x.jpg",
        ObjectLoader.toWebViewUrl("http://10.70.190.33/bfrk/haltestelle/bilder/x.jpg"));
  }

  @Test
  public void otherLinksAreUnchanged() {
    assertEquals("https://example.org/a.jpg", ObjectLoader.toWebViewUrl("https://example.org/a.jpg"));
  }

  @Test
  public void browserOpensPositionOnOpenStreetMap() {
    assertEquals(
        "https://www.openstreetmap.org/?mlat=49.2021596&mlon=9.2288334#map=19/49.2021596/9.2288334",
        ObjectLoader.toBrowserUrl("geo:49.2021596,9.2288334"));
  }

  @Test
  public void browserOpensPhotoWithPublicHost() {
    assertEquals(
        "https://mobidata-bw.de/bfrk/haltestelle/bilder/x.jpg",
        ObjectLoader.toBrowserUrl("http://10.70.190.33/bfrk/haltestelle/bilder/x.jpg"));
  }

  @Test
  public void browserHasNothingToOpenWithoutLink() {
    assertNull(ObjectLoader.toBrowserUrl(null));
    assertNull(ObjectLoader.toBrowserUrl(""));
  }
}
