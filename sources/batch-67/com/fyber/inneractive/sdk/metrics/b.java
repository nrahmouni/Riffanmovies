package com.fyber.inneractive.sdk.metrics;

import android.app.Application;
import android.content.SharedPreferences;
import com.fyber.inneractive.sdk.config.IAConfigManager;
import com.fyber.inneractive.sdk.config.enums.UnitDisplayType;
import com.fyber.inneractive.sdk.config.o;
import com.fyber.inneractive.sdk.external.InneractiveAdRequest;
import com.fyber.inneractive.sdk.network.u;
import com.fyber.inneractive.sdk.network.w;
import com.fyber.inneractive.sdk.util.AbstractC0022o;
import com.fyber.inneractive.sdk.util.AbstractC0026t;
import com.fyber.inneractive.sdk.util.IAlog;
import java.util.Collection;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes9.dex */
public final class b implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ g f119a;
    public final /* synthetic */ Map b;
    public final /* synthetic */ c c;

    @Override // java.lang.Runnable
    public final void run() {
        UnitDisplayType unitDisplayType;
        int iA;
        int iA2;
        String str;
        IAlog.a("MetricCreativeReporter: sendMetricEvent()", new Object[0]);
        c cVar = this.c;
        UnitDisplayType unitDisplayType2 = cVar.c;
        if (unitDisplayType2 == null || !(unitDisplayType2 == (unitDisplayType = UnitDisplayType.BANNER) || unitDisplayType2 == UnitDisplayType.MRECT || unitDisplayType2.isFullscreenUnit())) {
            UnitDisplayType unitDisplayType3 = cVar.c;
            IAlog.a("Unit display type %s is not supported for metric event", new Object[]{unitDisplayType3 != null ? unitDisplayType3.value() : ""});
            return;
        }
        IAlog.a("MetricCreativeReporter: sendMetricEvent(), collectorData: data: %s", new Object[]{this.f119a.toString()});
        o oVar = IAConfigManager.O.u.b;
        UnitDisplayType unitDisplayType4 = this.c.c;
        if (unitDisplayType4 == unitDisplayType || unitDisplayType4 == UnitDisplayType.MRECT) {
            String strA = oVar.a("ad_metrics_interval_banner", c.g);
            String strA2 = oVar.a("ad_metrics_limit_banner", c.h);
            iA = AbstractC0026t.a(strA, 24);
            iA2 = AbstractC0026t.a(strA2, 3);
            str = "LastSentMetricsBanner";
        } else {
            String strA3 = oVar.a("ad_metrics_interval_interstitial", c.i);
            String strA4 = oVar.a("ad_metrics_limit_interstitial", c.j);
            iA = AbstractC0026t.a(strA3, 24);
            iA2 = AbstractC0026t.a(strA4, 3);
            str = "LastSentMetricsInterstitial";
        }
        Application application = AbstractC0022o.f237a;
        if (application != null) {
            SharedPreferences sharedPreferences = application.getSharedPreferences("IAConfigPrefs", 0);
            JSONArray jSONArray = new JSONArray();
            try {
                jSONArray = new JSONArray(sharedPreferences.getString(str, "[]"));
            } catch (JSONException unused) {
            }
            CopyOnWriteArrayList copyOnWriteArrayList = new CopyOnWriteArrayList();
            if (oVar.a(false, this.c.f118a) && !a.a(iA, iA2, jSONArray, copyOnWriteArrayList)) {
                copyOnWriteArrayList.add(Long.valueOf(System.currentTimeMillis()));
                c cVar2 = this.c;
                InneractiveAdRequest inneractiveAdRequest = cVar2.e;
                com.fyber.inneractive.sdk.response.e eVar = cVar2.d;
                Map map = this.b;
                try {
                    u uVar = u.METRIC_MEASUREMENTS_EVENT;
                    JSONArray jSONArray2 = cVar2.f;
                    w wVar = new w(eVar);
                    wVar.c = uVar;
                    wVar.a = inneractiveAdRequest;
                    wVar.d = jSONArray2;
                    JSONObject jSONObject = new JSONObject();
                    for (String str2 : map.keySet()) {
                        Object obj = map.get(str2);
                        try {
                            jSONObject.put(str2, obj);
                        } catch (Exception unused2) {
                            IAlog.f("Got exception adding param to json object: %s, %s", new Object[]{str2, obj});
                        }
                    }
                    wVar.f.put(jSONObject);
                    wVar.a(null);
                } catch (Exception unused3) {
                }
            }
            sharedPreferences.edit().putString(str, new JSONArray((Collection) copyOnWriteArrayList).toString()).apply();
        }
    }

    public b(c cVar, g gVar, Map map) {
        this.c = cVar;
        this.f119a = gVar;
        this.b = map;
    }
}
