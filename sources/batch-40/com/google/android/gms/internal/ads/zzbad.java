package com.google.android.gms.internal.ads;

import java.util.Comparator;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
final class zzbad implements Comparator {
    public zzbad(zzbaf zzbafVar) {
    }

    @Override // java.util.Comparator
    public final /* bridge */ /* synthetic */ int compare(Object obj, Object obj2) {
        zzbaj zzbajVar = (zzbaj) obj;
        zzbaj zzbajVar2 = (zzbaj) obj2;
        int i = zzbajVar.zzc - zzbajVar2.zzc;
        return i != 0 ? i : Long.compare(zzbajVar.zza, zzbajVar2.zza);
    }
}
