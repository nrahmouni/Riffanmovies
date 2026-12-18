package com.facebook.appevents.cloudbridge;

import java.util.Arrays;

/* JADX INFO: compiled from: AppEventsConversionsAPITransformer.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public enum ConversionsAPISection {
    USER_DATA("user_data"),
    APP_DATA("app_data"),
    CUSTOM_DATA("custom_data"),
    CUSTOM_EVENTS("custom_events");

    private final String rawValue;

    /* JADX INFO: renamed from: values, reason: to resolve conflict with enum method */
    public static ConversionsAPISection[] valuesCustom() {
        ConversionsAPISection[] conversionsAPISectionArrValuesCustom = values();
        return (ConversionsAPISection[]) Arrays.copyOf(conversionsAPISectionArrValuesCustom, conversionsAPISectionArrValuesCustom.length);
    }

    public final String getRawValue() {
        return this.rawValue;
    }

    ConversionsAPISection(String str) {
        this.rawValue = str;
    }
}
