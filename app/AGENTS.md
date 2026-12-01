# Android app

- `MainActivity.kt` cycles 3D → Report → Bill → RAB → Checks → Site. `StructureView.kt` deliberately draws with a plain Canvas View. Keep Android imports under `app/`. Keep the host `main()` entry points in `../src/`. R8 strips unreachable entry points in release builds.
- The RAB page refreshes `prices.template.txt`, `rab.template.txt` and `boq-template.xlsx` in `getExternalFilesDir(null)` on each visit. Push owner quotes as `prices.txt` and the priced contractor workbook as `rab.xlsx` via ADB, then reopen RAB. The XLSX takes precedence over `rab.txt`. New quotes require no APK rebuild. Read the shared model guidance for parsing and quantity rules.

## Build and device verification

- Use the repo wrapper. Check the current pins in `gradle/wrapper/gradle-wrapper.properties`, `gradle/gradle-daemon-jvm.properties`, `gradle/libs.versions.toml` and `app/build.gradle.kts`. At migration they specify Gradle 9.9.1, daemon JDK 25, AGP 9.5.3, Kotlin 2.4.21, compile SDK 37 minor 2, build tools 37.0.0, target 37, min 26, NDK 30.0.16248370 and CMake 4.1.2. Kotlin language level is 2.4 and Kotlin/Java target 17.
- Keep `libs.plugins.kotlin.android` at `apply false` in the root build. It pins KGP on the classpath for AGP's built-in Kotlin and `KotlinVersion.KOTLIN_2_4`. AGP rejects applying the separate plugin.
- Start at the repo root with `adb devices`. If there is no authorized, online, compatible device, report that device testing is blocked. The reference phone is the Exynos Galaxy S20 SM-G980F/DS. The APK is arm64-v8a only. An x86_64 build would require guarding the ARM intrinsics and implementing a compatible path. Use Android 15 (API 35) or later for the JUnit 6.1.3 instrumented suite.
- Run `./gradlew connectedAndroidTest` with applicable workstation limits. For a debug install use `./gradlew installDebug` with the same limits or `adb install -r app/build/outputs/apk/debug/mpmr.apk`. The variant output name is `mpmr.apk`. Use `adb logcat -d -s MPMR_PHASE1` for native failures.
- `DeviceVerificationTest` runs six tests covering the shared harness, native load, residuals, normalization and eigenvalue agreement, Kotlin and native rejection paths, and the mass vector size precondition. Instrumentation must call `runAllChecks()` and assert zero. The host `main()` calls `exitProcess`, which would kill the runner.
- The device baseline is 24 modes, relative residual below 1e-8, fundamental period about 0.0886 s, and MPMR summing to 1.0 in X and Y. Compare eigenvalues within tolerance. Eigenvectors can differ in sign or rotate within a degenerate subspace. Check ordering and degeneracy when residuals pass but eigenvalue comparison fails.
- `./gradlew assembleRelease` can produce an unsigned APK without signing settings. For a signed build supply `MPMR_KEYSTORE_FILE`, `MPMR_KEYSTORE_PASSWORD`, `MPMR_KEYSTORE_KEY_ALIAS` and `MPMR_KEYSTORE_KEY_PASSWORD` as Gradle properties or environment variables. Signing enables v1–v4. Keep values and key files out of the repository.

## Migration notes

The older Claude toolchain table lists Gradle 9.7.1, AGP 9.4.0, Kotlin 2.4.20 and compile SDK 37 minor 1. The root build comment still says Kotlin 2.4.10 and the app build comment still says 45 checks. The old global BuildConfig disable is absent from current `gradle.properties`. The module explicitly enables BuildConfig.