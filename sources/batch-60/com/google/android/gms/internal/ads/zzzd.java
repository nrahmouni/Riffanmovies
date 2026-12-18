package com.google.android.gms.internal.ads;

import androidx.annotation.CallSuper;
import androidx.annotation.Nullable;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public abstract class zzzd {

    @Nullable
    private zzzc zza;

    @Nullable
    private zzzl zzb;

    @Nullable
    public zzmc zze() {
        throw null;
    }

    @CallSuper
    public void zzj() {
        this.zza = null;
        this.zzb = null;
    }

    public void zzk(zze zzeVar) {
        throw null;
    }

    public boolean zzn() {
        throw null;
    }

    public abstract zzze zzo(zzmd[] zzmdVarArr, zzxk zzxkVar, zzvh zzvhVar, zzbl zzblVar) throws zzin;

    public abstract void zzp(@Nullable Object obj);

    public final zzzl zzq() {
        zzzl zzzlVar = this.zzb;
        zzdd.zzb(zzzlVar);
        return zzzlVar;
    }

    @CallSuper
    public final void zzr(zzzc zzzcVar, zzzl zzzlVar) {
        zzdd.zzf(this.zza == null);
        this.zza = zzzcVar;
        this.zzb = zzzlVar;
    }

    public final void zzs() {
        zzzc zzzcVar = this.zza;
        if (zzzcVar != null) {
            zzzcVar.zzl();
        }
    }
}
