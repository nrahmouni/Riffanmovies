package io.bidmachine;

import android.content.Context;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes9.dex */
public final /* synthetic */ class g2 implements Runnable {
    public final /* synthetic */ j2 a;
    public final /* synthetic */ Context b;

    public /* synthetic */ g2(j2 j2Var, Context context) {
        this.a = j2Var;
        this.b = context;
    }

    @Override // java.lang.Runnable
    public final void run() {
        j2.b(this.a, this.b);
    }
}
