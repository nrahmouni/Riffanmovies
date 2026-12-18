package z6;

import com.inmobi.media.Q0;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public final /* synthetic */ class y1 implements Runnable {
    public final /* synthetic */ Q0 a;
    public final /* synthetic */ vh.a b;
    public final /* synthetic */ vh.l c;

    public /* synthetic */ y1(Q0 q0, vh.a aVar, vh.l lVar) {
        this.a = q0;
        this.b = aVar;
        this.c = lVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Q0.a(this.a, this.b, this.c);
    }
}
