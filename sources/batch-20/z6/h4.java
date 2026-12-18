package z6;

import android.app.ApplicationExitInfo;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public final /* synthetic */ class h4 implements Runnable {
    public final /* synthetic */ com.inmobi.media.a1 a;
    public final /* synthetic */ ApplicationExitInfo b;

    public /* synthetic */ h4(com.inmobi.media.a1 a1Var, ApplicationExitInfo applicationExitInfo) {
        this.a = a1Var;
        this.b = applicationExitInfo;
    }

    @Override // java.lang.Runnable
    public final void run() {
        com.inmobi.media.a1.a(this.a, this.b);
    }
}
