package com.inmobi.media;

import android.content.Context;
import com.inmobi.commons.core.configs.CrashConfig;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public final class A3 {
    public volatile CrashConfig a;
    public final h7 b;
    public final List c;

    public A3(Context context, CrashConfig crashConfig, h7 h7Var) {
        wh.p.g(context, "context");
        wh.p.g(crashConfig, "crashConfig");
        wh.p.g(h7Var, "eventBus");
        this.a = crashConfig;
        this.b = h7Var;
        List listSynchronizedList = Collections.synchronizedList(new ArrayList());
        wh.p.f(listSynchronizedList, "synchronizedList(...)");
        this.c = listSynchronizedList;
        if (this.a.getCrashConfig().getEnabled()) {
            listSynchronizedList.add(new g3(Thread.getDefaultUncaughtExceptionHandler(), this));
        }
        if (this.a.getANRConfig().getAppExitReason().getEnabled() && E3.a.z()) {
            listSynchronizedList.add(new a1(context, this, this.a.getANRConfig().getAppExitReason().getIncidentWaitInterval(), this.a.getANRConfig().getAppExitReason().getMaxNumberOfLines()));
        }
        if (this.a.getANRConfig().getWatchdog().getEnabled()) {
            listSynchronizedList.add(new b(this.a.getANRConfig().getWatchdog().getInterval(), this));
        }
    }

    public final void a(x5 x5Var) {
        int i;
        wh.p.g(x5Var, "incidentEvent");
        if ((x5Var instanceof b1) && this.a.getANRConfig().getAppExitReason().getEnabled()) {
            i = 152;
        } else if ((x5Var instanceof h3) && this.a.getCrashConfig().getEnabled()) {
            i = 150;
        } else if (!(x5Var instanceof zd) || !this.a.getANRConfig().getWatchdog().getEnabled()) {
            return;
        } else {
            i = 151;
        }
        this.b.b(new b2(i, ((S1) x5Var).a, jh.k0.f(ih.i.a("data", x5Var))));
    }
}
