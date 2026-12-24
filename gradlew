#!/usr/bin/env sh
set -eu
VERSION=8.14.3
CACHE="${HOME}/.cache/nexclient-gradle"
HOME_DIR="$CACHE/gradle-$VERSION"
if [ ! -x "$HOME_DIR/bin/gradle" ]; then
  mkdir -p "$CACHE"
  ZIP="$CACHE/gradle-$VERSION-bin.zip"
  echo "Downloading Gradle $VERSION..."
  if command -v curl >/dev/null 2>&1; then curl -fL "https://services.gradle.org/distributions/gradle-$VERSION-bin.zip" -o "$ZIP"
  elif command -v wget >/dev/null 2>&1; then wget -O "$ZIP" "https://services.gradle.org/distributions/gradle-$VERSION-bin.zip"
  else echo "Install curl or wget to download Gradle." >&2; exit 1; fi
  unzip -oq "$ZIP" -d "$CACHE"
  rm -f "$ZIP"
fi
exec "$HOME_DIR/bin/gradle" "$@"
