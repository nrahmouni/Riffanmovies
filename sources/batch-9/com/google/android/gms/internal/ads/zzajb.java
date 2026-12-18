package com.google.android.gms.internal.ads;

import android.util.Pair;
import android.util.SparseArray;
import androidx.annotation.Nullable;
import com.google.ads.mediation.fyber.FyberMediationAdapter;
import com.google.android.gms.common.api.Api;
import java.io.IOException;
import java.math.RoundingMode;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import java.util.UUID;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class zzajb implements zzadt {
    private static final byte[] zza = {-94, 57, 79, 82, 90, -101, 79, 20, -94, 68, 108, 66, 124, 100, -115, -12};
    private static final zzz zzb;
    private long zzA;

    @Nullable
    private zzaja zzB;
    private int zzC;
    private int zzD;
    private int zzE;
    private boolean zzF;
    private boolean zzG;
    private zzadw zzH;
    private zzaez[] zzI;
    private zzaez[] zzJ;
    private boolean zzK;
    private final zzakp zzc;
    private final int zzd;
    private final List zze;
    private final SparseArray zzf;
    private final zzen zzg;
    private final zzen zzh;
    private final zzen zzi;
    private final byte[] zzj;
    private final zzen zzk;
    private final zzagq zzl;
    private final zzen zzm;
    private final ArrayDeque zzn;
    private final ArrayDeque zzo;
    private final zzfz zzp;
    private zzfyf zzq;
    private int zzr;
    private int zzs;
    private long zzt;
    private int zzu;

    @Nullable
    private zzen zzv;
    private long zzw;
    private int zzx;
    private long zzy;
    private long zzz;

    @Deprecated
    public zzajb() {
        this(zzakp.zza, 32, null, null, zzfyf.zzn(), null);
    }

    private final void zzj() {
        this.zzr = 0;
        this.zzu = 0;
    }

    /* JADX WARN: Code duplicated, block: B:134:0x0360 */
    /* JADX WARN: Code duplicated, block: B:137:0x0370 */
    /* JADX WARN: Code duplicated, block: B:138:0x0372 */
    /* JADX WARN: Code duplicated, block: B:139:0x037b */
    /* JADX WARN: Code duplicated, block: B:142:0x0384 */
    /* JADX WARN: Code duplicated, block: B:143:0x038d */
    /* JADX WARN: Code duplicated, block: B:146:0x0396 */
    /* JADX WARN: Code duplicated, block: B:147:0x039d */
    /* JADX WARN: Code duplicated, block: B:148:0x039f */
    /* JADX WARN: Code duplicated, block: B:149:0x03a1 */
    /* JADX WARN: Code duplicated, block: B:150:0x03a5 */
    /* JADX WARN: Code duplicated, block: B:151:0x03a6 */
    /* JADX WARN: Code duplicated, block: B:153:0x03aa */
    /* JADX WARN: Code duplicated, block: B:154:0x03b7 */
    /* JADX WARN: Code duplicated, block: B:157:0x03d3 */
    /* JADX WARN: Code duplicated, block: B:158:0x03dd */
    /* JADX WARN: Code duplicated, block: B:161:0x03e9 */
    /* JADX WARN: Code duplicated, block: B:162:0x03eb */
    /* JADX WARN: Code duplicated, block: B:163:0x03ed */
    /* JADX WARN: Code duplicated, block: B:164:0x03f0 */
    /* JADX WARN: Code duplicated, block: B:165:0x03f2 */
    private final void zzl(long j) throws zzaz {
        int i;
        byte[] bArr;
        int i2;
        byte[] bArr2;
        byte[] bArr3;
        int i3;
        boolean z;
        int i4;
        List list;
        int i5;
        int[] iArr;
        long[] jArr;
        boolean[] zArr;
        boolean z2;
        int i6;
        long j2;
        long j3;
        int iZzg;
        int iZzg2;
        int iZzg3;
        int iZzg4;
        long jZzu;
        boolean z3;
        long[] jArr2;
        final zzajb zzajbVar = this;
        while (true) {
            ArrayDeque arrayDeque = zzajbVar.zzn;
            if (arrayDeque.isEmpty() || ((zzfc) arrayDeque.peek()).zza != j) {
                break;
            }
            zzfc zzfcVar = (zzfc) arrayDeque.pop();
            int i7 = ((zzff) zzfcVar).zzd;
            int i8 = 12;
            int i9 = 8;
            if (i7 == 1836019574) {
                zzs zzsVarZzh = zzh(zzfcVar.zzb);
                zzfc zzfcVarZza = zzfcVar.zza(1836475768);
                zzfcVarZza.getClass();
                SparseArray sparseArray = new SparseArray();
                List list2 = zzfcVarZza.zzb;
                int size = list2.size();
                long jZzu2 = -9223372036854775807L;
                int i10 = 0;
                while (i10 < size) {
                    zzfd zzfdVar = (zzfd) list2.get(i10);
                    int i11 = ((zzff) zzfdVar).zzd;
                    if (i11 == 1953654136) {
                        zzen zzenVar = zzfdVar.zza;
                        zzenVar.zzL(i8);
                        Pair pairCreate = Pair.create(Integer.valueOf(zzenVar.zzg()), new zzaiw(zzenVar.zzg() - 1, zzenVar.zzg(), zzenVar.zzg(), zzenVar.zzg()));
                        sparseArray.put(((Integer) pairCreate.first).intValue(), (zzaiw) pairCreate.second);
                    } else if (i11 == 1835362404) {
                        zzen zzenVar2 = zzfdVar.zza;
                        zzenVar2.zzL(8);
                        jZzu2 = zzaiv.zza(zzenVar2.zzg()) == 0 ? zzenVar2.zzu() : zzenVar2.zzw();
                    }
                    i10++;
                    i8 = 12;
                }
                List listZzf = zzaiv.zzf(zzfcVar, new zzaeh(), jZzu2, zzsVarZzh, (zzajbVar.zzd & 16) != 0, false, new zzfut(zzajbVar) { // from class: com.google.android.gms.internal.ads.zzaix
                    public final Object apply(Object obj) {
                        return (zzajn) obj;
                    }
                });
                int size2 = listZzf.size();
                SparseArray sparseArray2 = zzajbVar.zzf;
                if (sparseArray2.size() == 0) {
                    String strZza = zzaje.zza(listZzf);
                    for (int i12 = 0; i12 < size2; i12++) {
                        zzajq zzajqVar = (zzajq) listZzf.get(i12);
                        zzajn zzajnVar = zzajqVar.zza;
                        zzaez zzaezVarZzw = zzajbVar.zzH.zzw(i12, zzajnVar.zzb);
                        long j4 = zzajnVar.zze;
                        zzaezVarZzw.zzl(j4);
                        int i13 = zzajnVar.zza;
                        sparseArray2.put(i13, new zzaja(zzaezVarZzw, zzajqVar, zzm(sparseArray, i13), strZza));
                        zzajbVar.zzz = Math.max(zzajbVar.zzz, j4);
                    }
                    zzajbVar.zzH.zzG();
                } else {
                    zzdd.zzf(sparseArray2.size() == size2);
                    for (int i14 = 0; i14 < size2; i14++) {
                        zzajq zzajqVar2 = (zzajq) listZzf.get(i14);
                        int i15 = zzajqVar2.zza.zza;
                        ((zzaja) sparseArray2.get(i15)).zzh(zzajqVar2, zzm(sparseArray, i15));
                    }
                }
            } else if (i7 == 1836019558) {
                SparseArray sparseArray3 = zzajbVar.zzf;
                int i16 = zzajbVar.zzd;
                byte[] bArr4 = zzajbVar.zzj;
                List list3 = zzfcVar.zzc;
                int size3 = list3.size();
                int i17 = 0;
                while (i17 < size3) {
                    zzfc zzfcVar2 = (zzfc) list3.get(i17);
                    if (((zzff) zzfcVar2).zzd == 1953653094) {
                        zzfd zzfdVarZzb = zzfcVar2.zzb(1952868452);
                        zzfdVarZzb.getClass();
                        zzen zzenVar3 = zzfdVarZzb.zza;
                        zzenVar3.zzL(i9);
                        int iZzg5 = zzenVar3.zzg() & 16777215;
                        int i18 = zzaiv.zza;
                        zzaja zzajaVar = (zzaja) sparseArray3.get(zzenVar3.zzg());
                        if (zzajaVar == null) {
                            zzajaVar = null;
                        } else {
                            if ((iZzg5 & 1) != 0) {
                                long jZzw = zzenVar3.zzw();
                                zzajp zzajpVar = zzajaVar.zzb;
                                zzajpVar.zzb = jZzw;
                                zzajpVar.zzc = jZzw;
                            }
                            zzaiw zzaiwVar = zzajaVar.zze;
                            zzajaVar.zzb.zza = new zzaiw((iZzg5 & 2) != 0 ? zzenVar3.zzg() - 1 : zzaiwVar.zza, (iZzg5 & 8) != 0 ? zzenVar3.zzg() : zzaiwVar.zzb, (iZzg5 & 16) != 0 ? zzenVar3.zzg() : zzaiwVar.zzc, (iZzg5 & 32) != 0 ? zzenVar3.zzg() : zzaiwVar.zzd);
                        }
                        if (zzajaVar == null) {
                            i = 8;
                        } else {
                            zzajp zzajpVar2 = zzajaVar.zzb;
                            long j5 = zzajpVar2.zzp;
                            boolean z4 = zzajpVar2.zzq;
                            zzajaVar.zzi();
                            zzajaVar.zzm = true;
                            zzfd zzfdVarZzb2 = zzfcVar2.zzb(1952867444);
                            if (zzfdVarZzb2 == null || (i16 & 2) != 0) {
                                zzajpVar2.zzp = j5;
                                zzajpVar2.zzq = z4;
                            } else {
                                zzen zzenVar4 = zzfdVarZzb2.zza;
                                zzenVar4.zzL(8);
                                zzajpVar2.zzp = zzaiv.zza(zzenVar4.zzg()) == 1 ? zzenVar4.zzw() : zzenVar4.zzu();
                                zzajpVar2.zzq = true;
                            }
                            List list4 = zzfcVar2.zzb;
                            int size4 = list4.size();
                            list3 = list3;
                            int i19 = 0;
                            int i20 = 0;
                            int i21 = 0;
                            while (true) {
                                i2 = 1953658222;
                                if (i19 >= size4) {
                                    break;
                                }
                                int i22 = size3;
                                zzfd zzfdVar2 = (zzfd) list4.get(i19);
                                if (((zzff) zzfdVar2).zzd == 1953658222) {
                                    zzen zzenVar5 = zzfdVar2.zza;
                                    zzenVar5.zzL(12);
                                    int iZzp = zzenVar5.zzp();
                                    if (iZzp > 0) {
                                        i21 += iZzp;
                                        i20++;
                                    }
                                }
                                i19++;
                                size3 = i22;
                            }
                            size3 = size3;
                            zzajaVar.zzh = 0;
                            zzajaVar.zzg = 0;
                            zzajaVar.zzf = 0;
                            zzajpVar2.zzd = i20;
                            zzajpVar2.zze = i21;
                            if (zzajpVar2.zzg.length < i20) {
                                zzajpVar2.zzf = new long[i20];
                                zzajpVar2.zzg = new int[i20];
                            }
                            if (zzajpVar2.zzh.length < i21) {
                                int i23 = (i21 * 125) / 100;
                                zzajpVar2.zzh = new int[i23];
                                zzajpVar2.zzi = new long[i23];
                                zzajpVar2.zzj = new boolean[i23];
                                zzajpVar2.zzl = new boolean[i23];
                            }
                            int i24 = 0;
                            int i25 = 0;
                            int i26 = 0;
                            while (true) {
                                long j6 = 0;
                                if (i24 >= size4) {
                                    break;
                                }
                                zzfd zzfdVar3 = (zzfd) list4.get(i24);
                                if (((zzff) zzfdVar3).zzd == i2) {
                                    int i27 = i25 + 1;
                                    zzen zzenVar6 = zzfdVar3.zza;
                                    zzenVar6.zzL(8);
                                    int iZzg6 = zzenVar6.zzg() & 16777215;
                                    zzajn zzajnVar2 = zzajaVar.zzd.zza;
                                    zzaiw zzaiwVar2 = zzajpVar2.zza;
                                    String str = zzex.zza;
                                    zzajpVar2.zzg[i25] = zzenVar6.zzp();
                                    long[] jArr3 = zzajpVar2.zzf;
                                    long j7 = zzajpVar2.zzb;
                                    jArr3[i25] = j7;
                                    if ((iZzg6 & 1) != 0) {
                                        jArr3[i25] = j7 + ((long) zzenVar6.zzg());
                                    }
                                    boolean z5 = (iZzg6 & 4) != 0;
                                    int i28 = zzaiwVar2.zzd;
                                    int iZzg7 = z5 ? zzenVar6.zzg() : i28;
                                    int i29 = iZzg6 & 256;
                                    int i30 = iZzg6 & 512;
                                    int i31 = iZzg6 & 1024;
                                    int i32 = iZzg6 & 2048;
                                    int i33 = iZzg7;
                                    long[] jArr4 = zzajnVar2.zzi;
                                    if (jArr4 != null) {
                                        list = list4;
                                        i4 = i24;
                                        if (jArr4.length == 1 && (jArr2 = zzajnVar2.zzj) != null) {
                                            long j8 = jArr4[0];
                                            if (j8 == 0) {
                                                i31 = i31;
                                                i5 = i32;
                                            } else {
                                                i31 = i31;
                                                i5 = i32;
                                                if (zzex.zzu(j8, 1000000L, zzajnVar2.zzd, RoundingMode.DOWN) + zzex.zzu(jArr2[0], 1000000L, zzajnVar2.zzc, RoundingMode.DOWN) >= zzajnVar2.zze) {
                                                }
                                            }
                                            j6 = jArr2[0];
                                        }
                                        iArr = zzajpVar2.zzh;
                                        jArr = zzajpVar2.zzi;
                                        zArr = zzajpVar2.zzj;
                                        if (zzajnVar2.zzb == 2 || (i16 & 1) == 0) {
                                            z2 = false;
                                        } else {
                                            z2 = true;
                                        }
                                        i6 = zzajpVar2.zzg[i25] + i26;
                                        j2 = zzajnVar2.zzc;
                                        j3 = zzajpVar2.zzp;
                                        while (i26 < i6) {
                                            if (i29 != 0) {
                                                iZzg = zzenVar6.zzg();
                                            } else {
                                                iZzg = zzaiwVar2.zzb;
                                            }
                                            zzg(iZzg);
                                            if (i30 != 0) {
                                                iZzg2 = zzenVar6.zzg();
                                            } else {
                                                iZzg2 = zzaiwVar2.zzc;
                                            }
                                            zzg(iZzg2);
                                            if (i31 != 0) {
                                                iZzg3 = zzenVar6.zzg();
                                            } else if (i26 != 0) {
                                                iZzg3 = i28;
                                            } else if (z5) {
                                                iZzg3 = i33;
                                                i26 = 0;
                                            } else {
                                                i26 = 0;
                                                iZzg3 = i28;
                                            }
                                            if (i5 != 0) {
                                                iZzg4 = zzenVar6.zzg();
                                            } else {
                                                iZzg4 = 0;
                                            }
                                            jZzu = zzex.zzu((((long) iZzg4) + j3) - j6, 1000000L, j2, RoundingMode.DOWN);
                                            jArr[i26] = jZzu;
                                            if (!zzajpVar2.zzq) {
                                                jArr[i26] = jZzu + zzajaVar.zzd.zzh;
                                            }
                                            iArr[i26] = iZzg2;
                                            if (((iZzg3 >> 16) & 1) != 0) {
                                                z3 = false;
                                            } else if (z2) {
                                                z3 = true;
                                            } else if (i26 == 0) {
                                                z3 = true;
                                                i26 = 0;
                                            } else {
                                                z3 = false;
                                            }
                                            zArr[i26] = z3;
                                            j3 += (long) iZzg;
                                            i26++;
                                            j2 = j2;
                                            i6 = i6;
                                            i29 = i29;
                                            z5 = z5;
                                            zzenVar6 = zzenVar6;
                                            zzaiwVar2 = zzaiwVar2;
                                        }
                                        zzajpVar2.zzp = j3;
                                        i25 = i27;
                                        i26 = i6;
                                    } else {
                                        i4 = i24;
                                        list = list4;
                                    }
                                    i5 = i32;
                                    iArr = zzajpVar2.zzh;
                                    jArr = zzajpVar2.zzi;
                                    zArr = zzajpVar2.zzj;
                                    if (zzajnVar2.zzb == 2) {
                                        z2 = false;
                                    } else {
                                        z2 = false;
                                    }
                                    i6 = zzajpVar2.zzg[i25] + i26;
                                    j2 = zzajnVar2.zzc;
                                    j3 = zzajpVar2.zzp;
                                    while (i26 < i6) {
                                        if (i29 != 0) {
                                            iZzg = zzenVar6.zzg();
                                        } else {
                                            iZzg = zzaiwVar2.zzb;
                                        }
                                        zzg(iZzg);
                                        if (i30 != 0) {
                                            iZzg2 = zzenVar6.zzg();
                                        } else {
                                            iZzg2 = zzaiwVar2.zzc;
                                        }
                                        zzg(iZzg2);
                                        if (i31 != 0) {
                                            iZzg3 = zzenVar6.zzg();
                                        } else if (i26 != 0) {
                                            iZzg3 = i28;
                                        } else if (z5) {
                                            iZzg3 = i33;
                                            i26 = 0;
                                        } else {
                                            i26 = 0;
                                            iZzg3 = i28;
                                        }
                                        if (i5 != 0) {
                                            iZzg4 = zzenVar6.zzg();
                                        } else {
                                            iZzg4 = 0;
                                        }
                                        jZzu = zzex.zzu((((long) iZzg4) + j3) - j6, 1000000L, j2, RoundingMode.DOWN);
                                        jArr[i26] = jZzu;
                                        if (!zzajpVar2.zzq) {
                                            jArr[i26] = jZzu + zzajaVar.zzd.zzh;
                                        }
                                        iArr[i26] = iZzg2;
                                        if (((iZzg3 >> 16) & 1) != 0) {
                                            z3 = false;
                                        } else if (z2) {
                                            z3 = true;
                                        } else if (i26 == 0) {
                                            z3 = true;
                                            i26 = 0;
                                        } else {
                                            z3 = false;
                                        }
                                        zArr[i26] = z3;
                                        j3 += (long) iZzg;
                                        i26++;
                                        j2 = j2;
                                        i6 = i6;
                                        i29 = i29;
                                        z5 = z5;
                                        zzenVar6 = zzenVar6;
                                        zzaiwVar2 = zzaiwVar2;
                                    }
                                    zzajpVar2.zzp = j3;
                                    i25 = i27;
                                    i26 = i6;
                                } else {
                                    i4 = i24;
                                    list = list4;
                                    i17 = i17;
                                    zzfcVar2 = zzfcVar2;
                                }
                                i24 = i4 + 1;
                                size4 = size4;
                                sparseArray3 = sparseArray3;
                                zzfcVar = zzfcVar;
                                bArr4 = bArr4;
                                i17 = i17;
                                zzfcVar2 = zzfcVar2;
                                list4 = list;
                                i16 = i16;
                                i2 = 1953658222;
                            }
                            sparseArray3 = sparseArray3;
                            i16 = i16;
                            zzfcVar = zzfcVar;
                            byte[] bArr5 = bArr4;
                            List list5 = list4;
                            i17 = i17;
                            zzfc zzfcVar3 = zzfcVar2;
                            zzajn zzajnVar3 = zzajaVar.zzd.zza;
                            zzaiw zzaiwVar3 = zzajpVar2.zza;
                            zzaiwVar3.getClass();
                            zzajo zzajoVarZzb = zzajnVar3.zzb(zzaiwVar3.zza);
                            zzfd zzfdVarZzb3 = zzfcVar3.zzb(1935763834);
                            if (zzfdVarZzb3 != null) {
                                zzajoVarZzb.getClass();
                                int i34 = zzajoVarZzb.zzd;
                                zzen zzenVar7 = zzfdVarZzb3.zza;
                                zzenVar7.zzL(8);
                                if ((zzenVar7.zzg() & 1) == 1) {
                                    zzenVar7.zzM(8);
                                }
                                int iZzm = zzenVar7.zzm();
                                int iZzp2 = zzenVar7.zzp();
                                int i35 = zzajpVar2.zze;
                                if (iZzp2 > i35) {
                                    throw zzaz.zza("Saiz sample count " + iZzp2 + " is greater than fragment sample count" + i35, null);
                                }
                                if (iZzm == 0) {
                                    boolean[] zArr2 = zzajpVar2.zzl;
                                    i3 = 0;
                                    for (int i36 = 0; i36 < iZzp2; i36++) {
                                        int iZzm2 = zzenVar7.zzm();
                                        i3 += iZzm2;
                                        zArr2[i36] = iZzm2 > i34;
                                    }
                                    z = false;
                                } else {
                                    boolean z6 = iZzm > i34;
                                    i3 = iZzm * iZzp2;
                                    z = false;
                                    Arrays.fill(zzajpVar2.zzl, 0, iZzp2, z6);
                                }
                                Arrays.fill(zzajpVar2.zzl, iZzp2, zzajpVar2.zze, z);
                                if (i3 > 0) {
                                    zzajpVar2.zza(i3);
                                }
                            }
                            zzfd zzfdVarZzb4 = zzfcVar3.zzb(1935763823);
                            if (zzfdVarZzb4 != null) {
                                zzen zzenVar8 = zzfdVarZzb4.zza;
                                zzenVar8.zzL(8);
                                int iZzg8 = zzenVar8.zzg();
                                if ((iZzg8 & 1) == 1) {
                                    zzenVar8.zzM(8);
                                }
                                int iZzp3 = zzenVar8.zzp();
                                if (iZzp3 != 1) {
                                    throw zzaz.zza("Unexpected saio entry count: " + iZzp3, null);
                                }
                                zzajpVar2.zzc += zzaiv.zza(iZzg8) == 0 ? zzenVar8.zzu() : zzenVar8.zzw();
                            }
                            zzfd zzfdVarZzb5 = zzfcVar3.zzb(1936027235);
                            if (zzfdVarZzb5 != null) {
                                zzk(zzfdVarZzb5.zza, 0, zzajpVar2);
                            }
                            String str2 = zzajoVarZzb != null ? zzajoVarZzb.zzb : null;
                            zzen zzenVar9 = null;
                            zzen zzenVar10 = null;
                            int i37 = 0;
                            while (i37 < list5.size()) {
                                List list6 = list5;
                                zzfd zzfdVar4 = (zzfd) list6.get(i37);
                                zzen zzenVar11 = zzfdVar4.zza;
                                int i38 = ((zzff) zzfdVar4).zzd;
                                if (i38 == 1935828848) {
                                    zzenVar11.zzL(12);
                                    if (zzenVar11.zzg() == 1936025959) {
                                        zzenVar9 = zzenVar11;
                                    }
                                } else if (i38 == 1936158820) {
                                    zzenVar11.zzL(12);
                                    if (zzenVar11.zzg() == 1936025959) {
                                        zzenVar10 = zzenVar11;
                                    }
                                }
                                i37++;
                                list5 = list6;
                            }
                            List list7 = list5;
                            if (zzenVar9 != null && zzenVar10 != null) {
                                zzenVar9.zzL(8);
                                int iZza = zzaiv.zza(zzenVar9.zzg());
                                zzenVar9.zzM(4);
                                if (iZza == 1) {
                                    zzenVar9.zzM(4);
                                }
                                if (zzenVar9.zzg() != 1) {
                                    throw zzaz.zzc("Entry count in sbgp != 1 (unsupported).");
                                }
                                zzenVar10.zzL(8);
                                int iZza2 = zzaiv.zza(zzenVar10.zzg());
                                zzenVar10.zzM(4);
                                if (iZza2 == 1) {
                                    if (zzenVar10.zzu() == 0) {
                                        throw zzaz.zzc("Variable length description in sgpd found (unsupported)");
                                    }
                                } else if (iZza2 >= 2) {
                                    zzenVar10.zzM(4);
                                }
                                if (zzenVar10.zzu() != 1) {
                                    throw zzaz.zzc("Entry count in sgpd != 1 (unsupported).");
                                }
                                zzenVar10.zzM(1);
                                int iZzm3 = zzenVar10.zzm();
                                int i39 = (iZzm3 & 240) >> 4;
                                int i40 = iZzm3 & 15;
                                if (zzenVar10.zzm() == 1) {
                                    int iZzm4 = zzenVar10.zzm();
                                    byte[] bArr6 = new byte[16];
                                    zzenVar10.zzH(bArr6, 0, 16);
                                    if (iZzm4 == 0) {
                                        int iZzm5 = zzenVar10.zzm();
                                        byte[] bArr7 = new byte[iZzm5];
                                        zzenVar10.zzH(bArr7, 0, iZzm5);
                                        bArr3 = bArr7;
                                    } else {
                                        bArr3 = null;
                                    }
                                    zzajpVar2.zzk = true;
                                    zzajpVar2.zzm = new zzajo(true, str2, iZzm4, bArr6, i39, i40, bArr3);
                                }
                            }
                            int size5 = list7.size();
                            int i41 = 0;
                            while (i41 < size5) {
                                zzfd zzfdVar5 = (zzfd) list7.get(i41);
                                if (((zzff) zzfdVar5).zzd == 1970628964) {
                                    zzen zzenVar12 = zzfdVar5.zza;
                                    zzenVar12.zzL(8);
                                    bArr2 = bArr5;
                                    zzenVar12.zzH(bArr2, 0, 16);
                                    if (Arrays.equals(bArr2, zza)) {
                                        zzk(zzenVar12, 16, zzajpVar2);
                                    }
                                } else {
                                    bArr2 = bArr5;
                                }
                                i41++;
                                bArr5 = bArr2;
                            }
                            bArr = bArr5;
                            i = 8;
                        }
                        i17++;
                        i9 = i;
                        bArr4 = bArr;
                        list3 = list3;
                        size3 = size3;
                        sparseArray3 = sparseArray3;
                        zzfcVar = zzfcVar;
                        i16 = i16;
                    } else {
                        i = i9;
                    }
                    bArr = bArr4;
                    i17++;
                    i9 = i;
                    bArr4 = bArr;
                    list3 = list3;
                    size3 = size3;
                    sparseArray3 = sparseArray3;
                    zzfcVar = zzfcVar;
                    i16 = i16;
                }
                SparseArray sparseArray4 = sparseArray3;
                zzs zzsVarZzh2 = zzh(zzfcVar.zzb);
                if (zzsVarZzh2 != null) {
                    int size6 = sparseArray4.size();
                    for (int i42 = 0; i42 < size6; i42++) {
                        ((zzaja) sparseArray4.valueAt(i42)).zzj(zzsVarZzh2);
                    }
                }
                zzajbVar = this;
                if (zzajbVar.zzy != -9223372036854775807L) {
                    int size7 = sparseArray4.size();
                    for (int i43 = 0; i43 < size7; i43++) {
                        zzaja zzajaVar2 = (zzaja) sparseArray4.valueAt(i43);
                        long j9 = zzajbVar.zzy;
                        int i44 = zzajaVar2.zzf;
                        while (true) {
                            zzajp zzajpVar3 = zzajaVar2.zzb;
                            if (i44 >= zzajpVar3.zze || zzajpVar3.zzi[i44] > j9) {
                                break;
                            }
                            if (zzajpVar3.zzj[i44]) {
                                zzajaVar2.zzi = i44;
                            }
                            i44++;
                        }
                    }
                    zzajbVar.zzy = -9223372036854775807L;
                }
            } else if (!arrayDeque.isEmpty()) {
                ((zzfc) arrayDeque.peek()).zzc(zzfcVar);
            }
        }
        zzj();
    }

    /* JADX WARN: Code duplicated, block: B:105:0x0201 */
    /* JADX WARN: Code duplicated, block: B:109:0x0213 */
    /* JADX WARN: Code duplicated, block: B:117:0x0232 */
    /* JADX WARN: Code duplicated, block: B:119:0x023b */
    /* JADX WARN: Code duplicated, block: B:121:0x026a */
    /* JADX WARN: Code duplicated, block: B:123:0x0272 */
    /* JADX WARN: Code duplicated, block: B:124:0x0276 */
    /* JADX WARN: Code duplicated, block: B:126:0x027e */
    /* JADX WARN: Code duplicated, block: B:129:0x028e */
    /* JADX WARN: Code duplicated, block: B:130:0x0292 */
    /* JADX WARN: Code duplicated, block: B:135:0x02b1 */
    /* JADX WARN: Code duplicated, block: B:138:0x02bc */
    /* JADX WARN: Code duplicated, block: B:139:0x02c1 */
    /* JADX WARN: Code duplicated, block: B:143:0x02d8 */
    /* JADX WARN: Code duplicated, block: B:145:0x02eb */
    /* JADX WARN: Code duplicated, block: B:148:0x02f3 */
    /* JADX WARN: Code duplicated, block: B:151:0x030c */
    /* JADX WARN: Code duplicated, block: B:431:0x02a9 */
    /* JADX WARN: Code duplicated, block: B:432:0x0306 */
    /* JADX WARN: Code duplicated, block: B:437:0x022a */
    /* JADX WARN: Code duplicated, block: B:66:0x014b */
    /* JADX WARN: Code duplicated, block: B:68:0x0151 */
    /* JADX WARN: Code duplicated, block: B:69:0x015c */
    /* JADX WARN: Code duplicated, block: B:72:0x0172 */
    /* JADX WARN: Code duplicated, block: B:74:0x0176 */
    /* JADX WARN: Code duplicated, block: B:80:0x0182 */
    /* JADX WARN: Code duplicated, block: B:82:0x0193 */
    /* JADX WARN: Code duplicated, block: B:83:0x0195 */
    /* JADX WARN: Code duplicated, block: B:86:0x01a6 */
    public final int zzb(zzadu zzaduVar, zzaep zzaepVar) throws IOException {
        int i;
        zzaja zzajaVar;
        zzajn zzajnVar;
        zzaez zzaezVar;
        long jZze;
        int i2;
        zzen zzenVar;
        byte[] bArrZzN;
        int i3;
        int i4;
        int iZzf;
        int i5;
        zzfz zzfzVar;
        zzfz zzfzVar2;
        zzfz zzfzVar3;
        int iZzb;
        int i6;
        int iZzg;
        String str;
        int i7;
        char c;
        int iZza;
        zzajo zzajoVarZzf;
        zzaey zzaeyVar;
        ArrayDeque arrayDeque;
        int i8;
        zzaiz zzaizVar;
        int i9;
        long j;
        long j2;
        int i10;
        int i11;
        int i12;
        int iZzc;
        long jZzu;
        long jZzu2;
        String str2;
        String str3;
        long jZzu3;
        long j3;
        long jZzw;
        long jZzw2;
        while (true) {
            int i13 = this.zzr;
            i = 0;
            if (i13 == 0) {
                if (this.zzu == 0) {
                    zzen zzenVar2 = this.zzm;
                    if (!zzaduVar.zzn(zzenVar2.zzN(), 0, 8, true)) {
                        this.zzp.zzd();
                        return -1;
                    }
                    this.zzu = 8;
                    zzenVar2.zzL(0);
                    this.zzt = zzenVar2.zzu();
                    this.zzs = zzenVar2.zzg();
                }
                long j4 = this.zzt;
                if (j4 == 1) {
                    zzen zzenVar3 = this.zzm;
                    zzaduVar.zzi(zzenVar3.zzN(), 8, 8);
                    this.zzu += 8;
                    this.zzt = zzenVar3.zzw();
                } else if (j4 == 0) {
                    long jZzd = zzaduVar.zzd();
                    if (jZzd == -1) {
                        ArrayDeque arrayDeque2 = this.zzn;
                        jZzd = !arrayDeque2.isEmpty() ? ((zzfc) arrayDeque2.peek()).zza : -1L;
                    }
                    if (jZzd != -1) {
                        this.zzt = (jZzd - zzaduVar.zzf()) + ((long) this.zzu);
                    }
                }
                long j5 = this.zzt;
                long j6 = this.zzu;
                if (j5 < j6) {
                    throw zzaz.zzc("Atom size less than header length (unsupported).");
                }
                long jZzf = zzaduVar.zzf() - j6;
                int i14 = this.zzs;
                if ((i14 == 1836019558 || i14 == 1835295092) && !this.zzK) {
                    this.zzH.zzP(new zzaer(this.zzz, jZzf));
                    this.zzK = true;
                }
                if (this.zzs == 1836019558) {
                    SparseArray sparseArray = this.zzf;
                    int size = sparseArray.size();
                    for (int i15 = 0; i15 < size; i15++) {
                        zzajp zzajpVar = ((zzaja) sparseArray.valueAt(i15)).zzb;
                        zzajpVar.zzc = jZzf;
                        zzajpVar.zzb = jZzf;
                    }
                }
                int i16 = this.zzs;
                if (i16 == 1835295092) {
                    this.zzB = null;
                    this.zzw = jZzf + this.zzt;
                    this.zzr = 2;
                } else if (i16 == 1836019574 || i16 == 1953653099 || i16 == 1835297121 || i16 == 1835626086 || i16 == 1937007212 || i16 == 1836019558 || i16 == 1953653094 || i16 == 1836475768 || i16 == 1701082227) {
                    long jZzf2 = (zzaduVar.zzf() + this.zzt) - 8;
                    this.zzn.push(new zzfc(i16, jZzf2));
                    if (this.zzt == this.zzu) {
                        zzl(jZzf2);
                    } else {
                        zzj();
                    }
                } else if (i16 == 1751411826 || i16 == 1835296868 || i16 == 1836476516 || i16 == 1936286840 || i16 == 1937011556 || i16 == 1937011827 || i16 == 1668576371 || i16 == 1937011555 || i16 == 1937011578 || i16 == 1937013298 || i16 == 1937007471 || i16 == 1668232756 || i16 == 1937011571 || i16 == 1952867444 || i16 == 1952868452 || i16 == 1953196132 || i16 == 1953654136 || i16 == 1953658222 || i16 == 1886614376 || i16 == 1935763834 || i16 == 1935763823 || i16 == 1936027235 || i16 == 1970628964 || i16 == 1935828848 || i16 == 1936158820 || i16 == 1701606260 || i16 == 1835362404 || i16 == 1701671783) {
                    if (this.zzu != 8) {
                        throw zzaz.zzc("Leaf atom defines extended atom size (unsupported).");
                    }
                    if (this.zzt > 2147483647L) {
                        throw zzaz.zzc("Leaf atom with length > 2147483647 (unsupported).");
                    }
                    zzen zzenVar4 = new zzen((int) this.zzt);
                    System.arraycopy(this.zzm.zzN(), 0, zzenVar4.zzN(), 0, 8);
                    this.zzv = zzenVar4;
                    this.zzr = 1;
                } else {
                    if (this.zzt > 2147483647L) {
                        throw zzaz.zzc("Skipping atom with length > 2147483647 (unsupported).");
                    }
                    this.zzv = null;
                    this.zzr = 1;
                }
            } else if (i13 != 1) {
                long j7 = Long.MAX_VALUE;
                if (i13 != 2) {
                    zzajaVar = this.zzB;
                    if (zzajaVar != null) {
                        break;
                    }
                    SparseArray sparseArray2 = this.zzf;
                    int size2 = sparseArray2.size();
                    long j8 = Long.MAX_VALUE;
                    zzaja zzajaVar2 = null;
                    for (int i17 = 0; i17 < size2; i17++) {
                        zzaja zzajaVar3 = (zzaja) sparseArray2.valueAt(i17);
                        if ((zzajaVar3.zzm || zzajaVar3.zzf != zzajaVar3.zzd.zzb) && (!zzajaVar3.zzm || zzajaVar3.zzh != zzajaVar3.zzb.zzd)) {
                            long jZzd2 = zzajaVar3.zzd();
                            if (jZzd2 < j8) {
                                zzajaVar2 = zzajaVar3;
                                j8 = jZzd2;
                            }
                        }
                    }
                    if (zzajaVar2 != null) {
                        int iZzd = (int) (zzajaVar2.zzd() - zzaduVar.zzf());
                        if (iZzd < 0) {
                            zzea.zzf("FragmentedMp4Extractor", "Ignoring negative offset to sample data.");
                            iZzd = 0;
                        }
                        zzaduVar.zzk(iZzd);
                        this.zzB = zzajaVar2;
                        zzajaVar = zzajaVar2;
                        break;
                    }
                    int iZzf2 = (int) (this.zzw - zzaduVar.zzf());
                    if (iZzf2 < 0) {
                        throw zzaz.zza("Offset to end of mdat was negative.", null);
                    }
                    zzaduVar.zzk(iZzf2);
                    zzj();
                } else {
                    SparseArray sparseArray3 = this.zzf;
                    int size3 = sparseArray3.size();
                    zzaja zzajaVar4 = null;
                    for (int i18 = 0; i18 < size3; i18++) {
                        zzajp zzajpVar2 = ((zzaja) sparseArray3.valueAt(i18)).zzb;
                        if (zzajpVar2.zzo) {
                            long j9 = zzajpVar2.zzc;
                            if (j9 < j7) {
                                zzajaVar4 = (zzaja) sparseArray3.valueAt(i18);
                                j7 = j9;
                            }
                        }
                    }
                    if (zzajaVar4 == null) {
                        this.zzr = 3;
                    } else {
                        int iZzf3 = (int) (j7 - zzaduVar.zzf());
                        if (iZzf3 < 0) {
                            throw zzaz.zza("Offset to encryption data was negative.", null);
                        }
                        zzaduVar.zzk(iZzf3);
                        zzajp zzajpVar3 = zzajaVar4.zzb;
                        zzen zzenVar5 = zzajpVar3.zzn;
                        zzaduVar.zzi(zzenVar5.zzN(), 0, zzenVar5.zzd());
                        zzenVar5.zzL(0);
                        zzajpVar3.zzo = false;
                    }
                }
            } else {
                long j10 = this.zzt - ((long) this.zzu);
                zzen zzenVar6 = this.zzv;
                int i19 = (int) j10;
                if (zzenVar6 != null) {
                    zzaduVar.zzi(zzenVar6.zzN(), 8, i19);
                    zzfd zzfdVar = new zzfd(this.zzs, zzenVar6);
                    long jZzf3 = zzaduVar.zzf();
                    ArrayDeque arrayDeque3 = this.zzn;
                    if (arrayDeque3.isEmpty()) {
                        int i20 = ((zzff) zzfdVar).zzd;
                        if (i20 == 1936286840) {
                            zzen zzenVar7 = zzfdVar.zza;
                            zzenVar7.zzL(8);
                            int iZza2 = zzaiv.zza(zzenVar7.zzg());
                            zzenVar7.zzM(4);
                            long jZzu4 = zzenVar7.zzu();
                            if (iZza2 == 0) {
                                jZzw = zzenVar7.zzu();
                                jZzw2 = zzenVar7.zzu();
                            } else {
                                jZzw = zzenVar7.zzw();
                                jZzw2 = zzenVar7.zzw();
                            }
                            long j11 = jZzf3 + jZzw2;
                            long jZzu5 = zzex.zzu(jZzw, 1000000L, jZzu4, RoundingMode.DOWN);
                            zzenVar7.zzM(2);
                            int iZzq = zzenVar7.zzq();
                            int[] iArr = new int[iZzq];
                            long[] jArr = new long[iZzq];
                            long[] jArr2 = new long[iZzq];
                            long[] jArr3 = new long[iZzq];
                            long jZzu6 = jZzu5;
                            int i21 = 0;
                            while (i21 < iZzq) {
                                int iZzg2 = zzenVar7.zzg();
                                if ((iZzg2 & Integer.MIN_VALUE) != 0) {
                                    throw zzaz.zza("Unhandled indirect reference", null);
                                }
                                long jZzu7 = zzenVar7.zzu();
                                iArr[i21] = iZzg2 & Api.BaseClientBuilder.API_PRIORITY_OTHER;
                                jArr[i21] = j11;
                                jArr3[i21] = jZzu6;
                                long j12 = jZzw + jZzu7;
                                int i22 = i21;
                                int i23 = iZzq;
                                long[] jArr4 = jArr2;
                                long[] jArr5 = jArr3;
                                int[] iArr2 = iArr;
                                jZzu6 = zzex.zzu(j12, 1000000L, jZzu4, RoundingMode.DOWN);
                                jArr4[i22] = jZzu6 - jArr5[i22];
                                zzenVar7.zzM(4);
                                j11 += (long) iArr2[i22];
                                jArr2 = jArr4;
                                jArr3 = jArr5;
                                iArr = iArr2;
                                i21 = i22 + 1;
                                jZzw = j12;
                                jArr = jArr;
                                iZzq = i23;
                            }
                            Pair pairCreate = Pair.create(Long.valueOf(jZzu5), new zzadh(iArr, jArr, jArr2, jArr3));
                            this.zzA = ((Long) pairCreate.first).longValue();
                            this.zzH.zzP((zzaes) pairCreate.second);
                            this.zzK = true;
                        } else if (i20 == 1701671783) {
                            zzen zzenVar8 = zzfdVar.zza;
                            if (this.zzI.length != 0) {
                                zzenVar8.zzL(8);
                                int iZza3 = zzaiv.zza(zzenVar8.zzg());
                                if (iZza3 == 0) {
                                    String strZzy = zzenVar8.zzy((char) 0);
                                    strZzy.getClass();
                                    String strZzy2 = zzenVar8.zzy((char) 0);
                                    strZzy2.getClass();
                                    long jZzu8 = zzenVar8.zzu();
                                    jZzu = zzex.zzu(zzenVar8.zzu(), 1000000L, jZzu8, RoundingMode.DOWN);
                                    long j13 = this.zzA;
                                    long j14 = j13 != -9223372036854775807L ? j13 + jZzu : -9223372036854775807L;
                                    jZzu2 = zzex.zzu(zzenVar8.zzu(), 1000L, jZzu8, RoundingMode.DOWN);
                                    str2 = strZzy;
                                    str3 = strZzy2;
                                    jZzu3 = zzenVar8.zzu();
                                    j3 = j14;
                                } else if (iZza3 != 1) {
                                    zzea.zzf("FragmentedMp4Extractor", "Skipping unsupported emsg version: " + iZza3);
                                } else {
                                    long jZzu9 = zzenVar8.zzu();
                                    long jZzu10 = zzex.zzu(zzenVar8.zzw(), 1000000L, jZzu9, RoundingMode.DOWN);
                                    long jZzu11 = zzex.zzu(zzenVar8.zzu(), 1000L, jZzu9, RoundingMode.DOWN);
                                    long jZzu12 = zzenVar8.zzu();
                                    String strZzy3 = zzenVar8.zzy((char) 0);
                                    strZzy3.getClass();
                                    String strZzy4 = zzenVar8.zzy((char) 0);
                                    strZzy4.getClass();
                                    jZzu2 = jZzu11;
                                    jZzu3 = jZzu12;
                                    str2 = strZzy3;
                                    str3 = strZzy4;
                                    j3 = jZzu10;
                                    jZzu = -9223372036854775807L;
                                }
                                byte[] bArr = new byte[zzenVar8.zza()];
                                zzenVar8.zzH(bArr, 0, zzenVar8.zza());
                                zzen zzenVar9 = new zzen(this.zzl.zza(new zzagp(str2, str3, jZzu2, jZzu3, bArr)));
                                int iZza4 = zzenVar9.zza();
                                for (zzaez zzaezVar2 : this.zzI) {
                                    zzenVar9.zzL(0);
                                    zzaezVar2.zzr(zzenVar9, iZza4);
                                }
                                if (j3 == -9223372036854775807L) {
                                    this.zzo.addLast(new zzaiz(jZzu, true, iZza4));
                                    this.zzx += iZza4;
                                } else {
                                    ArrayDeque arrayDeque4 = this.zzo;
                                    if (arrayDeque4.isEmpty()) {
                                        for (zzaez zzaezVar3 : this.zzI) {
                                            zzaezVar3.zzt(j3, 1, iZza4, 0, null);
                                        }
                                    } else {
                                        arrayDeque4.addLast(new zzaiz(j3, false, iZza4));
                                        this.zzx += iZza4;
                                    }
                                }
                            }
                        }
                    } else {
                        ((zzfc) arrayDeque3.peek()).zzd(zzfdVar);
                    }
                } else {
                    zzaduVar.zzk(i19);
                }
                zzl(zzaduVar.zzf());
            }
        }
        String str4 = "video/avc";
        if (this.zzr == 3) {
            this.zzC = zzajaVar.zzb();
            String str5 = zzajaVar.zzd.zza.zzg.zzo;
            if (!Objects.equals(str5, "video/avc")) {
                Objects.equals(str5, "video/hevc");
            }
            this.zzF = true;
            if (zzajaVar.zzf < zzajaVar.zzi) {
                zzaduVar.zzk(this.zzC);
                zzajo zzajoVarZzf2 = zzajaVar.zzf();
                if (zzajoVarZzf2 != null) {
                    zzajp zzajpVar4 = zzajaVar.zzb;
                    zzen zzenVar10 = zzajpVar4.zzn;
                    int i24 = zzajoVarZzf2.zzd;
                    if (i24 != 0) {
                        zzenVar10.zzM(i24);
                    }
                    if (zzajpVar4.zzb(zzajaVar.zzf)) {
                        zzenVar10.zzM(zzenVar10.zzq() * 6);
                    }
                }
                if (!zzajaVar.zzl()) {
                    this.zzB = null;
                }
                i8 = 3;
            } else {
                if (zzajaVar.zzd.zza.zzh == 1) {
                    this.zzC -= 8;
                    zzaduVar.zzk(8);
                }
                if ("audio/ac4".equals(zzajaVar.zzd.zza.zzg.zzo)) {
                    this.zzD = zzajaVar.zzc(this.zzC, 7);
                    int i25 = this.zzC;
                    zzen zzenVar11 = this.zzk;
                    zzacx.zzc(i25, zzenVar11);
                    zzajaVar.zza.zzr(zzenVar11, 7);
                    iZzc = this.zzD + 7;
                    this.zzD = iZzc;
                } else {
                    iZzc = zzajaVar.zzc(this.zzC, 0);
                    this.zzD = iZzc;
                }
                this.zzC += iZzc;
                this.zzr = 4;
                this.zzE = 0;
                zzajnVar = zzajaVar.zzd.zza;
                zzaezVar = zzajaVar.zza;
                jZze = zzajaVar.zze();
                i2 = zzajnVar.zzk;
                if (i2 == 0) {
                    while (true) {
                        i11 = this.zzD;
                        i12 = this.zzC;
                        if (i11 < i12) {
                            break;
                        }
                        this.zzD += zzaezVar.zzf(zzaduVar, i12 - i11, false);
                    }
                } else {
                    zzenVar = this.zzh;
                    bArrZzN = zzenVar.zzN();
                    bArrZzN[0] = 0;
                    bArrZzN[1] = 0;
                    bArrZzN[2] = 0;
                    i3 = 4 - i2;
                    while (this.zzD < this.zzC) {
                        i4 = this.zzE;
                        if (i4 == 0) {
                            if (this.zzJ.length <= 0 || !this.zzF) {
                                iZzb = zzfv.zzb(zzajnVar.zzg);
                                if (i2 + iZzb > this.zzC - this.zzD) {
                                    i6 = 0;
                                } else {
                                    i6 = iZzb;
                                }
                            } else {
                                i6 = i;
                            }
                            zzaduVar.zzi(bArrZzN, i3, i2 + i6);
                            zzenVar.zzL(0);
                            iZzg = zzenVar.zzg();
                            if (iZzg >= 0) {
                                throw zzaz.zza("Invalid NAL length", null);
                            }
                            this.zzE = iZzg - i6;
                            zzen zzenVar12 = this.zzg;
                            zzenVar12.zzL(0);
                            zzaezVar.zzr(zzenVar12, 4);
                            this.zzD += 4;
                            this.zzC += i3;
                            if (this.zzJ.length > 0 || i6 <= 0) {
                                str = str4;
                                i7 = i3;
                                c = 6;
                            } else {
                                zzz zzzVar = zzajnVar.zzg;
                                byte b = bArrZzN[4];
                                byte[] bArr2 = zzfv.zza;
                                String str6 = zzzVar.zzo;
                                if (Objects.equals(str6, str4)) {
                                    i7 = i3;
                                } else {
                                    i7 = i3;
                                    if (!zzay.zzg(zzzVar.zzk, str4)) {
                                        str = str4;
                                        c = 6;
                                    }
                                    boolean z = (!Objects.equals(str6, "video/hevc") || zzay.zzg(zzzVar.zzk, "video/hevc")) && ((b & 126) >> 1) == 39;
                                    this.zzG = z;
                                    zzaezVar.zzr(zzenVar, i6);
                                    this.zzD += i6;
                                    if (i6 > 0 && !this.zzF && zzfv.zzj(bArrZzN, 4, i6, zzajnVar.zzg)) {
                                        this.zzF = true;
                                    }
                                    i3 = i7;
                                    str4 = str;
                                }
                                str = str4;
                                c = 6;
                                if ((b & 31) != 6) {
                                    if (Objects.equals(str6, "video/hevc")) {
                                    }
                                }
                                this.zzG = z;
                                zzaezVar.zzr(zzenVar, i6);
                                this.zzD += i6;
                                if (i6 > 0) {
                                    this.zzF = true;
                                }
                                i3 = i7;
                                str4 = str;
                            }
                            this.zzG = z;
                            zzaezVar.zzr(zzenVar, i6);
                            this.zzD += i6;
                            if (i6 > 0) {
                                this.zzF = true;
                            }
                            i3 = i7;
                            str4 = str;
                        } else {
                            String str7 = str4;
                            int i26 = i3;
                            if (this.zzG) {
                                zzen zzenVar13 = this.zzi;
                                zzenVar13.zzI(i4);
                                zzaduVar.zzi(zzenVar13.zzN(), 0, this.zzE);
                                zzaezVar.zzr(zzenVar13, this.zzE);
                                iZzf = this.zzE;
                                int iZzc2 = zzfv.zzc(zzenVar13.zzN(), zzenVar13.zzd());
                                zzenVar13.zzL(0);
                                zzenVar13.zzK(iZzc2);
                                i5 = zzajnVar.zzg.zzq;
                                if (i5 == -1) {
                                    zzfzVar3 = this.zzp;
                                    if (zzfzVar3.zza() != 0) {
                                        zzfzVar3.zze(0);
                                    }
                                } else {
                                    zzfzVar = this.zzp;
                                    if (zzfzVar.zza() != i5) {
                                        zzfzVar.zze(i5);
                                    }
                                }
                                zzfzVar2 = this.zzp;
                                zzfzVar2.zzb(jZze, zzenVar13);
                                if ((zzajaVar.zza() & 4) != 0) {
                                    zzfzVar2.zzd();
                                }
                            } else {
                                iZzf = zzaezVar.zzf(zzaduVar, i4, false);
                            }
                            this.zzD += iZzf;
                            this.zzE -= iZzf;
                            i3 = i26;
                            str4 = str7;
                        }
                        i = 0;
                    }
                }
                iZza = zzajaVar.zza();
                if (!this.zzF) {
                    iZza |= 67108864;
                }
                int i27 = iZza;
                zzajoVarZzf = zzajaVar.zzf();
                if (zzajoVarZzf != null) {
                    zzaeyVar = zzajoVarZzf.zzc;
                } else {
                    zzaeyVar = null;
                }
                zzaezVar.zzt(jZze, i27, this.zzC, 0, zzaeyVar);
                while (true) {
                    arrayDeque = this.zzo;
                    if (!arrayDeque.isEmpty()) {
                        break;
                    }
                    zzaizVar = (zzaiz) arrayDeque.removeFirst();
                    int i28 = this.zzx;
                    i9 = zzaizVar.zzc;
                    this.zzx = i28 - i9;
                    j = zzaizVar.zza;
                    if (zzaizVar.zzb) {
                        j += jZze;
                    }
                    j2 = j;
                    for (zzaez zzaezVar4 : this.zzI) {
                        zzaezVar4.zzt(j2, 1, i9, this.zzx, null);
                    }
                }
                if (!zzajaVar.zzl()) {
                    this.zzB = null;
                }
                i8 = 3;
            }
        } else {
            zzajnVar = zzajaVar.zzd.zza;
            zzaezVar = zzajaVar.zza;
            jZze = zzajaVar.zze();
            i2 = zzajnVar.zzk;
            if (i2 == 0) {
                while (true) {
                    i11 = this.zzD;
                    i12 = this.zzC;
                    if (i11 < i12) {
                        break;
                        break;
                    }
                    this.zzD += zzaezVar.zzf(zzaduVar, i12 - i11, false);
                }
            } else {
                zzenVar = this.zzh;
                bArrZzN = zzenVar.zzN();
                bArrZzN[0] = 0;
                bArrZzN[1] = 0;
                bArrZzN[2] = 0;
                i3 = 4 - i2;
                while (this.zzD < this.zzC) {
                    i4 = this.zzE;
                    if (i4 == 0) {
                        if (this.zzJ.length <= 0) {
                            iZzb = zzfv.zzb(zzajnVar.zzg);
                            if (i2 + iZzb > this.zzC - this.zzD) {
                                i6 = 0;
                            } else {
                                i6 = iZzb;
                            }
                        } else {
                            iZzb = zzfv.zzb(zzajnVar.zzg);
                            if (i2 + iZzb > this.zzC - this.zzD) {
                                i6 = 0;
                            } else {
                                i6 = iZzb;
                            }
                        }
                        zzaduVar.zzi(bArrZzN, i3, i2 + i6);
                        zzenVar.zzL(0);
                        iZzg = zzenVar.zzg();
                        if (iZzg >= 0) {
                            throw zzaz.zza("Invalid NAL length", null);
                        }
                        this.zzE = iZzg - i6;
                        zzen zzenVar14 = this.zzg;
                        zzenVar14.zzL(0);
                        zzaezVar.zzr(zzenVar14, 4);
                        this.zzD += 4;
                        this.zzC += i3;
                        if (this.zzJ.length > 0) {
                            str = str4;
                            i7 = i3;
                            c = 6;
                        } else {
                            str = str4;
                            i7 = i3;
                            c = 6;
                        }
                        this.zzG = z;
                        zzaezVar.zzr(zzenVar, i6);
                        this.zzD += i6;
                        if (i6 > 0) {
                            this.zzF = true;
                        }
                        i3 = i7;
                        str4 = str;
                    } else {
                        String str8 = str4;
                        int i29 = i3;
                        if (this.zzG) {
                            zzen zzenVar15 = this.zzi;
                            zzenVar15.zzI(i4);
                            zzaduVar.zzi(zzenVar15.zzN(), 0, this.zzE);
                            zzaezVar.zzr(zzenVar15, this.zzE);
                            iZzf = this.zzE;
                            int iZzc3 = zzfv.zzc(zzenVar15.zzN(), zzenVar15.zzd());
                            zzenVar15.zzL(0);
                            zzenVar15.zzK(iZzc3);
                            i5 = zzajnVar.zzg.zzq;
                            if (i5 == -1) {
                                zzfzVar3 = this.zzp;
                                if (zzfzVar3.zza() != 0) {
                                    zzfzVar3.zze(0);
                                }
                            } else {
                                zzfzVar = this.zzp;
                                if (zzfzVar.zza() != i5) {
                                    zzfzVar.zze(i5);
                                }
                            }
                            zzfzVar2 = this.zzp;
                            zzfzVar2.zzb(jZze, zzenVar15);
                            if ((zzajaVar.zza() & 4) != 0) {
                                zzfzVar2.zzd();
                            }
                        } else {
                            iZzf = zzaezVar.zzf(zzaduVar, i4, false);
                        }
                        this.zzD += iZzf;
                        this.zzE -= iZzf;
                        i3 = i29;
                        str4 = str8;
                    }
                    i = 0;
                }
            }
            iZza = zzajaVar.zza();
            if (!this.zzF) {
                iZza |= 67108864;
            }
            int i210 = iZza;
            zzajoVarZzf = zzajaVar.zzf();
            if (zzajoVarZzf != null) {
                zzaeyVar = zzajoVarZzf.zzc;
            } else {
                zzaeyVar = null;
            }
            zzaezVar.zzt(jZze, i210, this.zzC, 0, zzaeyVar);
            while (true) {
                arrayDeque = this.zzo;
                if (!arrayDeque.isEmpty()) {
                    break;
                    break;
                }
                zzaizVar = (zzaiz) arrayDeque.removeFirst();
                int i211 = this.zzx;
                i9 = zzaizVar.zzc;
                this.zzx = i211 - i9;
                j = zzaizVar.zza;
                if (zzaizVar.zzb) {
                    j += jZze;
                }
                j2 = j;
                while (i10 < r3) {
                    zzaezVar4.zzt(j2, 1, i9, this.zzx, null);
                }
            }
            if (!zzajaVar.zzl()) {
                this.zzB = null;
            }
            i8 = 3;
        }
        this.zzr = i8;
        return 0;
    }

    public final /* synthetic */ zzadt zzc() {
        return this;
    }

    public final /* synthetic */ List zzd() {
        return this.zzq;
    }

    static {
        zzx zzxVar = new zzx();
        zzxVar.zzah("application/x-emsg");
        zzb = zzxVar.zzan();
    }

    private static int zzg(int i) throws zzaz {
        if (i >= 0) {
            return i;
        }
        throw zzaz.zza("Unexpected negative value: " + i, null);
    }

    private static void zzk(zzen zzenVar, int i, zzajp zzajpVar) throws zzaz {
        zzenVar.zzL(i + 8);
        int iZzg = zzenVar.zzg();
        int i2 = zzaiv.zza;
        int i3 = iZzg & 16777215;
        if ((i3 & 1) != 0) {
            throw zzaz.zzc("Overriding TrackEncryptionBox parameters is unsupported.");
        }
        boolean z = (i3 & 2) != 0;
        int iZzp = zzenVar.zzp();
        if (iZzp == 0) {
            Arrays.fill(zzajpVar.zzl, 0, zzajpVar.zze, false);
            return;
        }
        int i4 = zzajpVar.zze;
        if (iZzp != i4) {
            throw zzaz.zza("Senc sample count " + iZzp + " is different from fragment sample count" + i4, null);
        }
        Arrays.fill(zzajpVar.zzl, 0, iZzp, z);
        zzajpVar.zza(zzenVar.zza());
        zzen zzenVar2 = zzajpVar.zzn;
        zzenVar.zzH(zzenVar2.zzN(), 0, zzenVar2.zzd());
        zzenVar2.zzL(0);
        zzajpVar.zzo = false;
    }

    public final void zze(zzadw zzadwVar) {
        int i;
        int i2 = this.zzd;
        if ((i2 & 32) == 0) {
            zzadwVar = new zzaks(zzadwVar, this.zzc);
        }
        this.zzH = zzadwVar;
        zzj();
        zzaez[] zzaezVarArr = new zzaez[2];
        this.zzI = zzaezVarArr;
        int i3 = 100;
        int i4 = 0;
        if ((i2 & 4) != 0) {
            zzaezVarArr[0] = this.zzH.zzw(100, 5);
            i3 = FyberMediationAdapter.ERROR_INVALID_SERVER_PARAMETERS;
            i = 1;
        } else {
            i = 0;
        }
        zzaez[] zzaezVarArr2 = (zzaez[]) zzex.zzQ(this.zzI, i);
        this.zzI = zzaezVarArr2;
        for (zzaez zzaezVar : zzaezVarArr2) {
            zzaezVar.zzm(zzb);
        }
        List list = this.zze;
        this.zzJ = new zzaez[list.size()];
        while (i4 < this.zzJ.length) {
            zzaez zzaezVarZzw = this.zzH.zzw(i3, 3);
            zzaezVarZzw.zzm((zzz) list.get(i4));
            this.zzJ[i4] = zzaezVarZzw;
            i4++;
            i3++;
        }
    }

    public final void zzf(long j, long j2) {
        SparseArray sparseArray = this.zzf;
        int size = sparseArray.size();
        for (int i = 0; i < size; i++) {
            ((zzaja) sparseArray.valueAt(i)).zzi();
        }
        this.zzo.clear();
        this.zzx = 0;
        this.zzp.zzc();
        this.zzy = j2;
        this.zzn.clear();
        zzj();
    }

    public zzajb(zzakp zzakpVar, int i, @Nullable zzeu zzeuVar, @Nullable zzajn zzajnVar, List list, @Nullable zzaez zzaezVar) {
        this.zzc = zzakpVar;
        this.zzd = i;
        this.zze = Collections.unmodifiableList(list);
        this.zzl = new zzagq();
        this.zzm = new zzen(16);
        this.zzg = new zzen(zzfv.zza);
        this.zzh = new zzen(6);
        this.zzi = new zzen();
        byte[] bArr = new byte[16];
        this.zzj = bArr;
        this.zzk = new zzen(bArr);
        this.zzn = new ArrayDeque();
        this.zzo = new ArrayDeque();
        this.zzf = new SparseArray();
        this.zzq = zzfyf.zzn();
        this.zzz = -9223372036854775807L;
        this.zzy = -9223372036854775807L;
        this.zzA = -9223372036854775807L;
        this.zzH = zzadw.zza;
        this.zzI = new zzaez[0];
        this.zzJ = new zzaez[0];
        this.zzp = new zzfz(new zzfy() { // from class: com.google.android.gms.internal.ads.zzaiy
            public final void zza(long j, zzen zzenVar) {
                zzadg.zza(j, zzenVar, this.zza.zzJ);
            }
        });
    }

    @Nullable
    private static zzs zzh(List list) {
        int i;
        ArrayList arrayList;
        UUID[] uuidArr;
        zzajj zzajjVar;
        UUID uuid;
        int size = list.size();
        int i2 = 0;
        ArrayList arrayList2 = null;
        while (i2 < size) {
            zzfd zzfdVar = (zzfd) list.get(i2);
            if (((zzff) zzfdVar).zzd == 1886614376) {
                if (arrayList2 == null) {
                    arrayList2 = new ArrayList();
                }
                byte[] bArrZzN = zzfdVar.zza.zzN();
                zzen zzenVar = new zzen(bArrZzN);
                if (zzenVar.zzd() < 32) {
                    i = i2;
                    arrayList = arrayList2;
                    zzajjVar = null;
                } else {
                    zzenVar.zzL(0);
                    int iZza = zzenVar.zza();
                    int iZzg = zzenVar.zzg();
                    if (iZzg != iZza) {
                        zzea.zzf("PsshAtomUtil", "Advertised atom size (" + iZzg + ") does not match buffer size: " + iZza);
                    } else {
                        int iZzg2 = zzenVar.zzg();
                        if (iZzg2 != 1886614376) {
                            zzea.zzf("PsshAtomUtil", "Atom type is not pssh: " + iZzg2);
                        } else {
                            int iZza2 = zzaiv.zza(zzenVar.zzg());
                            if (iZza2 > 1) {
                                zzea.zzf("PsshAtomUtil", "Unsupported pssh version: " + iZza2);
                            } else {
                                UUID uuid2 = new UUID(zzenVar.zzt(), zzenVar.zzt());
                                if (iZza2 == 1) {
                                    int iZzp = zzenVar.zzp();
                                    uuidArr = new UUID[iZzp];
                                    int i3 = 0;
                                    while (i3 < iZzp) {
                                        uuidArr[i3] = new UUID(zzenVar.zzt(), zzenVar.zzt());
                                        i3++;
                                        i2 = i2;
                                        arrayList2 = arrayList2;
                                    }
                                    i = i2;
                                    arrayList = arrayList2;
                                } else {
                                    i = i2;
                                    arrayList = arrayList2;
                                    uuidArr = null;
                                }
                                int iZzp2 = zzenVar.zzp();
                                int iZza3 = zzenVar.zza();
                                if (iZzp2 != iZza3) {
                                    zzea.zzf("PsshAtomUtil", "Atom data size (" + iZzp2 + ") does not match the bytes left: " + iZza3);
                                    zzajjVar = null;
                                } else {
                                    byte[] bArr = new byte[iZzp2];
                                    zzenVar.zzH(bArr, 0, iZzp2);
                                    zzajjVar = new zzajj(uuid2, iZza2, bArr, uuidArr);
                                }
                            }
                        }
                    }
                    i = i2;
                    arrayList = arrayList2;
                    zzajjVar = null;
                }
                if (zzajjVar == null) {
                    uuid = null;
                } else {
                    uuid = zzajjVar.zza;
                }
                if (uuid == null) {
                    zzea.zzf("FragmentedMp4Extractor", "Skipped pssh atom (failed to extract uuid)");
                    arrayList2 = arrayList;
                } else {
                    arrayList2 = arrayList;
                    arrayList2.add(new zzr(uuid, null, "video/mp4", bArrZzN));
                }
                i2 = i + 1;
            } else {
                i = i2;
            }
            i2 = i + 1;
        }
        if (arrayList2 == null) {
            return null;
        }
        return new zzs(arrayList2);
    }

    private static final zzaiw zzm(SparseArray sparseArray, int i) {
        if (sparseArray.size() == 1) {
            return (zzaiw) sparseArray.valueAt(0);
        }
        zzaiw zzaiwVar = (zzaiw) sparseArray.get(i);
        zzaiwVar.getClass();
        return zzaiwVar;
    }

    public final boolean zzi(zzadu zzaduVar) throws IOException {
        zzfyf zzfyfVarZzn;
        zzaew zzaewVarZza = zzajm.zza(zzaduVar);
        if (zzaewVarZza != null) {
            zzfyfVarZzn = zzfyf.zzo(zzaewVarZza);
        } else {
            zzfyfVarZzn = zzfyf.zzn();
        }
        this.zzq = zzfyfVarZzn;
        if (zzaewVarZza == null) {
            return true;
        }
        return false;
    }
}
