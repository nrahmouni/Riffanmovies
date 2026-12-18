package com.inmobi.media;

import android.os.Handler;
import android.os.Looper;
import com.inmobi.ads.exceptions.VastException;
import com.inmobi.commons.core.configs.AdConfig;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ExecutorService;
import org.json.JSONException;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class hd {
    public static final hd a = new hd();
    public static final ih.h b = kotlin.b.b(gd.a);
    public static final ih.h c = kotlin.b.b(fd.a);

    public static void a(h hVar, AdConfig adConfig, id idVar, f5 f5Var) {
        wh.p.g(hVar, "ad");
        wh.p.g(adConfig, "adConfig");
        ((ExecutorService) b.getValue()).execute(new z6.k5(hVar, adConfig, idVar, f5Var));
    }

    public static final void b(h hVar, AdConfig adConfig, id idVar, f5 f5Var) {
        wh.p.g(hVar, "$ad");
        wh.p.g(adConfig, "$adConfig");
        hd hdVar = a;
        try {
            if (hdVar.a(hVar.s(), idVar)) {
                h hVarA = J.a(hVar, adConfig, f5Var);
                if (hVarA == null) {
                    hdVar.a(hVar, false, (short) 75);
                } else {
                    hdVar.a(hVarA, true, (short) 0);
                }
            }
        } catch (VastException e) {
            hdVar.a(hVar, false, e.getTelemetryErrorCode());
        } catch (JSONException unused) {
            hdVar.a(hVar, false, (short) 58);
        }
    }

    public final synchronized boolean a(String str, id idVar) {
        ih.h hVar = c;
        List list = (List) ((HashMap) hVar.getValue()).get(str);
        if (list != null) {
            list.add(new WeakReference(idVar));
            return false;
        }
        ((HashMap) hVar.getValue()).put(str, jh.s.m(new WeakReference[]{new WeakReference(idVar)}));
        return true;
    }

    public final synchronized void a(h hVar, boolean z, short s) {
        ih.s sVar;
        List list = (List) ((HashMap) c.getValue()).remove(hVar.s());
        if (list != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                id idVar = (id) ((WeakReference) it.next()).get();
                if (idVar != null) {
                    new Handler(Looper.getMainLooper()).post(new z6.j5(idVar, hVar, z, s));
                } else {
                    wh.p.f("hd", "TAG");
                }
            }
            sVar = ih.s.a;
        } else {
            sVar = null;
        }
        if (sVar == null) {
            wh.p.f("hd", "TAG");
        }
    }

    public static final void a(id idVar, h hVar, boolean z, short s) {
        wh.p.g(hVar, "$ad");
        idVar.a(hVar, z, s);
    }
}
