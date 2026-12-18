package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class zzfgi {
    public final /* synthetic */ zzfgk zza;
    private final Object zzb;

    @Nullable
    private final String zzc;
    private final o5.i zzd;
    private final List zze;
    private final o5.i zzf;

    private zzfgi(zzfgk zzfgkVar, Object obj, String str, o5.i iVar, List list, o5.i iVar2) {
        this.zza = zzfgkVar;
        this.zzb = obj;
        this.zzc = str;
        this.zzd = iVar;
        this.zze = list;
        this.zzf = iVar2;
    }

    public final zzfgi zzh(String str) {
        return new zzfgi(this.zza, this.zzb, str, this.zzd, this.zze, this.zzf);
    }

    public final zzffy zza() {
        Object obj = this.zzb;
        String strZzf = this.zzc;
        if (strZzf == null) {
            strZzf = this.zza.zzf(obj);
        }
        final zzffy zzffyVar = new zzffy(obj, strZzf, this.zzf);
        this.zza.zzd.zza(zzffyVar);
        o5.i iVar = this.zzd;
        Runnable runnable = new Runnable() { // from class: com.google.android.gms.internal.ads.zzfgg
            @Override // java.lang.Runnable
            public final void run() {
                this.zza.zza.zzd.zzc(zzffyVar);
            }
        };
        zzgdm zzgdmVar = zzcad.zzg;
        iVar.addListener(runnable, zzgdmVar);
        zzgdb.zzr(zzffyVar, new zzfgh(this, zzffyVar), zzgdmVar);
        return zzffyVar;
    }

    public final zzfgi zzb(Object obj) {
        return this.zza.zzb(obj, zza());
    }

    public final zzfgi zzc(Class cls, zzgci zzgciVar) {
        zzfgk zzfgkVar = this.zza;
        return new zzfgi(zzfgkVar, this.zzb, this.zzc, this.zzd, this.zze, zzgdb.zzf(this.zzf, cls, zzgciVar, zzfgkVar.zzb));
    }

    public final zzfgi zzd(final o5.i iVar) {
        return zzg(new zzgci() { // from class: com.google.android.gms.internal.ads.zzfgf
            public final o5.i zza(Object obj) {
                return iVar;
            }
        }, zzcad.zzg);
    }

    public final zzfgi zze(final zzffw zzffwVar) {
        return zzf(new zzgci() { // from class: com.google.android.gms.internal.ads.zzfge
            public final o5.i zza(Object obj) {
                return zzgdb.zzh(zzffwVar.zza(obj));
            }
        });
    }

    public final zzfgi zzf(zzgci zzgciVar) {
        return zzg(zzgciVar, this.zza.zzb);
    }

    public final zzfgi zzg(zzgci zzgciVar, Executor executor) {
        return new zzfgi(this.zza, this.zzb, this.zzc, this.zzd, this.zze, zzgdb.zzn(this.zzf, zzgciVar, executor));
    }

    public final zzfgi zzi(long j, TimeUnit timeUnit) {
        zzfgk zzfgkVar = this.zza;
        return new zzfgi(zzfgkVar, this.zzb, this.zzc, this.zzd, this.zze, zzgdb.zzo(this.zzf, j, timeUnit, zzfgkVar.zzc));
    }
}
