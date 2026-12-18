package com.inmobi.compliance;

import com.inmobi.media.B2;
import java.util.HashMap;
import wh.p;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class InMobiPrivacyCompliance {
    public static final InMobiPrivacyCompliance INSTANCE = new InMobiPrivacyCompliance();

    public static final void setDoNotSell(boolean z) {
        B2.a.put("do_not_sell", z ? "1" : "0");
    }

    public static final void setUSPrivacyString(String str) {
        p.g(str, "privacyString");
        HashMap map = B2.a;
        p.g(str, "privacyString");
        B2.a.put("us_privacy", str);
    }
}
