package com.google.android.gms.internal.ads;

import java.util.AbstractMap;
import java.util.Objects;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
final class zzfzs extends zzfyf {
    public final /* synthetic */ zzfzt zza;

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.zza.zzc;
    }

    @Override // com.google.android.gms.internal.ads.zzfya
    public final boolean zzf() {
        return true;
    }

    public zzfzs(zzfzt zzfztVar) {
        this.zza = zzfztVar;
    }

    @Override // java.util.List
    public final /* bridge */ /* synthetic */ Object get(int i) {
        zzfzt zzfztVar = this.zza;
        zzfve.zza(i, zzfztVar.zzc, "index");
        int i2 = i + i;
        Object obj = zzfztVar.zzb[i2];
        Objects.requireNonNull(obj);
        Object obj2 = zzfztVar.zzb[i2 + 1];
        Objects.requireNonNull(obj2);
        return new AbstractMap.SimpleImmutableEntry(obj, obj2);
    }
}
