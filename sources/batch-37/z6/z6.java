package z6;

import android.view.ViewTreeObserver;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public final /* synthetic */ class z6 implements ViewTreeObserver.OnPreDrawListener {
    public final /* synthetic */ com.inmobi.media.w3 a;

    public /* synthetic */ z6(com.inmobi.media.w3 w3Var) {
        this.a = w3Var;
    }

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public final boolean onPreDraw() {
        return com.inmobi.media.w3.a(this.a);
    }
}
