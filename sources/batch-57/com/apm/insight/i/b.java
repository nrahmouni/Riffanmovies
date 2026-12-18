package com.apm.insight.i;

import android.content.Context;
import android.os.Process;
import android.os.SystemClock;
import androidx.annotation.NonNull;
import com.apm.insight.CrashType;
import com.apm.insight.Npth;
import com.apm.insight.e;
import com.apm.insight.g.c;
import com.apm.insight.l.f;
import com.apm.insight.l.j;
import com.apm.insight.l.m;
import com.apm.insight.nativecrash.NativeImpl;
import com.apm.insight.runtime.h;
import java.io.File;
import java.io.IOException;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: compiled from: LaunchCrash.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final class b implements c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Context f114a;

    private synchronized void b(final long j, final Thread thread, final Throwable th, final String str, final String str2, final boolean z) {
        final File file = new File(j.a(this.f114a), str);
        com.apm.insight.g.a.a().a(file.getName());
        file.mkdirs();
        f.d(file);
        final boolean zC = m.c(th);
        com.apm.insight.entity.a aVarA = com.apm.insight.runtime.a.f.a().a(CrashType.LAUNCH, new com.apm.insight.runtime.a.c.a() { // from class: com.apm.insight.i.b.1

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private long f115a = 0L;

            public final com.apm.insight.entity.a b(int i, com.apm.insight.entity.a aVar) {
                try {
                    f.a(new File(file, file.getName() + "." + i), aVar.c());
                } catch (IOException e) {
                    e.printStackTrace();
                }
                return aVar;
            }

            public final com.apm.insight.entity.a a(int i, com.apm.insight.entity.a aVar) {
                String name;
                String str3;
                this.f115a = SystemClock.uptimeMillis();
                if (i != 0) {
                    if (i != 1) {
                        if (i != 2) {
                            if (i != 3) {
                                if (i != 4) {
                                    if (i == 5) {
                                        aVar.a("crash_uuid", str);
                                    }
                                } else if (!zC) {
                                    com.apm.insight.l.a.a(b.this.f114a, aVar.c());
                                }
                            } else {
                                JSONObject jSONObjectB = m.b(Thread.currentThread().getName());
                                if (jSONObjectB != null) {
                                    aVar.a("all_thread_stacks", jSONObjectB);
                                }
                                aVar.a("logcat", h.a(e.f()));
                            }
                        } else {
                            if (zC) {
                                com.apm.insight.l.a.a(b.this.f114a, aVar.c());
                            }
                            aVar.a("launch_did", a.a(b.this.f114a));
                            if (e.x()) {
                                JSONArray jSONArrayB = com.apm.insight.b.f.b().b();
                                long jUptimeMillis = SystemClock.uptimeMillis();
                                JSONObject jSONObjectA = com.apm.insight.b.f.b().a(jUptimeMillis).a();
                                JSONArray jSONArrayA = com.apm.insight.b.j.a(jUptimeMillis);
                                aVar.a("history_message", jSONArrayB);
                                aVar.a("current_message", jSONObjectA);
                                aVar.a("pending_messages", jSONArrayA);
                            }
                            aVar.a("disable_looper_monitor", String.valueOf(com.apm.insight.runtime.a.c()));
                            aVar.a("npth_force_apm_crash", String.valueOf(com.apm.insight.c.a.a()));
                        }
                    } else {
                        aVar.a("timestamp", Long.valueOf(j));
                        aVar.a("main_process", Boolean.valueOf(com.apm.insight.l.a.b(b.this.f114a)));
                        aVar.a("crash_type", CrashType.JAVA);
                        Thread thread2 = thread;
                        if (thread2 != null) {
                            name = thread2.getName();
                        } else {
                            name = "";
                        }
                        aVar.a("crash_thread_name", name);
                        aVar.a("tid", Integer.valueOf(Process.myTid()));
                        String str4 = "true";
                        if (Npth.hasCrashWhenJavaCrash()) {
                            str3 = "true";
                        } else {
                            str3 = "false";
                        }
                        aVar.a("crash_after_crash", str3);
                        if (!NativeImpl.e()) {
                            str4 = "false";
                        }
                        aVar.a("crash_after_native", str4);
                        com.apm.insight.g.a.a().a(thread, th, true, aVar);
                    }
                } else {
                    aVar.a("stack", m.a(th));
                    aVar.a("event_type", "start_crash");
                    aVar.a("isOOM", Boolean.valueOf(zC));
                    aVar.a("crash_time", Long.valueOf(j));
                    aVar.a("launch_mode", Integer.valueOf(com.apm.insight.runtime.a.b.b()));
                    aVar.a("launch_time", Long.valueOf(com.apm.insight.runtime.a.b.c()));
                    String str5 = str2;
                    if (str5 != null) {
                        aVar.a("crash_md5", str5);
                        aVar.a("crash_md5", str2);
                        boolean z2 = z;
                        if (z2) {
                            aVar.a("has_ignore", String.valueOf(z2));
                        }
                    }
                }
                return aVar;
            }
        });
        long jCurrentTimeMillis = System.currentTimeMillis() - j;
        try {
            aVarA.a("crash_type", "normal");
            aVarA.b("crash_cost", String.valueOf(jCurrentTimeMillis));
            aVarA.a("crash_cost", String.valueOf(jCurrentTimeMillis / 1000));
        } catch (Throwable th2) {
            com.apm.insight.c.a();
            com.apm.insight.runtime.j.a(th2, "NPTH_CATCH");
        }
        if (Npth.isStopUpload()) {
        }
    }

    public final void a(long j, Thread thread, Throwable th, String str, String str2, boolean z) {
        b(j, thread, th, str, str2, z);
    }

    public b(@NonNull Context context) {
        this.f114a = context;
    }
}
