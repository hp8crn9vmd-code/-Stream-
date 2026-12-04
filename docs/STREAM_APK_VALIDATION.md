# STREAM — Verified APK acceptance record

Date: 2026-12-04 (UTC)
Tested source: `0502416da437250b218dbdcfc2ec6142fca28e15`
Application: STREAM 4.4.0 (versionCode 84)
Package: `com.hp8crn9vmd.stream`

## Build and static verification

- [Build and unit test run 47281876837](https://github.com/hp8crn9vmd-code/-Stream-/actions/runs/47281876837): success.
- JUnit: 1385 tests, 0 failures, 0 errors, 0 skipped.
- Lint: 0 errors, 286 warnings, 4 hints. Warnings are not resolved.
- APK Signature Scheme v2 verified; debug signing, not production signing.
- [APK artifact 15815463261](https://github.com/hp8crn9vmd-code/-Stream-/actions/runs/47281876837/artifacts/15815463261).
- APK SHA-256: `8d480735bc9844dc6fab9f7c1b539dfe6719d6ba42d114fc908ec218cae8a3aa`.

## Runtime smoke test

- [Android 14 / API 34 run 47285939774](https://github.com/hp8crn9vmd-code/-Stream-/actions/runs/47285939774): success.
- [Runtime evidence 15817617971](https://github.com/hp8crn9vmd-code/-Stream-/actions/runs/47285939774/artifacts/15817617971).
- Exact APK checksum verified before installation.
- Clean install, initial launch, background/resume, force-stop/relaunch and foreground activity verification passed.
- No STREAM process crash detected by the crash-buffer check during the short smoke test.
- Android Activity Manager TotalTime: initial launch 2198 ms; resume 58 ms; relaunch 862 ms. Single emulator observations, not a performance benchmark.

## Open work and limitations

- Test the minimum supported platform (API 29) and newer platforms.
- Triage remaining lint warnings, prioritizing correctness and resource lifecycle over cosmetic changes.
- Test USB AOA, CarLife, audio, video, touch and reconnection with a physical head unit. Runtime smoke does not establish vehicle compatibility.
- Synthetic TLS fixtures were isolated to JVM tests; actual Android Auto credentials were not provided or verified. Debug APK is not a production release.
- Some navigation apps may reject the host without platform-granted renderer permission.
- GitHub Actions artifacts have limited retention; links may expire. The source commit remains the identity of the tested APK.
