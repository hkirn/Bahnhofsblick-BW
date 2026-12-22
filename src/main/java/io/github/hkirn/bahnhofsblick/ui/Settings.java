package io.github.hkirn.bahnhofsblick.ui;

import io.github.hkirn.bahnhofsblick.data.Dataset;

import java.util.ArrayList;
import java.util.List;
import java.util.prefs.Preferences;

/**
 * User settings that are kept between starts (java.util.prefs: registry on Windows, plist on
 * macOS, ~/.java/.userPrefs on Linux). All reads have defaults, so missing or broken entries never
 * stop the app.
 */
final class Settings {
    static final int DEFAULT_FONT_SIZE = 14;
    static final int MIN_FONT_SIZE = 11;
    static final int MAX_FONT_SIZE = 24;
    static final int MAX_RECENT_STATIONS = 5;

    private static final String FONT_SIZE = "fontSize";
    private static final String DARK_THEME = "darkTheme";
    private static final String RECENT_STATIONS = "recentStations";
    private static final String DATASET = "dataset";
    private static final String CHECK_FOR_UPDATES = "checkForUpdates";

    private final Preferences preferences;

    Settings() {
        this(Preferences.userNodeForPackage(Settings.class));
    }

    Settings(Preferences preferences) {
        this.preferences = preferences;
    }

    int getFontSize() {
        return clampFontSize(preferences.getInt(FONT_SIZE, DEFAULT_FONT_SIZE));
    }

    void setFontSize(int fontSize) {
        preferences.putInt(FONT_SIZE, clampFontSize(fontSize));
    }

    static int clampFontSize(int fontSize) {
        return Math.max(MIN_FONT_SIZE, Math.min(MAX_FONT_SIZE, fontSize));
    }

    boolean isDarkTheme() {
        return preferences.getBoolean(DARK_THEME, false);
    }

    void setDarkTheme(boolean dark) {
        preferences.putBoolean(DARK_THEME, dark);
    }

    boolean isCheckForUpdates() {
        return preferences.getBoolean(CHECK_FOR_UPDATES, true);
    }

    void setCheckForUpdates(boolean check) {
        preferences.putBoolean(CHECK_FOR_UPDATES, check);
    }

    /** The dataset shown last: stations or bus and light rail stops. */
    Dataset getDataset() {
        return Dataset.fromName(preferences.get(DATASET, Dataset.BAHNHOEFE.name()));
    }

    void setDataset(Dataset dataset) {
        preferences.put(DATASET, dataset.name());
    }

    // stations keep the key of older versions; each dataset has its own list
    private static String recentKey(Dataset dataset) {
        return dataset == Dataset.BAHNHOEFE ? RECENT_STATIONS : RECENT_STATIONS + "." + dataset.name();
    }

    /** Ids of the recently opened stations, newest first. */
    List<String> getRecentStations() {
        return getRecentStations(Dataset.BAHNHOEFE);
    }

    void addRecentStation(String id) {
        addRecentStation(Dataset.BAHNHOEFE, id);
    }

    void removeRecentStation(String id) {
        removeRecentStation(Dataset.BAHNHOEFE, id);
    }

    /** Ids of the recently opened stations of the dataset, newest first. */
    List<String> getRecentStations(Dataset dataset) {
        String value = preferences.get(recentKey(dataset), "");
        List<String> ids = new ArrayList<>();
        for (String id : value.split("\n")) {
            if (!id.isBlank() && !ids.contains(id) && ids.size() < MAX_RECENT_STATIONS) {
                ids.add(id);
            }
        }
        return ids;
    }

    /** Moves the station to the front of the recently opened ones of its dataset. */
    void addRecentStation(Dataset dataset, String id) {
        List<String> ids = new ArrayList<>(getRecentStations(dataset));
        ids.remove(id);
        ids.add(0, id);
        if (ids.size() > MAX_RECENT_STATIONS) {
            ids = ids.subList(0, MAX_RECENT_STATIONS);
        }
        preferences.put(recentKey(dataset), String.join("\n", ids));
    }

    void removeRecentStation(Dataset dataset, String id) {
        List<String> ids = new ArrayList<>(getRecentStations(dataset));
        if (ids.remove(id)) {
            preferences.put(recentKey(dataset), String.join("\n", ids));
        }
    }
}
