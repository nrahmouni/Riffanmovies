package io.bidmachine;

import android.content.Context;
import io.bidmachine.internal.utils.LogSafeRunnable;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final /* synthetic */ class y0 implements LogSafeRunnable {
    public final /* synthetic */ z0 a;
    public final /* synthetic */ Context b;

    public /* synthetic */ y0(z0 z0Var, Context context) {
        this.a = z0Var;
        this.b = context;
    }

    public final void onRun() {
        z0.a(this.a, this.b);
    }
}
