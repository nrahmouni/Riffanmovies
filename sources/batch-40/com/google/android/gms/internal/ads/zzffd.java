package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class zzffd {
    private final zzfew zza;
    private final o5.i zzb;
    private boolean zzc = false;
    private boolean zzd = false;

    public static /* synthetic */ o5.i zza(zzffd zzffdVar, zzfev zzfevVar, Exception exc) {
        synchronized (zzffdVar) {
            zzffdVar.zzd = true;
            throw exc;
        }
    }

    public static /* synthetic */ o5.i zzb(zzffd zzffdVar, zzfev zzfevVar, zzfeb zzfebVar, zzfew zzfewVar, zzfek zzfekVar) {
        o5.i iVarZzh;
        synchronized (zzffdVar) {
            zzffdVar.zzd = true;
            zzfevVar.zzb(zzfekVar);
            if (zzffdVar.zzc) {
                iVarZzh = zzgdb.zzh(new zzfeu(zzfekVar, zzfewVar));
            } else {
                zzfebVar.zzd(zzfewVar.zza(), zzfekVar);
                iVarZzh = zzgdb.zzh(null);
            }
        }
        return iVarZzh;
    }

    public final synchronized o5.i zzc(zzfew zzfewVar) {
        if (!this.zzd && !this.zzc) {
            zzfew zzfewVar2 = this.zza;
            if (zzfewVar2.zza() != null && zzfewVar.zza() != null && zzfewVar2.zza().equals(zzfewVar.zza())) {
                this.zzc = true;
                return this.zzb;
            }
        }
        return null;
    }

    public final synchronized void zzd(zzgcx zzgcxVar) {
        zzgci zzgciVar = new zzgci() { // from class: com.google.android.gms.internal.ads.zzffa
            @Override // com.google.android.gms.internal.ads.zzgci
            public final o5.i zza(Object obj) {
                return zzgdb.zzi();
            }
        };
        zzfew zzfewVar = this.zza;
        zzgdb.zzr(zzgdb.zzn(this.zzb, zzgciVar, zzfewVar.zzb()), zzgcxVar, zzfewVar.zzb());
    }

    public zzffd(final zzfeb zzfebVar, final zzfev zzfevVar, final zzfew zzfewVar) {
        this.zza = zzfewVar;
        this.zzb = zzgdb.zzf(zzgdb.zzn(zzfevVar.zza(zzfewVar), new zzgci() { // from class: com.google.android.gms.internal.ads.zzffb
            @Override // com.google.android.gms.internal.ads.zzgci
            public final o5.i zza(Object obj) {
                return zzffd.zzb(this.zza, zzfevVar, zzfebVar, zzfewVar, (zzfek) obj);
            }
        }, zzfewVar.zzb()), Exception.class, new zzgci() { // from class: com.google.android.gms.internal.ads.zzffc
            @Override // com.google.android.gms.internal.ads.zzgci
            public final o5.i zza(Object obj) {
                return zzffd.zza(this.zza, zzfevVar, (Exception) obj);
            }
        }, zzfewVar.zzb());
    }
}
