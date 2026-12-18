package com.google.android.gms.internal.ads;

import android.content.Context;
import android.media.AudioFormat;
import android.os.Build;
import androidx.annotation.Nullable;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final class zzqu {

    @Nullable
    private final Context zza;
    private Boolean zzb;

    public zzqu() {
        this(null);
    }

    public zzqu(@Nullable Context context) {
        this.zza = context == null ? null : context.getApplicationContext();
    }

    public final zzps zza(zzz zzzVar, zze zzeVar) {
        int i;
        boolean zBooleanValue;
        boolean z;
        zzzVar.getClass();
        zzeVar.getClass();
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 29 && (i = zzzVar.zzH) != -1) {
            Context context = this.zza;
            Boolean bool = this.zzb;
            boolean z2 = false;
            if (bool != null) {
                zBooleanValue = bool.booleanValue();
            } else {
                if (context != null) {
                    String parameters = zzcj.zzc(context).getParameters("offloadVariableRateSupported");
                    if (parameters != null && parameters.equals("offloadVariableRateSupported=1")) {
                        z = true;
                    } else {
                        z = false;
                    }
                    this.zzb = Boolean.valueOf(z);
                } else {
                    this.zzb = Boolean.FALSE;
                }
                zBooleanValue = this.zzb.booleanValue();
            }
            String str = zzzVar.zzo;
            str.getClass();
            int iZza = zzay.zza(str, zzzVar.zzk);
            if (iZza != 0 && i2 >= zzex.zzh(iZza)) {
                int iZzi = zzex.zzi(zzzVar.zzG);
                if (iZzi != 0) {
                    try {
                        AudioFormat audioFormatZzx = zzex.zzx(i, iZzi, iZza);
                        if (i2 >= 31) {
                            int iA = k.a(audioFormatZzx, zzeVar.zza().zza);
                            if (iA == 0) {
                                return zzps.zza;
                            }
                            zzpq zzpqVar = new zzpq();
                            if (i2 > 32 && iA == 2) {
                                z2 = true;
                            }
                            zzpqVar.zza(true);
                            zzpqVar.zzb(z2);
                            zzpqVar.zzc(zBooleanValue);
                            return zzpqVar.zzd();
                        }
                        if (!l.a(audioFormatZzx, zzeVar.zza().zza)) {
                            return zzps.zza;
                        }
                        zzpq zzpqVar2 = new zzpq();
                        zzpqVar2.zza(true);
                        zzpqVar2.zzc(zBooleanValue);
                        return zzpqVar2.zzd();
                    } catch (IllegalArgumentException unused) {
                        return zzps.zza;
                    }
                }
                return zzps.zza;
            }
            return zzps.zza;
        }
        return zzps.zza;
    }
}
