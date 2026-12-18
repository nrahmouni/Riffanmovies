package com.fyber.inneractive.sdk.network;

import android.text.TextUtils;
import com.fyber.inneractive.sdk.config.IAConfigManager;
import com.fyber.inneractive.sdk.external.InneractiveAdManager;
import com.fyber.inneractive.sdk.util.IAlog;
import java.util.Calendar;
import java.util.HashMap;
import java.util.TimeZone;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.fyber.inneractive.sdk.network.v, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public final class RunnableC0030v implements Runnable {
    public final /* synthetic */ C0033y a;
    public final /* synthetic */ String b;
    public final /* synthetic */ String c;
    public final /* synthetic */ String d;
    public final /* synthetic */ String e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ String g;
    public final /* synthetic */ C0031w h;

    public RunnableC0030v(C0031w c0031w, C0033y c0033y, String str, String str2, String str3, String str4, Integer num, String str5) {
        this.h = c0031w;
        this.a = c0033y;
        this.b = str;
        this.c = str2;
        this.d = str3;
        this.e = str4;
        this.f = num;
        this.g = str5;
    }

    @Override // java.lang.Runnable
    public final void run() {
        String strA;
        HashMap map;
        com.fyber.inneractive.sdk.response.e eVar;
        C0031w c0031w = this.h;
        EnumC0028t enumC0028t = c0031w.b;
        if (enumC0028t != null) {
            this.a.a(Integer.valueOf(enumC0028t.val), "err");
            this.h.b.getClass();
            strA = r0.ERROR_TABLE.a();
            IAlog.a("Event dispatcher - dispatching error: %s", new Object[]{this.h.b});
            IAlog.d("%s %s", new Object[]{"DISPATCHED_SDK_ERROR", Integer.valueOf(this.h.b.val)});
        } else {
            EnumC0029u enumC0029u = c0031w.c;
            if (enumC0029u != null) {
                this.a.a(Integer.valueOf(enumC0029u.val), "event");
                this.h.c.getClass();
                strA = r0.EVENT_TABLE.a();
                IAlog.a("Event dispatcher - dispatching event: %s", new Object[]{this.h.c});
                IAlog.d("%s %s", new Object[]{"DISPATCHED_SDK_EVENT", Integer.valueOf(this.h.c.val)});
            } else {
                strA = null;
            }
        }
        C0033y c0033y = this.a;
        StringBuilder sb = new StringBuilder();
        sb.append(strA);
        C0031w c0031w2 = this.h;
        EnumC0028t enumC0028t2 = c0031w2.b;
        sb.append(enumC0028t2 != null ? String.valueOf(enumC0028t2.val) : String.valueOf(c0031w2.c.val));
        c0033y.a(sb.toString(), "table");
        Calendar calendar = Calendar.getInstance(TimeZone.getTimeZone("UTC"));
        this.a.a(Long.valueOf(calendar.getTimeInMillis()), "date_created");
        if (!IAConfigManager.d()) {
            this.a.a(this.b, "contentid");
            this.a.a(this.c, "fairbidv");
            if (!TextUtils.isEmpty(this.d)) {
                this.a.a(this.d, "placement_type");
            }
            if (!TextUtils.isEmpty(this.e)) {
                this.a.a(this.e, "spot_id");
            }
            if (!InneractiveAdManager.isCurrentUserAChild()) {
                String strJ = com.fyber.inneractive.sdk.util.k.j();
                if (!TextUtils.isEmpty(strJ)) {
                    this.a.a(strJ, "ciso");
                }
            }
            this.a.a(this.f, "ad_type");
            if (this.h.g && !TextUtils.isEmpty(this.g)) {
                this.a.c = this.g;
            }
            this.a.a(com.fyber.inneractive.sdk.util.Z.a().b(), "n");
            try {
                this.a.a(C0031w.h.format(calendar.getTime()), "day");
            } catch (Throwable unused) {
            }
            this.a.a(Integer.valueOf(calendar.get(11)), "hour");
            JSONArray jSONArray = this.h.d;
            if (jSONArray != null && jSONArray.length() > 0) {
                this.a.a(this.h.d, "experiments");
            }
            com.fyber.inneractive.sdk.response.e eVar2 = this.h.e;
            if (eVar2 != null && eVar2.D) {
                this.a.a("1", "sdk_bidding");
            }
            if (InneractiveAdManager.isCurrentUserAChild()) {
                this.a.a("1", "child_mode");
            }
            IAConfigManager iAConfigManager = IAConfigManager.O;
            this.a.a(iAConfigManager.E.n() && (eVar = this.h.e) != null && eVar.H != com.fyber.inneractive.sdk.ignite.m.NONE ? "1" : "0", "ignite");
            C0033y c0033y2 = this.a;
            com.fyber.inneractive.sdk.ignite.l lVar = iAConfigManager.E.p;
            c0033y2.a(lVar != null ? ((h0.a) lVar).a.d() : null, "ignitep");
            C0033y c0033y3 = this.a;
            com.fyber.inneractive.sdk.ignite.l lVar2 = iAConfigManager.E.p;
            c0033y3.a(lVar2 != null ? ((h0.a) lVar2).a.i() : null, "ignitev");
            JSONArray jSONArrayB = iAConfigManager.M.b();
            if (jSONArrayB != null && jSONArrayB.length() > 0) {
                this.a.a(jSONArrayB, "s_experiments");
            }
            JSONArray jSONArray2 = this.h.f;
            if (jSONArray2 != null && jSONArray2.length() > 0) {
                for (int i = 0; i < jSONArray2.length(); i++) {
                    if (jSONArray2.optJSONObject(i).length() >= 1) {
                        this.a.a(this.h.f, "extra");
                        break;
                    }
                }
            }
            com.fyber.inneractive.sdk.response.e eVar3 = this.h.e;
            if (eVar3 != null && eVar3.L) {
                this.a.a("1", "dynamic_controls");
            }
        }
        C0033y c0033y4 = this.a;
        if (TextUtils.isEmpty(c0033y4.a) || (map = c0033y4.b) == null || map.size() == 0) {
            return;
        }
        f fVar = IAConfigManager.O.I;
        fVar.getClass();
        JSONObject jSONObject = new JSONObject();
        HashMap map2 = c0033y4.b;
        for (String str : map2.keySet()) {
            Object obj = map2.get(str);
            if (obj != null) {
                try {
                    jSONObject.put(str, obj);
                } catch (JSONException unused2) {
                }
            }
        }
        String strSubstring = c0033y4.c;
        if (strSubstring != null) {
            int length = strSubstring.length();
            if (length > 51200) {
                int iIndexOf = strSubstring.indexOf("iawrapper");
                if (iIndexOf == -1) {
                    iIndexOf = 0;
                }
                strSubstring = strSubstring.substring(iIndexOf, 51199);
                IAlog.a("Sdk event dispatcher: message size %d is too long! trimming message to %d Characters", new Object[]{Integer.valueOf(length), 51200});
            }
            try {
                jSONObject.put("ad", strSubstring);
            } catch (JSONException e) {
                IAlog.a("Failed inserting ad body to json", e, new Object[0]);
            }
        }
        if (IAlog.a == 1) {
            try {
                IAlog.d("%s, Event: %s", new Object[]{"SDK_EVENT", jSONObject.toString()});
            } catch (Throwable unused3) {
            }
        }
        fVar.a.offer(jSONObject);
        if (fVar.a.size() > 30) {
            com.fyber.inneractive.sdk.util.d0 d0Var = fVar.d;
            if (d0Var != null && d0Var.hasMessages(12312329)) {
                fVar.d.removeMessages(12312329);
            }
            com.fyber.inneractive.sdk.util.d0 d0Var2 = fVar.d;
            if (d0Var2 != null) {
                d0Var2.post(new c(fVar, 12312329, 0L));
            }
        }
    }
}
