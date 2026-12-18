package com.fyber.inneractive.sdk.util;

import android.text.TextUtils;
import com.fyber.inneractive.sdk.external.InneractiveAdRequest;
import com.fyber.inneractive.sdk.external.InneractiveAdSpot;
import java.util.Locale;
import java.util.concurrent.TimeUnit;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.fyber.inneractive.sdk.util.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes9.dex */
public final class C0008a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public InneractiveAdSpot f228a;
    public boolean c;
    public boolean b = false;
    public long d = 0L;
    public long e = 0L;
    public long f = 0L;

    public final void a(boolean z) {
        this.c = z;
        if (this.b) {
            IAlog.a("%s%s timer could not start. Timer is in action!", new Object[]{"AdExperienceLatency: ", z ? "skip" : "close"});
            return;
        }
        IAlog.a("%s%s timer started", new Object[]{"AdExperienceLatency: ", z ? "skip" : "close"});
        this.d = System.currentTimeMillis();
        this.b = true;
    }

    public final void a(String str) {
        com.fyber.inneractive.sdk.config.global.r rVar;
        if (this.b) {
            long jCurrentTimeMillis = (System.currentTimeMillis() - this.d) - this.f;
            TimeUnit timeUnit = TimeUnit.MILLISECONDS;
            long seconds = timeUnit.toSeconds(jCurrentTimeMillis);
            long millis = timeUnit.toMillis(jCurrentTimeMillis - TimeUnit.SECONDS.toMillis(seconds));
            Locale locale = Locale.US;
            String str2 = seconds + "." + millis;
            InneractiveAdSpot inneractiveAdSpot = this.f228a;
            com.fyber.inneractive.sdk.flow.x adContent = inneractiveAdSpot != null ? inneractiveAdSpot.getAdContent() : null;
            com.fyber.inneractive.sdk.network.u uVar = this.c ? com.fyber.inneractive.sdk.network.u.USER_SKIP_ACTION_LATENCY : com.fyber.inneractive.sdk.network.u.USER_CLOSE_ACTION_LATENCY;
            InneractiveAdRequest inneractiveAdRequest = adContent != null ? adContent.a : null;
            com.fyber.inneractive.sdk.response.e eVarC = adContent != null ? adContent.c() : null;
            JSONArray jSONArrayB = (adContent == null || (rVar = adContent.c) == null) ? null : rVar.b();
            com.fyber.inneractive.sdk.network.w wVar = new com.fyber.inneractive.sdk.network.w(eVarC);
            wVar.c = uVar;
            wVar.a = inneractiveAdRequest;
            wVar.d = jSONArrayB;
            JSONObject jSONObject = new JSONObject();
            String str3 = this.c ? "skip_action_latency" : "close_action_latency";
            try {
                jSONObject.put(str3, str2);
            } catch (Exception unused) {
                IAlog.f("Got exception adding param to json object: %s, %s", new Object[]{str3, str2});
            }
            if (!TextUtils.isEmpty(str)) {
                try {
                    jSONObject.put("origin", str);
                } catch (Exception unused2) {
                    IAlog.f("Got exception adding param to json object: %s, %s", new Object[]{"origin", str});
                }
            }
            wVar.f.put(jSONObject);
            wVar.a(null);
            this.d = 0L;
            this.e = 0L;
            this.f = 0L;
            this.b = false;
        }
    }
}
