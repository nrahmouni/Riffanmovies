package z6;

import com.inmobi.media.v8;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public final /* synthetic */ class u6 implements Runnable {
    public final /* synthetic */ v8 a;
    public final /* synthetic */ boolean b;

    public /* synthetic */ u6(v8 v8Var, boolean z) {
        this.a = v8Var;
        this.b = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        v8.C(this.a, this.b);
    }
}
