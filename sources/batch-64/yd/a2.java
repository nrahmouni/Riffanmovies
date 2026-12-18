package yd;

import android.util.Pair;
import io.bidmachine.media3.exoplayer.MediaSourceList;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final /* synthetic */ class a2 implements Runnable {
    public final /* synthetic */ MediaSourceList.a a;
    public final /* synthetic */ Pair b;
    public final /* synthetic */ Exception c;

    public /* synthetic */ a2(MediaSourceList.a aVar, Pair pair, Exception exc) {
        this.a = aVar;
        this.b = pair;
        this.c = exc;
    }

    @Override // java.lang.Runnable
    public final void run() {
        MediaSourceList.a.d(this.a, this.b, this.c);
    }
}
