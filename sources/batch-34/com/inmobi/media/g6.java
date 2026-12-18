package com.inmobi.media;

import com.inmobi.commons.core.configs.CrashConfig;
import com.inmobi.commons.core.configs.RootConfig;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.concurrent.ScheduledExecutorService;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public final class g6 implements O9 {
    public CrashConfig a;
    public g4 b;
    public final y5 c;
    public final f6 d;

    public final void a(x5 x5Var) {
        v5 v5VarC = Db.c();
        long eventTTL = this.a.getEventTTL();
        v5VarC.getClass();
        v5VarC.a("ts<?", new String[]{String.valueOf(System.currentTimeMillis() - (eventTTL * ((long) 1000)))});
        wh.p.f("e4", "TAG");
        v5 v5VarC2 = Db.c();
        v5VarC2.getClass();
        int iA = (R1.a((R1) v5VarC2) + 1) - this.a.getMaxEventsToPersist();
        if (iA > 0) {
            Db.c().a(iA);
        }
        Db.c().a(x5Var);
    }

    public final void b(x5 x5Var) {
        wh.p.g(x5Var, "incident");
        if (Xc.a(x5Var)) {
            CrashConfig.ANRConfig aNRConfig = this.a.getANRConfig();
            if ((x5Var instanceof b1) && E3.a.z() && aNRConfig.getAppExitReason().getUseForReporting() && this.c.d.a()) {
                wh.p.g("ANREvent", "<set-?>");
                x5Var.a = "ANREvent";
                a(x5Var);
            } else if ((x5Var instanceof zd) && aNRConfig.getWatchdog().getUseForReporting() && this.c.c.a()) {
                a(x5Var);
            } else {
                if (!(x5Var instanceof h3)) {
                    return;
                }
                if (this.a.getCrashConfig().getEnabled() && this.c.a.a()) {
                    a(x5Var);
                }
            }
            z6.e5 e5Var = new z6.e5(this);
            wh.p.g(e5Var, "runnable");
            Xc.a.execute(e5Var);
        }
    }

    public g6(CrashConfig crashConfig) {
        wh.p.g(crashConfig, "crashConfig");
        this.a = crashConfig;
        this.c = new y5(crashConfig);
        this.d = new f6(this);
    }

    public final void c() {
        z6.g5 g5Var = new z6.g5(this);
        ScheduledExecutorService scheduledExecutorService = Xc.a;
        wh.p.g(g5Var, "runnable");
        Xc.a.execute(g5Var);
        Kb.f().a(new int[]{2, 1, 152, IronSourceConstants.REWARDED_VIDEO_DAILY_CAPPED, 151}, this.d);
    }

    public static final void a(g6 g6Var) {
        wh.p.g(g6Var, "this$0");
        g6Var.b = new g4(Db.c(), g6Var, g6Var.a.getEventConfig(), null);
        v5 v5VarC = Db.c();
        v5VarC.getClass();
        if (R1.a((R1) v5VarC) > 0) {
            g6Var.b();
        }
    }

    public final void a(d2 d2Var) {
        wh.p.g(d2Var, "incident");
        if (this.a.getCatchConfig().getEnabled() && this.c.b.a()) {
            z6.f5 f5Var = new z6.f5(this, d2Var);
            ScheduledExecutorService scheduledExecutorService = Xc.a;
            wh.p.g(f5Var, "runnable");
            Xc.a.execute(f5Var);
        }
    }

    public static final void a(g6 g6Var, d2 d2Var) {
        wh.p.g(g6Var, "this$0");
        wh.p.g(d2Var, "$incident");
        g6Var.a((x5) d2Var);
        g6Var.b();
    }

    public static final void b(g6 g6Var) {
        wh.p.g(g6Var, "this$0");
        g6Var.b();
    }

    public final f4 a() {
        int iA;
        String string;
        int iP = E3.a.p();
        int i = 1;
        if (iP == 0 || iP != 1) {
            iA = this.a.getMobileConfig().a();
        } else {
            iA = this.a.getWifiConfig().a();
        }
        ArrayList<x5> arrayListB = Db.c().b(iA);
        if (arrayListB.isEmpty()) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        Iterator it = arrayListB.iterator();
        while (it.hasNext()) {
            arrayList.add(Integer.valueOf(((x5) it.next()).c));
        }
        try {
            HashMap map = new HashMap(E3.a.a(false));
            map.put("im-accid", Kb.b());
            map.put("version", "2.0.0");
            map.put("component", "crash");
            map.put("mk-version", Lb.a());
            map.putAll(c1.e);
            map.put("tp", Lb.d());
            String strF = Lb.f();
            if (strF == null) {
                strF = RootConfig.DEFAULT_URL;
            }
            map.put("tpVer", strF);
            JSONObject jSONObject = new JSONObject(map);
            JSONArray jSONArray = new JSONArray();
            for (x5 x5Var : arrayListB) {
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("eventId", x5Var.e);
                jSONObject2.put("eventType", x5Var.a);
                String strA = x5Var.a();
                int length = strA.length() - i;
                int i2 = 0;
                boolean z = false;
                while (i2 <= length) {
                    boolean z2 = wh.p.i(strA.charAt(!z ? i2 : length), 32) <= 0;
                    if (z) {
                        if (!z2) {
                            break;
                        }
                        length--;
                    } else if (z2) {
                        i2++;
                    } else {
                        z = true;
                    }
                }
                if (strA.subSequence(i2, length + 1).toString().length() > 0) {
                    jSONObject2.put("crash_report", x5Var.a());
                }
                jSONObject2.put("ts", x5Var.b);
                jSONArray.put(jSONObject2);
                i = 1;
            }
            jSONObject.put("crash", jSONArray);
            string = jSONObject.toString();
        } catch (JSONException unused) {
            string = null;
        }
        if (string != null) {
            return new f4(arrayList, string);
        }
        return null;
    }

    public final void b() {
        ih.s sVar;
        d4 eventConfig = this.a.getEventConfig();
        eventConfig.k = this.a.getUrl();
        g4 g4Var = this.b;
        if (g4Var != null) {
            wh.p.g(eventConfig, "eventConfig");
            g4Var.i = eventConfig;
            sVar = ih.s.a;
        } else {
            sVar = null;
        }
        if (sVar == null) {
            this.b = new g4(Db.c(), this, eventConfig, null);
        }
        g4 g4Var2 = this.b;
        if (g4Var2 != null) {
            d4 d4Var = g4Var2.i;
            if (g4Var2.f.get() || d4Var == null) {
                return;
            }
            g4Var2.a(d4Var.c, false);
        }
    }
}
