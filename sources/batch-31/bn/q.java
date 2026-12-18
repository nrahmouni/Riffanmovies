package bn;

import android.app.Activity;

/* JADX INFO: compiled from: BasePauseInterstitial.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public abstract class q extends j.f {
    public int A;
    public int B;
    public boolean C;
    public boolean D = false;

    public abstract void N(Activity activity, j.m.a aVar);

    public abstract void Q();

    public final void L(int i) {
        this.A = i;
    }

    public final void M(boolean z) {
        this.D = z;
    }

    public final void O(int i) {
        this.B = i;
    }

    public final void P(boolean z) {
        this.C = z;
    }
}
