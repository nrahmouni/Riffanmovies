package com.fyber.inneractive.sdk.network.timeouts.content;

import android.text.TextUtils;
import com.fyber.inneractive.sdk.config.global.features.k;
import com.fyber.inneractive.sdk.config.global.r;
import com.fyber.inneractive.sdk.util.IAlog;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes9.dex */
public final class a extends com.fyber.inneractive.sdk.network.timeouts.a {
    public final int h;

    public a(String str, String str2, int i, boolean z, String str3, r rVar) {
        int iIntValue;
        k kVar = (k) rVar.a(k.class);
        this.h = 0;
        Boolean boolC = kVar.c("reverse_retries");
        ((com.fyber.inneractive.sdk.network.timeouts.a) this).g = boolC != null ? boolC.booleanValue() : true;
        if (z) {
            iIntValue = kVar.b(str, str3);
        } else if (TextUtils.isEmpty(str3)) {
            String str4 = str + "_global_timeout";
            int i2 = k.d(str) ? 30000 : 10000;
            Integer numA = kVar.a(str4);
            iIntValue = numA != null ? numA.intValue() : i2;
        } else {
            iIntValue = kVar.c(str, str3);
        }
        if (iIntValue > i) {
            if (TextUtils.isEmpty(str3)) {
                Integer numA2 = kVar.a(k.a(str, str2, "retry_interval"));
                ((com.fyber.inneractive.sdk.network.timeouts.a) this).e = numA2 != null ? numA2.intValue() : 100;
                Integer numA3 = kVar.a(k.a("timeout", "threshold"));
                ((com.fyber.inneractive.sdk.network.timeouts.a) this).f = numA3 != null ? numA3.intValue() : 300;
                String strA = k.a(str, str2, "ilat");
                int i3 = k.d(str) ? 20000 : 10000;
                Integer numA4 = kVar.a(strA);
                ((com.fyber.inneractive.sdk.network.timeouts.a) this).d = numA4 != null ? numA4.intValue() : i3;
            } else {
                String strA2 = k.a(str, str2, "retry_interval", k.e(str3));
                Integer numA5 = kVar.a(k.a("retry_interval", "all_mediators"));
                int iIntValue2 = numA5 != null ? numA5.intValue() : 100;
                Integer numA6 = kVar.a(strA2);
                ((com.fyber.inneractive.sdk.network.timeouts.a) this).e = numA6 != null ? numA6.intValue() : iIntValue2;
                String strA3 = k.a("timeout", "threshold", k.e(str3));
                Integer numA7 = kVar.a(k.a("timeout", "threshold", "all_mediators"));
                int iIntValue3 = numA7 != null ? numA7.intValue() : 300;
                Integer numA8 = kVar.a(strA3);
                ((com.fyber.inneractive.sdk.network.timeouts.a) this).f = numA8 != null ? numA8.intValue() : iIntValue3;
                String strA4 = k.a(str, str2, "ilat", k.e(str3));
                String strA5 = k.a(str, str2, "ilat", "all_mediators");
                int iIntValue4 = k.d(str) ? 20000 : 10000;
                Integer numA9 = kVar.a(strA5);
                iIntValue4 = numA9 != null ? numA9.intValue() : iIntValue4;
                Integer numA10 = kVar.a(strA4);
                ((com.fyber.inneractive.sdk.network.timeouts.a) this).d = numA10 != null ? numA10.intValue() : iIntValue4;
            }
        }
        int i4 = iIntValue - (((com.fyber.inneractive.sdk.network.timeouts.a) this).f + i);
        IAlog.a("%s : LoadAdContentTimeout resolveLoadAdTimeout : usedTime: %d, global timeout: %d, timeout: %d", new Object[]{IAlog.a(a.class), Integer.valueOf(i), Integer.valueOf(iIntValue), Integer.valueOf(i4)});
        ((com.fyber.inneractive.sdk.network.timeouts.a) this).c = Math.max(i4, 0);
        int iA = a();
        ((com.fyber.inneractive.sdk.network.timeouts.a) this).a = iA;
        if (iA == 0) {
            ((com.fyber.inneractive.sdk.network.timeouts.a) this).d = ((com.fyber.inneractive.sdk.network.timeouts.a) this).c;
        }
        IAlog.a("%s : LoadAdContentTimeout onFixedLoadAdTimeoutUpdated : Calculated: %d attempts with LeftoverTime: %d", new Object[]{IAlog.a(this), Integer.valueOf(((com.fyber.inneractive.sdk.network.timeouts.a) this).a), 0});
        int i5 = ((com.fyber.inneractive.sdk.network.timeouts.a) this).a;
        if (i5 > 0) {
            int i6 = ((com.fyber.inneractive.sdk.network.timeouts.a) this).c;
            int i7 = ((com.fyber.inneractive.sdk.network.timeouts.a) this).f;
            int i8 = ((com.fyber.inneractive.sdk.network.timeouts.a) this).e;
            for (int i9 = 0; i9 <= i5; i9++) {
                i6 -= (((com.fyber.inneractive.sdk.network.timeouts.a) this).b * i9) + ((com.fyber.inneractive.sdk.network.timeouts.a) this).d;
            }
            this.h = Math.max(0, i6 - ((i8 * i5) + (i7 * i5)));
        }
    }
}
