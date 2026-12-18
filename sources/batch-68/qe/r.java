package qe;

import io.bidmachine.media3.exoplayer.trackselection.ExoTrackSelection;
import io.bidmachine.media3.exoplayer.trackselection.RandomTrackSelection;
import io.bidmachine.media3.exoplayer.trackselection.TrackSelectionUtil;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes9.dex */
public final /* synthetic */ class r implements TrackSelectionUtil.AdaptiveTrackSelectionFactory {
    public final /* synthetic */ RandomTrackSelection.Factory a;

    public /* synthetic */ r(RandomTrackSelection.Factory factory) {
        this.a = factory;
    }

    public final ExoTrackSelection createAdaptiveTrackSelection(ExoTrackSelection.Definition definition) {
        return RandomTrackSelection.Factory.a(this.a, definition);
    }
}
