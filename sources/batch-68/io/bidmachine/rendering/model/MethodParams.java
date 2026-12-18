package io.bidmachine.rendering.model;

import com.mbridge.msdk.foundation.entity.RewardPlus;
import java.util.Locale;
import wh.p;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes9.dex */
public final class MethodParams {
    private final String a;

    public MethodParams(String str) {
        p.g(str, RewardPlus.NAME);
        Locale locale = Locale.ENGLISH;
        p.f(locale, "ENGLISH");
        String lowerCase = str.toLowerCase(locale);
        p.f(lowerCase, "this as java.lang.String).toLowerCase(locale)");
        this.a = lowerCase;
    }

    public final String getName() {
        return this.a;
    }
}
