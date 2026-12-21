package io.github.hkirn.bahnhofsblick.ui;

import java.io.IOException;
import java.io.InputStream;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.time.Duration;
import java.util.Optional;
import java.util.Properties;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/**
 * Asks GitHub for the latest release of the app. Pre-releases are not reported (the "latest"
 * endpoint skips them). Any error (no network, rate limit, unexpected answer) means "no update".
 */
final class UpdateCheck {
    static final String RELEASES_PAGE = "https://github.com/hkirn/Bahnhofsblick-BW/releases/latest";
    private static final String LATEST_RELEASE_API =
            "https://api.github.com/repos/hkirn/Bahnhofsblick-BW/releases/latest";
    private static final Pattern TAG_NAME = Pattern.compile("\"tag_name\"\\s*:\\s*\"v?([^\"]+)\"");

    /** A release that is newer than the running version. */
    record Release(String version, String url) {
    }

    private UpdateCheck() {
    }

    /** Version of the running app from version.properties (filled in by Maven), or null. */
    static String currentVersion() {
        try (InputStream in = UpdateCheck.class.getResourceAsStream(
                "/io/github/hkirn/bahnhofsblick/version.properties")) {
            if (in == null) {
                return null;
            }
            Properties properties = new Properties();
            properties.load(in);
            String version = properties.getProperty("version");
            return version == null || version.contains("${") ? null : version;
        } catch (IOException e) {
            return null;
        }
    }

    /** Blocking; call it from a background thread. */
    static Optional<Release> findNewerRelease() {
        String current = currentVersion();
        if (current == null) {
            return Optional.empty();
        }
        try {
            HttpClient client = HttpClient.newBuilder()
                    .connectTimeout(Duration.ofSeconds(5))
                    .followRedirects(HttpClient.Redirect.NORMAL)
                    .build();
            HttpRequest request = HttpRequest.newBuilder(URI.create(LATEST_RELEASE_API))
                    .timeout(Duration.ofSeconds(10))
                    .header("Accept", "application/vnd.github+json")
                    .header("User-Agent", "Bahnhofsblick-BW/" + current)
                    .build();
            HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());
            if (response.statusCode() != 200) {
                return Optional.empty();
            }
            return latestVersion(response.body())
                    .filter(latest -> isNewer(latest, current))
                    .map(latest -> new Release(latest, RELEASES_PAGE));
        } catch (IOException | RuntimeException e) {
            return Optional.empty();
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            return Optional.empty();
        }
    }

    /** Version from the tag of GitHub's release JSON, without the leading "v". */
    static Optional<String> latestVersion(String releaseJson) {
        Matcher matcher = TAG_NAME.matcher(releaseJson == null ? "" : releaseJson);
        return matcher.find() ? Optional.of(matcher.group(1)) : Optional.empty();
    }

    /**
     * Compares versions like "1.10.0" and "1.9.2" number by number; missing parts count as 0. A
     * suffix after "-" (pre-release) is ignored.
     */
    static boolean isNewer(String candidate, String current) {
        int[] a = numbers(candidate);
        int[] b = numbers(current);
        for (int i = 0; i < Math.max(a.length, b.length); i++) {
            int x = i < a.length ? a[i] : 0;
            int y = i < b.length ? b[i] : 0;
            if (x != y) {
                return x > y;
            }
        }
        return false;
    }

    private static int[] numbers(String version) {
        String[] parts = version.split("-", 2)[0].split("\\.");
        int[] numbers = new int[parts.length];
        for (int i = 0; i < parts.length; i++) {
            try {
                numbers[i] = Integer.parseInt(parts[i].trim());
            } catch (NumberFormatException e) {
                numbers[i] = 0;
            }
        }
        return numbers;
    }
}
