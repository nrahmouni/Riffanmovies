package com.facebook.appevents.cloudbridge;

import java.util.Arrays;

/* JADX INFO: compiled from: AppEventsConversionsAPITransformer.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public enum OtherEventConstants {
    EVENT("event"),
    ACTION_SOURCE("action_source"),
    APP("app"),
    MOBILE_APP_INSTALL("MobileAppInstall"),
    INSTALL_EVENT_TIME("install_timestamp");

    private final String rawValue;

    /* JADX INFO: renamed from: values, reason: to resolve conflict with enum method */
    public static OtherEventConstants[] valuesCustom() {
        OtherEventConstants[] otherEventConstantsArrValuesCustom = values();
        return (OtherEventConstants[]) Arrays.copyOf(otherEventConstantsArrValuesCustom, otherEventConstantsArrValuesCustom.length);
    }

    public final String getRawValue() {
        return this.rawValue;
    }

    OtherEventConstants(String str) {
        this.rawValue = str;
    }
}
