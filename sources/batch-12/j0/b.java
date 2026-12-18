package j0;

import android.content.Context;
import android.content.Intent;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class b implements Runnable {
    public final /* synthetic */ e a;

    public b(e eVar) {
        this.a = eVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        synchronized (this.a.l) {
            Intent intent = new Intent();
            intent.setClassName(this.a.h, "com.digitalturbine.ignite.cl.IgniteRemoteService");
            e eVar = this.a;
            Context context = eVar.e;
            if (context != null) {
                try {
                    context.bindService(intent, eVar, 1);
                } catch (Throwable th) {
                    Object[] objArr = {th};
                    p0.a aVar = p0.b.b.a;
                    if (aVar != null) {
                        aVar.e("Failed to bind IgniteRemoteService", objArr);
                    }
                    if (th.getMessage() != null && th.getMessage().contains("Too many bind requests")) {
                    } else {
                        l0.b.b(com.digitalturbine.ignite.authenticator.events.d.ONE_DT_GENERAL_ERROR, s0.a.a(th, com.digitalturbine.ignite.authenticator.events.c.IGNITE_SERVICE_UNAVAILABLE));
                    }
                }
            }
        }
    }
}
