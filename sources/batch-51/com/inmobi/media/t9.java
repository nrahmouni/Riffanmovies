package com.inmobi.media;

import android.content.Context;
import android.telephony.TelephonyManager;
import com.inmobi.commons.core.configs.SignalsConfig;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Random;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final class t9 {
    public final Context a;
    public final f5 b;
    public final String c;
    public final boolean d;
    public final SignalsConfig.NovatiqConfig e;

    public t9(Context context, f5 f5Var) {
        wh.p.g(context, "context");
        this.a = context;
        this.b = f5Var;
        this.c = "";
        LinkedHashMap linkedHashMap = K2.a;
        SignalsConfig.NovatiqConfig novatiqConfig = ((SignalsConfig) V4.a("signals", "null cannot be cast to non-null type com.inmobi.commons.core.configs.SignalsConfig", null)).getNovatiqConfig();
        this.e = novatiqConfig;
        wh.p.g(context, "context");
        if (novatiqConfig.isNovatiqEnabled()) {
            Object systemService = context.getSystemService("phone");
            TelephonyManager telephonyManager = systemService instanceof TelephonyManager ? (TelephonyManager) systemService : null;
            String networkOperatorName = telephonyManager != null ? telephonyManager.getNetworkOperatorName() : null;
            String str = networkOperatorName != null ? networkOperatorName : "";
            List carrierNames = novatiqConfig.getCarrierNames();
            if (!(carrierNames instanceof Collection) || !carrierNames.isEmpty()) {
                Iterator it = carrierNames.iterator();
                while (it.hasNext()) {
                    if (fi.b0.S(str, (String) it.next(), true)) {
                        try {
                            Context context2 = this.a;
                            wh.p.g(context2, "context");
                            String str2 = fi.y.J(context2.getPackageManager().getApplicationLabel(context2.getApplicationInfo()).toString(), ' ', '_', false, 4, null) + "_app";
                            this.d = true;
                            StringBuilder sb = new StringBuilder();
                            Random random = new Random();
                            for (int i = 0; i < 40; i++) {
                                char cCharAt = "xxxxxxxx-xxxx-xxxx-xxxx-xxxxxxxxxxxxxxxx".charAt(i);
                                if (cCharAt == 'x') {
                                    sb.append(Character.forDigit(random.nextInt(16), 16));
                                } else {
                                    sb.append(cCharAt);
                                }
                            }
                            String string = sb.toString();
                            wh.p.f(string, "toString(...)");
                            this.c = string;
                            new v9(new u9(string, str2, this.e), this.b).a(new s9(this));
                            return;
                        } catch (Exception unused) {
                            return;
                        }
                    }
                }
            }
        }
        f5 f5Var2 = this.b;
        if (f5Var2 != null) {
            ((g5) f5Var2).a("NovatiqDataHandler", "Novatiq disabled.. skipping");
        }
    }
}
