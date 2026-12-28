#!/bin/bash
# Builds the iOS app and sends it to TestFlight.
#
#   iosApp/testflight.sh <version> <build number>
#
# DESTINATION=export writes a signed .ipa instead of uploading, to try the script out.
# ASC_KEY_PATH, ASC_KEY_ID and ASC_ISSUER_ID sign in with an App Store Connect API key.
# Without them, the account added to Xcode is used.
set -euo pipefail

version=${1:?usage: testflight.sh <version> <build number>}
build=${2:?usage: testflight.sh <version> <build number>}
if ! [[ $version =~ ^[0-9]+\.[0-9]+\.[0-9]+$ ]]; then
  echo "Version must look like 1.2.3, not '$version'" >&2
  exit 1
fi

root=$(cd "$(dirname "$0")/.." && pwd)
out=${OUT_DIR:-$root/iosApp/build}
archive=$out/iosApp.xcarchive
derived=$out/DerivedData
rm -rf "$archive" "$out/export"
mkdir -p "$out"

auth=()
if [[ -n ${ASC_KEY_PATH:-} ]]; then
  auth=(-authenticationKeyPath "$ASC_KEY_PATH"
        -authenticationKeyID "${ASC_KEY_ID:?}"
        -authenticationKeyIssuerID "${ASC_ISSUER_ID:?}")
fi

# Unsigned, so that the machine needs no certificate. The export signs the app.
xcodebuild -project "$root/iosApp/iosApp.xcodeproj" -scheme iosApp -configuration Release \
  -destination "generic/platform=iOS" -derivedDataPath "$derived" -archivePath "$archive" \
  MARKETING_VERSION="$version" CURRENT_PROJECT_VERSION="$build" \
  CODE_SIGNING_ALLOWED=NO -quiet archive

options=$out/ExportOptions.plist
cp "$root/iosApp/ExportOptions.plist" "$options"
plutil -replace destination -string "${DESTINATION:-upload}" "$options"

xcodebuild -exportArchive -archivePath "$archive" -exportOptionsPlist "$options" \
  -exportPath "$out/export" -allowProvisioningUpdates ${auth[@]+"${auth[@]}"}

# The build phase uploads symbols in the background, which a CI machine may not wait for.
if [[ ${DESTINATION:-upload} == upload ]]; then
  "$derived/SourcePackages/checkouts/firebase-ios-sdk/Crashlytics/upload-symbols" \
    -gsp "$root/iosApp/iosApp/GoogleService-Info.plist" -p ios "$archive/dSYMs"
fi
