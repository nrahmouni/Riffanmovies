package com.inmobi.media;

import java.lang.ref.WeakReference;
import java.util.Objects;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public abstract class J6 {
    public static void a(Ca ca) {
        CopyOnWriteArrayList copyOnWriteArrayList = K6.a;
        Objects.toString(ca);
        if (ca == null) {
            return;
        }
        try {
            for (WeakReference weakReference : K6.a) {
                if (weakReference.get() == null || wh.p.b(weakReference.get(), ca)) {
                    K6.a.remove(weakReference);
                }
            }
        } catch (Exception e) {
            w5 w5Var = w5.a;
            w5.d.a(c5.a(e, "event"));
        }
    }
}
