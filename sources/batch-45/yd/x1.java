package yd;

import android.util.Pair;
import io.bidmachine.media3.exoplayer.MediaSourceList;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final /* synthetic */ class x1 implements Runnable {
    public final /* synthetic */ MediaSourceList.a a;
    public final /* synthetic */ Pair b;

    public /* synthetic */ x1(MediaSourceList.a aVar, Pair pair) {
        this.a = aVar;
        this.b = pair;
    }

    @Override // java.lang.Runnable
    public final void run() {
        MediaSourceList.a.f(this.a, this.b);
    }
}
