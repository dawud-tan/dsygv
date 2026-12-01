# Qibla setout and solar gnomons

This work is independent of Gradle and the Kotlin model. The Python tools use the standard library. `observe.js` uses Bun. Read [README.md](README.md) for field procedures and caveats.

## Field sheet and cross-repository work

- The field sheet `qibla-setout-field-sheet.html` moved from Quarkus to the [GitHub Pages repository](https://github.com/dawud-tan/dawud-tan.github.io). Its [published copy](https://dawud-tan.github.io/qibla-setout-field-sheet.html) is the reference. Edit its owning checkout. The former standalone `griya-sakha-gnomons.html` was retired. Keep publication and deployment in the owning repository.
- Read the relevant field-sheet sections before changing gnomon code or the qibla-end room (x 0–3, y 7–10.3), its roof sheeting, the ring beams at y = 7 and 10.3, roof mass, or the west boundary. Use `#parcel`, `#integer`, `#skyline`, stages 0–7 and `#instrument` for staking. Use `#gnomons`, stages 8–12, `#house`, `#check`, `#year` and `#tool` for observations.
- The owner supplies the GNSS baseline, total-station setout and bouwplank marks. The contractor preserves the marks and builds to them. Record the joint stage 7 tape and shadow checks before excavation in contractor-facing material.
- Keep the embedded HTML-escaped `observe.js` in the field sheet's `#tool` section synchronized. The current embedded copy differs on the field-sheet URL comment. Update the stale repo and URL references when refreshing the embed. Change the field sheet and relevant self-checks together when dimensions or parcel verdicts change. Regenerate contractor drawings after source changes. The title block identifies the source commit.

## Technical contracts

- `setout.py` stakes from GNSS marks A/B. It prints whole-arcsecond instrument settings and keeps the qibla-oriented house frame separate from true north for meridian and pad marks. `geolib.py` provides Vincenty inverse and ECEF/ENU, checked against Karney equivalents. Preserve the shared Kaaba coordinate (21.4225395, 39.8262) and the integer-arcsecond regression check. `cors.py` ranks Ina-CORS stations.
- `tsspec.py` budgets ISO 17123-3 single-face angle class, centring, EDM, marking and rounding, with `--ts-table` parcel comparisons. Keep A on the central-line extension (`--anchor-house 3,-4 --anchor-enu 0,0`), force-centre on the GNSS tribrach and mark by crosshair on the bouwplank. A 5″ instrument meets the modelled budget for 8×15 to 20×40 m parcels. Parcel boundaries, fence, actual pad site and west skyline need field measurements. `--pad-foot` defaults to a placeholder. Supply a measured skyline via `--horizon-file`. The volcano positions and brightness estimates are approximate.
- `gnomon.py` derives the geometry by declination sweep. Dhuhr uses a 3 mm indoor pinhole at 3.20 m above house (1.95, 8.80), on the ring-beam span, and a 2.873 m true-north line. Asr uses a 60 mm ball nodus at 1.50 m above a 2.07 × 2.19 m pad levelled within ±0.5 mm, with daily arcs. Maghrib uses video of the upper limb against the measured skyline. For Isha/Fajr use sky photometry and `observe.js --at` for observed solar depression.
- The meridian steel angle adds about 12 kg across the ring beams. Preserve the field sheet's engineer sign-off for anchors and locating bars before drilling. Keep the sunset station off the roof. A roof deck would add about 2.9 t and require recomputing the modal baseline and checks.
- Keep vendored `praytime.js` and its license byte-identical to npm `praytime@3.2.0`. Evaluate a new version as a separate comparison. Use `.round('none').format('x')` for unrounded output. The dated 2027 comparison uses the sibling Qur'an app's NREL SPA implementation. The separate cross-check harness and table-generation tooling are external. The command below reproduces the table inputs.
- `sheets.py` derives numbers from `setout.py` and `gnomon.py`. `drawing.py` shares primitives between true-size DXF R12 in mm and the stdlib PDF writer. Keep SO-01 / 02 / 03 at 1:100 / 1:25 / 1:20 on the sheets, with SO-01 and SO-02 at house coordinates in DXF. Keep the engineer handout's manually transcribed Kotlin numbers current. Render `engineer/pertanyaan-insinyur-struktur.html` to A4 with headless Chrome and use `pdfinfo` to verify one page after a handout change.

## Commands

Run from `setout/`.

```sh
python3 setout.py --selftest
python3 sheets.py --selftest
python3 sheets.py
bun observe.js --from 2027-06-21
bun observe.js --from 2027-01-01 --days 365 --csv
```

Expect 27 setout and 21 sheet checks. They cover parcel verdicts, field-sheet dimensions, drawing formats and layout. Generated DXF and A3 PDF go under the ignored `out/` directory.