package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import java.io.IOException;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class zzajh implements zzadt, zzaes {
    private long zzA;
    private int zzB;

    @Nullable
    private zzahk zzC;
    private final zzakp zza;
    private final int zzb;
    private final zzen zzc;
    private final zzen zzd;
    private final zzen zze;
    private final zzen zzf;
    private final ArrayDeque zzg;
    private final zzajl zzh;
    private final List zzi;
    private zzfyf zzj;
    private int zzk;
    private int zzl;
    private long zzm;
    private int zzn;

    @Nullable
    private zzen zzo;
    private int zzp;
    private int zzq;
    private int zzr;
    private int zzs;
    private boolean zzt;
    private boolean zzu;
    private long zzv;
    private zzadw zzw;
    private zzajg[] zzx;
    private long[][] zzy;
    private int zzz;

    @Deprecated
    public zzajh() {
        this(zzakp.zza, 16);
    }

    private static int zzj(int i) {
        if (i != 1751476579) {
            return i != 1903435808 ? 0 : 1;
        }
        return 2;
    }

    private final void zzm() {
        this.zzk = 0;
        this.zzn = 0;
    }

    public final long zza() {
        return this.zzA;
    }

    public final /* synthetic */ zzadt zzc() {
        return this;
    }

    public final /* synthetic */ List zzd() {
        return this.zzj;
    }

    public final boolean zzh() {
        return true;
    }

    public zzajh(zzakp zzakpVar, int i) {
        this.zza = zzakpVar;
        this.zzb = i;
        this.zzj = zzfyf.zzn();
        this.zzk = (i & 4) != 0 ? 3 : 0;
        this.zzh = new zzajl();
        this.zzi = new ArrayList();
        this.zzf = new zzen(16);
        this.zzg = new ArrayDeque();
        this.zzc = new zzen(zzfv.zza);
        this.zzd = new zzen(6);
        this.zze = new zzen();
        this.zzp = -1;
        this.zzw = zzadw.zza;
        this.zzx = new zzajg[0];
    }

    private final void zzn(long j) throws zzaz {
        zzajh zzajhVar;
        zzav zzavVar;
        int i;
        int i2;
        zzaeh zzaehVar;
        ArrayList arrayList;
        zzajh zzajhVar2 = this;
        while (true) {
            ArrayDeque arrayDeque = zzajhVar2.zzg;
            if (arrayDeque.isEmpty() || ((zzfc) arrayDeque.peek()).zza != j) {
                break;
            }
            zzfc zzfcVar = (zzfc) arrayDeque.pop();
            if (((zzff) zzfcVar).zzd == 1836019574) {
                zzfc zzfcVarZza = zzfcVar.zza(1835365473);
                new ArrayList();
                zzav zzavVarZzb = zzfcVarZza != null ? zzaiv.zzb(zzfcVarZza) : null;
                ArrayList arrayList2 = new ArrayList();
                boolean z = zzajhVar2.zzB == 1;
                zzaeh zzaehVar2 = new zzaeh();
                zzfd zzfdVarZzb = zzfcVar.zzb(1969517665);
                if (zzfdVarZzb != null) {
                    zzav zzavVarZzc = zzaiv.zzc(zzfdVarZzb);
                    zzaehVar2.zzb(zzavVarZzc);
                    zzavVar = zzavVarZzc;
                } else {
                    zzavVar = null;
                }
                zzfd zzfdVarZzb2 = zzfcVar.zzb(1836476516);
                zzfdVarZzb2.getClass();
                zzav zzavVar2 = new zzav(-9223372036854775807L, new zzau[]{zzaiv.zzd(zzfdVarZzb2.zza)});
                int i3 = zzajhVar2.zzb;
                ArrayList arrayList3 = arrayList2;
                zzaeh zzaehVar3 = zzaehVar2;
                List listZzf = zzaiv.zzf(zzfcVar, zzaehVar2, -9223372036854775807L, null, 1 == (i3 & 1), z, new zzfut() { // from class: com.google.android.gms.internal.ads.zzajf
                    public final Object apply(Object obj) {
                        return (zzajn) obj;
                    }
                });
                String strZza = zzaje.zza(listZzf);
                long j2 = -9223372036854775807L;
                int i4 = 0;
                int i5 = 0;
                int size = -1;
                while (i4 < listZzf.size()) {
                    zzajq zzajqVar = (zzajq) listZzf.get(i4);
                    if (zzajqVar.zzb == 0) {
                        arrayDeque = arrayDeque;
                        i = i5;
                        zzaehVar = zzaehVar3;
                        arrayList = arrayList3;
                    } else {
                        zzajn zzajnVar = zzajqVar.zza;
                        zzadw zzadwVar = zzajhVar2.zzw;
                        i = i5 + 1;
                        int i6 = zzajnVar.zzb;
                        zzajg zzajgVar = new zzajg(zzajnVar, zzajqVar, zzadwVar.zzw(i5, i6));
                        long j3 = zzajnVar.zze;
                        if (j3 == -9223372036854775807L) {
                            j3 = zzajqVar.zzh;
                        }
                        zzaez zzaezVar = zzajgVar.zzc;
                        zzaezVar.zzl(j3);
                        long jMax = Math.max(j2, j3);
                        zzz zzzVar = zzajnVar.zzg;
                        int i7 = "audio/true-hd".equals(zzzVar.zzo) ? zzajqVar.zze * 16 : zzajqVar.zze + 30;
                        zzx zzxVarZzb = zzzVar.zzb();
                        zzxVarZzb.zzX(i7);
                        if (i6 == 2) {
                            int i8 = zzzVar.zzf;
                            if ((i3 & 8) != 0) {
                                i8 |= size == -1 ? 1 : 2;
                            }
                            zzxVarZzb.zzaf(i8);
                            i2 = 1;
                            i6 = 2;
                        } else {
                            i2 = 1;
                        }
                        if (i6 == i2 && zzaehVar3.zza()) {
                            zzaehVar = zzaehVar3;
                            zzxVarZzb.zzM(zzaehVar.zza);
                            zzxVarZzb.zzN(zzaehVar.zzb);
                        } else {
                            zzaehVar = zzaehVar3;
                        }
                        zzav zzavVar3 = zzzVar.zzl;
                        List list = zzajhVar2.zzi;
                        zzav[] zzavVarArr = new zzav[3];
                        zzavVarArr[0] = list.isEmpty() ? null : new zzav(list);
                        zzavVarArr[1] = zzavVar;
                        zzavVarArr[2] = zzavVar2;
                        if (zzavVar3 == null) {
                            zzavVar3 = new zzav(-9223372036854775807L, new zzau[0]);
                        }
                        if (zzavVarZzb != null) {
                            for (int i9 = 0; i9 < zzavVarZzb.zza(); i9++) {
                                zzau zzauVarZzb = zzavVarZzb.zzb(i9);
                                if (zzauVarZzb instanceof zzfa) {
                                    zzfa zzfaVar = (zzfa) zzauVarZzb;
                                    if (!zzfaVar.zza.equals("com.android.capture.fps")) {
                                        zzavVar3 = zzavVar3.zzc(new zzau[]{zzfaVar});
                                    } else if (i6 == 2) {
                                        zzavVar3 = zzavVar3.zzc(new zzau[]{zzfaVar});
                                    }
                                }
                            }
                        }
                        for (int i10 = 0; i10 < 3; i10++) {
                            zzavVar3 = zzavVar3.zzd(zzavVarArr[i10]);
                        }
                        if (zzavVar3.zza() > 0) {
                            zzxVarZzb.zzaa(zzavVar3);
                        }
                        zzxVarZzb.zzG(strZza);
                        zzaezVar.zzm(zzxVarZzb.zzan());
                        if (i6 == 2 && size == -1) {
                            size = arrayList3.size();
                        }
                        arrayList = arrayList3;
                        arrayList.add(zzajgVar);
                        j2 = jMax;
                    }
                    i4++;
                    arrayList3 = arrayList;
                    listZzf = listZzf;
                    zzaehVar3 = zzaehVar;
                    i5 = i;
                    arrayDeque = arrayDeque;
                    zzajhVar2 = this;
                }
                ArrayDeque arrayDeque2 = arrayDeque;
                zzajhVar = zzajhVar2;
                zzajhVar.zzz = size;
                zzajhVar.zzA = j2;
                zzajg[] zzajgVarArr = (zzajg[]) arrayList3.toArray(new zzajg[0]);
                zzajhVar.zzx = zzajgVarArr;
                int length = zzajgVarArr.length;
                long[][] jArr = new long[length][];
                int[] iArr = new int[length];
                long[] jArr2 = new long[length];
                boolean[] zArr = new boolean[length];
                for (int i11 = 0; i11 < zzajgVarArr.length; i11++) {
                    jArr[i11] = new long[zzajgVarArr[i11].zzb.zzb];
                    jArr2[i11] = zzajgVarArr[i11].zzb.zzf[0];
                }
                int i12 = 0;
                long j4 = 0;
                int i13 = 0;
                while (i13 < zzajgVarArr.length) {
                    long j5 = Long.MAX_VALUE;
                    int i14 = -1;
                    for (int i15 = i12; i15 < zzajgVarArr.length; i15++) {
                        if (!zArr[i15]) {
                            long j6 = jArr2[i15];
                            if (j6 <= j5) {
                                i14 = i15;
                                j5 = j6;
                            }
                        }
                    }
                    int i16 = iArr[i14];
                    long[] jArr3 = jArr[i14];
                    jArr3[i16] = j4;
                    zzajq zzajqVar2 = zzajgVarArr[i14].zzb;
                    int i17 = i13;
                    j4 += (long) zzajqVar2.zzd[i16];
                    int i18 = i16 + 1;
                    iArr[i14] = i18;
                    if (i18 < jArr3.length) {
                        jArr2[i14] = zzajqVar2.zzf[i18];
                        i13 = i17;
                    } else {
                        zArr[i14] = true;
                        i13 = i17 + 1;
                    }
                    i12 = 0;
                }
                zzajhVar.zzy = jArr;
                zzajhVar.zzw.zzG();
                zzajhVar.zzw.zzP(zzajhVar);
                arrayDeque2.clear();
                zzajhVar.zzk = 2;
            } else {
                zzajhVar = zzajhVar2;
                if (!arrayDeque.isEmpty()) {
                    ((zzfc) arrayDeque.peek()).zzc(zzfcVar);
                }
            }
            zzajhVar2 = zzajhVar;
        }
        if (zzajhVar2.zzk != 2) {
            zzm();
        }
    }

    /* JADX WARN: Code duplicated, block: B:299:0x0095 */
    /* JADX WARN: Code duplicated, block: B:302:0x0177 */
    /* JADX WARN: Code duplicated, block: B:304:0x0195 */
    /* JADX WARN: Code duplicated, block: B:305:0x0195 */
    /* JADX WARN: Code duplicated, block: B:34:0x0080 */
    /* JADX WARN: Code duplicated, block: B:38:0x008f */
    /* JADX WARN: Code duplicated, block: B:77:0x0152 */
    /* JADX WARN: Code duplicated, block: B:79:0x0165 */
    /* JADX WARN: Code duplicated, block: B:81:0x0173 */
    public final int zzb(zzadu zzaduVar, zzaep zzaepVar) throws IOException {
        int i;
        int i2;
        int iZzb;
        int iZzg;
        boolean z;
        boolean z2;
        while (true) {
            int i3 = this.zzk;
            if (i3 == 0) {
                if (this.zzn == 0) {
                    zzen zzenVar = this.zzf;
                    if (!zzaduVar.zzn(zzenVar.zzN(), 0, 8, true)) {
                        if (this.zzB != 2 || (this.zzb & 2) == 0) {
                            return -1;
                        }
                        zzaez zzaezVarZzw = this.zzw.zzw(0, 4);
                        zzahk zzahkVar = this.zzC;
                        zzav zzavVar = zzahkVar == null ? null : new zzav(-9223372036854775807L, new zzau[]{zzahkVar});
                        zzx zzxVar = new zzx();
                        zzxVar.zzaa(zzavVar);
                        zzaezVarZzw.zzm(zzxVar.zzan());
                        this.zzw.zzG();
                        this.zzw.zzP(new zzaer(-9223372036854775807L, 0L));
                        return -1;
                    }
                    this.zzn = 8;
                    zzenVar.zzL(0);
                    this.zzm = zzenVar.zzu();
                    this.zzl = zzenVar.zzg();
                }
                long j = this.zzm;
                if (j == 1) {
                    zzen zzenVar2 = this.zzf;
                    zzaduVar.zzi(zzenVar2.zzN(), 8, 8);
                    this.zzn += 8;
                    this.zzm = zzenVar2.zzw();
                } else if (j == 0) {
                    long jZzd = zzaduVar.zzd();
                    if (jZzd == -1) {
                        zzfc zzfcVar = (zzfc) this.zzg.peek();
                        jZzd = zzfcVar != null ? zzfcVar.zza : -1L;
                    }
                    if (jZzd != -1) {
                        this.zzm = (jZzd - zzaduVar.zzf()) + ((long) this.zzn);
                    }
                }
                long j2 = this.zzm;
                int i4 = this.zzn;
                if (j2 < i4) {
                    throw zzaz.zzc("Atom size less than header length (unsupported).");
                }
                int i5 = this.zzl;
                if (i5 == 1836019574 || i5 == 1953653099 || i5 == 1835297121 || i5 == 1835626086 || i5 == 1937007212 || i5 == 1701082227 || i5 == 1835365473 || i5 == 1635284069) {
                    long jZzf = zzaduVar.zzf();
                    long j3 = this.zzm;
                    long j4 = jZzf + j3;
                    long j5 = this.zzn;
                    if (j3 != j5 && this.zzl == 1835365473) {
                        zzen zzenVar3 = this.zze;
                        zzenVar3.zzI(8);
                        zzaduVar.zzh(zzenVar3.zzN(), 0, 8);
                        zzaiv.zzg(zzenVar3);
                        zzaduVar.zzk(zzenVar3.zzc());
                        zzaduVar.zzj();
                    }
                    long j6 = j4 - j5;
                    this.zzg.push(new zzfc(this.zzl, j6));
                    if (this.zzm == this.zzn) {
                        zzn(j6);
                    } else {
                        zzm();
                    }
                } else if (i5 == 1835296868 || i5 == 1836476516 || i5 == 1751411826 || i5 == 1937011556 || i5 == 1937011827 || i5 == 1937011571 || i5 == 1668576371 || i5 == 1701606260 || i5 == 1937011555 || i5 == 1937011578 || i5 == 1937013298 || i5 == 1937007471 || i5 == 1668232756 || i5 == 1953196132 || i5 == 1718909296 || i5 == 1969517665 || i5 == 1801812339 || i5 == 1768715124) {
                    zzdd.zzf(i4 == 8);
                    zzdd.zzf(this.zzm <= 2147483647L);
                    zzen zzenVar4 = new zzen((int) this.zzm);
                    System.arraycopy(this.zzf.zzN(), 0, zzenVar4.zzN(), 0, 8);
                    this.zzo = zzenVar4;
                    this.zzk = 1;
                } else {
                    long jZzf2 = zzaduVar.zzf();
                    long j7 = this.zzn;
                    long j8 = jZzf2 - j7;
                    if (this.zzl == 1836086884) {
                        this.zzC = new zzahk(0L, j8, -9223372036854775807L, j8 + j7, this.zzm - j7);
                    }
                    this.zzo = null;
                    this.zzk = 1;
                }
            } else {
                if (i3 != 1) {
                    if (i3 != 2) {
                        this.zzh.zza(zzaduVar, zzaepVar, this.zzi);
                        if (zzaepVar.zza == 0) {
                            zzm();
                        }
                        return 1;
                    }
                    long jZzf3 = zzaduVar.zzf();
                    int i6 = this.zzp;
                    if (i6 == -1) {
                        int i7 = -1;
                        int i8 = -1;
                        boolean z3 = true;
                        boolean z4 = true;
                        long j9 = Long.MAX_VALUE;
                        long j10 = Long.MAX_VALUE;
                        long j11 = Long.MAX_VALUE;
                        int i9 = 0;
                        while (true) {
                            zzajg[] zzajgVarArr = this.zzx;
                            if (i9 >= zzajgVarArr.length) {
                                break;
                            }
                            zzajg zzajgVar = zzajgVarArr[i9];
                            int i10 = zzajgVar.zze;
                            zzajq zzajqVar = zzajgVar.zzb;
                            if (i10 != zzajqVar.zzb) {
                                long j12 = zzajqVar.zzc[i10];
                                long[][] jArr = this.zzy;
                                String str = zzex.zza;
                                long j13 = jArr[i9][i10];
                                long j14 = j12 - jZzf3;
                                boolean z5 = j14 < 0 || j14 >= 262144;
                                if (z5) {
                                    z = z4;
                                } else {
                                    if (z4) {
                                        z4 = z5;
                                        j10 = j13;
                                        i8 = i9;
                                        j11 = j14;
                                    } else {
                                        z = false;
                                    }
                                    if (j13 < j9) {
                                        z3 = z5;
                                        j9 = j13;
                                        i7 = i9;
                                    }
                                }
                                if (z5 != z || j14 >= j11) {
                                    z4 = z;
                                } else {
                                    z4 = z5;
                                    j10 = j13;
                                    i8 = i9;
                                    j11 = j14;
                                }
                                if (j13 < j9) {
                                    z3 = z5;
                                    j9 = j13;
                                    i7 = i9;
                                }
                            }
                            i9++;
                        }
                        i6 = (j9 == Long.MAX_VALUE || !z3 || j10 < j9 + 10485760) ? i8 : i7;
                        this.zzp = i6;
                        if (i6 == -1) {
                            return -1;
                        }
                    }
                    zzajg zzajgVar2 = this.zzx[i6];
                    zzaez zzaezVar = zzajgVar2.zzc;
                    int i11 = zzajgVar2.zze;
                    zzajq zzajqVar2 = zzajgVar2.zzb;
                    long j15 = zzajqVar2.zzc[i11] + this.zzv;
                    int[] iArr = zzajqVar2.zzd;
                    int i12 = iArr[i11];
                    zzafa zzafaVar = zzajgVar2.zzd;
                    long j16 = (j15 - jZzf3) + ((long) this.zzq);
                    if (j16 < 0 || j16 >= 262144) {
                        zzaepVar.zza = j15;
                        return 1;
                    }
                    zzajn zzajnVar = zzajgVar2.zza;
                    if (zzajnVar.zzh == 1) {
                        j16 += 8;
                        i12 -= 8;
                    }
                    int i13 = i12;
                    zzaduVar.zzk((int) j16);
                    zzz zzzVar = zzajnVar.zzg;
                    String str2 = zzzVar.zzo;
                    if (!Objects.equals(str2, "video/avc")) {
                        Objects.equals(str2, "video/hevc");
                    }
                    this.zzt = true;
                    int i14 = zzajnVar.zzk;
                    if (i14 == 0) {
                        if ("audio/ac4".equals(str2)) {
                            if (this.zzr == 0) {
                                zzen zzenVar5 = this.zze;
                                zzacx.zzc(i13, zzenVar5);
                                zzaezVar.zzr(zzenVar5, 7);
                                this.zzr += 7;
                            }
                            i13 += 7;
                        } else if (zzafaVar != null) {
                            zzafaVar.zzd(zzaduVar);
                        }
                        while (true) {
                            int i15 = this.zzr;
                            if (i15 >= i13) {
                                break;
                            }
                            int iZzf = zzaezVar.zzf(zzaduVar, i13 - i15, false);
                            this.zzq += iZzf;
                            this.zzr += iZzf;
                            this.zzs -= iZzf;
                        }
                    } else {
                        zzen zzenVar6 = this.zzd;
                        byte[] bArrZzN = zzenVar6.zzN();
                        bArrZzN[0] = 0;
                        bArrZzN[1] = 0;
                        bArrZzN[2] = 0;
                        int i16 = 4 - i14;
                        i13 += i16;
                        while (this.zzr < i13) {
                            int i17 = this.zzs;
                            if (i17 == 0) {
                                if (this.zzt) {
                                    i = i13;
                                } else {
                                    i = i13;
                                    if (zzfv.zzb(zzzVar) + i14 <= iArr[i11] - this.zzq) {
                                        iZzb = zzfv.zzb(zzzVar);
                                        i2 = i14 + iZzb;
                                    }
                                    zzaduVar.zzi(bArrZzN, i16, i2);
                                    this.zzq += i2;
                                    zzenVar6.zzL(0);
                                    iZzg = zzenVar6.zzg();
                                    if (iZzg >= 0) {
                                        throw zzaz.zza("Invalid NAL length", null);
                                    }
                                    this.zzs = iZzg - iZzb;
                                    zzen zzenVar7 = this.zzc;
                                    zzenVar7.zzL(0);
                                    zzaezVar.zzr(zzenVar7, 4);
                                    this.zzr += 4;
                                    if (iZzb > 0) {
                                        zzaezVar.zzr(zzenVar6, iZzb);
                                        this.zzr += iZzb;
                                        if (zzfv.zzj(bArrZzN, 4, iZzb, zzzVar)) {
                                            this.zzt = true;
                                        }
                                    }
                                }
                                i2 = i14;
                                iZzb = 0;
                                zzaduVar.zzi(bArrZzN, i16, i2);
                                this.zzq += i2;
                                zzenVar6.zzL(0);
                                iZzg = zzenVar6.zzg();
                                if (iZzg >= 0) {
                                    throw zzaz.zza("Invalid NAL length", null);
                                }
                                this.zzs = iZzg - iZzb;
                                zzen zzenVar8 = this.zzc;
                                zzenVar8.zzL(0);
                                zzaezVar.zzr(zzenVar8, 4);
                                this.zzr += 4;
                                if (iZzb > 0) {
                                    zzaezVar.zzr(zzenVar6, iZzb);
                                    this.zzr += iZzb;
                                    if (zzfv.zzj(bArrZzN, 4, iZzb, zzzVar)) {
                                        this.zzt = true;
                                    }
                                }
                            } else {
                                i = i13;
                                int iZzf2 = zzaezVar.zzf(zzaduVar, i17, false);
                                this.zzq += iZzf2;
                                this.zzr += iZzf2;
                                this.zzs -= iZzf2;
                            }
                            i13 = i;
                        }
                    }
                    long j17 = zzajqVar2.zzf[i11];
                    int i18 = zzajqVar2.zzg[i11];
                    if (!this.zzt) {
                        i18 |= 67108864;
                    }
                    if (zzafaVar != null) {
                        zzafaVar.zzc(zzaezVar, j17, i18, i13, 0, null);
                        if (i11 + 1 == zzajqVar2.zzb) {
                            zzafaVar.zza(zzaezVar, null);
                        }
                    } else {
                        zzaezVar.zzt(j17, i18, i13, 0, null);
                    }
                    zzajgVar2.zze++;
                    this.zzp = -1;
                    this.zzq = 0;
                    this.zzr = 0;
                    this.zzs = 0;
                    this.zzt = false;
                    return 0;
                }
                long j18 = this.zzm - ((long) this.zzn);
                long jZzf4 = zzaduVar.zzf() + j18;
                zzen zzenVar9 = this.zzo;
                if (zzenVar9 != null) {
                    zzaduVar.zzi(zzenVar9.zzN(), this.zzn, (int) j18);
                    if (this.zzl == 1718909296) {
                        this.zzu = true;
                        zzenVar9.zzL(8);
                        int iZzj = zzj(zzenVar9.zzg());
                        if (iZzj == 0) {
                            zzenVar9.zzM(4);
                            do {
                                if (zzenVar9.zza() <= 0) {
                                    iZzj = 0;
                                    break;
                                }
                                iZzj = zzj(zzenVar9.zzg());
                            } while (iZzj == 0);
                        }
                        this.zzB = iZzj;
                    } else {
                        ArrayDeque arrayDeque = this.zzg;
                        if (!arrayDeque.isEmpty()) {
                            ((zzfc) arrayDeque.peek()).zzd(new zzfd(this.zzl, zzenVar9));
                        }
                    }
                } else {
                    if (!this.zzu && this.zzl == 1835295092) {
                        this.zzB = 1;
                    }
                    if (j18 < 262144) {
                        zzaduVar.zzk((int) j18);
                    } else {
                        zzaepVar.zza = zzaduVar.zzf() + j18;
                        z2 = true;
                    }
                    zzn(jZzf4);
                    if (z2 && this.zzk != 2) {
                        return 1;
                    }
                }
                z2 = false;
                zzn(jZzf4);
                if (z2) {
                    continue;
                }
            }
        }
    }

    public final void zze(zzadw zzadwVar) {
        if ((this.zzb & 16) == 0) {
            zzadwVar = new zzaks(zzadwVar, this.zza);
        }
        this.zzw = zzadwVar;
    }

    public final void zzf(long j, long j2) {
        this.zzg.clear();
        this.zzn = 0;
        this.zzp = -1;
        this.zzq = 0;
        this.zzr = 0;
        this.zzs = 0;
        this.zzt = false;
        if (j == 0) {
            if (this.zzk != 3) {
                zzm();
                return;
            } else {
                this.zzh.zzb();
                this.zzi.clear();
                return;
            }
        }
        for (zzajg zzajgVar : this.zzx) {
            zzajq zzajqVar = zzajgVar.zzb;
            int iZza = zzajqVar.zza(j2);
            if (iZza == -1) {
                iZza = zzajqVar.zzb(j2);
            }
            zzajgVar.zze = iZza;
            zzafa zzafaVar = zzajgVar.zzd;
            if (zzafaVar != null) {
                zzafaVar.zzb();
            }
        }
    }

    public final zzaeq zzg(long j) {
        long j2;
        long j3;
        long jZzl;
        long j4;
        int iZzb;
        long j5 = j;
        zzajg[] zzajgVarArr = this.zzx;
        if (zzajgVarArr.length == 0) {
            zzaet zzaetVar = zzaet.zza;
            return new zzaeq(zzaetVar, zzaetVar);
        }
        int i = this.zzz;
        if (i != -1) {
            zzajq zzajqVar = zzajgVarArr[i].zzb;
            int iZzk = zzk(zzajqVar, j5);
            if (iZzk == -1) {
                zzaet zzaetVar2 = zzaet.zza;
                return new zzaeq(zzaetVar2, zzaetVar2);
            }
            long[] jArr = zzajqVar.zzf;
            long j6 = jArr[iZzk];
            long[] jArr2 = zzajqVar.zzc;
            j2 = jArr2[iZzk];
            if (j6 >= j5 || iZzk >= zzajqVar.zzb - 1 || (iZzb = zzajqVar.zzb(j5)) == -1 || iZzb == iZzk) {
                j4 = -9223372036854775807L;
                jZzl = -1;
            } else {
                j4 = jArr[iZzb];
                jZzl = jArr2[iZzb];
            }
            j3 = j4;
            j5 = j6;
        } else {
            j2 = Long.MAX_VALUE;
            j3 = -9223372036854775807L;
            jZzl = -1;
        }
        int i2 = 0;
        while (true) {
            zzajg[] zzajgVarArr2 = this.zzx;
            if (i2 >= zzajgVarArr2.length) {
                break;
            }
            if (i2 != this.zzz) {
                zzajq zzajqVar2 = zzajgVarArr2[i2].zzb;
                long jZzl2 = zzl(zzajqVar2, j5, j2);
                if (j3 != -9223372036854775807L) {
                    jZzl = zzl(zzajqVar2, j3, jZzl);
                }
                j2 = jZzl2;
            }
            i2++;
        }
        zzaet zzaetVar3 = new zzaet(j5, j2);
        return j3 == -9223372036854775807L ? new zzaeq(zzaetVar3, zzaetVar3) : new zzaeq(zzaetVar3, new zzaet(j3, jZzl));
    }

    public final boolean zzi(zzadu zzaduVar) throws IOException {
        zzaew zzaewVarZzb = zzajm.zzb(zzaduVar, (this.zzb & 2) != 0);
        this.zzj = zzaewVarZzb != null ? zzfyf.zzo(zzaewVarZzb) : zzfyf.zzn();
        return zzaewVarZzb == null;
    }

    private static int zzk(zzajq zzajqVar, long j) {
        int iZza = zzajqVar.zza(j);
        if (iZza == -1) {
            return zzajqVar.zzb(j);
        }
        return iZza;
    }

    private static long zzl(zzajq zzajqVar, long j, long j2) {
        int iZzk = zzk(zzajqVar, j);
        if (iZzk == -1) {
            return j2;
        }
        return Math.min(zzajqVar.zzc[iZzk], j2);
    }
}
