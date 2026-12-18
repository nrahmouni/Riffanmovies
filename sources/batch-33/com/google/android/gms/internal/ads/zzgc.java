package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Map;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public abstract class zzgc implements zzgj {
    private final boolean zza;
    private final ArrayList zzb = new ArrayList(1);
    private int zzc;

    @Nullable
    private zzgo zzd;

    public final void zzi(zzgo zzgoVar) {
        for (int i = 0; i < this.zzc; i++) {
            ((zzhj) this.zzb.get(i)).zzc(this, zzgoVar, this.zza);
        }
    }

    public final void zzg(int i) {
        zzgo zzgoVar = this.zzd;
        String str = zzex.zza;
        for (int i2 = 0; i2 < this.zzc; i2++) {
            ((zzhj) this.zzb.get(i2)).zza(this, zzgoVar, this.zza, i);
        }
    }

    public final void zzh() {
        zzgo zzgoVar = this.zzd;
        String str = zzex.zza;
        for (int i = 0; i < this.zzc; i++) {
            ((zzhj) this.zzb.get(i)).zzb(this, zzgoVar, this.zza);
        }
        this.zzd = null;
    }

    public final void zzj(zzgo zzgoVar) {
        this.zzd = zzgoVar;
        for (int i = 0; i < this.zzc; i++) {
            ((zzhj) this.zzb.get(i)).zzd(this, zzgoVar, this.zza);
        }
    }

    public zzgc(boolean z) {
        this.zza = z;
    }

    @Override // com.google.android.gms.internal.ads.zzgj
    public /* synthetic */ Map zze() {
        return Collections.emptyMap();
    }

    @Override // com.google.android.gms.internal.ads.zzgj
    public final void zzf(zzhj zzhjVar) {
        zzhjVar.getClass();
        ArrayList arrayList = this.zzb;
        if (!arrayList.contains(zzhjVar)) {
            arrayList.add(zzhjVar);
            this.zzc++;
        }
    }
}
