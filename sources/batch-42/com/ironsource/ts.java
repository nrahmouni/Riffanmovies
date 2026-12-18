package com.ironsource;

import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.mediationsdk.utils.IronSourceUtils;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class ts {
    private wc a;

    public final class a extends ss {
        public a() {
        }

        @Override // com.ironsource.ss, java.lang.Runnable
        public void run() {
            JSONObject mediationAdditionalData = IronSourceUtils.getMediationAdditionalData(false);
            try {
                mediationAdditionalData.put("duration", a());
            } catch (JSONException e) {
                n9.d().a(e);
                IronLog.INTERNAL.error(e.toString());
            }
            mp.P.a(new wb(44, mediationAdditionalData));
        }
    }

    public final void a(ff ffVar) {
        wh.p.g(ffVar, "applicationLifecycleService");
        this.a = new wc(ffVar, new a());
    }
}
