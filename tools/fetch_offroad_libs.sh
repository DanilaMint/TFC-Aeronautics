#!/usr/bin/env bash
# Fetch compile-only jars for the offroad/simulated/sable integration
# (wooden wheel feature) into libs/.
#
# Sources:
#   * offroad + simulated -> nested jarjar entries of create-aeronautics-bundled
#   * sable               -> the mod jar itself (Prism instance mods folder)
#   * veil                -> nested jarjar entry of the sable jar
#
# libs/ is gitignored, so this has to be run once per checkout.
set -euo pipefail

REPO="$(cd "$(dirname "${BASH_SOURCE[0]}")/.." && pwd)"
LIBS="$REPO/libs"
INSTANCE="${PRISM_INSTANCE:-$HOME/.var/app/org.prismlauncher.PrismLauncher/data/PrismLauncher/instances/tfcaeronauticsdev/minecraft}"

mkdir -p "$LIBS"

bundle="$(find "$INSTANCE/mods" -maxdepth 1 -name 'create-aeronautics-bundled-*.jar' | head -1)"
sable="$(find "$INSTANCE/mods" -maxdepth 1 -name 'sable-neoforge-*.jar' | head -1)"

if [[ -z "$bundle" ]]; then
  echo "ERROR: create-aeronautics-bundled jar not found in $INSTANCE/mods" >&2
  echo "       set PRISM_INSTANCE=<instance>/minecraft and retry" >&2
  exit 1
fi
if [[ -z "$sable" ]]; then
  echo "ERROR: sable jar not found in $INSTANCE/mods" >&2
  exit 1
fi

tmp="$(mktemp -d)"
trap 'rm -rf "$tmp"' EXIT

# offroad + simulated live in the bundle's jarjar folder
( cd "$tmp" && unzip -o -q "$bundle" 'META-INF/jarjar/*.jar' )
for jar in "$tmp"/META-INF/jarjar/*.jar; do
  case "$(basename "$jar")" in
    *offroad*)   cp "$jar" "$LIBS/offroad-neoforge-$(basename "$jar" | sed -E 's/^dev\.ryanhcode\.offroad\.offroad-neoforge-[0-9.]+-([0-9.]+)\.jar$/\1.jar/')" ;;
    *simulated*) cp "$jar" "$LIBS/simulated-neoforge-$(basename "$jar" | sed -E 's/^dev\.simulated_team\.simulated\.simulated-neoforge-[0-9.]+-([0-9.]+)\.jar$/\1.jar/')" ;;
  esac
done

# sable itself
cp "$sable" "$LIBS/$(basename "$sable")"

# veil and sable-companion are jarjar-ed inside the sable jar
mkdir -p "$tmp/sable"
( cd "$tmp/sable" && unzip -o -q "$sable" 'META-INF/jarjar/*.jar' )
for jar in "$tmp"/sable/META-INF/jarjar/*.jar; do
  case "$(basename "$jar")" in
    *veil*) cp "$jar" "$LIBS/veil-neoforge-$(basename "$jar" | sed -E 's/^veil-neoforge-[0-9.]+-([0-9.]+)\.jar$/\1.jar/')" ;;
    sable-companion-*) cp "$jar" "$LIBS/$(basename "$jar")" ;;
  esac
done

echo "libs/ now contains:"
ls -1 "$LIBS"
