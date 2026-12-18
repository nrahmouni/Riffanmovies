package com.google.android.gms.internal.ads;

import android.os.Handler;
import android.os.Looper;
import androidx.annotation.Nullable;
import java.util.ArrayList;
import java.util.HashSet;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public abstract class zzug implements zzvj {
    private final ArrayList zza = new ArrayList(1);
    private final HashSet zzb = new HashSet(1);
    private final zzvr zzc = new zzvr();
    private final zzsc zzd = new zzsc();

    @Nullable
    private Looper zze;

    @Nullable
    private zzbl zzf;

    @Nullable
    private zzph zzg;

    public /* synthetic */ zzbl zzM() {
        return null;
    }

    public final zzsc zzc(@Nullable zzvh zzvhVar) {
        return this.zzd.zza(0, zzvhVar);
    }

    public final zzsc zzd(int i, @Nullable zzvh zzvhVar) {
        return this.zzd.zza(0, zzvhVar);
    }

    public final zzvr zze(@Nullable zzvh zzvhVar) {
        return this.zzc.zza(0, zzvhVar);
    }

    public final zzvr zzf(int i, @Nullable zzvh zzvhVar) {
        return this.zzc.zza(0, zzvhVar);
    }

    public void zzj() {
    }

    public void zzl() {
    }

    public abstract void zzn(@Nullable zzhj zzhjVar);

    public abstract void zzq();

    public /* synthetic */ void zzt(zzap zzapVar) {
        throw null;
    }

    public /* synthetic */ boolean zzv() {
        return true;
    }

    public final zzph zzb() {
        zzph zzphVar = this.zzg;
        zzdd.zzb(zzphVar);
        return zzphVar;
    }

    public final void zzg(Handler handler, zzsd zzsdVar) {
        this.zzd.zzb(handler, zzsdVar);
    }

    public final void zzh(Handler handler, zzvs zzvsVar) {
        this.zzc.zzb(handler, zzvsVar);
    }

    public final void zzi(zzvi zzviVar) {
        HashSet hashSet = this.zzb;
        boolean z = !hashSet.isEmpty();
        hashSet.remove(zzviVar);
        if (z && hashSet.isEmpty()) {
            zzj();
        }
    }

    public final void zzk(zzvi zzviVar) {
        this.zze.getClass();
        HashSet hashSet = this.zzb;
        boolean zIsEmpty = hashSet.isEmpty();
        hashSet.add(zzviVar);
        if (zIsEmpty) {
            zzl();
        }
    }

    public final void zzo(zzbl zzblVar) {
        this.zzf = zzblVar;
        ArrayList arrayList = this.zza;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            ((zzvi) arrayList.get(i)).zza(this, zzblVar);
        }
    }

    public final void zzp(zzvi zzviVar) {
        ArrayList arrayList = this.zza;
        arrayList.remove(zzviVar);
        if (!arrayList.isEmpty()) {
            zzi(zzviVar);
            return;
        }
        this.zze = null;
        this.zzf = null;
        this.zzg = null;
        this.zzb.clear();
        zzq();
    }

    public final void zzr(zzsd zzsdVar) {
        this.zzd.zzc(zzsdVar);
    }

    public final void zzs(zzvs zzvsVar) {
        this.zzc.zzi(zzvsVar);
    }

    public final boolean zzu() {
        return !this.zzb.isEmpty();
    }

    public final void zzm(zzvi zzviVar, @Nullable zzhj zzhjVar, zzph zzphVar) {
        Looper looperMyLooper = Looper.myLooper();
        Looper looper = this.zze;
        boolean z = true;
        if (looper != null && looper != looperMyLooper) {
            z = false;
        }
        zzdd.zzd(z);
        this.zzg = zzphVar;
        zzbl zzblVar = this.zzf;
        this.zza.add(zzviVar);
        if (this.zze == null) {
            this.zze = looperMyLooper;
            this.zzb.add(zzviVar);
            zzn(zzhjVar);
        } else if (zzblVar != null) {
            zzk(zzviVar);
            zzviVar.zza(this, zzblVar);
        }
    }
}
