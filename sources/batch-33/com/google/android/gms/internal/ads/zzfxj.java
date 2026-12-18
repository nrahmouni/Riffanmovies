package com.google.android.gms.internal.ads;

import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
abstract class zzfxj implements Iterator {
    public int zzb;
    public int zzc;
    public int zzd = -1;
    public final /* synthetic */ zzfxo zze;

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.zzc >= 0;
    }

    public abstract Object zza(int i);

    public /* synthetic */ zzfxj(zzfxo zzfxoVar, zzfxn zzfxnVar) {
        this.zze = zzfxoVar;
        this.zzb = zzfxoVar.zzf;
        this.zzc = zzfxoVar.zze();
    }

    private final void zzb() {
        if (this.zze.zzf != this.zzb) {
            throw new ConcurrentModificationException();
        }
    }

    @Override // java.util.Iterator
    public final Object next() {
        zzb();
        if (hasNext()) {
            int i = this.zzc;
            this.zzd = i;
            Object objZza = zza(i);
            this.zzc = this.zze.zzf(this.zzc);
            return objZza;
        }
        throw new NoSuchElementException();
    }

    @Override // java.util.Iterator
    public final void remove() {
        boolean z;
        zzb();
        if (this.zzd >= 0) {
            z = true;
        } else {
            z = false;
        }
        zzfve.zzm(z, "no calls to next() since the last call to remove()");
        this.zzb += 32;
        int i = this.zzd;
        zzfxo zzfxoVar = this.zze;
        zzfxoVar.remove(zzfxo.zzg(zzfxoVar, i));
        this.zzc--;
        this.zzd = -1;
    }
}
