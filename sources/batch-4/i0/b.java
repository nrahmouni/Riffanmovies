package i0;

import android.text.TextUtils;
import com.digitalturbine.ignite.authenticator.events.c;
import com.digitalturbine.ignite.authenticator.events.d;
import com.digitalturbine.ignite.cl.aidl.IIgniteServiceCallback;
import j0.h;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class b extends IIgniteServiceCallback.Stub {
    public final ArrayList c;

    public final void onError(String str) {
        p0.b.a("%s : unable to retrieve property: %s", new Object[]{"IgnitePropertyCallback", str});
        Iterator it = this.c.iterator();
        while (it.hasNext()) {
            h hVar = ((m0.a) it.next()).a;
            if (hVar != null) {
                p0.b.a("%s : on one dt error", new Object[]{"OneDTAuthenticator"});
                hVar.k.set(true);
                if (hVar.d != null) {
                    p0.b.b("%s : on one dt error : %s", new Object[]{"IgniteManager", str});
                }
            }
        }
    }

    public final void onProgress(String str) {
    }

    public final void onScheduled(String str) {
    }

    public final void onStart(String str) {
    }

    public final void onSuccess(String str) {
        p0.b.a("%s : property retrieved", new Object[]{"IgnitePropertyCallback"});
        Iterator it = this.c.iterator();
        while (it.hasNext()) {
            h hVar = ((m0.a) it.next()).a;
            if (hVar != null) {
                if (TextUtils.isEmpty(str)) {
                    p0.b.a("%s : on one dt error", new Object[]{"OneDTAuthenticator"});
                    hVar.k.set(true);
                    if (hVar.d != null) {
                        p0.b.b("%s : on one dt error : %s", new Object[]{"IgniteManager", "One DT is empty"});
                    }
                    l0.b.b(d.RAW_ONE_DT_ERROR, new Object[]{"error_code", c.ONE_DT_EMPTY_ENTITY.a()});
                } else {
                    hVar.e.b(str);
                    hVar.f.getClass();
                    h0.c cVarA = q0.b.a(str);
                    hVar.g = cVarA;
                    h0.a aVar = hVar.d;
                    if (aVar != null) {
                        p0.b.a("%s : setting one dt entity", new Object[]{"IgniteManager"});
                        aVar.b = cVarA;
                    }
                }
            }
        }
    }

    public b(m0.a aVar) {
        ArrayList arrayList = new ArrayList();
        this.c = arrayList;
        arrayList.add(aVar);
    }
}
