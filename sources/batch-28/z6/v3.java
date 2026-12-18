package z6;

import com.inmobi.media.X5;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public final /* synthetic */ class v3 implements Runnable {
    public final /* synthetic */ X5 a;
    public final /* synthetic */ com.inmobi.media.t6 b;
    public final /* synthetic */ String c;
    public final /* synthetic */ int d;
    public final /* synthetic */ String e;
    public final /* synthetic */ float f;
    public final /* synthetic */ boolean g;

    public /* synthetic */ v3(X5 x5, com.inmobi.media.t6 t6Var, String str, int i, String str2, float f, boolean z) {
        this.a = x5;
        this.b = t6Var;
        this.c = str;
        this.d = i;
        this.e = str2;
        this.f = f;
        this.g = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        X5.a(this.a, this.b, this.c, this.d, this.e, this.f, this.g);
    }
}
