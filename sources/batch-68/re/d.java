package re;

import io.bidmachine.media3.exoplayer.upstream.SlidingPercentile;
import java.util.Comparator;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes9.dex */
public final /* synthetic */ class d implements Comparator {
    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        return SlidingPercentile.a((SlidingPercentile.b) obj, (SlidingPercentile.b) obj2);
    }
}
