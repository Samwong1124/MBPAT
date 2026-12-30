# MBPAT 0.1

Android starter project and GameGuardian Lua test logger.

## Current scope
- Android app: start/stop a local test log and add manual observations.
- GameGuardian Lua: menu-driven notes saved to /sdcard/MBPAT/test-log.txt.
- No process-memory scanning or writing, process injection, anti-cheat bypass, or server-side modification.
- A client-side value is not authoritative in multiplayer. Only the world/server owner can approve and apply server-side changes.

## Build
GitHub Actions builds a debug APK on pushes to main or via workflow_dispatch.
Open Actions, select "Build MBPAT APK", and download the artifact named "MBPAT-debug-apk".

## Install
The output is a debug APK for testing, not a Play Store release.
