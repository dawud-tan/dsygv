# Griya Sakha

This repository contains the Android app the owner uses with the contractor and the shared Kotlin analysis for a single-story reinforced-concrete house in Central Java. The model assembles and condenses stiffness and mass matrices and runs SNI 1726 / ASCE 7 checks. Production solves the eigensystem in C++ over JNI. The standalone JVM harness uses a Jacobi reference.

## Where to work

- The Gradle project is the repository root. The committed wrapper and version catalog control the build. The former nested `android/` layout is obsolete.
- `app/build.gradle.kts` compiles the same `src/` Kotlin files as the host harness via `../src`. Keep a single copy. Android-only sources and instrumented tests belong under `app/`.
- Read the nearest applicable guidance before changes or reviews, including when starting at the root. See [shared model](src/AGENTS.md), [Android app and build](app/AGENTS.md), [native solver](app/src/main/cpp/AGENTS.md), [DSTERF verification](dsterf/AGENTS.md), and [site setout](setout/AGENTS.md). Read the setout guide for changes to the qibla-end room, nearby ring beams, roof sheeting or mass, or west boundary.

## Verification and review

Run the relevant checks after a meaningful batch of changes. For shared Kotlin, start with the standalone harness from the repository root with `kotlinc` and a JDK on PATH.

```sh
kotlinc src/*.kt -include-runtime -d build/griya.jar
java -cp build/griya.jar griyasakha.VerificationKt
```

The harness documents a baseline of 126 checks across 17 sections and exits nonzero on failure. Report the actual count and result. Quote failed check names and values and give file and line for compiler errors. For a verification-only request, report issues for the requested scope. A JVM pass covers the reference path only. Run device verification for JNI, native, Gradle/NDK and on-device behavior changes, for an explicit device request, and before relying on production numerical results.

## Code Review Rules

- Preserve verified formulas and their numerical conventions, including arithmetic order in the LAPACK port. Style changes must preserve those results.
- Keep verification assertions intact. If a check fails, identify whether the evidence points to the model or the check and explain why. Report review findings by severity and explicitly flag behavior changes.
- The scoped guides record decisions already reviewed. If new evidence challenges one, explain it explicitly.

## Migration notes

- `verify.sh` is missing. The Claude test-runner profile and source comments cite it. Use the explicit JVM commands above. The profile's roughly 45 checks and `mpmreigensolver` logcat filter are stale. The Android guide records the six instrumented tests and the C++ tag `MPMR_PHASE1`.
- The Claude `test-runner` workflow is expressed here and in the scoped guides. Its Sonnet selection and Bash/Read/Grep allowlist have no direct mapping in AGENTS.md. This repository does not register a Codex subagent for it.
- Claude's `PostToolUse` hook runs a Kotlin compile and filters diagnostics after matching edits. Codex verification here is an explicit task step. Automatic per-edit checks would require separate Codex hook configuration and verification against the tools used by the client.
- Workstation limits, SDK paths, emulator details and diagnostics storage belong in local guidance. Use the applicable limits and storage rules when running checks.