package com.unity3d.ads.core.configuration;

import android.content.Context;
import android.os.Bundle;
import wh.p;

/* JADX INFO: compiled from: AndroidManifestIntPropertyReader.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class AndroidManifestIntPropertyReader {
    private final Context context;

    public AndroidManifestIntPropertyReader(Context context) {
        p.g(context, "context");
        this.context = context;
    }

    public final Integer getPropertyByName(String str) {
        p.g(str, "propertyName");
        try {
            Bundle bundle = this.context.getPackageManager().getApplicationInfo(this.context.getPackageName(), 128).metaData;
            Integer numValueOf = Integer.valueOf(bundle.getInt(str));
            numValueOf.intValue();
            if (bundle.containsKey(str)) {
                return numValueOf;
            }
            return null;
        } catch (Exception unused) {
            return null;
        }
    }
}
