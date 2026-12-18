package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
final class zzakh extends zzakf {

    @Nullable
    private zzakg zza;
    private int zzb;
    private boolean zzc;

    @Nullable
    private zzafe zzd;

    @Nullable
    private zzafc zze;

    /* JADX WARN: Code duplicated, block: B:167:0x03c6 */
    /* JADX WARN: Code duplicated, block: B:169:0x03c8 */
    @Override // com.google.android.gms.internal.ads.zzakf
    public final boolean zzc(zzen zzenVar, long j, zzakc zzakcVar) throws IOException {
        zzakg zzakgVar;
        int i;
        int iZzb;
        int i2;
        int i3;
        if (this.zza != null) {
            zzakcVar.zza.getClass();
            return false;
        }
        zzafe zzafeVar = this.zzd;
        int i4 = 4;
        if (zzafeVar != null) {
            zzafc zzafcVar = this.zze;
            if (zzafcVar == null) {
                this.zze = zzaff.zzc(zzenVar, true, true);
            } else {
                byte[] bArr = new byte[zzenVar.zzd()];
                System.arraycopy(zzenVar.zzN(), 0, bArr, 0, zzenVar.zzd());
                int i5 = zzafeVar.zza;
                int i6 = 5;
                zzaff.zzd(5, zzenVar, false);
                int iZzm = zzenVar.zzm() + 1;
                zzafb zzafbVar = new zzafb(zzenVar.zzN());
                zzafbVar.zzc(zzenVar.zzc() * 8);
                int i7 = 0;
                while (true) {
                    int i8 = 2;
                    int i9 = 16;
                    if (i7 >= iZzm) {
                        zzafe zzafeVar2 = zzafeVar;
                        int i10 = 6;
                        int iZzb2 = zzafbVar.zzb(6) + 1;
                        for (int i11 = 0; i11 < iZzb2; i11++) {
                            if (zzafbVar.zzb(16) != 0) {
                                throw zzaz.zza("placeholder of time domain transforms not zeroed out", null);
                            }
                        }
                        int i12 = 1;
                        int iZzb3 = zzafbVar.zzb(6) + 1;
                        int i13 = 0;
                        while (true) {
                            int i14 = 3;
                            if (i13 >= iZzb3) {
                                int i15 = 1;
                                int iZzb4 = zzafbVar.zzb(i10) + 1;
                                int i16 = 0;
                                while (i16 < iZzb4) {
                                    if (zzafbVar.zzb(16) > 2) {
                                        throw zzaz.zza("residueType greater than 2 is not decodable", null);
                                    }
                                    zzafbVar.zzc(24);
                                    zzafbVar.zzc(24);
                                    zzafbVar.zzc(24);
                                    int iZzb5 = zzafbVar.zzb(i10) + i15;
                                    int i17 = 8;
                                    zzafbVar.zzc(8);
                                    int[] iArr = new int[iZzb5];
                                    for (int i18 = 0; i18 < iZzb5; i18++) {
                                        iArr[i18] = ((zzafbVar.zzd() ? zzafbVar.zzb(5) : 0) * 8) + zzafbVar.zzb(3);
                                    }
                                    int i19 = 0;
                                    while (i19 < iZzb5) {
                                        int i20 = 0;
                                        while (i20 < i17) {
                                            if ((iArr[i19] & (1 << i20)) != 0) {
                                                zzafbVar.zzc(i17);
                                            }
                                            i20++;
                                            i17 = 8;
                                        }
                                        i19++;
                                        i17 = 8;
                                    }
                                    i16++;
                                    i10 = 6;
                                    i15 = 1;
                                }
                                int iZzb6 = zzafbVar.zzb(i10) + 1;
                                for (int i21 = 0; i21 < iZzb6; i21++) {
                                    int iZzb7 = zzafbVar.zzb(16);
                                    if (iZzb7 != 0) {
                                        zzea.zzc("VorbisUtil", "mapping type other than 0 not supported: " + iZzb7);
                                    } else {
                                        if (zzafbVar.zzd()) {
                                            i = 1;
                                            iZzb = zzafbVar.zzb(4) + 1;
                                        } else {
                                            i = 1;
                                            iZzb = 1;
                                        }
                                        if (zzafbVar.zzd()) {
                                            int iZzb8 = zzafbVar.zzb(8) + i;
                                            for (int i22 = 0; i22 < iZzb8; i22++) {
                                                int i23 = i5 - 1;
                                                zzafbVar.zzc(zzaff.zza(i23));
                                                zzafbVar.zzc(zzaff.zza(i23));
                                            }
                                        }
                                        if (zzafbVar.zzb(2) != 0) {
                                            throw zzaz.zza("to reserved bits must be zero after mapping coupling steps", null);
                                        }
                                        if (iZzb > 1) {
                                            for (int i24 = 0; i24 < i5; i24++) {
                                                zzafbVar.zzc(4);
                                            }
                                        }
                                        for (int i25 = 0; i25 < iZzb; i25++) {
                                            zzafbVar.zzc(8);
                                            zzafbVar.zzc(8);
                                            zzafbVar.zzc(8);
                                        }
                                    }
                                }
                                int iZzb9 = zzafbVar.zzb(6) + 1;
                                zzafd[] zzafdVarArr = new zzafd[iZzb9];
                                for (int i26 = 0; i26 < iZzb9; i26++) {
                                    zzafdVarArr[i26] = new zzafd(zzafbVar.zzd(), zzafbVar.zzb(16), zzafbVar.zzb(16), zzafbVar.zzb(8));
                                }
                                if (!zzafbVar.zzd()) {
                                    throw zzaz.zza("framing bit after modes not set as expected", null);
                                }
                                zzakgVar = new zzakg(zzafeVar2, zzafcVar, bArr, zzafdVarArr, zzaff.zza(iZzb9 - 1));
                                break;
                            }
                            int iZzb10 = zzafbVar.zzb(i9);
                            if (iZzb10 == 0) {
                                i2 = iZzb3;
                                int i27 = 8;
                                zzafbVar.zzc(8);
                                zzafbVar.zzc(16);
                                zzafbVar.zzc(16);
                                zzafbVar.zzc(6);
                                zzafbVar.zzc(8);
                                int iZzb11 = zzafbVar.zzb(4) + 1;
                                int i28 = 0;
                                while (i28 < iZzb11) {
                                    zzafbVar.zzc(i27);
                                    i28++;
                                    i27 = 8;
                                }
                            } else {
                                if (iZzb10 != i12) {
                                    throw zzaz.zza("floor type greater than 1 not decodable: " + iZzb10, null);
                                }
                                int iZzb12 = zzafbVar.zzb(i6);
                                int[] iArr2 = new int[iZzb12];
                                int i29 = -1;
                                for (int i30 = 0; i30 < iZzb12; i30++) {
                                    int iZzb13 = zzafbVar.zzb(4);
                                    iArr2[i30] = iZzb13;
                                    if (iZzb13 > i29) {
                                        i29 = iZzb13;
                                    }
                                }
                                int i31 = i29 + 1;
                                int[] iArr3 = new int[i31];
                                int i32 = 0;
                                while (i32 < i31) {
                                    iArr3[i32] = zzafbVar.zzb(i14) + 1;
                                    int iZzb14 = zzafbVar.zzb(i8);
                                    if (iZzb14 > 0) {
                                        i3 = 8;
                                        zzafbVar.zzc(8);
                                    } else {
                                        i3 = 8;
                                    }
                                    int i33 = iZzb3;
                                    int i34 = 0;
                                    for (int i35 = 1; i34 < (i35 << iZzb14); i35 = 1) {
                                        zzafbVar.zzc(i3);
                                        i34++;
                                        i3 = 8;
                                    }
                                    i32++;
                                    iZzb3 = i33;
                                    i8 = 2;
                                    i14 = 3;
                                }
                                i2 = iZzb3;
                                zzafbVar.zzc(i8);
                                int iZzb15 = zzafbVar.zzb(4);
                                int i36 = 0;
                                int i37 = 0;
                                for (int i38 = 0; i38 < iZzb12; i38++) {
                                    i36 += iArr3[iArr2[i38]];
                                    while (i37 < i36) {
                                        zzafbVar.zzc(iZzb15);
                                        i37++;
                                    }
                                }
                            }
                            i13++;
                            iZzb3 = i2;
                            i10 = 6;
                            i9 = 16;
                            i8 = 2;
                            i12 = 1;
                            i6 = 5;
                        }
                    } else {
                        if (zzafbVar.zzb(24) != 5653314) {
                            throw zzaz.zza("expected code book to start with [0x56, 0x43, 0x42] at " + zzafbVar.zza(), null);
                        }
                        int iZzb16 = zzafbVar.zzb(16);
                        int iZzb17 = zzafbVar.zzb(24);
                        if (zzafbVar.zzd()) {
                            zzafbVar.zzc(5);
                            for (int iZzb18 = 0; iZzb18 < iZzb17; iZzb18 += zzafbVar.zzb(zzaff.zza(iZzb17 - iZzb18))) {
                            }
                        } else {
                            boolean zZzd = zzafbVar.zzd();
                            for (int i39 = 0; i39 < iZzb17; i39++) {
                                if (!zZzd) {
                                    zzafbVar.zzc(5);
                                } else if (zzafbVar.zzd()) {
                                    zzafbVar.zzc(5);
                                }
                            }
                        }
                        int iZzb19 = zzafbVar.zzb(i4);
                        if (iZzb19 > 2) {
                            throw zzaz.zza("lookup type greater than 2 not decodable: " + iZzb19, null);
                        }
                        if (iZzb19 != 1) {
                            if (iZzb19 != 2) {
                                zzafeVar = zzafeVar;
                            }
                            i7++;
                            zzafeVar = zzafeVar;
                            i4 = 4;
                        } else {
                            i8 = iZzb19;
                        }
                        zzafbVar.zzc(32);
                        zzafbVar.zzc(32);
                        int iZzb20 = zzafbVar.zzb(i4) + 1;
                        zzafbVar.zzc(1);
                        zzafbVar.zzc((int) ((i8 == 1 ? iZzb16 != 0 ? (long) Math.floor(Math.pow(iZzb17, 1.0d / ((double) iZzb16))) : 0L : ((long) iZzb16) * ((long) iZzb17)) * ((long) iZzb20)));
                        i7++;
                        zzafeVar = zzafeVar;
                        i4 = 4;
                    }
                }
            }
            this.zza = zzakgVar;
            if (zzakgVar == null) {
                return true;
            }
            ArrayList arrayList = new ArrayList();
            zzafe zzafeVar3 = zzakgVar.zza;
            arrayList.add(zzafeVar3.zzg);
            arrayList.add(zzakgVar.zzc);
            zzav zzavVarZzb = zzaff.zzb(zzfyf.zzm(zzakgVar.zzb.zza));
            zzx zzxVar = new zzx();
            zzxVar.zzG("audio/ogg");
            zzxVar.zzah("audio/vorbis");
            zzxVar.zzC(zzafeVar3.zzd);
            zzxVar.zzac(zzafeVar3.zzc);
            zzxVar.zzD(zzafeVar3.zza);
            zzxVar.zzai(zzafeVar3.zzb);
            zzxVar.zzT(arrayList);
            zzxVar.zzaa(zzavVarZzb);
            zzakcVar.zza = zzxVar.zzan();
            return true;
        }
        zzaff.zzd(1, zzenVar, false);
        int iZzj = zzenVar.zzj();
        int iZzm2 = zzenVar.zzm();
        int iZzj2 = zzenVar.zzj();
        int iZzi = zzenVar.zzi();
        int i40 = iZzi <= 0 ? -1 : iZzi;
        int iZzi2 = zzenVar.zzi();
        int i41 = iZzi2 <= 0 ? -1 : iZzi2;
        int iZzi3 = zzenVar.zzi();
        int i42 = iZzi3 <= 0 ? -1 : iZzi3;
        int iZzm3 = zzenVar.zzm();
        this.zzd = new zzafe(iZzj, iZzm2, iZzj2, i40, i41, i42, (int) Math.pow(2.0d, iZzm3 & 15), (int) Math.pow(2.0d, (iZzm3 & 240) >> 4), 1 == (zzenVar.zzm() & 1), Arrays.copyOf(zzenVar.zzN(), zzenVar.zzd()));
        zzakgVar = null;
        this.zza = zzakgVar;
        if (zzakgVar == null) {
            return true;
        }
        ArrayList arrayList2 = new ArrayList();
        zzafe zzafeVar4 = zzakgVar.zza;
        arrayList2.add(zzafeVar4.zzg);
        arrayList2.add(zzakgVar.zzc);
        zzav zzavVarZzb2 = zzaff.zzb(zzfyf.zzm(zzakgVar.zzb.zza));
        zzx zzxVar2 = new zzx();
        zzxVar2.zzG("audio/ogg");
        zzxVar2.zzah("audio/vorbis");
        zzxVar2.zzC(zzafeVar4.zzd);
        zzxVar2.zzac(zzafeVar4.zzc);
        zzxVar2.zzD(zzafeVar4.zza);
        zzxVar2.zzai(zzafeVar4.zzb);
        zzxVar2.zzT(arrayList2);
        zzxVar2.zzaa(zzavVarZzb2);
        zzakcVar.zza = zzxVar2.zzan();
        return true;
    }

