package z6;

import com.inmobi.media.P1;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public final /* synthetic */ class t1 implements Runnable {
    public final /* synthetic */ P1 a;
    public final /* synthetic */ int b;

    public /* synthetic */ t1(P1 p1, int i) {
        this.a = p1;
        this.b = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        P1.y(this.a, this.b);
    }
}
