# RiffanMovies web rebuild — Movie 4.0 discovery

The candidate is `com.movievn.cinevi` versionCode `40000`, version `4.0.0`. It must be audited separately from Movie 3.0; the installed APK and current RiffanMovies deployment stay unchanged during discovery.

## Single bounded audit

Run `deploy/apksim/movie_audit.py --full --candidate '/root/Movie (1).apk' --output /root/MOVIE-4-FULL-AUDIT.zip` on the VPS that contains the candidate and APKSim. The script checks identity and archive integrity, uses an isolated private staging path and never replaces `/apks/Movie.apk`. It only launches when the existing container is idle; does not stop existing sessions; caps startup and navigation time; stops only its own worker. Full mode inventories resource names and structural layout trees using aapt and DEX class descriptors, optionally runs JADX when memory is adequate, and captures visible UI trees and summarized network types. It never exports raw HAR, original artwork, private authentication or native binary content. ZIP output may still be incomplete when APKSim does not support a screen. Run the tests with `python3 -m unittest -q test_movie_audit.py` in `deploy/apksim`.

## Rebuild acceptance criteria

- Route `/riffanmovies` is independent of Naimpelis/RiffanTV. Use original RiffanMovies visual components, not copied third-party artwork or proprietary interface pixels.
- Reproduce public-facing functional flows observed in the audit: home and browse rails, movie/series search, categories, title details, seasons/episodes, favorites and watch history, accessible navigation and responsive TV/mobile layout. Do not invent unobserved app-specific behaviors.
- Define mature server-side contracts for metadata, pagination, title identities, and playable media. Catalog and playback must use public or authorized provider APIs; no replay of private tokens, ad bypass, DRM bypass or unauthorized streams.
- Verify locally, then deploy as a separate preview. Compare against the actual audit and user feedback. Replace the old `/riffanmovies` route only after acceptance, with rollback available. Do not change Naimpelis production.
