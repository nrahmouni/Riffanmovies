package com.inmobi.media;

import android.app.Activity;
import com.inmobi.commons.core.configs.AdConfig;
import java.lang.ref.WeakReference;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class j7 extends Thread {
    public final WeakReference a;
    public final /* synthetic */ t7 b;

    public j7(t7 t7Var, t7 t7Var2) {
        wh.p.g(t7Var2, "originalContainer");
        this.b = t7Var;
        this.a = new WeakReference(t7Var2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v3, types: [int] */
    /* JADX WARN: Type inference failed for: r5v6 */
    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() {
        Exception e;
        String str;
        Activity activityF = this.b.f();
        if (activityF == null) {
            wh.p.f(this.b.m, "access$getTAG$p(...)");
            return;
        }
        t7 t7Var = (t7) this.a.get();
        if (t7Var == null || t7Var.t) {
            return;
        }
        try {
            P7 p7 = t7Var.b;
            JSONArray jSONArray = p7.f;
            if (jSONArray == null || y2.a(jSONArray)) {
                wh.p.f(this.b.m, "access$getTAG$p(...)");
                return;
            }
            wh.p.f(this.b.m, "access$getTAG$p(...)");
            JSONObject jSONObjectE = p7.e();
            if (jSONObjectE == null) {
                return;
            }
            t7 t7Var2 = this.b;
            byte b = t7Var2.a;
            str = b;
            P7 p8 = new P7(str, jSONObjectE, p7, b == 0, t7Var2.s, t7Var2.j);
            try {
                if (!p8.f()) {
                    t7 t7Var3 = this.b;
                    f5 f5Var = t7Var3.j;
                    if (f5Var != null) {
                        String str2 = t7Var3.m;
                        wh.p.f(str2, "access$getTAG$p(...)");
                        ((g5) f5Var).b(str2, "Invalid data model for end-card container! End card will not be shown ...");
                        return;
                    }
                    return;
                }
                String impressionId = this.b.getImpressionId();
                t7 t7Var4 = this.b;
                AdConfig adConfig = t7Var4.s;
                long j = t7Var4.e;
                boolean z = t7Var4.f;
                String creativeId = t7Var4.getCreativeId();
                t7 t7Var5 = this.b;
                u6 u6Var = t7Var5.i;
                f5 f5Var2 = t7Var5.j;
                wh.p.g(activityF, "context");
                wh.p.g(p8, "dataModel");
                wh.p.g(impressionId, "adImpressionId");
                wh.p.g(adConfig, "adConfig");
                wh.p.g(creativeId, "creativeId");
                try {
                    t7 a8 = p8.c().contains("VIDEO") ? new A8(activityF, (byte) 0, p8, impressionId, null, adConfig, j, z, creativeId, null, u6Var, f5Var2) : new t7(activityF, (byte) 0, p8, impressionId, null, adConfig, j, z, creativeId, null, u6Var, f5Var2);
                    a8.H = t7Var.H;
                    a8.v = t7Var;
                    t7 t7Var6 = this.b;
                    f5 f5Var3 = t7Var6.j;
                    if (f5Var3 != null) {
                        String str3 = t7Var6.m;
                        wh.p.f(str3, "access$getTAG$p(...)");
                        ((g5) f5Var3).a(str3, "End-card container built successfully ...");
                    }
                    t7Var.J = a8;
                } catch (Exception e2) {
                    e = e2;
                    str = "access$getTAG$p(...)";
                    t7 t7Var7 = this.b;
                    f5 f5Var4 = t7Var7.j;
                    if (f5Var4 != null) {
                        String str4 = t7Var7.m;
                        wh.p.f(str4, str);
                        ((g5) f5Var4).a(str4, "Encountered unexpected error in EndCardBuilder: ", e);
                    }
                    w5 w5Var = w5.a;
                    w5.d.a(c5.a(e, "event"));
                }
            } catch (Exception e3) {
                e = e3;
            }
        } catch (Exception e4) {
            e = e4;
            str = "access$getTAG$p(...)";
        }
    }
}
