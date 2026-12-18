package qe;

import io.bidmachine.media3.common.TrackGroup;
import io.bidmachine.media3.exoplayer.trackselection.DefaultTrackSelector;
import java.util.List;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes9.dex */
public final /* synthetic */ class h implements DefaultTrackSelector.TrackInfo.Factory {
    public final /* synthetic */ DefaultTrackSelector a;
    public final /* synthetic */ DefaultTrackSelector.Parameters b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ int[] d;

    public /* synthetic */ h(DefaultTrackSelector defaultTrackSelector, DefaultTrackSelector.Parameters parameters, boolean z, int[] iArr) {
        this.a = defaultTrackSelector;
        this.b = parameters;
        this.c = z;
        this.d = iArr;
    }

    public final List create(int i, TrackGroup trackGroup, int[] iArr) {
        return DefaultTrackSelector.b(this.a, this.b, this.c, this.d, i, trackGroup, iArr);
    }
}
