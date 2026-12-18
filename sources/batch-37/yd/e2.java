package yd;

import android.util.Pair;
import io.bidmachine.media3.exoplayer.MediaSourceList;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public final /* synthetic */ class e2 implements Runnable {
    public final /* synthetic */ MediaSourceList.a a;
    public final /* synthetic */ Pair b;

    public /* synthetic */ e2(MediaSourceList.a aVar, Pair pair) {
        this.a = aVar;
        this.b = pair;
    }

    @Override // java.lang.Runnable
    public final void run() {
        MediaSourceList.a.j(this.a, this.b);
    }
}