    @Override // com.google.android.gms.internal.ads.zzakf
    public final long zza(zzen zzenVar) {
        int i;
        int i2 = 0;
        if ((zzenVar.zzN()[0] & 1) == 1) {
            return -1L;
        }
        byte b = zzenVar.zzN()[0];
        zzakg zzakgVar = this.zza;
        zzdd.zzb(zzakgVar);
        if (!zzakgVar.zzd[(b >> 1) & (255 >>> (8 - zzakgVar.zze))].zza) {
            i = zzakgVar.zza.zze;
        } else {
            i = zzakgVar.zza.zzf;
        }
        if (this.zzc) {
            i2 = (this.zzb + i) / 4;
        }
        if (zzenVar.zzb() < zzenVar.zzd() + 4) {
            byte[] bArrCopyOf = Arrays.copyOf(zzenVar.zzN(), zzenVar.zzd() + 4);
            zzenVar.zzJ(bArrCopyOf, bArrCopyOf.length);
        } else {
            zzenVar.zzK(zzenVar.zzd() + 4);
        }
        long j = i2;
        byte[] bArrZzN = zzenVar.zzN();
        bArrZzN[zzenVar.zzd() - 4] = (byte) (j & 255);
        bArrZzN[zzenVar.zzd() - 3] = (byte) ((j >>> 8) & 255);
        bArrZzN[zzenVar.zzd() - 2] = (byte) ((j >>> 16) & 255);
        bArrZzN[zzenVar.zzd() - 1] = (byte) ((j >>> 24) & 255);
        this.zzc = true;
        this.zzb = i;
        return j;
    }

    @Override // com.google.android.gms.internal.ads.zzakf
    public final void zzb(boolean z) {
        super.zzb(z);
        if (z) {
            this.zza = null;
            this.zzd = null;
            this.zze = null;
        }
        this.zzb = 0;
        this.zzc = false;
    }

    @Override // com.google.android.gms.internal.ads.zzakf
    public final void zzi(long j) {
        boolean z;
        super.zzi(j);
        int i = 0;
        if (j != 0) {
            z = true;
        } else {
            z = false;
        }
        this.zzc = z;
        zzafe zzafeVar = this.zzd;
        if (zzafeVar != null) {
            i = zzafeVar.zze;
        }
        this.zzb = i;
    }
}
