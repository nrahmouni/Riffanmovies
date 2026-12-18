package yd;

import android.util.Pair;
import io.bidmachine.media3.exoplayer.MediaSourceList;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public final /* synthetic */ class c2 implements Runnable {
    public final /* synthetic */ MediaSourceList.a a;
    public final /* synthetic */ Pair b;
    public final /* synthetic */ int c;

    public /* synthetic */ c2(MediaSourceList.a aVar, Pair pair, int i) {
        this.a = aVar;
        this.b = pair;
        this.c = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        MediaSourceList.a.g(this.a, this.b, this.c);
    }
}
