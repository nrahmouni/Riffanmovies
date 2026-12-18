package ie;

import io.bidmachine.media3.exoplayer.offline.DownloadHelper;
import io.bidmachine.media3.exoplayer.trackselection.TrackSelector;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final /* synthetic */ class e implements TrackSelector.InvalidationListener {
    public final void onTrackSelectionsInvalidated() {
        DownloadHelper.a();
    }
}
