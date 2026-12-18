package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
final class zzafm implements zzafh {
    public final int zza;
    public final int zzb;
    public final int zzc;

    private zzafm(int i, int i2, int i3, int i4) {
        this.zza = i;
        this.zzb = i2;
        this.zzc = i3;
    }

    @Override // com.google.android.gms.internal.ads.zzafh
    public final int zza() {
        return 1751742049;
    }

    public static zzafm zzb(zzen zzenVar) {
        int iZzi = zzenVar.zzi();
        zzenVar.zzM(8);
        int iZzi2 = zzenVar.zzi();
        int iZzi3 = zzenVar.zzi();
        zzenVar.zzM(4);
        int iZzi4 = zzenVar.zzi();
        zzenVar.zzM(12);
        return new zzafm(iZzi, iZzi2, iZzi3, iZzi4);
    }
}
