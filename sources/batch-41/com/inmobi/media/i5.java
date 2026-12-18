package com.inmobi.media;

import java.lang.ref.WeakReference;
import java.util.Iterator;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class i5 {
    public static void a() {
        try {
            Iterator it = j5.a.iterator();
            while (it.hasNext()) {
                G6 g6 = (G6) ((WeakReference) it.next()).get();
                if (g6 != null) {
                    g6.a();
                }
            }
        } catch (Exception e) {
            w5 w5Var = w5.a;
            w5.d.a(c5.a(e, "event"));
        }
    }
}
