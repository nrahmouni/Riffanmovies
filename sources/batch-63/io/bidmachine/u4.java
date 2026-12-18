package io.bidmachine;

import android.content.Context;
import io.bidmachine.internal.utils.LogSafeRunnable;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final /* synthetic */ class u4 implements LogSafeRunnable {
    public final /* synthetic */ Context a;
    public final /* synthetic */ String b;
    public final /* synthetic */ NetworkRegistryCallback c;

    public /* synthetic */ u4(Context context, String str, NetworkRegistryCallback networkRegistryCallback) {
        this.a = context;
        this.b = str;
        this.c = networkRegistryCallback;
    }

    public final void onRun() {
        NetworkRegistry.b(this.a, this.b, this.c);
    }
}
