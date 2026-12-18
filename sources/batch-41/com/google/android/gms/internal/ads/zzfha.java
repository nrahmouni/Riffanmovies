package com.google.android.gms.internal.ads;

import android.content.Context;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final /* synthetic */ class zzfha {
    public static zzfhb zza(Context context, int i) {
        boolean zBooleanValue;
        if (zzfhp.zza()) {
            int i2 = i - 2;
            if (i2 != 20 && i2 != 21) {
                switch (i2) {
                    case 2:
                    case 3:
                    case 6:
                    case 7:
                    case 8:
                        zBooleanValue = ((Boolean) zzbev.zzc.zze()).booleanValue();
                        break;
                    case 4:
                    case 9:
                    case 10:
                    case 11:
                    case TYPE_BYTES_VALUE:
                    case TYPE_UINT32_VALUE:
                        zBooleanValue = ((Boolean) zzbev.zzd.zze()).booleanValue();
                        break;
                    case 5:
                        zBooleanValue = ((Boolean) zzbev.zzb.zze()).booleanValue();
                        break;
                }
            } else {
                zBooleanValue = ((Boolean) zzbev.zze.zze()).booleanValue();
            }
            if (zBooleanValue) {
                return new zzfhd(context, i);
            }
        }
        return new zzfii();
    }

    public static zzfhb zzb(Context context, int i, int i2, com.google.android.gms.ads.internal.client.zzm zzmVar) {
        zzfhb zzfhbVarZza = zza(context, i);
        if (zzfhbVarZza instanceof zzfhd) {
            zzfhbVarZza.zzi();
            zzfhbVarZza.zzn(i2);
            zzfhbVarZza.zzf(com.google.android.gms.ads.nonagon.signalgeneration.zzaa.zza(zzmVar.zzm));
            String str = zzmVar.zzp;
            if (zzfhl.zze(str)) {
                zzfhbVarZza.zze(str);
            }
        }
        return zzfhbVarZza;
    }
}
