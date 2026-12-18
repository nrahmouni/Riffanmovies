package io.bidmachine.rendering.model;

import java.util.Locale;
import wh.p;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public final class SideBindParams {
    private final SideType a;
    private final String b;

    public SideBindParams(SideType sideType, String str) {
        p.g(sideType, "targetSideType");
        p.g(str, "targetName");
        this.a = sideType;
        Locale locale = Locale.ENGLISH;
        p.f(locale, "ENGLISH");
        String lowerCase = str.toLowerCase(locale);
        p.f(lowerCase, "this as java.lang.String).toLowerCase(locale)");
        this.b = lowerCase;
    }

    public final String getTargetName() {
        return this.b;
    }

    public final SideType getTargetSideType() {
        return this.a;
    }
}
