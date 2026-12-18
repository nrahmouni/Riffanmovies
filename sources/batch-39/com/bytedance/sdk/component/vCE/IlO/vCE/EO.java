package com.bytedance.sdk.component.vCE.IlO.vCE;

import android.annotation.SuppressLint;
import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import androidx.work.impl.Scheduler;
import com.bytedance.sdk.component.utils.a;
import com.bytedance.sdk.component.vCE.IlO.lEW;
import java.security.SecureRandom;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.UUID;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public class EO implements MY {
    private final Context IlO;
    private final Cc MY;

    @SuppressLint({"StaticFieldLeak"})
    public class IlO extends com.bytedance.sdk.component.vCE.IlO.Cc.Cc {
        private final String EO;
        private final tV MY;
        private final Map<String, String> tV;

        private IlO(tV tVVar, String str, Map<String, String> map) {
            super("AdsStats");
            this.MY = tVVar;
            this.EO = str;
            this.tV = map;
        }

        private String EO(String str) {
            if (!TextUtils.isEmpty(str)) {
                if (str.contains("{TS}") || str.contains("__TS__")) {
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    str = str.replace("{TS}", String.valueOf(jCurrentTimeMillis)).replace("__TS__", String.valueOf(jCurrentTimeMillis));
                }
                if ((str.contains("{UID}") || str.contains("__UID__")) && !TextUtils.isEmpty(this.EO)) {
                    return str.replace("{UID}", this.EO).replace("__UID__", this.EO);
                }
                return str;
            }
            return str;
        }

        public boolean IlO(String str) {
            if (!TextUtils.isEmpty(str)) {
                if (str.startsWith("http://") || str.startsWith("https://")) {
                    return true;
                }
                return false;
            }
            return false;
        }

        public String MY(String str) {
            if (!TextUtils.isEmpty(str)) {
                try {
                    return str.replace("[ss_random]", String.valueOf(EO.EO().nextLong())).replace("[ss_timestamp]", String.valueOf(System.currentTimeMillis()));
                } catch (Exception unused) {
                    return str;
                }
            }
            return str;
        }

        @Override // java.lang.Runnable
        public void run() {
            com.bytedance.sdk.component.vCE.IlO.Cc ccZPa = lEW.Bc().zPa();
            if (ccZPa == null || lEW.Bc().vCE() == null || !ccZPa.EO() || !IlO(this.MY.MY())) {
                return;
            }
            if (this.MY.tV() >= ccZPa.EO(this.MY.vCE())) {
                EO.this.MY.EO(this.MY);
                return;
            }
            try {
                ccZPa.hp();
                if (this.MY.EV()) {
                    EO.this.MY.IlO(this.MY);
                }
                if (!ccZPa.IlO(EO.this.IlO())) {
                    return;
                }
                long jCurrentTimeMillis = System.currentTimeMillis();
                String strMY = this.MY.MY();
                if (ccZPa.vCE() == 0) {
                    strMY = EO(this.MY.MY());
                    if (this.MY.EO()) {
                        strMY = MY(strMY);
                    }
                }
                com.bytedance.sdk.component.vCE.IlO.Cc.EO eoNV = ccZPa.NV();
                if (eoNV == null) {
                    return;
                }
                eoNV.IlO("User-Agent", ccZPa.DmF());
                eoNV.IlO("csj_client_source_from", "1");
                if (this.tV != null) {
                    JSONObject jSONObject = new JSONObject();
                    for (Map.Entry<String, String> entry : this.tV.entrySet()) {
                        jSONObject.put(entry.getKey(), entry.getValue());
                    }
                    eoNV.IlO("csj_extra_info", jSONObject.toString());
                }
                eoNV.IlO(strMY);
                com.bytedance.sdk.component.vCE.IlO.Cc.tV tVVarIlO = null;
                try {
                    tVVarIlO = eoNV.IlO();
                    ccZPa.IlO(tVVarIlO.IlO());
                } catch (Throwable unused) {
                }
                tV tVVar = this.MY;
                tVVar.IlO(tVVar.tV() + 1);
                if (tVVarIlO != null && tVVarIlO.IlO()) {
                    EO.this.MY.EO(this.MY);
                    this.MY.MY();
                    ccZPa.IlO(true, Scheduler.MAX_GREEDY_SCHEDULER_LIMIT, System.currentTimeMillis() - jCurrentTimeMillis, this.MY);
                    return;
                }
                if (tVVarIlO != null) {
                    this.MY.MY(tVVarIlO.MY());
                    this.MY.EO(tVVarIlO.EO());
                }
                if (tVVarIlO != null && tVVarIlO.MY() == 8848) {
                    tVVarIlO.EO();
                    EO.this.MY.EO(this.MY);
                } else {
                    this.MY.MY();
                    if (this.MY.tV() >= ccZPa.EO(this.MY.vCE())) {
                        EO.this.MY.EO(this.MY);
                        this.MY.MY();
                    } else {
                        EO.this.MY.MY(this.MY);
                    }
                }
                ccZPa.IlO(false, this.MY.lEW(), System.currentTimeMillis() - jCurrentTimeMillis, this.MY);
            } catch (Throwable unused2) {
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static Random EO() {
        if (Build.VERSION.SDK_INT < 26) {
            return new SecureRandom();
        }
        try {
            return a.a();
        } catch (Throwable unused) {
            return new SecureRandom();
        }
    }

    public EO(Context context, Cc cc2) {
        this.IlO = context;
        this.MY = cc2;
    }

    public Context IlO() {
        Context context = this.IlO;
        return context == null ? lEW.Bc().vCE() : context;
    }

    public void IlO(String str, List<String> list, boolean z, Map<String, String> map, int i, String str2) {
        com.bytedance.sdk.component.vCE.IlO.Cc ccZPa = lEW.Bc().zPa();
        if (ccZPa == null || lEW.Bc().vCE() == null || ccZPa.tV() == null || !ccZPa.EO() || list == null || list.size() == 0) {
            return;
        }
        Iterator<String> it = list.iterator();
        while (it.hasNext()) {
            ccZPa.tV().execute(new IlO(new tV(UUID.randomUUID().toString() + "_" + System.currentTimeMillis(), it.next(), z, i, str2), str, map));
        }
    }

    public Runnable IlO(final tV tVVar, final String str, final Map<String, String> map) {
        if (tVVar == null || TextUtils.isEmpty(tVVar.IlO())) {
            return null;
        }
        return new Runnable() { // from class: com.bytedance.sdk.component.vCE.IlO.vCE.EO.1
            @Override // java.lang.Runnable
            public void run() {
                if (EO.this.MY.IlO(tVVar.IlO()) != null) {
                    new IlO(tVVar, str, map).run();
                }
            }
        };
    }

    public void IlO(final String str, final boolean z) {
        com.bytedance.sdk.component.vCE.IlO.Cc ccZPa = lEW.Bc().zPa();
        if (ccZPa == null || lEW.Bc().vCE() == null || !ccZPa.EO()) {
            return;
        }
        com.bytedance.sdk.component.vCE.IlO.Cc.Cc cc2 = new com.bytedance.sdk.component.vCE.IlO.Cc.Cc("trackFailedUrls") { // from class: com.bytedance.sdk.component.vCE.IlO.vCE.EO.2
            @Override // java.lang.Runnable
            public void run() {
                EO.this.IlO((List<tV>) EO.this.MY.IlO(), str, z);
            }
        };
        cc2.IlO(1);
        if (ccZPa.tV() != null) {
            ccZPa.tV().execute(cc2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void IlO(List<tV> list, String str, boolean z) {
        if (list == null || list.size() == 0) {
            return;
        }
        com.bytedance.sdk.component.vCE.IlO.Cc ccZPa = lEW.Bc().zPa();
        for (tV tVVar : list) {
            if (ccZPa != null && ccZPa.tV() != null) {
                tVVar.IlO(z);
                ccZPa.tV().execute(new IlO(tVVar, str, null));
            }
        }
    }
}
