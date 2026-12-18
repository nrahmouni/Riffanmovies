package com.inmobi.media;

import android.content.Context;
import java.io.File;
import java.util.Calendar;
import java.util.concurrent.ScheduledExecutorService;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public final class Ba extends Lambda implements vh.a {
    public final /* synthetic */ Ca a;
    public final /* synthetic */ boolean b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Ba(Ca ca, boolean z) {
        super(0);
        this.a = ca;
        this.b = z;
    }

    public final Object invoke() {
        Ca ca = this.a;
        if (!ca.g.isEmpty() && !ca.h.isEmpty()) {
            String strC = ca.c();
            wh.p.g(strC, "<this>");
            if (!wh.p.b(strC, "{}")) {
                long timeInMillis = Calendar.getInstance().getTimeInMillis();
                if (this.a.j.length() == 0) {
                    Ca ca2 = this.a;
                    ScheduledExecutorService scheduledExecutorService = M6.a;
                    Context context = ca2.a;
                    wh.p.g(context, "context");
                    File file = new File(context.getFilesDir() + "/logging");
                    if (!file.exists()) {
                        file.mkdirs();
                    }
                    ca2.j = context.getFilesDir() + "/logging/" + timeInMillis + ".txt";
                }
                Ca ca3 = this.a;
                if (N6.a("RemoteLogger", ca3.c(), ca3.j)) {
                    Ca ca4 = this.a;
                    boolean z = this.b;
                    String str = ca4.j;
                    z6 z6Var = new z6(str, timeInMillis, 0, 0L, z, ca4.k.get(), 12);
                    A6 a6D = Db.d();
                    a6D.getClass();
                    wh.p.g(z6Var, "data");
                    if (R1.a(a6D, "filename=\"" + str + '\"', null, null, null, null, null, 62).isEmpty()) {
                        int i = this.a.c;
                        a6D.a((Object) z6Var);
                        if (a6D.b != null) {
                            i5.a();
                        }
                        ScheduledExecutorService scheduledExecutorService2 = M6.a;
                        Ca ca5 = this.a;
                        L6.a(a6D, timeInMillis - ca5.b, ca5.c);
                    } else {
                        a6D.b(z6Var);
                    }
                }
            }
        }
        return ih.s.a;
    }
}
