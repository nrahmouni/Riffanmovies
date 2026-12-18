package z6;

import android.graphics.drawable.Drawable;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public final /* synthetic */ class g6 implements Runnable {
    public final /* synthetic */ com.inmobi.media.t3 a;
    public final /* synthetic */ Drawable b;
    public final /* synthetic */ int c;
    public final /* synthetic */ int d;
    public final /* synthetic */ int e;
    public final /* synthetic */ int f;

    public /* synthetic */ g6(com.inmobi.media.t3 t3Var, Drawable drawable, int i, int i2, int i3, int i4) {
        this.a = t3Var;
        this.b = drawable;
        this.c = i;
        this.d = i2;
        this.e = i3;
        this.f = i4;
    }

    @Override // java.lang.Runnable
    public final void run() {
        com.inmobi.media.t3.a(this.a, this.b, this.c, this.d, this.e, this.f);
    }
}
