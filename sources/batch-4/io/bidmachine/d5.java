package io.bidmachine;

import android.content.Context;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final /* synthetic */ class d5 implements Runnable {
    public final /* synthetic */ Context a;

    public /* synthetic */ d5(Context context) {
        this.a = context;
    }

    @Override // java.lang.Runnable
    public final void run() {
        SessionManager.b(this.a);
    }
}
