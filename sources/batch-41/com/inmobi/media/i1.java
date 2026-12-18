package com.inmobi.media;

import android.app.ActivityManager;
import android.app.Application;
import android.content.Context;
import androidx.annotation.UiThread;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class i1 {
    public static final i1 a = new i1();
    public static LinkedHashSet b;
    public static boolean c;

    public static final boolean a(i1 i1Var, Context context) {
        i1Var.getClass();
        try {
            Object systemService = context.getSystemService("activity");
            wh.p.e(systemService, "null cannot be cast to non-null type android.app.ActivityManager");
            List<ActivityManager.RunningAppProcessInfo> runningAppProcesses = ((ActivityManager) systemService).getRunningAppProcesses();
            if (runningAppProcesses != null && !runningAppProcesses.isEmpty()) {
                String packageName = context.getPackageName();
                for (ActivityManager.RunningAppProcessInfo runningAppProcessInfo : runningAppProcesses) {
                    if (packageName.equals(runningAppProcessInfo.processName)) {
                        if (runningAppProcessInfo.importance == 100) {
                            return true;
                        }
                    }
                }
            }
        } catch (Exception unused) {
            wh.p.f("i1", "TAG");
        }
        return false;
    }

    public static final /* synthetic */ String b() {
        return "i1";
    }

    public final void c() {
        c = true;
    }

    public final void d() {
        c = false;
    }

    public static final void a(i1 i1Var, boolean z) {
        LinkedHashSet linkedHashSet;
        i1Var.getClass();
        if (Kb.d() == null || (linkedHashSet = b) == null) {
            return;
        }
        Iterator it = linkedHashSet.iterator();
        while (it.hasNext()) {
            try {
                ((Sc) ((g1) it.next())).a(z);
            } catch (Exception unused) {
                wh.p.f("i1", "TAG");
            }
        }
    }

    @UiThread
    public final void a(Context context, g1 g1Var) {
        wh.p.g(context, "context");
        wh.p.g(g1Var, "listener");
        if (b == null) {
            b = new LinkedHashSet();
            Context applicationContext = context.getApplicationContext();
            Application application = applicationContext instanceof Application ? (Application) applicationContext : null;
            if (application != null) {
                try {
                    application.registerActivityLifecycleCallbacks(new h1(context));
                } catch (Throwable unused) {
                }
            }
        }
        LinkedHashSet linkedHashSet = b;
        if (linkedHashSet != null) {
            linkedHashSet.add(g1Var);
        }
    }
}
