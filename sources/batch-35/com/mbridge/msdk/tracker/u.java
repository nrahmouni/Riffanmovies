package com.mbridge.msdk.tracker;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import java.util.HashMap;
import org.json.JSONObject;

/* JADX INFO: compiled from: ReportMonitor.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public class u {
    private static volatile u g;
    private m a;
    private x b;
    private volatile boolean c = false;
    private int d = 30000;
    private final HashMap<String, String> e = new HashMap<>();
    public Handler f = new a(Looper.getMainLooper());

    /* JADX INFO: compiled from: ReportMonitor.java */
    public class a extends Handler {
        public a(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            super.handleMessage(message);
            if (message.what == 1) {
                try {
                    u.this.b();
                    u.this.f.removeMessages(1);
                    u.this.d();
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        }
    }

    public synchronized void c() {
        if (this.c) {
            return;
        }
        this.c = true;
        d();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void d() {
        try {
            this.f.sendEmptyMessageDelayed(1, this.d);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void a(Context context, x xVar, int i, JSONObject jSONObject) {
        this.b = xVar;
        this.d = i;
        m mVarA = m.a("monitor", context, xVar);
        this.a = mVarA;
        if (mVarA != null) {
            mVarA.a(jSONObject);
            this.a.h();
        }
        c();
    }

    private u() {
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0058 */
    /* JADX WARN: Code duplicated, block: B:30:0x0070 */
    /* JADX WARN: Code duplicated, block: B:37:0x00a7 */
    /* JADX WARN: Instruction removed from duplicated block: B:18:0x0058, please report this as an issue */
    public void b() {
        m[] mVarArrB = m.b();
        if (mVarArrB.length == 0) {
            return;
        }
        try {
            for (m mVar : mVarArrB) {
                String strF = mVar.f();
                if (!"monitor".equals(strF)) {
                    String strD = mVar.d();
                    long[] jArrE = mVar.e();
                    long j = jArrE[1];
                    if (j != 0) {
                        long j2 = jArrE[0];
                        if (this.e.containsKey(strF)) {
                            if (!(j2 + "").equals(this.e.get(strF))) {
                                this.e.put(strF, j2 + "");
                                if (this.a != null) {
                                    try {
                                        e eVar = new e("event_lib_monitor");
                                        eVar.a(1);
                                        JSONObject jSONObject = new JSONObject();
                                        jSONObject.put("key", "m_report_rate");
                                        jSONObject.put("task_name", strF);
                                        jSONObject.put("task_count", j);
                                        jSONObject.put("task_session_id", strD);
                                        jSONObject.put("task_ts", j2);
                                        eVar.a(jSONObject);
                                        this.a.d(eVar);
                                    } catch (Exception e) {
                                        e.printStackTrace();
                                    }
                                }
                            }
                        } else {
                            this.e.put(strF, j2 + "");
                            if (this.a != null) {
                                try {
                                    e eVar2 = new e("event_lib_monitor");
                                    eVar2.a(1);
                                    JSONObject jSONObject2 = new JSONObject();
                                    jSONObject2.put("key", "m_report_rate");
                                    jSONObject2.put("task_name", strF);
                                    jSONObject2.put("task_count", j);
                                    jSONObject2.put("task_session_id", strD);
                                    jSONObject2.put("task_ts", j2);
                                    eVar2.a(jSONObject2);
                                    this.a.d(eVar2);
                                } catch (Exception e2) {
                                    e2.printStackTrace();
                                }
                            }
                        }
                    }
                }
            }
        } catch (Exception e3) {
            e3.printStackTrace();
        }
    }

    public static u a() {
        if (g == null) {
            synchronized (u.class) {
                if (g == null) {
                    g = new u();
                }
            }
        }
        return g;
    }
}
