package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import java.util.Map;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes9.dex */
final class zzdgn implements zzcqy {
    private final Map zza;
    private final Map zzb;
    private final Map zzc;
    private final zzhgn zzd;
    private final zzdix zze;

    public zzdgn(Map map, Map map2, Map map3, zzhgn zzhgnVar, zzdix zzdixVar) {
        this.zza = map;
        this.zzb = map2;
        this.zzc = map3;
        this.zzd = zzhgnVar;
        this.zze = zzdixVar;
    }

    @Nullable
    public final zzede zza(int i, String str) {
        zzede zzedeVarZza;
        zzede zzedeVar = (zzede) this.zza.get(str);
        if (zzedeVar != null) {
            return zzedeVar;
        }
        if (i != 1) {
            if (i != 4) {
                return null;
            }
            zzefn zzefnVar = (zzefn) this.zzc.get(str);
            if (zzefnVar != null) {
                return new zzedf(zzefnVar, new zzcra());
            }
            zzedeVarZza = (zzede) this.zzb.get(str);
            if (zzedeVarZza == null) {
                return null;
            }
        } else if (this.zze.zze() == null || (zzedeVarZza = ((zzcqy) this.zzd.zzb()).zza(i, str)) == null) {
            return null;
        }
        return new zzedf(zzedeVarZza, new zzcrb());
    }
}
