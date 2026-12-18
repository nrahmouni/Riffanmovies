package com.bytedance.sdk.openadsdk.es.IlO.MY;

import android.os.SystemClock;
import android.text.TextUtils;
import com.bytedance.sdk.openadsdk.core.settings.hp;
import com.bytedance.sdk.openadsdk.multipro.tV.tV;
import com.bytedance.sdk.openadsdk.utils.DeviceUtils;
import com.bytedance.sdk.openadsdk.utils.mmj;
import java.util.concurrent.atomic.AtomicLong;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public class IlO {
    private static volatile IlO Cc;
    private Boolean IlO = null;
    private AtomicLong MY = new AtomicLong(0L);
    private int EO = 0;
    private String tV = "";

    public static IlO IlO() {
        if (Cc == null) {
            synchronized (IlO.class) {
                if (Cc == null) {
                    IlO ilO = new IlO();
                    Cc = ilO;
                    ilO.EO();
                }
            }
        }
        return Cc;
    }

    public String MY() {
        return EO() ? this.tV : "";
    }

    public boolean EO() {
        Boolean bool = this.IlO;
        if (bool != null) {
            return bool.booleanValue();
        }
        boolean zOOq = false;
        int iIlO = tV.IlO("pag_allow", "gaid", 0);
        if (iIlO == 0) {
            zOOq = hp.aP().OOq("gaid");
        } else if (iIlO == 2) {
            zOOq = true;
        }
        Boolean boolValueOf = Boolean.valueOf(zOOq);
        this.IlO = boolValueOf;
        return boolValueOf.booleanValue();
    }

    private IlO() {
    }

    public void MY(String str) {
        try {
            if (TextUtils.isEmpty(str)) {
                this.IlO = null;
                tV.IlO("pag_allows", "gaid", 0);
                return;
            }
            JSONArray jSONArray = new JSONArray(str);
            int length = jSONArray.length();
            for (int i = 0; i < length; i++) {
                if (jSONArray.getString(i).equals("gaid")) {
                    tV.IlO("pag_allows", "gaid", 2);
                    this.IlO = Boolean.TRUE;
                    return;
                }
            }
            this.IlO = Boolean.FALSE;
            tV.IlO("pag_allows", "gaid", 1);
        } catch (Throwable unused) {
        }
    }

    public void IlO(String str) {
        this.tV = str;
    }

    public void IlO(boolean z) {
        if (this.EO == 1 || !TextUtils.isEmpty(MY())) {
            return;
        }
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        if (z || this.MY.get() <= jElapsedRealtime) {
            this.MY.set(jElapsedRealtime + 300000);
            mmj.IlO(new DeviceUtils.EO());
        }
    }

    public void IlO(int i) {
        this.EO = i;
    }

    public void IlO(JSONObject jSONObject) {
        if (!EO() || jSONObject == null) {
            return;
        }
        try {
            jSONObject.put("gaid", this.tV);
        } catch (JSONException unused) {
        }
    }
}
