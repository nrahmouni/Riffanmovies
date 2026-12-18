package com.google.android.gms.internal.ads;

import java.util.Comparator;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
final class zzfko implements Comparator {
    public final /* synthetic */ zzfkv zza;

    public zzfko(zzfkv zzfkvVar) {
        this.zza = zzfkvVar;
    }

    @Override // java.util.Comparator
    public final /* bridge */ /* synthetic */ int compare(Object obj, Object obj2) {
        zzfkm zzfkmVar = (zzfkm) obj;
        zzfkm zzfkmVar2 = (zzfkm) obj2;
        Object objZzc = zzfkmVar2.zzc();
        zzfkv zzfkvVar = this.zza;
        int iCompare = Double.compare(zzfkv.zzc(zzfkvVar, zzfkvVar.zza(objZzc)), zzfkv.zzc(zzfkvVar, zzfkvVar.zza(zzfkmVar.zzc())));
        return iCompare == 0 ? Long.compare(zzfkmVar.zzb(), zzfkmVar2.zzb()) : iCompare;
    }
}
