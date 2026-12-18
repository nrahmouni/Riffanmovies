package com.vungle.ads.internal.locale;

import java.util.Locale;
import java.util.TimeZone;
import wh.p;

/* JADX INFO: compiled from: SystemLocaleInfo.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public final class SystemLocaleInfo implements LocaleInfo {
    public String getLanguage() {
        String language = Locale.getDefault().getLanguage();
        p.f(language, "getDefault().language");
        return language;
    }

    public String getTimeZoneId() {
        String id = TimeZone.getDefault().getID();
        p.f(id, "getDefault().id");
        return id;
    }
}
