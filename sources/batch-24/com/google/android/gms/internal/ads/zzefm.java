package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import org.json.JSONObject;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public final class zzefm implements zzedg {
    private final zzdps zza;

    public zzefm(zzdps zzdpsVar) {
        this.zza = zzdpsVar;
    }

    @Override // com.google.android.gms.internal.ads.zzedg
    @Nullable
    public final zzedh zza(String str, JSONObject jSONObject) throws zzfcv {
        return new zzedh(this.zza.zzc(str, jSONObject), new zzeev(), str);
    }
}
