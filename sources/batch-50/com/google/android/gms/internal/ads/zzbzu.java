package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.Bundle;
import android.os.Parcelable;
import androidx.annotation.VisibleForTesting;
import com.google.android.gms.common.util.Clock;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final class zzbzu implements zzazu {

    @VisibleForTesting
    public final zzbzr zza;
    private final com.google.android.gms.ads.internal.util.zzg zze;
    private final Object zzd = new Object();

    @VisibleForTesting
    public final HashSet zzb = new HashSet();

    @VisibleForTesting
    public final HashSet zzc = new HashSet();
    private boolean zzg = false;
    private final zzbzs zzf = new zzbzs();

    public final String zzd() {
        return this.zzf.zzb();
    }

    public final boolean zzm() {
        return this.zzg;
    }

    public final int zzb() {
        int iZza;
        synchronized (this.zzd) {
            iZza = this.zza.zza();
        }
        return iZza;
    }

    public final zzbzj zzc(Clock clock, String str) {
        return new zzbzj(clock, this, this.zzf.zza(), str);
    }

    public final void zze(zzbzj zzbzjVar) {
        synchronized (this.zzd) {
            this.zzb.add(zzbzjVar);
        }
    }

    public final void zzf() {
        synchronized (this.zzd) {
            this.zza.zzc();
        }
    }

    public final void zzg() {
        synchronized (this.zzd) {
            this.zza.zzd();
        }
    }

    public final void zzh() {
        synchronized (this.zzd) {
            this.zza.zze();
        }
    }

    public final void zzi() {
        synchronized (this.zzd) {
            this.zza.zzf();
        }
    }

    public final void zzj(com.google.android.gms.ads.internal.client.zzm zzmVar, long j) {
        synchronized (this.zzd) {
            this.zza.zzg(zzmVar, j);
        }
    }

    public final void zzk() {
        synchronized (this.zzd) {
            this.zza.zzh();
        }
    }

    public final void zzl(HashSet hashSet) {
        synchronized (this.zzd) {
            this.zzb.addAll(hashSet);
        }
    }

    public final Bundle zzn(Context context, zzfdv zzfdvVar) {
        HashSet hashSet = new HashSet();
        synchronized (this.zzd) {
            HashSet hashSet2 = this.zzb;
            hashSet.addAll(hashSet2);
            hashSet2.clear();
        }
        Bundle bundle = new Bundle();
        bundle.putBundle("app", this.zza.zzb(context, this.zzf.zzb()));
        Bundle bundle2 = new Bundle();
        Iterator it = this.zzc.iterator();
        if (it.hasNext()) {
            throw null;
        }
        bundle.putBundle("slots", bundle2);
        ArrayList<? extends Parcelable> arrayList = new ArrayList<>();
        Iterator it2 = hashSet.iterator();
        while (it2.hasNext()) {
            arrayList.add(((zzbzj) it2.next()).zza());
        }
        bundle.putParcelableArrayList("ads", arrayList);
        zzfdvVar.zzc(hashSet);
        return bundle;
    }

    public zzbzu(String str, com.google.android.gms.ads.internal.util.zzg zzgVar) {
        this.zza = new zzbzr(str, zzgVar);
        this.zze = zzgVar;
    }

    public final void zza(boolean z) {
        long jCurrentTimeMillis = com.google.android.gms.ads.internal.zzv.zzD().currentTimeMillis();
        if (z) {
            com.google.android.gms.ads.internal.util.zzg zzgVar = this.zze;
            if (jCurrentTimeMillis - zzgVar.zzd() > ((Long) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbdc.zzbf)).longValue()) {
                this.zza.zzd = -1;
            } else {
                this.zza.zzd = zzgVar.zzc();
            }
            this.zzg = true;
            return;
        }
        com.google.android.gms.ads.internal.util.zzg zzgVar2 = this.zze;
        zzgVar2.zzr(jCurrentTimeMillis);
        zzgVar2.zzG(this.zza.zzd);
    }
}
