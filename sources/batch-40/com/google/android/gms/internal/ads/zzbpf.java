package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
final class zzbpf implements zzbks {
    private final zzcai zza;

    public zzbpf(zzbpg zzbpgVar, zzcai zzcaiVar) {
        this.zza = zzcaiVar;
    }

    public final void zza(@Nullable String str) {
        try {
            if (str == null) {
                this.zza.zzd(new zzboj());
            } else {
                this.zza.zzd(new zzboj(str));
            }
        } catch (IllegalStateException unused) {
        }
    }

    public final void zzb(JSONObject jSONObject) {
        try {
            this.zza.zzc(jSONObject);
        } catch (IllegalStateException unused) {
        } catch (JSONException e) {
            this.zza.zzd(e);
        }
    }
}
