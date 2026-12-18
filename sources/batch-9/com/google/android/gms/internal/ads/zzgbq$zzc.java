package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
final class zzgbq$zzc extends zzgbq$zza {
    private zzgbq$zzc() {
        throw null;
    }

    public /* synthetic */ zzgbq$zzc(zzgbu zzgbuVar) {
        super(null);
    }

    @Override // com.google.android.gms.internal.ads.zzgbq$zza
    public final zzgbp.zzd zza(zzgbq zzgbqVar, zzgbp.zzd zzdVar) {
        zzgbp.zzd zzdVar2;
        synchronized (zzgbqVar) {
            zzdVar2 = zzgbqVar.listenersField;
            if (zzdVar2 != zzdVar) {
                zzgbqVar.listenersField = zzdVar;
            }
        }
        return zzdVar2;
    }

    @Override // com.google.android.gms.internal.ads.zzgbq$zza
    public final zzgbq$zze zzb(zzgbq zzgbqVar, zzgbq$zze zzgbq_zze) {
        zzgbq$zze zzgbq_zze2;
        synchronized (zzgbqVar) {
            zzgbq_zze2 = zzgbqVar.waitersField;
            if (zzgbq_zze2 != zzgbq_zze) {
                zzgbqVar.waitersField = zzgbq_zze;
            }
        }
        return zzgbq_zze2;
    }

    @Override // com.google.android.gms.internal.ads.zzgbq$zza
    public final void zzc(zzgbq$zze zzgbq_zze, zzgbq$zze zzgbq_zze2) {
        zzgbq_zze.next = zzgbq_zze2;
    }

    @Override // com.google.android.gms.internal.ads.zzgbq$zza
    public final void zzd(zzgbq$zze zzgbq_zze, Thread thread) {
        zzgbq_zze.thread = thread;
    }

    @Override // com.google.android.gms.internal.ads.zzgbq$zza
    public final boolean zze(zzgbq zzgbqVar, zzgbp.zzd zzdVar, zzgbp.zzd zzdVar2) {
        synchronized (zzgbqVar) {
            if (zzgbqVar.listenersField != zzdVar) {
                return false;
            }
            zzgbqVar.listenersField = zzdVar2;
            return true;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzgbq$zza
    public final boolean zzf(zzgbq zzgbqVar, Object obj, Object obj2) {
        synchronized (zzgbqVar) {
            if (zzgbqVar.valueField != obj) {
                return false;
            }
            zzgbqVar.valueField = obj2;
            return true;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzgbq$zza
    public final boolean zzg(zzgbq zzgbqVar, zzgbq$zze zzgbq_zze, zzgbq$zze zzgbq_zze2) {
        synchronized (zzgbqVar) {
            if (zzgbqVar.waitersField != zzgbq_zze) {
                return false;
            }
            zzgbqVar.waitersField = zzgbq_zze2;
            return true;
        }
    }
}
