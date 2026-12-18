package com.inmobi.media;

import android.app.ActivityManager;
import android.app.ApplicationExitInfo;
import android.content.Context;
import android.util.Log;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public final class a1 extends z3 {
    public final Context b;
    public final long c;
    public final int d;
    public final ActivityManager e;
    public final e6 f;

    public static final void a(a1 a1Var, ApplicationExitInfo applicationExitInfo) throws IOException {
        String string;
        wh.p.g(a1Var, "this$0");
        A3 a3 = ((z3) a1Var).a;
        int reason = applicationExitInfo.getReason();
        String description = applicationExitInfo.getDescription();
        InputStream traceInputStream = applicationExitInfo.getTraceInputStream();
        int i = a1Var.d;
        wh.p.g("\"main\"", "startMarker");
        wh.p.g("ZygoteInit.java", "endMarker");
        StringBuilder sb = new StringBuilder();
        StringBuilder sb2 = new StringBuilder();
        if (traceInputStream != null) {
            try {
                BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(traceInputStream));
                int i2 = i;
                boolean z = false;
                while (true) {
                    try {
                        String line = bufferedReader.readLine();
                        if (line != null) {
                            if (i > 0 && !z) {
                                sb2.append(line);
                                sb2.append("\n");
                                i--;
                            }
                            int i3 = i;
                            boolean z2 = z;
                            if (fi.y.O(line, "\"main\"", false, 2, null)) {
                                fi.u.m(sb2);
                                z = true;
                            } else {
                                z = z2;
                            }
                            if (z) {
                                i2--;
                                sb.append(line);
                                sb.append("\n");
                            }
                            if (fi.b0.U(line, "ZygoteInit.java", false, 2, null) || i2 <= 0) {
                                break;
                            } else {
                                i = i3;
                            }
                        } else {
                            break;
                        }
                    } catch (Throwable th) {
                        bufferedReader.close();
                        throw th;
                    }
                }
                bufferedReader.close();
            } catch (IOException e) {
                Log.e("CommonExt", "Error reading from input stream", e);
            }
        }
        if (sb.length() == 0) {
            string = sb2.toString();
            wh.p.f(string, "toString(...)");
        } else {
            string = sb.toString();
            wh.p.f(string, "toString(...)");
        }
        a3.a(new b1(description, reason, string));
    }

    public final void b() {
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a1(Context context, A3 a3, long j, int i) {
        super(a3);
        wh.p.g(context, "context");
        wh.p.g(a3, "listener");
        this.b = context;
        this.c = j;
        this.d = i;
        Object systemService = context.getSystemService("activity");
        wh.p.e(systemService, "null cannot be cast to non-null type android.app.ActivityManager");
        this.e = (ActivityManager) systemService;
        ConcurrentHashMap concurrentHashMap = e6.b;
        this.f = d6.a(context, "appClose");
    }

    public final void a() {
        z6.g4 g4Var = new z6.g4(this);
        ScheduledExecutorService scheduledExecutorService = Xc.a;
        wh.p.g(g4Var, "runnable");
        Xc.a.execute(g4Var);
    }

    public static final void a(a1 a1Var) {
        wh.p.g(a1Var, "this$0");
        List<ApplicationExitInfo> listA = androidx.work.impl.utils.a.a(a1Var.e, a1Var.b.getPackageName(), 0, 10);
        wh.p.f(listA, "getHistoricalProcessExitReasons(...)");
        e6 e6Var = a1Var.f;
        e6Var.getClass();
        wh.p.g("exitReasonTimestamp", com.ironsource.a9.h.W);
        long j = e6Var.a.getLong("exitReasonTimestamp", 0L);
        long timestamp = j;
        for (ApplicationExitInfo applicationExitInfo : listA) {
            if (applicationExitInfo.getTimestamp() > j) {
                long j2 = a1Var.c;
                z6.h4 h4Var = new z6.h4(a1Var, applicationExitInfo);
                ScheduledExecutorService scheduledExecutorService = Xc.a;
                wh.p.g(h4Var, "runnable");
                Xc.a.schedule(h4Var, j2, TimeUnit.MILLISECONDS);
                if (applicationExitInfo.getTimestamp() > timestamp) {
                    timestamp = applicationExitInfo.getTimestamp();
                }
            }
        }
        e6.a(a1Var.f, "exitReasonTimestamp", timestamp, false, 4, null);
    }
}
