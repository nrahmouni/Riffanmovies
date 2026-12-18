package r8;

import android.util.Log;
import ql.e;
import ql.i;
import yl.c;

/* JADX INFO: compiled from: BrowseRegistryListener.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public class a extends yl.a {
    public static final String b = "a";
    public b a;

    public void e(c cVar, e eVar) {
    }

    public void f(c cVar, i iVar) {
    }

    public void h(c cVar, e eVar) {
    }

    public void a(c cVar, i iVar, Exception exc) {
        Log.e(b, "remoteDeviceDiscoveryFailed device: " + iVar.o());
        m(iVar);
    }

    public final void l(ql.a aVar) {
        String str = b;
        Log.e(str, "deviceAdded");
        if (!aVar.getType().equals(s8.a.e)) {
            Log.e(str, "deviceAdded called, but not match");
        } else if (t8.c.a(this.a)) {
            q8.b bVar = new q8.b(aVar);
            q8.c.e().a(bVar);
            this.a.b(bVar);
        }
    }

    public void m(ql.a aVar) {
        q8.b bVarC;
        Log.e(b, "deviceRemoved");
        if (!t8.c.a(this.a) || (bVarC = q8.c.e().c(aVar)) == null) {
            return;
        }
        q8.c.e().f(bVarC);
        this.a.a(bVarC);
    }

    public void d(c cVar, i iVar) {
        l(iVar);
    }

    public void i(c cVar, i iVar) {
        m(iVar);
    }
}
