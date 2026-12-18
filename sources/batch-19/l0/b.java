package l0;

import com.digitalturbine.ignite.authenticator.events.d;
import com.fyber.inneractive.sdk.network.t;
import com.fyber.inneractive.sdk.network.w;
import com.fyber.inneractive.sdk.util.IAlog;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public final class b {
    public static final b b = new b();
    public a a;

    public static void a(d dVar, Exception exc) {
        b(dVar, s0.a.a(exc, null));
    }

    public static void b(d dVar, Object... objArr) {
        p0.b.a("%s : dispatching event", new Object[]{"IgniteEventDispatcher"});
        if (b.a != null) {
            t tVarA = t.a(dVar);
            if (tVarA == null) {
                IAlog.f("%s : One DT Error: %s is missing in IAReportError map", new Object[]{"IgniteEventDispatcherWrapper", dVar});
            } else {
                new w(tVarA).a(objArr).a(null);
            }
        }
    }
}
