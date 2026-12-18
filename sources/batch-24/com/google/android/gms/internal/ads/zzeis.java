package com.google.android.gms.internal.ads;

import android.content.Context;
import android.view.View;
import androidx.annotation.Nullable;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public final class zzeis implements zzede {
    private final Context zza;
    private final zzcps zzb;

    @Nullable
    private final zzbdx zzc;
    private final zzgdm zzd;
    private final zzfgs zze;

    public zzeis(Context context, zzcps zzcpsVar, zzfgs zzfgsVar, zzgdm zzgdmVar, @Nullable zzbdx zzbdxVar) {
        this.zza = context;
        this.zzb = zzcpsVar;
        this.zze = zzfgsVar;
        this.zzd = zzgdmVar;
        this.zzc = zzbdxVar;
    }

    @Override // com.google.android.gms.internal.ads.zzede
    public final o5.i zza(zzfcf zzfcfVar, zzfbt zzfbtVar) {
        zzeiq zzeiqVar = new zzeiq(this, new View(this.zza), null, new zzcqt() { // from class: com.google.android.gms.internal.ads.zzeio
            public final com.google.android.gms.ads.internal.client.zzed zza() {
                return null;
            }
        }, (zzfbu) zzfbtVar.zzu.get(0));
        zzcoo zzcooVarZza = this.zzb.zza(new zzcrl(zzfcfVar, zzfbtVar, null), zzeiqVar);
        zzeir zzeirVarZzm = zzcooVarZza.zzm();
        zzfby zzfbyVar = zzfbtVar.zzs;
        final zzbds zzbdsVar = new zzbds(zzeirVarZzm, zzfbyVar.zzb, zzfbyVar.zza);
        zzfgm zzfgmVar = zzfgm.zzt;
        return zzfgc.zzd(new zzffx() { // from class: com.google.android.gms.internal.ads.zzeip
            public final void zza() {
                this.zza.zzc.zze(zzbdsVar);
            }
        }, this.zzd, zzfgmVar, this.zze).zzb(zzfgm.zzu).zzd(zzgdb.zzh(zzcooVarZza.zza())).zza();
    }

    @Override // com.google.android.gms.internal.ads.zzede
    public final boolean zzb(zzfcf zzfcfVar, zzfbt zzfbtVar) {
        zzfby zzfbyVar;
        return (this.zzc == null || (zzfbyVar = zzfbtVar.zzs) == null || zzfbyVar.zza == null) ? false : true;
    }
}
