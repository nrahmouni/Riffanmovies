package z6;

import android.graphics.drawable.Drawable;
import android.graphics.drawable.Icon;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public final /* synthetic */ class h6 implements Icon.OnDrawableLoadedListener {
    public final /* synthetic */ com.inmobi.media.t3 a;
    public final /* synthetic */ int b;
    public final /* synthetic */ int c;
    public final /* synthetic */ int d;
    public final /* synthetic */ int e;

    public /* synthetic */ h6(com.inmobi.media.t3 t3Var, int i, int i2, int i3, int i4) {
        this.a = t3Var;
        this.b = i;
        this.c = i2;
        this.d = i3;
        this.e = i4;
    }

    @Override // android.graphics.drawable.Icon.OnDrawableLoadedListener
    public final void onDrawableLoaded(Drawable drawable) {
        com.inmobi.media.t3.a(this.a, this.b, this.c, this.d, this.e, drawable);
    }
}
