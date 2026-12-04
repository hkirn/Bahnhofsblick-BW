#!/usr/bin/env bash
# Builds native installers with jpackage for the operating system it runs on
# (jpackage cannot cross-build):
#   Linux   -> .deb (and .rpm if rpmbuild is installed)
#   Windows -> .msi (needs the WiX Toolset 3 on the PATH or in "Program Files (x86)")
#   macOS   -> .dmg
# The installers contain a trimmed Java runtime (jlink), users do not need Java.
#
# Usage (from the project root, after "mvn package"):
#   packaging/build-installer.sh <pom-version> <output-dir>
# Run it with JDK 17: the bundled runtime is taken from the JDK that runs jpackage.

set -euo pipefail

VERSION="$1"
DEST="$2"
JAR="target/Bahnhofsblick-BW-${VERSION}-jar-with-dependencies.jar"
test -f "$JAR" || { echo "missing $JAR - run mvn package first" >&2; exit 1; }

INPUT="$(mktemp -d)"
trap 'rm -rf "$INPUT"' EXIT
cp "$JAR" "$INPUT/bahnhofsblick-bw.jar"
mkdir -p "$DEST"

# JDK modules needed by the app and JavaFX (controls, fxml, web, media).
# jdk.crypto.ec is required for HTTPS connections to the NVBW and OSM servers.
MODULES="java.base,java.desktop,java.logging,java.net.http,java.scripting,java.xml,jdk.crypto.ec,jdk.jsobject,jdk.unsupported,jdk.xml.dom"

# options for building the application itself
APP=(
  --vendor "Holger Kirn"
  --copyright "Copyright (c) 2022 Holger Kirn"
  --description "Bahnhöfe in Baden-Württemberg vorab ansehen: Fotos, Lage und Barrierefreiheit"
  --input "$INPUT"
  --main-jar bahnhofsblick-bw.jar
  --main-class io.github.hkirn.bahnhofsblick.Main
  --add-modules "$MODULES"
  --jlink-options "--strip-debug --no-header-files --no-man-pages --strip-native-commands"
)
# options for the installer package
PACKAGE=(--license-file LICENSE --dest "$DEST")

case "$(uname -s)" in
  Linux*)
    LINUX=(--name Bahnhofsblick-BW --icon packaging/icon.png
           --linux-package-name bahnhofsblick-bw --linux-shortcut
           --linux-menu-group "Education;Utility" --linux-app-category misc)
    jpackage --type deb "${APP[@]}" "${PACKAGE[@]}" --app-version "$VERSION" "${LINUX[@]}"
    if command -v rpmbuild >/dev/null; then
      jpackage --type rpm "${APP[@]}" "${PACKAGE[@]}" --app-version "$VERSION" "${LINUX[@]}"
    fi
    ;;
  MINGW*|MSYS*|CYGWIN*)
    # The upgrade UUID must stay the same for all versions, so that a new
    # installer replaces the old installation instead of installing twice.
    jpackage --type msi "${APP[@]}" "${PACKAGE[@]}" --app-version "$VERSION" --name "Bahnhofsblick BW" --icon packaging/icon.ico \
      --win-menu --win-menu-group "Bahnhofsblick BW" --win-shortcut --win-dir-chooser \
      --win-per-user-install --win-upgrade-uuid 5b0f3c1e-6a2d-4e8b-9f47-3d1c2a7b8e90
    ;;
  Darwin*)
    # jpackage on macOS rejects versions starting with 0 ("0.11.0"). Build the app with a
    # placeholder version, then put the real version into Info.plist, re-sign the bundle
    # ad hoc (required on Apple silicon after changing it) and build the .dmg from it.
    APP_DIR="$(mktemp -d)"
    jpackage --type app-image "${APP[@]}" --app-version 1.0.0 --dest "$APP_DIR" \
      --name "Bahnhofsblick BW" --icon packaging/icon.icns --mac-package-name "Bahnhofsblick BW"
    BUNDLE="$APP_DIR/Bahnhofsblick BW.app"
    plutil -replace CFBundleShortVersionString -string "$VERSION" "$BUNDLE/Contents/Info.plist"
    plutil -replace CFBundleVersion -string "$VERSION" "$BUNDLE/Contents/Info.plist"
    codesign --force --deep --sign - "$BUNDLE"
    jpackage --type dmg "${PACKAGE[@]}" --app-image "$BUNDLE" --app-version 1.0.0 \
      --name "Bahnhofsblick BW"
    rm -rf "$APP_DIR"
    ;;
  *)
    echo "unsupported OS: $(uname -s)" >&2; exit 1 ;;
esac

ls -l "$DEST"
