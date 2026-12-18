package com.inmobi.media;

import android.content.Context;
import com.google.android.gms.appset.AppSet;
import com.google.android.gms.appset.AppSetIdClient;
import com.google.android.gms.appset.AppSetIdInfo;
import com.google.android.gms.tasks.Task;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public abstract class e1 {
    public static AppSetIdInfo a;

    public static final void a(vh.l lVar, Object obj) {
        wh.p.g(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    public static boolean a() {
        try {
            wh.s.b(AppSetIdInfo.class).f();
            wh.s.b(Task.class).f();
            return true;
        } catch (NoClassDefFoundError unused) {
            return false;
        }
    }

    static {
        b();
    }

    public static void b() {
        Context contextD = Kb.d();
        if (contextD == null || !a()) {
            return;
        }
        AppSetIdClient client = AppSet.getClient(contextD);
        wh.p.f(client, "getClient(...)");
        Task appSetIdInfo = client.getAppSetIdInfo();
        wh.p.f(appSetIdInfo, "getAppSetIdInfo(...)");
        appSetIdInfo.addOnSuccessListener(new z6.a5(d1.a));
    }
}
