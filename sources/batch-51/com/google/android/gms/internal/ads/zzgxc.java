package com.google.android.gms.internal.ads;

import java.io.IOException;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads-api@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
final class zzgxc {
    public static final /* synthetic */ int zza = 0;
    private static volatile int zzb = 100;

    public static int zzl(Object obj, zzhaz zzhazVar, byte[] bArr, int i, int i2, int i3, zzgxb zzgxbVar) throws IOException {
        zzhaj zzhajVar = (zzhaj) zzhazVar;
        int i4 = zzgxbVar.zze + 1;
        zzgxbVar.zze = i4;
        zzo(i4);
        int iZzc = zzhajVar.zzc(obj, bArr, i, i2, i3, zzgxbVar);
        zzgxbVar.zze--;
        zzgxbVar.zzc = obj;
        return iZzc;
    }

    public static int zzb(byte[] bArr, int i) {
        int i2 = bArr[i] & 255;
        int i3 = bArr[i + 1] & 255;
        int i4 = bArr[i + 2] & 255;
        return ((bArr[i + 3] & 255) << 24) | (i3 << 8) | i2 | (i4 << 16);
    }

    public static int zzf(byte[] bArr, int i, zzgzh zzgzhVar, zzgxb zzgxbVar) throws IOException {
        zzgyw zzgywVar = (zzgyw) zzgzhVar;
        int iZzh = zzh(bArr, i, zzgxbVar);
        int i2 = zzgxbVar.zza + iZzh;
        while (iZzh < i2) {
            iZzh = zzh(bArr, iZzh, zzgxbVar);
            zzgywVar.zzi(zzgxbVar.zza);
        }
        if (iZzh == i2) {
            return iZzh;
        }
        throw new zzgzk("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
    }

    public static int zzg(int i, byte[] bArr, int i2, int i3, zzhbm zzhbmVar, zzgxb zzgxbVar) throws zzgzk {
        if ((i >>> 3) == 0) {
            throw new zzgzk("Protocol message contained an invalid tag (zero).");
        }
        int i4 = i & 7;
        if (i4 == 0) {
            int iZzk = zzk(bArr, i2, zzgxbVar);
            zzhbmVar.zzj(i, Long.valueOf(zzgxbVar.zzb));
            return iZzk;
        }
        if (i4 == 1) {
            zzhbmVar.zzj(i, Long.valueOf(zzn(bArr, i2)));
            return i2 + 8;
        }
        if (i4 == 2) {
            int iZzh = zzh(bArr, i2, zzgxbVar);
            int i5 = zzgxbVar.zza;
            if (i5 < 0) {
                throw new zzgzk("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
            }
            if (i5 > bArr.length - iZzh) {
                throw new zzgzk("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
            }
            if (i5 == 0) {
                zzhbmVar.zzj(i, zzgxn.zzb);
            } else {
                zzhbmVar.zzj(i, zzgxn.zzv(bArr, iZzh, i5));
            }
            return iZzh + i5;
        }
        if (i4 != 3) {
            if (i4 != 5) {
                throw new zzgzk("Protocol message contained an invalid tag (zero).");
            }
            zzhbmVar.zzj(i, Integer.valueOf(zzb(bArr, i2)));
            return i2 + 4;
        }
        int i6 = (i & (-8)) | 4;
        zzhbm zzhbmVarZzf = zzhbm.zzf();
        int i7 = zzgxbVar.zze + 1;
        zzgxbVar.zze = i7;
        zzo(i7);
        int i8 = 0;
        while (i2 < i3) {
            int iZzh2 = zzh(bArr, i2, zzgxbVar);
            i8 = zzgxbVar.zza;
            if (i8 == i6) {
                i2 = iZzh2;
                break;
            }
            i2 = zzg(i8, bArr, iZzh2, i3, zzhbmVarZzf, zzgxbVar);
        }
        zzgxbVar.zze--;
        if (i2 > i3 || i8 != i6) {
            throw new zzgzk("Failed to parse the message.");
        }
        zzhbmVar.zzj(i, zzhbmVarZzf);
        return i2;
    }

    public static int zzh(byte[] bArr, int i, zzgxb zzgxbVar) {
        int i2 = i + 1;
        byte b = bArr[i];
        if (b < 0) {
            return zzi(b, bArr, i2, zzgxbVar);
        }
        zzgxbVar.zza = b;
        return i2;
    }

    public static int zzi(int i, byte[] bArr, int i2, zzgxb zzgxbVar) {
        byte b = bArr[i2];
        int i3 = i2 + 1;
        int i4 = i & 127;
        if (b >= 0) {
            zzgxbVar.zza = i4 | (b << 7);
            return i3;
        }
        int i5 = i4 | ((b & 127) << 7);
        int i6 = i3 + 1;
        byte b2 = bArr[i3];
        if (b2 >= 0) {
            zzgxbVar.zza = i5 | (b2 << 14);
            return i6;
        }
        int i7 = i5 | ((b2 & 127) << 14);
        int i8 = i6 + 1;
        byte b3 = bArr[i6];
        if (b3 >= 0) {
            zzgxbVar.zza = i7 | (b3 << 21);
            return i8;
        }
        int i9 = i7 | ((b3 & 127) << 21);
        int i10 = i8 + 1;
        byte b4 = bArr[i8];
        if (b4 >= 0) {
            zzgxbVar.zza = i9 | (b4 << 28);
            return i10;
        }
        int i11 = i9 | ((b4 & 127) << 28);
        while (true) {
            int i12 = i10 + 1;
            if (bArr[i10] >= 0) {
                zzgxbVar.zza = i11;
                return i12;
            }
            i10 = i12;
        }
    }

    public static int zzj(int i, byte[] bArr, int i2, int i3, zzgzh zzgzhVar, zzgxb zzgxbVar) {
        zzgyw zzgywVar = (zzgyw) zzgzhVar;
        int iZzh = zzh(bArr, i2, zzgxbVar);
        zzgywVar.zzi(zzgxbVar.zza);
        while (iZzh < i3) {
            int iZzh2 = zzh(bArr, iZzh, zzgxbVar);
            if (i != zzgxbVar.zza) {
                break;
            }
            iZzh = zzh(bArr, iZzh2, zzgxbVar);
            zzgywVar.zzi(zzgxbVar.zza);
        }
        return iZzh;
    }

    public static int zzk(byte[] bArr, int i, zzgxb zzgxbVar) {
        long j = bArr[i];
        int i2 = i + 1;
        if (j >= 0) {
            zzgxbVar.zzb = j;
            return i2;
        }
        int i3 = i2 + 1;
        byte b = bArr[i2];
        long j2 = (j & 127) | (((long) (b & 127)) << 7);
        int i4 = 7;
        while (b < 0) {
            int i5 = i3 + 1;
            byte b2 = bArr[i3];
            i4 += 7;
            j2 |= ((long) (b2 & 127)) << i4;
            i3 = i5;
            b = b2;
        }
        zzgxbVar.zzb = j2;
        return i3;
    }

    public static int zzm(Object obj, zzhaz zzhazVar, byte[] bArr, int i, int i2, zzgxb zzgxbVar) throws IOException {
        int iZzi = i + 1;
        int i3 = bArr[i];
        if (i3 < 0) {
            iZzi = zzi(i3, bArr, iZzi, zzgxbVar);
            i3 = zzgxbVar.zza;
        }
        int i4 = iZzi;
        if (i3 < 0 || i3 > i2 - i4) {
            throw new zzgzk("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
        }
        int i5 = zzgxbVar.zze + 1;
        zzgxbVar.zze = i5;
        zzo(i5);
        int i6 = i3 + i4;
        zzhazVar.zzi(obj, bArr, i4, i6, zzgxbVar);
        zzgxbVar.zze--;
        zzgxbVar.zzc = obj;
        return i6;
    }

    public static long zzn(byte[] bArr, int i) {
        return (((long) bArr[i]) & 255) | ((((long) bArr[i + 1]) & 255) << 8) | ((((long) bArr[i + 2]) & 255) << 16) | ((((long) bArr[i + 3]) & 255) << 24) | ((((long) bArr[i + 4]) & 255) << 32) | ((((long) bArr[i + 5]) & 255) << 40) | ((((long) bArr[i + 6]) & 255) << 48) | ((((long) bArr[i + 7]) & 255) << 56);
    }

    private static void zzo(int i) throws zzgzk {
        if (i >= zzb) {
            throw new zzgzk("Protocol message had too many levels of nesting.  May be malicious.  Use setRecursionLimit() to increase the recursion depth limit.");
        }
    }

    public static int zza(byte[] bArr, int i, zzgxb zzgxbVar) throws zzgzk {
        int iZzh = zzh(bArr, i, zzgxbVar);
        int i2 = zzgxbVar.zza;
        if (i2 >= 0) {
            if (i2 <= bArr.length - iZzh) {
                if (i2 == 0) {
                    zzgxbVar.zzc = zzgxn.zzb;
                    return iZzh;
                }
                zzgxbVar.zzc = zzgxn.zzv(bArr, iZzh, i2);
                return iZzh + i2;
            }
            throw new zzgzk("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
        }
        throw new zzgzk("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
    }

    public static int zzc(zzhaz zzhazVar, byte[] bArr, int i, int i2, int i3, zzgxb zzgxbVar) throws IOException {
        Object objZze = zzhazVar.zze();
        int iZzl = zzl(objZze, zzhazVar, bArr, i, i2, i3, zzgxbVar);
        zzhazVar.zzf(objZze);
        zzgxbVar.zzc = objZze;
        return iZzl;
    }

    public static int zzd(zzhaz zzhazVar, byte[] bArr, int i, int i2, zzgxb zzgxbVar) throws IOException {
        Object objZze = zzhazVar.zze();
        int iZzm = zzm(objZze, zzhazVar, bArr, i, i2, zzgxbVar);
        zzhazVar.zzf(objZze);
        zzgxbVar.zzc = objZze;
        return iZzm;
    }

    public static int zze(zzhaz zzhazVar, int i, byte[] bArr, int i2, int i3, zzgzh zzgzhVar, zzgxb zzgxbVar) throws IOException {
        int iZzd = zzd(zzhazVar, bArr, i2, i3, zzgxbVar);
        zzgzhVar.add(zzgxbVar.zzc);
        while (iZzd < i3) {
            int iZzh = zzh(bArr, iZzd, zzgxbVar);
            if (i != zzgxbVar.zza) {
                break;
            }
            iZzd = zzd(zzhazVar, bArr, iZzh, i3, zzgxbVar);
            zzgzhVar.add(zzgxbVar.zzc);
        }
        return iZzd;
    }
}
