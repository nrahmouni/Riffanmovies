package qe;

import io.bidmachine.media3.common.Format;
import io.bidmachine.media3.exoplayer.trackselection.BaseTrackSelection;
import java.util.Comparator;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes9.dex */
public final /* synthetic */ class a implements Comparator {
    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        return BaseTrackSelection.a((Format) obj, (Format) obj2);
    }
}
