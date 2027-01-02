# Agent Instructions

## Feature Implementation & Delivery Cycle

Whenever asked to implement a feature or fix, follow the full delivery cycle:

1. **Implement & Verify**
   - Make the code changes and verify compilation/tests (e.g. `./gradlew compilePlainDebugKotlin`).

2. **Check for a Connected Phone**
   - Run `adb devices` to check if a device is plugged in and authorized (status `device`).

3. **Deploy Based on Device Availability**
   - **If a device is connected:**
     - Build and install the updated app directly onto the phone:
       ```bash
       ./gradlew installPlainDebug
       ```
   - **If no device is connected:**
     - Commit the changes and push to GitHub (`git add ... && git commit ... && git push`).
     - Pushing to any branch automatically triggers `.github/workflows/dev-apk.yml` (`Dev APK (Obtainium)`), which builds the `plainDebug` APK and publishes a new GitHub release so the app can be updated on the phone.
     - If needed, verify or manually trigger the workflow with `gh run list --workflow=dev-apk.yml` / `gh workflow run dev-apk.yml`.
