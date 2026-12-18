package yd;

import com.google.common.collect.ImmutableList;
import io.bidmachine.media3.exoplayer.source.MediaSource;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final /* synthetic */ class s1 implements Runnable {
    public final /* synthetic */ io.bidmachine.media3.exoplayer.c a;
    public final /* synthetic */ ImmutableList.a b;
    public final /* synthetic */ MediaSource.MediaPeriodId c;

    public /* synthetic */ s1(io.bidmachine.media3.exoplayer.c cVar, ImmutableList.a aVar, MediaSource.MediaPeriodId mediaPeriodId) {
        this.a = cVar;
        this.b = aVar;
        this.c = mediaPeriodId;
    }

    @Override // java.lang.Runnable
    public final void run() {
        io.bidmachine.media3.exoplayer.c.a(this.a, this.b, this.c);
    }
}
