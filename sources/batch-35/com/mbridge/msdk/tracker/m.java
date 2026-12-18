package com.mbridge.msdk.tracker;

import android.content.Context;
import android.text.TextUtils;
import android.util.Log;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONObject;

/* JADX INFO: compiled from: MBridgeTrackManager.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public final class m {
    private static final ConcurrentHashMap<String, m> b = new ConcurrentHashMap<>();
    private final k a;

    /* JADX INFO: compiled from: MBridgeTrackManager.java */
    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                u.a().b();
                m.this.a.p().b();
            } catch (Exception e) {
                if (com.mbridge.msdk.tracker.a.a) {
                    Log.e("TrackManager", "flush error", e);
                }
            }
        }
    }

    /* JADX INFO: compiled from: MBridgeTrackManager.java */
    public class b implements Runnable {
        public final /* synthetic */ e a;
        public final /* synthetic */ JSONObject b;

        public b(e eVar, JSONObject jSONObject) {
            this.a = eVar;
            this.b = jSONObject;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                m.this.a.g().a(this.a);
                JSONObject jSONObject = this.b;
                if (jSONObject != null) {
                    jSONObject.put("session_id", m.this.d());
                    long[] jArrE = m.this.e();
                    this.b.put("track_time", jArrE[0]);
                    this.b.put("track_count", jArrE[1]);
                    this.a.a(this.b);
                }
                this.a.b(m.this.a.b().f);
                m.this.a.g().b(this.a);
            } catch (Exception e) {
                Log.d("TrackManager", "trackEvent error", e);
            }
        }
    }

    public static m[] b() {
        ConcurrentHashMap<String, m> concurrentHashMap = b;
        m[] mVarArr = new m[concurrentHashMap.size()];
        try {
            Iterator<Map.Entry<String, m>> it = concurrentHashMap.entrySet().iterator();
            int i = 0;
            while (it.hasNext()) {
                mVarArr[i] = it.next().getValue();
                i++;
            }
        } catch (Exception e) {
            if (com.mbridge.msdk.tracker.a.a) {
                Log.e("TrackManager", "getAllTrackManager error", e);
            }
        }
        return mVarArr;
    }

    public JSONObject c() {
        return this.a.o();
    }

    public String d() {
        return this.a.s();
    }

    public static m a(String str, Context context, x xVar) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        ConcurrentHashMap<String, m> concurrentHashMap = b;
        m mVar = concurrentHashMap.get(str);
        if (!y.b(mVar)) {
            return mVar;
        }
        m mVar2 = new m(str, context, xVar);
        concurrentHashMap.put(str, mVar2);
        return mVar2;
    }

    public void c(e eVar) {
        d(eVar);
    }

    public void d(e eVar) {
        if (this.a.w()) {
            if (com.mbridge.msdk.tracker.a.a) {
                Log.d("TrackManager", "SDK is shutdown, track event will not be processed");
                return;
            }
            return;
        }
        if (eVar != null && b(eVar)) {
            JSONObject jSONObjectD = eVar.d();
            if (jSONObjectD != null && !jSONObjectD.has("ts")) {
                try {
                    jSONObjectD.put("ts", System.currentTimeMillis());
                } catch (Exception e) {
                    Log.e("TrackManager", "trackEvent error", e);
                }
            }
            try {
                this.a.h().a(new b(eVar, jSONObjectD));
            } catch (Exception e2) {
                if (com.mbridge.msdk.tracker.a.a) {
                    Log.e("TrackManager", "trackEvent error", e2);
                }
            }
        }
    }

    public long[] e() {
        return this.a.g().a();
    }

    public String f() {
        return this.a.v();
    }

    public boolean g() {
        return !this.a.w();
    }

    private m(String str, Context context, x xVar) {
        k kVar = new k(str, this);
        this.a = kVar;
        kVar.a(context);
        kVar.a(xVar);
    }

    public String h() {
        if (g()) {
            if (com.mbridge.msdk.tracker.a.a) {
                Log.e("TrackManager", "MBridgeTrackManager is already running");
            }
            return d();
        }
        return this.a.x();
    }

    private boolean b(e eVar) {
        if (y.b(eVar) || TextUtils.isEmpty(eVar.b())) {
            return false;
        }
        return this.a.a(eVar);
    }

    public void a() {
        try {
            this.a.h().a(new a());
        } catch (Exception e) {
            if (com.mbridge.msdk.tracker.a.a) {
                Log.e("TrackManager", "flush error", e);
            }
        }
    }

    public void a(JSONObject jSONObject) {
        this.a.a(jSONObject);
    }

    public boolean a(String str) {
        return a(new e(str));
    }

    public boolean a(e eVar) {
        try {
            return b(eVar);
        } catch (Exception unused) {
            return false;
        }
    }
}
