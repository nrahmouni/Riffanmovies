package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class zzaon {
    public static int zza(byte[] bArr, int i, int i2) {
        while (i < i2 && bArr[i] != 71) {
            i++;
        }
        return i;
    }

    public static long zzb(zzen zzenVar, int i, int i2) {
        zzenVar.zzL(i);
        if (zzenVar.zza() >= 5) {
            int iZzg = zzenVar.zzg();
            if ((8388608 & iZzg) == 0 && ((iZzg >> 8) & 8191) == i2 && (iZzg & 32) != 0 && zzenVar.zzm() >= 7 && zzenVar.zza() >= 7 && (zzenVar.zzm() & 16) == 16) {
                byte[] bArr = new byte[6];
                zzenVar.zzH(bArr, 0, 6);
                long j = bArr[0];
                long j2 = bArr[1];
                long j3 = bArr[2];
                long j4 = bArr[3] & 255;
                return ((j & 255) << 25) | ((j2 & 255) << 17) | ((j3 & 255) << 9) | (j4 + j4) | ((((long) bArr[4]) & 255) >> 7);
            }
            return -9223372036854775807L;
        }
        return -9223372036854775807L;
    }
}
