package com.google.android.gms.internal.ads;

import java.io.IOException;
import java.util.Arrays;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads-api@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final class zzhbm {
    private static final zzhbm zza = new zzhbm(0, new int[0], new Object[0], false);
    private int zzb;
    private int[] zzc;
    private Object[] zzd;
    private int zze;
    private boolean zzf;

    private zzhbm(int i, int[] iArr, Object[] objArr, boolean z) {
        this.zze = -1;
        this.zzb = i;
        this.zzc = iArr;
        this.zzd = objArr;
        this.zzf = z;
    }

    public static zzhbm zzc() {
        return zza;
    }

    public static zzhbm zzf() {
        return new zzhbm();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof zzhbm)) {
            return false;
        }
        zzhbm zzhbmVar = (zzhbm) obj;
        int i = this.zzb;
        if (i == zzhbmVar.zzb) {
            int[] iArr = this.zzc;
            int[] iArr2 = zzhbmVar.zzc;
            for (int i2 = 0; i2 < i; i2++) {
                if (iArr[i2] == iArr2[i2]) {
                }
            }
            Object[] objArr = this.zzd;
            Object[] objArr2 = zzhbmVar.zzd;
            int i3 = this.zzb;
            for (int i4 = 0; i4 < i3; i4++) {
                if (objArr[i4].equals(objArr2[i4])) {
                }
            }
            return true;
        }
        return false;
    }

    public final void zzh() {
        if (this.zzf) {
            this.zzf = false;
        }
    }

    public final void zzi(StringBuilder sb, int i) {
        for (int i2 = 0; i2 < this.zzb; i2++) {
            zzhai.zzb(sb, i, String.valueOf(this.zzc[i2] >>> 3), this.zzd[i2]);
        }
    }

    public final void zzk(zzhca zzhcaVar) throws IOException {
        for (int i = 0; i < this.zzb; i++) {
            zzhcaVar.zzw(this.zzc[i] >>> 3, this.zzd[i]);
        }
    }

    private zzhbm() {
        this(0, new int[8], new Object[8], true);
    }

    public static zzhbm zze(zzhbm zzhbmVar, zzhbm zzhbmVar2) {
        int i = zzhbmVar.zzb + zzhbmVar2.zzb;
        int[] iArrCopyOf = Arrays.copyOf(zzhbmVar.zzc, i);
        System.arraycopy(zzhbmVar2.zzc, 0, iArrCopyOf, zzhbmVar.zzb, zzhbmVar2.zzb);
        Object[] objArrCopyOf = Arrays.copyOf(zzhbmVar.zzd, i);
        System.arraycopy(zzhbmVar2.zzd, 0, objArrCopyOf, zzhbmVar.zzb, zzhbmVar2.zzb);
        return new zzhbm(i, iArrCopyOf, objArrCopyOf, true);
    }

    private final void zzn(int i) {
        int[] iArr = this.zzc;
        if (i > iArr.length) {
            int i2 = this.zzb;
            int i3 = i2 + (i2 / 2);
            if (i3 >= i) {
                i = i3;
            }
            if (i < 8) {
                i = 8;
            }
            this.zzc = Arrays.copyOf(iArr, i);
            this.zzd = Arrays.copyOf(this.zzd, i);
        }
    }

    public final int hashCode() {
        int i = this.zzb;
        int i2 = i + 527;
        int[] iArr = this.zzc;
        int iHashCode = 17;
        int i3 = 17;
        for (int i4 = 0; i4 < i; i4++) {
            i3 = (i3 * 31) + iArr[i4];
        }
        int i5 = ((i2 * 31) + i3) * 31;
        Object[] objArr = this.zzd;
        int i6 = this.zzb;
        for (int i7 = 0; i7 < i6; i7++) {
            iHashCode = (iHashCode * 31) + objArr[i7].hashCode();
        }
        return i5 + iHashCode;
    }

    public final int zza() {
        int iZzD;
        int iZzE;
        int iZzD2;
        int i = this.zze;
        if (i != -1) {
            return i;
        }
        int i2 = 0;
        for (int i3 = 0; i3 < this.zzb; i3++) {
            int i4 = this.zzc[i3];
            int i5 = i4 >>> 3;
            int i6 = i4 & 7;
            if (i6 != 0) {
                if (i6 == 1) {
                    ((Long) this.zzd[i3]).longValue();
                    iZzD2 = zzgya.zzD(i5 << 3) + 8;
                } else if (i6 == 2) {
                    int i7 = i5 << 3;
                    zzgxn zzgxnVar = (zzgxn) this.zzd[i3];
                    int iZzD3 = zzgya.zzD(i7);
                    int iZzd = zzgxnVar.zzd();
                    iZzD2 = iZzD3 + zzgya.zzD(iZzd) + iZzd;
                } else if (i6 == 3) {
                    int iZzD4 = zzgya.zzD(i5 << 3);
                    iZzD = iZzD4 + iZzD4;
                    iZzE = ((zzhbm) this.zzd[i3]).zza();
                } else {
                    if (i6 != 5) {
                        throw new IllegalStateException(new zzgzj("Protocol message tag had invalid wire type."));
                    }
                    ((Integer) this.zzd[i3]).intValue();
                    iZzD2 = zzgya.zzD(i5 << 3) + 4;
                }
                i2 += iZzD2;
            } else {
                int i8 = i5 << 3;
                long jLongValue = ((Long) this.zzd[i3]).longValue();
                iZzD = zzgya.zzD(i8);
                iZzE = zzgya.zzE(jLongValue);
            }
            iZzD2 = iZzD + iZzE;
            i2 += iZzD2;
        }
        this.zze = i2;
        return i2;
    }

    public final int zzb() {
        int i = this.zze;
        if (i != -1) {
            return i;
        }
        int iZzD = 0;
        for (int i2 = 0; i2 < this.zzb; i2++) {
            int i3 = this.zzc[i2] >>> 3;
            zzgxn zzgxnVar = (zzgxn) this.zzd[i2];
            int iZzD2 = zzgya.zzD(8);
            int iZzD3 = zzgya.zzD(16) + zzgya.zzD(i3);
            int iZzD4 = zzgya.zzD(24);
            int iZzd = zzgxnVar.zzd();
            iZzD += iZzD2 + iZzD2 + iZzD3 + iZzD4 + zzgya.zzD(iZzd) + iZzd;
        }
        this.zze = iZzD;
        return iZzD;
    }

    public final zzhbm zzd(zzhbm zzhbmVar) {
        if (zzhbmVar.equals(zza)) {
            return this;
        }
        zzg();
        int i = this.zzb + zzhbmVar.zzb;
        zzn(i);
        System.arraycopy(zzhbmVar.zzc, 0, this.zzc, this.zzb, zzhbmVar.zzb);
        System.arraycopy(zzhbmVar.zzd, 0, this.zzd, this.zzb, zzhbmVar.zzb);
        this.zzb = i;
        return this;
    }

    public final void zzg() {
        if (!this.zzf) {
            throw new UnsupportedOperationException();
        }
    }

    public final void zzl(zzhca zzhcaVar) throws IOException {
        if (this.zzb != 0) {
            for (int i = 0; i < this.zzb; i++) {
                int i2 = this.zzc[i];
                Object obj = this.zzd[i];
                int i3 = i2 & 7;
                int i4 = i2 >>> 3;
                if (i3 == 0) {
                    zzhcaVar.zzt(i4, ((Long) obj).longValue());
                } else if (i3 == 1) {
                    zzhcaVar.zzm(i4, ((Long) obj).longValue());
                } else if (i3 == 2) {
                    zzhcaVar.zzd(i4, (zzgxn) obj);
                } else if (i3 == 3) {
                    zzhcaVar.zzF(i4);
                    ((zzhbm) obj).zzl(zzhcaVar);
                    zzhcaVar.zzh(i4);
                } else {
                    if (i3 != 5) {
                        throw new RuntimeException(new zzgzj("Protocol message tag had invalid wire type."));
                    }
                    zzhcaVar.zzk(i4, ((Integer) obj).intValue());
                }
            }
        }
    }

    public final void zzj(int i, Object obj) {
        zzg();
        zzn(this.zzb + 1);
        int[] iArr = this.zzc;
        int i2 = this.zzb;
        iArr[i2] = i;
        this.zzd[i2] = obj;
        this.zzb = i2 + 1;
    }

    public final boolean zzm(int i, zzgxt zzgxtVar) throws IOException {
        int iZzl;
        zzg();
        int i2 = i & 7;
        if (i2 != 0) {
            if (i2 != 1) {
                if (i2 != 2) {
                    if (i2 != 3) {
                        if (i2 != 4) {
                            if (i2 == 5) {
                                zzj(i, Integer.valueOf(zzgxtVar.zzf()));
                                return true;
                            }
                            throw new zzgzj("Protocol message tag had invalid wire type.");
                        }
                        zzgxtVar.zzy(0);
                        return false;
                    }
                    zzhbm zzhbmVar = new zzhbm();
                    do {
                        iZzl = zzgxtVar.zzl();
                        if (iZzl == 0) {
                            break;
                        }
                    } while (zzhbmVar.zzm(iZzl, zzgxtVar));
                    zzgxtVar.zzy(4 | ((i >>> 3) << 3));
                    zzj(i, zzhbmVar);
                    return true;
                }
                zzj(i, zzgxtVar.zzv());
                return true;
            }
            zzj(i, Long.valueOf(zzgxtVar.zzn()));
            return true;
        }
        zzj(i, Long.valueOf(zzgxtVar.zzo()));
        return true;
    }
}
