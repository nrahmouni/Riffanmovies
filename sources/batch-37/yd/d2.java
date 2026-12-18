package yd;

import android.util.Pair;
import io.bidmachine.media3.exoplayer.MediaSourceList;
import io.bidmachine.media3.exoplayer.source.MediaLoadData;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public final /* synthetic */ class d2 implements Runnable {
    public final /* synthetic */ MediaSourceList.a a;
    public final /* synthetic */ Pair b;
    public final /* synthetic */ MediaLoadData c;

    public /* synthetic */ d2(MediaSourceList.a aVar, Pair pair, MediaLoadData mediaLoadData) {
        this.a = aVar;
        this.b = pair;
        this.c = mediaLoadData;
    }

    @Override // java.lang.Runnable
    public final void run() {
        MediaSourceList.a.c(this.a, this.b, this.c);
    }
}
