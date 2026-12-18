package com.google.android.gms.internal.ads;

import android.content.Context;
import android.text.TextUtils;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final class zzbyi implements zzazb {
    private final Context zza;
    private final Object zzb;
    private final String zzc;
    private boolean zzd;

    public final String zza() {
        return this.zzc;
    }

    public final void zzdr(zzaza zzazaVar) {
        zzb(zzazaVar.zzj);
    }

    public zzbyi(Context context, String str) {
        this.zza = context.getApplicationContext() != null ? context.getApplicationContext() : context;
        this.zzc = str;
        this.zzd = false;
        this.zzb = new Object();
    }

    public final void zzb(boolean z) {
        zzbym zzbymVarZzo = com.google.android.gms.ads.internal.zzv.zzo();
        Context context = this.zza;
        if (!zzbymVarZzo.zzp(context)) {
            return;
        }
        synchronized (this.zzb) {
            if (this.zzd == z) {
                return;
            }
            this.zzd = z;
            String str = this.zzc;
            if (TextUtils.isEmpty(str)) {
                return;
            }
            if (this.zzd) {
                com.google.android.gms.ads.internal.zzv.zzo().zzf(context, str);
            } else {
                com.google.android.gms.ads.internal.zzv.zzo().zzg(context, str);
            }
        }
    }
}
