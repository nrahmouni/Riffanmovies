package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class zzaei {
    public final List zza;
    public final int zzb;
    public final int zzc;
    public final int zzd;
    public final int zze;
    public final int zzf;
    public final int zzg;
    public final int zzh;
    public final int zzi;
    public final int zzj;
    public final int zzk;
    public final float zzl;
    public final int zzm;

    @Nullable
    public final String zzn;

    @Nullable
    public final zzfs zzo;

    private zzaei(List list, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9, int i10, int i11, int i12, float f, int i13, @Nullable String str, @Nullable zzfs zzfsVar) {
        this.zza = list;
        this.zzb = i;
        this.zzc = i2;
        this.zzd = i5;
        this.zze = i6;
        this.zzf = i7;
        this.zzg = i8;
        this.zzh = i9;
        this.zzi = i10;
        this.zzj = i11;
        this.zzk = i12;
        this.zzl = f;
        this.zzm = i13;
        this.zzn = str;
        this.zzo = zzfsVar;
    }

    public static zzaei zza(zzen zzenVar) throws zzaz {
        return zzc(zzenVar, false, null);
    }

    public static zzaei zzb(zzen zzenVar, zzfs zzfsVar) throws zzaz {
        return zzc(zzenVar, true, zzfsVar);
    }

    private static zzaei zzc(zzen zzenVar, boolean z, @Nullable zzfs zzfsVar) throws zzaz {
        ArrayIndexOutOfBoundsException e;
        boolean z2;
        int i;
        zzfo zzfoVar;
        int i2 = 4;
        boolean z3 = true;
        try {
            if (z) {
                zzenVar.zzM(4);
            } else {
                zzenVar.zzM(21);
            }
            int iZzm = zzenVar.zzm() & 3;
            int iZzm2 = zzenVar.zzm();
            int iZzc = zzenVar.zzc();
            int i3 = 0;
            int i4 = 0;
            for (int i5 = 0; i5 < iZzm2; i5++) {
                zzenVar.zzM(1);
                int iZzq = zzenVar.zzq();
                for (int i6 = 0; i6 < iZzq; i6++) {
                    int iZzq2 = zzenVar.zzq();
                    i4 += iZzq2 + 4;
                    zzenVar.zzM(iZzq2);
                }
            }
            zzenVar.zzL(iZzc);
            byte[] bArr = new byte[i4];
            zzfs zzfsVar2 = zzfsVar;
            int i7 = 0;
            float f = 1.0f;
            int i8 = -1;
            int i9 = -1;
            int i10 = -1;
            int i11 = -1;
            int i12 = -1;
            int i13 = -1;
            int i14 = -1;
            int i15 = -1;
            int i16 = -1;
            int i17 = -1;
            int i18 = -1;
            int i19 = -1;
            String strZzd = null;
            int i20 = 0;
            while (i20 < iZzm2) {
                try {
                    int iZzm3 = zzenVar.zzm() & 63;
                    int iZzq3 = zzenVar.zzq();
                    int i21 = i3;
                    zzfs zzfsVarZze = zzfsVar2;
                    while (i21 < iZzq3) {
                        int iZzq4 = zzenVar.zzq();
                        int i22 = iZzm2;
                        System.arraycopy(zzfv.zza, i3, bArr, i7, i2);
                        int i23 = i7 + 4;
                        System.arraycopy(zzenVar.zzN(), zzenVar.zzc(), bArr, i23, iZzq4);
                        int i24 = 32;
                        if (iZzm3 == 32) {
                            if (i21 == 0) {
                                zzfsVarZze = zzfv.zze(bArr, i23, i23 + iZzq4);
                                i21 = i3;
                                iZzq3 = iZzq3;
                                iZzm3 = iZzm3;
                            }
                            i7 = i23 + iZzq4;
                            zzenVar.zzM(iZzq4);
                            i21++;
                            iZzm2 = i22;
                            iZzq3 = iZzq3;
                            iZzm3 = iZzm3;
                            i2 = 4;
                        } else {
                            i24 = iZzm3;
                        }
                        if (i24 != 33) {
                            iZzq3 = iZzq3;
                            iZzm3 = iZzm3;
                            if (i24 == 39 && i21 == 0) {
                                int i25 = i23 + 2;
                                int i26 = (i23 + iZzq4) - 1;
                                while (true) {
                                    byte b = bArr[i26];
                                    if (b != 0) {
                                        if (b != 0 && i26 > i25) {
                                            zzfw zzfwVar = new zzfw(bArr, i25, i26 + 1);
                                            while (true) {
                                                if (zzfwVar.zzg(16)) {
                                                    int iZza = zzfwVar.zza(8);
                                                    int i27 = 0;
                                                    while (iZza == 255) {
                                                        i27 += 255;
                                                        iZza = zzfwVar.zza(8);
                                                    }
                                                    int i28 = i27 + iZza;
                                                    int iZza2 = zzfwVar.zza(8);
                                                    int i29 = 0;
                                                    while (iZza2 == 255) {
                                                        i29 += 255;
                                                        iZza2 = zzfwVar.zza(8);
                                                    }
                                                    int i30 = i29 + iZza2;
                                                    if (i30 != 0 && zzfwVar.zzg(i30)) {
                                                        if (i28 == 176) {
                                                            int iZzc2 = zzfwVar.zzc();
                                                            boolean zZzh = zzfwVar.zzh();
                                                            int iZzc3 = zZzh ? zzfwVar.zzc() : 0;
                                                            int iZzc4 = zzfwVar.zzc();
                                                            int i31 = 0;
                                                            int iZzc5 = -1;
                                                            int iZzc6 = -1;
                                                            int i32 = -1;
                                                            int iZza3 = -1;
                                                            int i33 = -1;
                                                            int iZza4 = -1;
                                                            while (true) {
                                                                if (i31 <= iZzc4) {
                                                                    iZzc5 = zzfwVar.zzc();
                                                                    iZzc6 = zzfwVar.zzc();
                                                                    i = i21;
                                                                    int iZza5 = zzfwVar.zza(6);
                                                                    if (iZza5 != 63) {
                                                                        iZza3 = zzfwVar.zza(iZza5 == 0 ? Math.max(0, iZzc2 - 30) : Math.max(0, (iZza5 + iZzc2) - 31));
                                                                        if (zZzh) {
                                                                            int iZza6 = zzfwVar.zza(6);
                                                                            if (iZza6 != 63) {
                                                                                iZza4 = zzfwVar.zza(iZza6 == 0 ? Math.max(0, iZzc3 - 30) : Math.max(0, (iZza6 + iZzc3) - 31));
                                                                                i33 = iZza6;
                                                                            }
                                                                        } else {
                                                                            zZzh = zZzh;
                                                                        }
                                                                        if (zzfwVar.zzh()) {
                                                                            zzfwVar.zzf(10);
                                                                        }
                                                                        i31++;
                                                                        i32 = iZza5;
                                                                        i21 = i;
                                                                        zZzh = zZzh;
                                                                        i8 = i8;
                                                                    }
                                                                    zzfoVar = null;
                                                                } else {
                                                                    i = i21;
                                                                    i8 = i8;
                                                                    zzfoVar = new zzfo(iZzc2, iZzc3, iZzc4 + 1, iZzc5, iZzc6, i32, iZza3, i33, iZza4);
                                                                }
                                                            }
                                                        }
                                                    }
                                                    i8 = i8;
                                                    zzfoVar = null;
                                                }
                                            }
                                        }
                                        if (zzfoVar == null && zzfsVarZze != null) {
                                            i3 = 0;
                                            if (zzfoVar.zza == ((zzfi) zzfsVarZze.zza.get(0)).zzb) {
                                                i21 = i;
                                                i8 = i8;
                                                i18 = 4;
                                            } else {
                                                i18 = 5;
                                                i21 = i;
                                                i8 = i8;
                                            }
                                        }
                                    } else if (i26 > i25) {
                                        i26--;
                                    }
                                    i = i21;
                                    i8 = i8;
                                    zzfoVar = null;
                                    if (zzfoVar == null) {
                                    }
                                }
                            } else {
                                i = i21;
                                i8 = i8;
                            }
                            i3 = 0;
                            i21 = i;
                            i8 = i8;
                        } else if (i21 == 0) {
                            zzfp zzfpVarZzd = zzfv.zzd(bArr, i23, i23 + iZzq4, zzfsVarZze);
                            int i34 = zzfpVarZzd.zza + 1;
                            int i35 = zzfpVarZzd.zze;
                            int i36 = zzfpVarZzd.zzf;
                            int i37 = zzfpVarZzd.zzg;
                            int i38 = zzfpVarZzd.zzh;
                            i13 = zzfpVarZzd.zzc + 8;
                            int i39 = zzfpVarZzd.zzd + 8;
                            int i40 = zzfpVarZzd.zzk;
                            int i41 = zzfpVarZzd.zzl;
                            int i42 = zzfpVarZzd.zzm;
                            float f2 = zzfpVarZzd.zzi;
                            int i43 = zzfpVarZzd.zzj;
                            zzfk zzfkVar = zzfpVarZzd.zzb;
                            if (zzfkVar != null) {
                                strZzd = zzdk.zzd(zzfkVar.zza, zzfkVar.zzb, zzfkVar.zzc, zzfkVar.zzd, zzfkVar.zze, zzfkVar.zzf);
                            }
                            i8 = i34;
                            i9 = i35;
                            i3 = 0;
                            i11 = i37;
                            i10 = i36;
                            i19 = i43;
                            f = f2;
                            i17 = i42;
                            i16 = i41;
                            i15 = i40;
                            i14 = i39;
                            i12 = i38;
                        } else {
                            iZzq3 = iZzq3;
                            iZzm3 = iZzm3;
                            i = i21;
                            i8 = i8;
                            i3 = 0;
                            i21 = i;
                            i8 = i8;
                        }
                        i7 = i23 + iZzq4;
                        zzenVar.zzM(iZzq4);
                        i21++;
                        iZzm2 = i22;
                        iZzq3 = iZzq3;
                        iZzm3 = iZzm3;
                        i2 = 4;
                    }
                    i20++;
                    zzfsVar2 = zzfsVarZze;
                    i2 = 4;
                    z3 = true;
                } catch (ArrayIndexOutOfBoundsException e2) {
                    e = e2;
                    z2 = true;
                    throw zzaz.zza("Error parsing".concat(z2 != z ? "HEVC config" : "L-HEVC config"), e);
                }
            }
            return new zzaei(i4 == 0 ? Collections.emptyList() : Collections.singletonList(bArr), iZzm + 1, i8, i9, i10, i11, i12, i13, i14, i15, i16, i17, i18, f, i19, strZzd, zzfsVar2);
        } catch (ArrayIndexOutOfBoundsException e3) {
            e = e3;
            z2 = z3;
        }
    }
}
