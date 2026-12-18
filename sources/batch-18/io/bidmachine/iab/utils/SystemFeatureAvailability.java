package io.bidmachine.iab.utils;

import android.content.Context;
import androidx.annotation.NonNull;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public class SystemFeatureAvailability {
    private final Context a;

    public SystemFeatureAvailability(@NonNull Context context) {
        this.a = context.getApplicationContext();
    }

    public boolean hasTelephony() {
        return this.a.getPackageManager().hasSystemFeature("android.hardware.telephony");
    }
}
