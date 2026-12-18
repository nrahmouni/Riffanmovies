package qe;

import io.bidmachine.media3.common.Format;
import io.bidmachine.media3.exoplayer.trackselection.DefaultTrackSelector;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes9.dex */
public final /* synthetic */ class b implements k5.m {
    public final /* synthetic */ DefaultTrackSelector a;

    public /* synthetic */ b(DefaultTrackSelector defaultTrackSelector) {
        this.a = defaultTrackSelector;
    }

    public final boolean apply(Object obj) {
        return DefaultTrackSelector.e(this.a, (Format) obj);
    }
}
