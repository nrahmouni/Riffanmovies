package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final class zzgwt {
    private final zzgws zza;

    private zzgwt(zzgws zzgwsVar) {
        this.zza = zzgwsVar;
    }

    public final int zza() {
        return this.zza.zza();
    }

    public static zzgwt zzb(byte[] bArr, zzgfb zzgfbVar) {
        return new zzgwt(zzgws.zzb(bArr));
    }

    public static zzgwt zzc(int i) {
        return new zzgwt(zzgws.zzb(zzgoo.zzb(i)));
    }

    public final byte[] zzd(zzgfb zzgfbVar) {
        return this.zza.zzd();
    }
}
