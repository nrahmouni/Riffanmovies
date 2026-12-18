package z6;

import com.inmobi.media.wa;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final /* synthetic */ class e7 implements Runnable {
    public final /* synthetic */ vh.l a;
    public final /* synthetic */ wa b;

    public /* synthetic */ e7(vh.l lVar, wa waVar) {
        this.a = lVar;
        this.b = waVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        wa.b(this.a, this.b);
    }
}
