package com.facebook.appevents.cloudbridge;

import java.util.Arrays;

/* JADX INFO: compiled from: AppEventsCAPIManager.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public enum SettingsAPIFields {
    URL("endpoint"),
    ENABLED("is_enabled"),
    DATASETID("dataset_id"),
    ACCESSKEY("access_key");

    private final String rawValue;

    /* JADX INFO: renamed from: values, reason: to resolve conflict with enum method */
    public static SettingsAPIFields[] valuesCustom() {
        SettingsAPIFields[] settingsAPIFieldsArrValuesCustom = values();
        return (SettingsAPIFields[]) Arrays.copyOf(settingsAPIFieldsArrValuesCustom, settingsAPIFieldsArrValuesCustom.length);
    }

    public final String getRawValue() {
        return this.rawValue;
    }

    SettingsAPIFields(String str) {
        this.rawValue = str;
    }
}
