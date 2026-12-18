package com.inmobi.media;

import androidx.annotation.WorkerThread;
import com.inmobi.commons.core.configs.Config;
import java.util.LinkedHashMap;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public final class K2 {
    public static final LinkedHashMap a = new LinkedHashMap();
    public static final ih.h b = kotlin.b.b(H2.a);
    public static final AtomicBoolean c = new AtomicBoolean(false);
    public static final AtomicBoolean d = new AtomicBoolean(true);
    public static final ConcurrentHashMap e = new ConcurrentHashMap();
    public static final ih.h f = kotlin.b.b(G2.a);

    public static final Config a(String str, String str2, J2 j2) {
        return I2.a(str, str2, j2);
    }

    public static final /* synthetic */ String b() {
        return "ConfigBootstrapHandler";
    }

    public static final /* synthetic */ String f() {
        return "K2";
    }

    static {
        Kb.f().a(new int[]{2, 1}, D2.a);
        Kb.a(new z6.q0());
    }

    public static final void a() {
        I2.a();
    }

    @WorkerThread
    public static final void h() {
        if (c.getAndSet(false)) {
            wh.p.f(f(), "access$getTAG$cp(...)");
            ((E2) b.getValue()).sendEmptyMessage(5);
        }
    }

    @WorkerThread
    public static final void g() {
        I2.a();
    }
}
