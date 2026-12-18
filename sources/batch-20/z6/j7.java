package z6;

import com.inmobi.media.yc;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public final /* synthetic */ class j7 implements Runnable {
    public final /* synthetic */ yc a;
    public final /* synthetic */ byte b;

    public /* synthetic */ j7(yc ycVar, byte b) {
        this.a = ycVar;
        this.b = b;
    }

    @Override // java.lang.Runnable
    public final void run() {
        yc.a(this.a, this.b);
    }
}
