package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
final class zzccy extends zzark {
    public static final zzccy zzb = new zzccy();

    public final zzaro zza(String str, byte[] bArr, String str2) {
        if ("moov".equals(str)) {
            return new zzarq();
        }
        return "mvhd".equals(str) ? new zzarr() : new zzars(str);
    }
}
