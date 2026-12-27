# Testing

Run the host checks and build the native APK.

```sh
bash test.sh
bash build.sh
python3 scripts/check-docs.py
python3 scripts/check-privacy.py
```

The scene geometry test checks finite triangles, deterministic generation, independent leaf counts, scene changes and a 24 MB vertex data limit. Waterfall checks also cover the pool, spray, split formation and terraces. The settings tests check accepted choices and rejection of unsupported values. Installer tests cover download trust, checksums and failure handling.

Run the Java formatting and settings coverage checks with `bash scripts/test-coverage.sh` and installer coverage with `bash scripts/test-python-coverage.sh`. `python3 scripts/check-artifacts.py` verifies the bundled shaders and notices and rejects video files in the APK.

Android TV checks must cover shader compilation, visible sustained movement, changing the new controls, preview, actual DreamService behavior, clock visibility, suspend/resume and Back. Capture the running final build. Record existing settings and compare them after installation. Geometry tests do not establish visual quality or physical TV frame rate.
