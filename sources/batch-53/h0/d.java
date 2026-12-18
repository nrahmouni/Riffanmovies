package h0;

import android.content.Context;
import android.content.IntentFilter;
import android.os.Build;
import j0.h;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final class d implements o0.b {
    public com.digitalturbine.ignite.authenticator.receiver.a a = new com.digitalturbine.ignite.authenticator.receiver.a(this);
    public Context b;
    public j0.a c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public h f133d;

    public final void a() {
        com.digitalturbine.ignite.authenticator.receiver.a aVar;
        p0.b.a("%s : start", new Object[]{"OneDTPropertyWatchdog"});
        Context context = this.b;
        if (context == null || (aVar = this.a) == null || aVar.b) {
            return;
        }
        IntentFilter intentFilter = new IntentFilter("com.dt.ignite.service.action.PROPERTY_CHANGED");
        if (Build.VERSION.SDK_INT >= 33) {
            com.bytedance.sdk.openadsdk.core.settings.a.a(context, aVar, intentFilter, 4);
        } else {
            context.registerReceiver(aVar, intentFilter);
        }
        this.a.b = true;
    }

    public d(Context context, j0.a aVar, h hVar) {
        this.b = context.getApplicationContext();
        this.c = aVar;
        this.f133d = hVar;
    }
}
