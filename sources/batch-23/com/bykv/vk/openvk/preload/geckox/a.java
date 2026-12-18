package com.bykv.vk.openvk.preload.geckox;

import android.os.SystemClock;
import android.text.TextUtils;
import com.bykv.vk.openvk.preload.b.d;
import com.bykv.vk.openvk.preload.geckox.logger.GeckoLogger;
import com.bykv.vk.openvk.preload.geckox.model.CheckRequestBodyModel;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Queue;
import java.util.concurrent.LinkedBlockingQueue;
import org.json.JSONObject;

/* JADX INFO: compiled from: GeckoClient.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public final class a {
    private com.bykv.vk.openvk.preload.falconx.a.a a;
    private Queue<String> b;
    private b c;
    private File d;

    public static a a(b bVar) {
        List<String> listE = bVar.e();
        if (listE == null || listE.isEmpty()) {
            throw new IllegalArgumentException("access key empty");
        }
        bVar.a();
        return new a(bVar);
    }

    private boolean b(Map<String, List<CheckRequestBodyModel.TargetChannel>> map) {
        if (map != null && !map.isEmpty()) {
            List<String> listE = this.c.e();
            for (Map.Entry<String, List<CheckRequestBodyModel.TargetChannel>> entry : map.entrySet()) {
                Iterator<String> it = listE.iterator();
                boolean z = false;
                while (it.hasNext()) {
                    if (TextUtils.equals(it.next(), entry.getKey())) {
                        z = true;
                    }
                }
                if (!z) {
                    return false;
                }
            }
        }
        return true;
    }

    public static /* synthetic */ void d(a aVar) {
        new ArrayList().addAll(aVar.c.e());
        try {
            String strA = com.bykv.vk.openvk.preload.geckox.c.b.a().b().a(new com.bykv.vk.openvk.preload.geckox.a.a());
            if (aVar.c.p() != null && aVar.c.p().a()) {
                aVar.c.p();
            } else if (aVar.b.size() < 10) {
                aVar.b.add(strA);
            }
        } catch (Throwable unused) {
        }
    }

    private a(b bVar) {
        new ArrayList();
        this.a = new com.bykv.vk.openvk.preload.falconx.a.a();
        this.b = new LinkedBlockingQueue();
        this.c = bVar;
        File fileN = bVar.n();
        this.d = fileN;
        fileN.mkdirs();
        com.bykv.vk.openvk.preload.geckox.statistic.b.a(this, this.c);
    }

    private boolean a() {
        List<String> listD = this.c.d();
        List<String> listE = this.c.e();
        if (listD == null || listD.isEmpty() || listE == null || listE.isEmpty()) {
            return false;
        }
        for (String str : listE) {
            Iterator<String> it = listD.iterator();
            boolean z = false;
            while (it.hasNext()) {
                if (TextUtils.equals(str, it.next())) {
                    z = true;
                }
            }
            if (!z) {
                return false;
            }
        }
        return true;
    }

    public final void a(Class<? extends d<?, ?>> cls, com.bykv.vk.openvk.preload.b.b.a aVar) {
        this.a.a(cls, aVar);
    }

    public final void a(final Map<String, List<CheckRequestBodyModel.TargetChannel>> map) {
        final String str = "default";
        if (!TextUtils.isEmpty("default")) {
            if (a()) {
                if (b(map)) {
                    final com.bykv.vk.openvk.preload.geckox.e.a aVar = null;
                    final Map map2 = null;
                    b.h().execute(new Runnable() { // from class: com.bykv.vk.openvk.preload.geckox.a.1
                        /* JADX WARN: Multi-variable type inference failed */
                        /* JADX WARN: Type inference failed for: r0v10, types: [org.json.JSONObject] */
                        /* JADX WARN: Type inference failed for: r0v26, types: [org.json.JSONObject] */
                        /* JADX WARN: Type inference failed for: r0v33 */
                        /* JADX WARN: Type inference failed for: r0v34 */
                        /* JADX WARN: Type inference failed for: r0v35 */
                        /* JADX WARN: Type inference failed for: r0v36 */
                        /* JADX WARN: Type inference failed for: r4v0, types: [java.lang.String] */
                        /* JADX WARN: Type inference failed for: r4v11, types: [com.bykv.vk.openvk.preload.geckox.statistic.IStatisticMonitor] */
                        /* JADX WARN: Type inference failed for: r4v12 */
                        /* JADX WARN: Type inference failed for: r4v13 */
                        /* JADX WARN: Type inference failed for: r4v3, types: [com.bykv.vk.openvk.preload.geckox.statistic.IStatisticMonitor] */
                        /* JADX WARN: Type inference failed for: r4v4, types: [java.lang.String] */
                        /* JADX WARN: Type inference failed for: r4v7, types: [com.bykv.vk.openvk.preload.geckox.statistic.IStatisticMonitor] */
                        /* JADX WARN: Type inference failed for: r4v8 */
                        /* JADX WARN: Type inference failed for: r5v13 */
                        /* JADX WARN: Type inference failed for: r5v14 */
                        /* JADX WARN: Type inference failed for: r5v9, types: [org.json.JSONObject] */
                        /* JADX WARN: Type inference failed for: r9v0, types: [com.bykv.vk.openvk.preload.geckox.a.a.b] */
                        /* JADX WARN: Type inference failed for: r9v1 */
                        /* JADX WARN: Type inference failed for: r9v10 */
                        /* JADX WARN: Type inference failed for: r9v12, types: [long] */
                        /* JADX WARN: Type inference failed for: r9v16 */
                        /* JADX WARN: Type inference failed for: r9v17 */
                        /* JADX WARN: Type inference failed for: r9v2 */
                        /* JADX WARN: Type inference failed for: r9v4, types: [long] */
                        /* JADX WARN: Type inference failed for: r9v5, types: [com.bykv.vk.openvk.preload.geckox.a.a.b] */
                        /* JADX WARN: Type inference failed for: r9v8 */
                        /* JADX WARN: Type inference failed for: r9v9 */
                        @Override // java.lang.Runnable
                        public final void run() {
                            com.bykv.vk.openvk.preload.geckox.a.a.b bVarA;
                            ?? r4 = "download_duration";
                            GeckoLogger.d("gecko-debug-tag", new Object[]{"start check update...", str});
                            if (a.this.c.b() != null) {
                                bVarA = a.this.c.b().a();
                                bVarA.a(a.this.c.b(), a.this.c.n(), a.this.c.e());
                            } else {
                                bVarA = null;
                            }
                            ?? ElapsedRealtime = bVarA;
                            try {
                                try {
                                    a.this.c.a(new JSONObject());
                                    GeckoLogger.d("gecko-debug-tag", new Object[]{"update finished", com.bykv.vk.openvk.preload.geckox.h.a.a(aVar, a.this.d, a.this.c, a.this.a, map2, map, str).a(str)});
                                    if (ElapsedRealtime != 0) {
                                        ElapsedRealtime.a();
                                    }
                                    JSONObject jSONObjectF = a.this.c.f();
                                    ?? jSONObject = jSONObjectF;
                                    if (jSONObjectF == null) {
                                        jSONObject = new JSONObject();
                                    }
                                    try {
                                        ElapsedRealtime = SystemClock.elapsedRealtime() - a.this.c.s();
                                        jSONObject.put("download_duration", ElapsedRealtime);
                                    } catch (Throwable unused) {
                                    }
                                    ?? Q = a.this.c.q();
                                    Q.upload("download_gecko_end", jSONObject);
                                    GeckoLogger.d("gecko-debug-tag", new Object[]{"all channel update finished"});
                                    r4 = Q;
                                    ElapsedRealtime = ElapsedRealtime;
                                } catch (Throwable th) {
                                    if (ElapsedRealtime != 0) {
                                        ElapsedRealtime.a();
                                    }
                                    JSONObject jSONObjectF2 = a.this.c.f();
                                    ?? jSONObject2 = jSONObjectF2;
                                    if (jSONObjectF2 == null) {
                                        jSONObject2 = new JSONObject();
                                    }
                                    try {
                                        jSONObject2.put(r4, SystemClock.elapsedRealtime() - a.this.c.s());
                                    } catch (Throwable unused2) {
                                    }
                                    a.this.c.q().upload("download_gecko_end", jSONObject2);
                                    GeckoLogger.d("gecko-debug-tag", new Object[]{"all channel update finished"});
                                    throw th;
                                }
                            } catch (Exception e) {
                                try {
                                    JSONObject jSONObject3 = new JSONObject();
                                    jSONObject3.put("success", false);
                                    jSONObject3.put("msg", e.toString());
                                    jSONObject3.put("code", 2);
                                    a.this.c.a(jSONObject3);
                                } catch (Throwable unused3) {
                                }
                                GeckoLogger.w("gecko-debug-tag", "Gecko update failed:", e);
                                if (ElapsedRealtime != 0) {
                                    ElapsedRealtime.a();
                                }
                                JSONObject jSONObjectF3 = a.this.c.f();
                                ?? jSONObject4 = jSONObjectF3;
                                if (jSONObjectF3 == null) {
                                    jSONObject4 = new JSONObject();
                                }
                                try {
                                    ElapsedRealtime = SystemClock.elapsedRealtime() - a.this.c.s();
                                    jSONObject4.put("download_duration", ElapsedRealtime);
                                } catch (Throwable unused4) {
                                }
                                ?? Q2 = a.this.c.q();
                                Q2.upload("download_gecko_end", jSONObject4);
                                GeckoLogger.d("gecko-debug-tag", new Object[]{"all channel update finished"});
                                r4 = Q2;
                                ElapsedRealtime = ElapsedRealtime;
                            }
                            a.d(a.this);
                        }
                    });
                    return;
                }
                throw new IllegalArgumentException("target keys not in deployments keys");
            }
            throw new IllegalArgumentException("deployments keys not in local keys");
        }
        throw new IllegalArgumentException("groupType == null");
    }
}
