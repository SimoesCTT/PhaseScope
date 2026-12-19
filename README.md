# PhaseScope — Phase: Is it in sync?


<!-- payhip-funnel -->
> **▶ Get PhaseScope ready to use:** [Buy on Payhip — instant download](https://payhip.com/b/FHU6s?utm_source=github&utm_medium=readme&utm_campaign=PhaseScope) · Support: amexsimoes@gmail.com
> Prefer building from source? This repo has you covered — see the install/build docs below.
<!-- /payhip-funnel -->

**An EEG phase-coherence analyzer for recorded files.** Load a CSV or EDF
recording, pick a frequency band, and PhaseScope computes the pairwise
phase-coherence matrix and the Kuramoto order parameter r(t) timeline —
entirely on the phone. No network, no upload, no account.

Part of the **Phase** family: PhaseVib (phone vibration/bearing check),
PhaseScope (EEG file analysis) and PhaseFlow (live EEG biofeedback). One
question across all three: *is it in sync?*

## Paper

[PhaseScope: An Open-Source Android Application for Phase Coherence Analysis of EEG Recordings](paper/phasescope.tex) ([PDF](paper/phasescope.pdf))

## Features

- Load EEG data from CSV or EDF files (system file picker)
- Frequency band selection: delta 0.5–4, theta 4–8, alpha 8–12,
  beta 12–30, gamma 30–80 Hz
- 4th-order Butterworth bandpass (zero-phase), Hilbert-transform
  instantaneous phase
- Pairwise phase-coherence matrix (N × N) and Kuramoto r(t) timeline
- Export results as CSV via the share sheet
- **No permissions** — no INTERNET, nothing leaves the device

## File-format notes (honest limits)

- **CSV:** first row is a header of channel names. If the first column is a
  time column (header containing "time"/"sec"), the sample rate is inferred
  from it; otherwise every column is treated as a channel and the sample
  rate is **assumed to be 256 Hz** — check that matches your recording.
- **EDF:** plain EDF is supported; EDF+ annotation channels are not
  interpreted, and all signals are assumed to share the first signal's
  sample rate.
- Whole recordings are loaded into memory; very long/high-channel-count
  files may be slow or run out of memory.

## Status

Research and educational tool. **Not a medical device.** Does not diagnose,
treat, cure or prevent any condition. Do not use for clinical decisions.

## Install

- **APK from Releases:** download the APK attached to a release on the
  [Releases page](../../releases) and open it on your Android device
  (allow installation from your browser/file manager when prompted).
  CI-built APKs are unsigned (release build) or debug-signed (fallback) —
  no signing key is stored in CI.
- **Build from source:** JDK 17+ and Android SDK 34, then
  `./gradlew assembleDebug`; APK lands at
  `app/build/outputs/apk/debug/app-debug.apk`.

## Licence

GPL-3.0-or-later. See [LICENSE](LICENSE).
