package com.google.android.gms.internal.ads;

import java.io.IOException;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
final class zzaov {
    public final int zza;
    public final long zzb;

    private zzaov(int i, long j) {
        this.zza = i;
        this.zzb = j;
    }

    public static zzaov zza(zzadu zzaduVar, zzen zzenVar) throws IOException {
        zzaduVar.zzh(zzenVar.zzN(), 0, 8);
        zzenVar.zzL(0);
        return new zzaov(zzenVar.zzg(), zzenVar.zzs());
    }
}
