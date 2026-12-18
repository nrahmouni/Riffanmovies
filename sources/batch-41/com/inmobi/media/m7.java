package com.inmobi.media;

import android.content.Context;
import android.content.Intent;
import android.util.SparseArray;
import com.inmobi.ads.rendering.InMobiAdActivity;
import com.inmobi.commons.core.configs.AdConfig;
import java.util.Set;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class m7 extends E1 {
    public final /* synthetic */ t7 d;
    public final /* synthetic */ t7 e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m7(t7 t7Var, t7 t7Var2) {
        super(t7Var);
        this.d = t7Var;
        this.e = t7Var2;
    }

    public final void a() {
        JSONObject jSONObjectE;
        t7 t7Var = this.d;
        if (t7Var.C == null) {
            f5 f5Var = t7Var.j;
            if (f5Var != null) {
                String str = t7Var.m;
                wh.p.f(str, "TAG");
                ((g5) f5Var).c(str, "prepareFullscreenContainer");
            }
            P7 p7 = t7Var.b;
            JSONArray jSONArray = p7.f;
            if (jSONArray != null && !y2.a(jSONArray) && (jSONObjectE = p7.e()) != null) {
                byte b = t7Var.a;
                P7 p8 = new P7(b, jSONObjectE, p7, b == 0, t7Var.s, t7Var.j);
                p8.q = p7.q;
                Context context = (Context) t7Var.x.get();
                if (p8.f() && context != null) {
                    String impressionId = t7Var.getImpressionId();
                    Set set = t7Var.d;
                    AdConfig adConfig = t7Var.s;
                    long j = t7Var.e;
                    boolean z = t7Var.f;
                    String creativeId = t7Var.getCreativeId();
                    u6 u6Var = t7Var.i;
                    f5 f5Var2 = t7Var.j;
                    wh.p.g(context, "context");
                    wh.p.g(p8, "dataModel");
                    wh.p.g(impressionId, "adImpressionId");
                    wh.p.g(adConfig, "adConfig");
                    wh.p.g(creativeId, "creativeId");
                    t7 a8 = p8.c().contains("VIDEO") ? new A8(context, (byte) 0, p8, impressionId, set, adConfig, j, z, creativeId, null, u6Var, f5Var2) : new t7(context, (byte) 0, p8, impressionId, set, adConfig, j, z, creativeId, null, u6Var, f5Var2);
                    t7Var.C = a8;
                    a8.v = t7Var;
                    O0 o0 = t7Var.w;
                    if (o0 != null) {
                        a8.w = o0;
                    }
                }
            }
        }
        t7 t7Var2 = this.d.C;
        if (t7Var2 != null) {
            SparseArray sparseArray = InMobiAdActivity.k;
            wh.p.g(t7Var2, "container");
            int iHashCode = t7Var2.hashCode();
            InMobiAdActivity.k.put(iHashCode, t7Var2);
            Intent intent = new Intent((Context) this.d.x.get(), (Class<?>) InMobiAdActivity.class);
            intent.putExtra("com.inmobi.ads.rendering.InMobiAdActivity.EXTRA_AD_CONTAINER_INDEX", iHashCode);
            intent.putExtra("com.inmobi.ads.rendering.InMobiAdActivity.EXTRA_AD_ACTIVITY_TYPE", 102);
            intent.putExtra("com.inmobi.ads.rendering.InMobiAdActivity.EXTRA_AD_ACTIVITY_IS_FULL_SCREEN", true);
            intent.putExtra("com.inmobi.ads.rendering.InMobiAdActivity.EXTRA_AD_CONTAINER_TYPE", 201);
            Context context2 = (Context) this.d.x.get();
            t7 t7Var3 = this.d;
            if (t7Var3.D) {
                t7Var3.G = intent;
            } else if (context2 != null) {
                Kb.a.a(context2, intent);
            }
        }
    }

    public final void c() {
        super.c();
        O0 o0 = this.e.w;
        if (o0 != null) {
            o0.c();
        }
    }
}
