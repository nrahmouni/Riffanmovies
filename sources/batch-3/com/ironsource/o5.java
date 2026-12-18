package com.ironsource;

import android.text.TextUtils;
import com.ironsource.mediationsdk.logger.IronLog;
import java.util.List;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class o5 extends gw {
    private final u2 e;
    private final u1 f;
    private final p5 g;
    private final bp h;
    private q5 i;

    public static final class a implements q5 {
        public final /* synthetic */ c0 b;
        public final /* synthetic */ hw c;

        public a(c0 c0Var, hw hwVar) {
            this.b = c0Var;
            this.c = hwVar;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void a(o5 o5Var, c0 c0Var, hw hwVar, int i, String str, int i2, String str2, long j) {
            wh.p.g(o5Var, "this$0");
            wh.p.g(c0Var, "$adInstanceFactory");
            wh.p.g(hwVar, "$waterfallFetcherListener");
            wh.p.g(str, "$errorMessage");
            wh.p.g(str2, "$auctionFallback");
            o5Var.i = null;
            o5Var.a(c0Var, hwVar, i, str, i2, str2, j);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void a(o5 o5Var, c0 c0Var, hw hwVar, List list, Map map, String str, l5 l5Var, JSONObject jSONObject, JSONObject jSONObject2, int i, long j, int i2, String str2) {
            wh.p.g(o5Var, "this$0");
            wh.p.g(c0Var, "$adInstanceFactory");
            wh.p.g(hwVar, "$waterfallFetcherListener");
            wh.p.g(list, "$newWaterfall");
            wh.p.g(map, "$adInstancePayloads");
            wh.p.g(str, "$auctionId");
            o5Var.i = null;
            o5Var.a(c0Var, hwVar, list, map, str, l5Var, jSONObject, jSONObject2, i, j, i2, str2);
        }

        public void a(int i, String str) {
            wh.p.g(str, "errorReason");
            this.c.a(i, str);
        }

        public void a(int i, String str, int i2, String str2, long j) {
            wh.p.g(str, "errorMessage");
            wh.p.g(str2, "auctionFallback");
            o5.this.e.a(new r00(o5.this, this.b, this.c, i, str, i2, str2, j));
        }

        public void a(List<l5> list, Map<String, g0> map, String str, l5 l5Var, JSONObject jSONObject, JSONObject jSONObject2, int i, long j, int i2, String str2) {
            wh.p.g(list, "newWaterfall");
            wh.p.g(map, "adInstancePayloads");
            wh.p.g(str, "auctionId");
            o5.this.e.a(new s00(o5.this, this.b, this.c, list, map, str, l5Var, jSONObject, jSONObject2, i, j, i2, str2));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o5(u2 u2Var, u1 u1Var) {
        super(u2Var, u1Var);
        wh.p.g(u2Var, "adTools");
        wh.p.g(u1Var, "adUnitData");
        this.e = u2Var;
        this.f = u1Var;
        p5 p5Var = new p5(u2Var, u1Var);
        this.g = p5Var;
        this.h = p5Var.b();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(c0 c0Var, hw hwVar, int i, String str, int i2, String str2, long j) {
        IronLog.INTERNAL.verbose(m1.a(this.e, "Auction failed (error " + i + " - " + str + ')', (String) null, 2, (Object) null));
        boolean zN = this.f.e().n();
        String strA = w4.a.a(zN);
        i5 i5Var = new i5(strA, null, null, i2, str2);
        xb xbVarE = this.e.e();
        xbVarE.a(new s4(i5Var));
        xbVarE.b().a(j, i, str);
        if (zN) {
            a(c0Var, hwVar, i2, str2, strA);
        } else {
            a(hwVar);
        }
    }

    private final void a(c0 c0Var, hw hwVar, int i, String str, String str2) {
        IronLog.INTERNAL.verbose(m1.a(this.e, "Moving to fallback waterfall", (String) null, 2, (Object) null));
        new jo(this.e, this.f).a(hwVar, i, str, str2, c0Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(c0 c0Var, hw hwVar, List<l5> list, Map<String, g0> map, String str, l5 l5Var, JSONObject jSONObject, JSONObject jSONObject2, int i, long j, int i2, String str2) {
        IronLog.INTERNAL.verbose(m1.a(this.e, (String) null, (String) null, 3, (Object) null));
        i5 i5Var = new i5(str, jSONObject, l5Var, i, "");
        if (!TextUtils.isEmpty(str2)) {
            this.e.e().h().a(i2, str2);
        }
        a(jSONObject2);
        iw iwVarA = a(list, map, i5Var, c0Var);
        this.e.e().a(new s4(i5Var));
        this.e.e().b().a(j, this.f.v() + ";wtf=" + iwVarA.c());
        this.e.e().b().c(iwVarA.d());
        a(iwVarA, hwVar);
    }

    private final void a(hw hwVar) {
        hwVar.a(509, "Mediation No fill");
    }

    private final void a(iw iwVar, hw hwVar) {
        this.e.h().a(iwVar);
        hwVar.a(iwVar);
    }

    private final void a(JSONObject jSONObject) {
        int i;
        try {
            if (jSONObject == null) {
                this.f.b(false);
                IronLog.INTERNAL.verbose(m1.a(this.e, "loading configuration from auction response is null, using the following: " + this.f.v(), (String) null, 2, (Object) null));
                return;
            }
            try {
                if (jSONObject.has("parallelLoad") && (i = jSONObject.getInt("parallelLoad")) > 0) {
                    this.f.a(i);
                }
                if (jSONObject.has("bidderExclusive")) {
                    this.f.a(jSONObject.getBoolean("bidderExclusive"));
                }
                this.f.b(jSONObject.optBoolean("showPriorityEnabled", false));
                IronLog.INTERNAL.verbose(m1.a(this.e, this.f.v(), (String) null, 2, (Object) null));
            } catch (JSONException e) {
                n9.d().a(e);
                IronLog ironLog = IronLog.INTERNAL;
                ironLog.error("failed to update loading configuration for" + this.f.b().a() + " Error: " + e.getMessage());
                ironLog.verbose(m1.a(this.e, this.f.v(), (String) null, 2, (Object) null));
            }
        } catch (Throwable th) {
            IronLog.INTERNAL.verbose(m1.a(this.e, this.f.v(), (String) null, 2, (Object) null));
            throw th;
        }
    }

    public bp a() {
        return this.h;
    }

    public void a(c0 c0Var, hw hwVar) {
        wh.p.g(c0Var, "adInstanceFactory");
        wh.p.g(hwVar, "waterfallFetcherListener");
        a aVar = new a(c0Var, hwVar);
        this.g.a(aVar);
        this.i = aVar;
    }
}
