package sg.bigo.ads.controller.f;

import android.content.Context;
import android.content.Intent;
import androidx.annotation.Nullable;
import java.util.ArrayList;
import java.util.List;
import sg.bigo.ads.common.d.c;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public final class a implements c {
    private static volatile a a;
    private final List<InterfaceC0029a> b = new ArrayList();

    /* JADX INFO: renamed from: sg.bigo.ads.controller.f.a$a, reason: collision with other inner class name */
    public interface InterfaceC0029a {
        void a(boolean z);
    }

    public static synchronized void a(Context context, @Nullable InterfaceC0029a interfaceC0029a) {
        if (a == null) {
            a = new a();
            sg.bigo.ads.common.d.a.a().a(context, a);
        }
        synchronized (a.b) {
            if (interfaceC0029a != null) {
                a.b.add(interfaceC0029a);
            }
        }
    }

    public final void a(Context context, Intent intent) {
        boolean zB = sg.bigo.ads.common.aa.c.b(context);
        sg.bigo.ads.common.t.a.a(0, 3, "NetworkStateReceiver", "Network state changed, available: ".concat(String.valueOf(zB)));
        synchronized (this.b) {
            for (InterfaceC0029a interfaceC0029a : this.b) {
                if (interfaceC0029a != null) {
                    interfaceC0029a.a(zB);
                } else {
                    sg.bigo.ads.common.t.a.a(0, 3, "NetworkStateReceiver", "OnNetworkStateChangeListener is null object reference");
                }
            }
        }
    }
}
