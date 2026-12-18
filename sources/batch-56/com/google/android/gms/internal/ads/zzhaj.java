package com.google.android.gms.internal.ads;

import java.io.IOException;
import java.lang.reflect.Field;
import java.nio.charset.Charset;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import sun.misc.Unsafe;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads-api@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
final class zzhaj<T> implements zzhaz<T> {
    private static final int[] zza = new int[0];
    private static final Unsafe zzb = zzhbs.zzi();
    private final int[] zzc;
    private final Object[] zzd;
    private final int zze;
    private final int zzf;
    private final zzhag zzg;
    private final boolean zzh;
    private final boolean zzi;
    private final int[] zzj;
    private final int zzk;
    private final int zzl;
    private final zzhbl zzm;
    private final zzgyg zzn;

    private zzhaj(int[] iArr, Object[] objArr, int i, int i2, zzhag zzhagVar, boolean z, int[] iArr2, int i3, int i4, zzham zzhamVar, zzgzt zzgztVar, zzhbl zzhblVar, zzgyg zzgygVar, zzhab zzhabVar) {
        this.zzc = iArr;
        this.zzd = objArr;
        this.zze = i;
        this.zzf = i2;
        this.zzi = zzhagVar instanceof zzgyv;
        boolean z2 = false;
        if (zzgygVar != null && (zzhagVar instanceof zzgyr)) {
            z2 = true;
        }
        this.zzh = z2;
        this.zzj = iArr2;
        this.zzk = i3;
        this.zzl = i4;
        this.zzm = zzhblVar;
        this.zzn = zzgygVar;
        this.zzg = zzhagVar;
    }

    private static boolean zzM(int i) {
        return (i & 536870912) != 0;
    }

    private static int zzt(int i) {
        return (i >>> 20) & 255;
    }

    /* JADX WARN: Code duplicated, block: B:137:0x038b */
    /* JADX WARN: Code duplicated, block: B:207:0x054c */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v115, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r0v118, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r0v120, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r0v137 */
    /* JADX WARN: Type inference failed for: r0v185, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r0v256, types: [int] */
    /* JADX WARN: Type inference failed for: r0v264 */
    /* JADX WARN: Type inference failed for: r0v266 */
    /* JADX WARN: Type inference failed for: r0v267 */
    /* JADX WARN: Type inference failed for: r0v268 */
    /* JADX WARN: Type inference failed for: r0v269 */
    /* JADX WARN: Type inference failed for: r0v270 */
    /* JADX WARN: Type inference failed for: r0v271 */
    /* JADX WARN: Type inference failed for: r0v272 */
    /* JADX WARN: Type inference failed for: r0v273 */
    /* JADX WARN: Type inference failed for: r0v274 */
    /* JADX WARN: Type inference failed for: r0v275 */
    /* JADX WARN: Type inference failed for: r0v276 */
    /* JADX WARN: Type inference failed for: r0v277 */
    /* JADX WARN: Type inference failed for: r0v278 */
    /* JADX WARN: Type inference failed for: r0v279 */
    /* JADX WARN: Type inference failed for: r0v280 */
    /* JADX WARN: Type inference failed for: r0v281 */
    /* JADX WARN: Type inference failed for: r0v282 */
    /* JADX WARN: Type inference failed for: r0v283 */
    /* JADX WARN: Type inference failed for: r12v4, types: [int] */
    /* JADX WARN: Type inference failed for: r12v5, types: [int] */
    /* JADX WARN: Type inference failed for: r12v6, types: [int] */
    /* JADX WARN: Type inference failed for: r12v7, types: [int] */
    /* JADX WARN: Type inference failed for: r12v9, types: [int] */
    /* JADX WARN: Type inference failed for: r16v0 */
    /* JADX WARN: Type inference failed for: r16v1 */
    /* JADX WARN: Type inference failed for: r16v2 */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v1 */
    /* JADX WARN: Type inference failed for: r1v116, types: [int] */
    /* JADX WARN: Type inference failed for: r1v119, types: [int] */
    /* JADX WARN: Type inference failed for: r1v158 */
    /* JADX WARN: Type inference failed for: r1v161 */
    /* JADX WARN: Type inference failed for: r1v162 */
    /* JADX WARN: Type inference failed for: r1v164 */
    /* JADX WARN: Type inference failed for: r1v165 */
    /* JADX WARN: Type inference failed for: r1v166 */
    /* JADX WARN: Type inference failed for: r1v76, types: [int] */
    /* JADX WARN: Type inference failed for: r1v78 */
    /* JADX WARN: Type inference failed for: r2v31, types: [int] */
    /* JADX WARN: Type inference failed for: r2v36 */
    /* JADX WARN: Type inference failed for: r2v37, types: [int] */
    /* JADX WARN: Type inference failed for: r2v41, types: [int] */
    /* JADX WARN: Type inference failed for: r2v45, types: [int] */
    /* JADX WARN: Type inference failed for: r2v53 */
    /* JADX WARN: Type inference failed for: r2v54, types: [int] */
    /* JADX WARN: Type inference failed for: r2v90 */
    /* JADX WARN: Type inference failed for: r2v91 */
    /* JADX WARN: Type inference failed for: r2v92 */
    /* JADX WARN: Type inference failed for: r2v93 */
    /* JADX WARN: Type inference failed for: r2v94 */
    /* JADX WARN: Type inference failed for: r3v27 */
    /* JADX WARN: Type inference failed for: r3v28, types: [int] */
    /* JADX WARN: Type inference failed for: r3v30 */
    /* JADX WARN: Type inference failed for: r3v31, types: [int] */
    /* JADX WARN: Type inference failed for: r3v36 */
    /* JADX WARN: Type inference failed for: r3v40, types: [int] */
    /* JADX WARN: Type inference failed for: r3v41 */
    /* JADX WARN: Type inference failed for: r3v47, types: [int] */
    /* JADX WARN: Type inference failed for: r3v52 */
    /* JADX WARN: Type inference failed for: r3v53 */
    /* JADX WARN: Type inference failed for: r3v54 */
    /* JADX WARN: Type inference failed for: r3v55 */
    /* JADX WARN: Type inference failed for: r3v56 */
    /* JADX WARN: Type inference failed for: r3v57 */
    /* JADX WARN: Type inference failed for: r4v1 */
    /* JADX WARN: Type inference failed for: r4v10 */
    /* JADX WARN: Type inference failed for: r4v11 */
    /* JADX WARN: Type inference failed for: r4v12 */
    /* JADX WARN: Type inference failed for: r4v13 */
    /* JADX WARN: Type inference failed for: r4v14 */
    /* JADX WARN: Type inference failed for: r4v15 */
    /* JADX WARN: Type inference failed for: r4v16 */
    /* JADX WARN: Type inference failed for: r4v17 */
    /* JADX WARN: Type inference failed for: r4v18 */
    /* JADX WARN: Type inference failed for: r4v2 */
    /* JADX WARN: Type inference failed for: r4v29 */
    /* JADX WARN: Type inference failed for: r4v3 */
    /* JADX WARN: Type inference failed for: r4v30, types: [int] */
    /* JADX WARN: Type inference failed for: r4v34 */
    /* JADX WARN: Type inference failed for: r4v35 */
    /* JADX WARN: Type inference failed for: r4v37, types: [int] */
    /* JADX WARN: Type inference failed for: r4v38 */
    /* JADX WARN: Type inference failed for: r4v4 */
    /* JADX WARN: Type inference failed for: r4v5 */
    /* JADX WARN: Type inference failed for: r4v58 */
    /* JADX WARN: Type inference failed for: r4v59 */
    /* JADX WARN: Type inference failed for: r4v6 */
    /* JADX WARN: Type inference failed for: r4v7 */
    /* JADX WARN: Type inference failed for: r4v8 */
    /* JADX WARN: Type inference failed for: r4v9 */
    /* JADX WARN: Type inference failed for: r5v18 */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v3, types: [int] */
    public final int zza(Object obj) {
        int i;
        ?? r16;
        ?? r5;
        int iZzD;
        int iZzD2;
        int iZzD3;
        int iZzE;
        int iZzD4;
        int iZzD5;
        int iZzd;
        int iZzD6;
        ?? Zzg;
        int size;
        int iZzD7;
        int iZzC;
        int iZzC2;
        ?? ZzD;
        int iZzA;
        ?? ZzD2;
        ?? Zzh;
        int iZze;
        int iZzD8;
        int iZzD9;
        ?? r4;
        ?? r1;
        Unsafe unsafe = zzb;
        int i2 = 1048575;
        boolean z = false;
        int i3 = 1048575;
        ?? r2 = 0;
        int i4 = 0;
        int i5 = 0;
        while (true) {
            int[] iArr = this.zzc;
            if (i4 >= iArr.length) {
                int iZza = i5 + ((zzgyv) obj).zzt.zza();
                if (!this.zzh) {
                    return iZza;
                }
                zzhbh zzhbhVar = ((zzgyr) obj).zza.zza;
                int iZzc = zzhbhVar.zzc();
                int iZzc2 = 0;
                for (int i6 = 0; i6 < iZzc; i6++) {
                    Map.Entry entryZzg = zzhbhVar.zzg(i6);
                    iZzc2 += zzgyk.zzc((zzgyj) ((zzhbd) entryZzg).zza(), entryZzg.getValue());
                }
                for (Map.Entry entry : zzhbhVar.zzd()) {
                    iZzc2 += zzgyk.zzc((zzgyj) entry.getKey(), entry.getValue());
                }
                return iZza + iZzc2;
            }
            int iZzu = zzu(i4);
            int iZzt = zzt(iZzu);
            int i7 = iArr[i4];
            int i8 = iArr[i4 + 2];
            int i9 = i8 & i2;
            if (iZzt <= 17) {
                if (i9 != i3) {
                    r1 = i9 == i2 ? z : unsafe.getInt(obj, i9);
                    i3 = i9;
                }
                i = i3;
                r16 = r1;
                r5 = 1 << (i8 >>> 20);
            } else {
                i = i3;
                r16 = r2 == true ? 1 : 0;
                r5 = z;
            }
            int i10 = iZzu & i2;
            if (iZzt >= zzgyl.zzJ.zza()) {
                zzgyl.zzW.zza();
            }
            long j = i10;
            switch (iZzt) {
                case 0:
                    if (zzO(obj, i4, i, r16 == true ? 1 : 0, r5)) {
                        iZzD = zzgya.zzD(i7 << 3);
                        Zzh = iZzD + 8;
                        i5 += Zzh;
                    }
                    i4 += 3;
                    i3 = i;
                    r2 = r16;
                    i2 = 1048575;
                    z = false;
                    break;
                case 1:
                    if (zzO(obj, i4, i, r16 == true ? 1 : 0, r5)) {
                        iZzD2 = zzgya.zzD(i7 << 3);
                        Zzh = iZzD2 + 4;
                        i5 += Zzh;
                    }
                    i4 += 3;
                    i3 = i;
                    r2 = r16;
                    i2 = 1048575;
                    z = false;
                    break;
                case 2:
                    if (zzO(obj, i4, i, r16 == true ? 1 : 0, r5)) {
                        long j2 = unsafe.getLong(obj, j);
                        iZzD3 = zzgya.zzD(i7 << 3);
                        iZzE = zzgya.zzE(j2);
                        Zzh = iZzD3 + iZzE;
                        i5 += Zzh;
                    }
                    i4 += 3;
                    i3 = i;
                    r2 = r16;
                    i2 = 1048575;
                    z = false;
                    break;
                case 3:
                    if (zzO(obj, i4, i, r16 == true ? 1 : 0, r5)) {
                        long j3 = unsafe.getLong(obj, j);
                        iZzD3 = zzgya.zzD(i7 << 3);
                        iZzE = zzgya.zzE(j3);
                        Zzh = iZzD3 + iZzE;
                        i5 += Zzh;
                    }
                    i4 += 3;
                    i3 = i;
                    r2 = r16;
                    i2 = 1048575;
                    z = false;
                    break;
                case 4:
                    if (zzO(obj, i4, i, r16 == true ? 1 : 0, r5)) {
                        long j4 = unsafe.getInt(obj, j);
                        iZzD3 = zzgya.zzD(i7 << 3);
                        iZzE = zzgya.zzE(j4);
                        Zzh = iZzD3 + iZzE;
                        i5 += Zzh;
                    }
                    i4 += 3;
                    i3 = i;
                    r2 = r16;
                    i2 = 1048575;
                    z = false;
                    break;
                case 5:
                    if (zzO(obj, i4, i, r16 == true ? 1 : 0, r5)) {
                        iZzD = zzgya.zzD(i7 << 3);
                        Zzh = iZzD + 8;
                        i5 += Zzh;
                    }
                    i4 += 3;
                    i3 = i;
                    r2 = r16;
                    i2 = 1048575;
                    z = false;
                    break;
                case 6:
                    if (zzO(obj, i4, i, r16 == true ? 1 : 0, r5)) {
                        iZzD2 = zzgya.zzD(i7 << 3);
                        Zzh = iZzD2 + 4;
                        i5 += Zzh;
                    }
                    i4 += 3;
                    i3 = i;
                    r2 = r16;
                    i2 = 1048575;
                    z = false;
                    break;
                case 7:
                    if (zzO(obj, i4, i, r16 == true ? 1 : 0, r5)) {
                        iZzD4 = zzgya.zzD(i7 << 3);
                        Zzh = iZzD4 + 1;
                        i5 += Zzh;
                    }
                    i4 += 3;
                    i3 = i;
                    r2 = r16;
                    i2 = 1048575;
                    z = false;
                    break;
                case 8:
                    if (zzO(obj, i4, i, r16 == true ? 1 : 0, r5)) {
                        int i11 = i7 << 3;
                        Object object = unsafe.getObject(obj, j);
                        if (object instanceof zzgxn) {
                            iZzD5 = zzgya.zzD(i11);
                            iZzd = ((zzgxn) object).zzd();
                            iZzD6 = zzgya.zzD(iZzd);
                            Zzh = iZzD5 + iZzD6 + iZzd;
                            i5 += Zzh;
                        } else {
                            iZzD3 = zzgya.zzD(i11);
                            iZzE = zzgya.zzC((String) object);
                            Zzh = iZzD3 + iZzE;
                            i5 += Zzh;
                        }
                    }
                    i4 += 3;
                    i3 = i;
                    r2 = r16;
                    i2 = 1048575;
                    z = false;
                    break;
                case 9:
                    if (zzO(obj, i4, i, r16 == true ? 1 : 0, r5)) {
                        Zzh = zzhbb.zzh(i7, unsafe.getObject(obj, j), zzx(i4));
                        i5 += Zzh;
                    }
                    i4 += 3;
                    i3 = i;
                    r2 = r16;
                    i2 = 1048575;
                    z = false;
                    break;
                case 10:
                    if (zzO(obj, i4, i, r16 == true ? 1 : 0, r5)) {
                        zzgxn zzgxnVar = (zzgxn) unsafe.getObject(obj, j);
                        iZzD5 = zzgya.zzD(i7 << 3);
                        iZzd = zzgxnVar.zzd();
                        iZzD6 = zzgya.zzD(iZzd);
                        Zzh = iZzD5 + iZzD6 + iZzd;
                        i5 += Zzh;
                    }
                    i4 += 3;
                    i3 = i;
                    r2 = r16;
                    i2 = 1048575;
                    z = false;
                    break;
                case 11:
                    if (zzO(obj, i4, i, r16 == true ? 1 : 0, r5)) {
                        int i12 = unsafe.getInt(obj, j);
                        iZzD3 = zzgya.zzD(i7 << 3);
                        iZzE = zzgya.zzD(i12);
                        Zzh = iZzD3 + iZzE;
                        i5 += Zzh;
                    }
                    i4 += 3;
                    i3 = i;
                    r2 = r16;
                    i2 = 1048575;
                    z = false;
                    break;
                case 12:
                    if (zzO(obj, i4, i, r16 == true ? 1 : 0, r5)) {
                        long j5 = unsafe.getInt(obj, j);
                        iZzD3 = zzgya.zzD(i7 << 3);
                        iZzE = zzgya.zzE(j5);
                        Zzh = iZzD3 + iZzE;
                        i5 += Zzh;
                    }
                    i4 += 3;
                    i3 = i;
                    r2 = r16;
                    i2 = 1048575;
                    z = false;
                    break;
                case 13:
                    if (zzO(obj, i4, i, r16 == true ? 1 : 0, r5)) {
                        iZzD2 = zzgya.zzD(i7 << 3);
                        Zzh = iZzD2 + 4;
                        i5 += Zzh;
                    }
                    i4 += 3;
                    i3 = i;
                    r2 = r16;
                    i2 = 1048575;
                    z = false;
                    break;
                case 14:
                    if (zzO(obj, i4, i, r16 == true ? 1 : 0, r5)) {
                        iZzD = zzgya.zzD(i7 << 3);
                        Zzh = iZzD + 8;
                        i5 += Zzh;
                    }
                    i4 += 3;
                    i3 = i;
                    r2 = r16;
                    i2 = 1048575;
                    z = false;
                    break;
                case 15:
                    if (zzO(obj, i4, i, r16 == true ? 1 : 0, r5)) {
                        int i13 = unsafe.getInt(obj, j);
                        iZzD3 = zzgya.zzD(i7 << 3);
                        iZzE = zzgya.zzD((i13 >> 31) ^ (i13 + i13));
                        Zzh = iZzD3 + iZzE;
                        i5 += Zzh;
                    }
                    i4 += 3;
                    i3 = i;
                    r2 = r16;
                    i2 = 1048575;
                    z = false;
                    break;
                case 16:
                    if (zzO(obj, i4, i, r16 == true ? 1 : 0, r5)) {
                        long j6 = unsafe.getLong(obj, j);
                        iZzD3 = zzgya.zzD(i7 << 3);
                        iZzE = zzgya.zzE((j6 >> 63) ^ (j6 + j6));
                        Zzh = iZzD3 + iZzE;
                        i5 += Zzh;
                    }
                    i4 += 3;
                    i3 = i;
                    r2 = r16;
                    i2 = 1048575;
                    z = false;
                    break;
                case 17:
                    if (zzO(obj, i4, i, r16 == true ? 1 : 0, r5)) {
                        Zzh = zzgya.zzy(i7, (zzhag) unsafe.getObject(obj, j), zzx(i4));
                        i5 += Zzh;
                    }
                    i4 += 3;
                    i3 = i;
                    r2 = r16;
                    i2 = 1048575;
                    z = false;
                    break;
                case 18:
                    Zzh = zzhbb.zzd(i7, (List) unsafe.getObject(obj, j), z);
                    i5 += Zzh;
                    i4 += 3;
                    i3 = i;
                    r2 = r16;
                    i2 = 1048575;
                    z = false;
                    break;
                case 19:
                    Zzh = zzhbb.zzb(i7, (List) unsafe.getObject(obj, j), z);
                    i5 += Zzh;
                    i4 += 3;
                    i3 = i;
                    r2 = r16;
                    i2 = 1048575;
                    z = false;
                    break;
                case 20:
                    List list = (List) unsafe.getObject(obj, j);
                    int i14 = zzhbb.zza;
                    if (list.size() == 0) {
                        Zzg = z;
                    } else {
                        Zzg = zzhbb.zzg(list) + (list.size() * zzgya.zzD(i7 << 3));
                    }
                    i5 += Zzg;
                    i4 += 3;
                    i3 = i;
                    r2 = r16;
                    i2 = 1048575;
                    z = false;
                    break;
                case 21:
                    List list2 = (List) unsafe.getObject(obj, j);
                    int i15 = zzhbb.zza;
                    size = list2.size();
                    if (size == 0) {
                        Zzh = z;
                    } else {
                        iZzD3 = zzhbb.zzl(list2);
                        iZzD7 = zzgya.zzD(i7 << 3);
                        iZzE = size * iZzD7;
                        Zzh = iZzD3 + iZzE;
                    }
                    i5 += Zzh;
                    i4 += 3;
                    i3 = i;
                    r2 = r16;
                    i2 = 1048575;
                    z = false;
                    break;
                case 22:
                    List list3 = (List) unsafe.getObject(obj, j);
                    int i16 = zzhbb.zza;
                    size = list3.size();
                    if (size == 0) {
                        Zzh = z;
                    } else {
                        iZzD3 = zzhbb.zzf(list3);
                        iZzD7 = zzgya.zzD(i7 << 3);
                        iZzE = size * iZzD7;
                        Zzh = iZzD3 + iZzE;
                    }
                    i5 += Zzh;
                    i4 += 3;
                    i3 = i;
                    r2 = r16;
                    i2 = 1048575;
                    z = false;
                    break;
                case 23:
                    Zzh = zzhbb.zzd(i7, (List) unsafe.getObject(obj, j), z);
                    i5 += Zzh;
                    i4 += 3;
                    i3 = i;
                    r2 = r16;
                    i2 = 1048575;
                    z = false;
                    break;
                case 24:
                    Zzh = zzhbb.zzb(i7, (List) unsafe.getObject(obj, j), z);
                    i5 += Zzh;
                    i4 += 3;
                    i3 = i;
                    r2 = r16;
                    i2 = 1048575;
                    z = false;
                    break;
                case 25:
                    List list4 = (List) unsafe.getObject(obj, j);
                    int i17 = zzhbb.zza;
                    int size2 = list4.size();
                    if (size2 == 0) {
                        Zzh = z;
                    } else {
                        Zzh = size2 * (zzgya.zzD(i7 << 3) + 1);
                    }
                    i5 += Zzh;
                    i4 += 3;
                    i3 = i;
                    r2 = r16;
                    i2 = 1048575;
                    z = false;
                    break;
                case 26:
                    ?? r0 = (List) unsafe.getObject(obj, j);
                    int i18 = zzhbb.zza;
                    int size3 = r0.size();
                    if (size3 == 0) {
                        Zzg = z;
                    } else {
                        int iZzD10 = zzgya.zzD(i7 << 3) * size3;
                        if (r0 instanceof zzgzs) {
                            zzgzs zzgzsVar = (zzgzs) r0;
                            Zzg = iZzD10;
                            for (?? r3 = z; r3 < size3; r3++) {
                                Object objZzc = zzgzsVar.zzc();
                                if (objZzc instanceof zzgxn) {
                                    int iZzd2 = ((zzgxn) objZzc).zzd();
                                    iZzC2 = Zzg + zzgya.zzD(iZzd2) + iZzd2;
                                } else {
                                    iZzC2 = Zzg + zzgya.zzC((String) objZzc);
                                }
                                Zzg = iZzC2;
                            }
                        } else {
                            Zzg = iZzD10;
                            for (?? r6 = z; r6 < size3; r6++) {
                                Object obj2 = r0.get(r6);
                                if (obj2 instanceof zzgxn) {
                                    int iZzd3 = ((zzgxn) obj2).zzd();
                                    iZzC = Zzg + zzgya.zzD(iZzd3) + iZzd3;
                                } else {
                                    iZzC = Zzg + zzgya.zzC((String) obj2);
                                }
                                Zzg = iZzC;
                            }
                        }
                    }
                    i5 += Zzg;
                    i4 += 3;
                    i3 = i;
                    r2 = r16;
                    i2 = 1048575;
                    z = false;
                    break;
                case 27:
                    ?? r7 = (List) unsafe.getObject(obj, j);
                    zzhaz zzhazVarZzx = zzx(i4);
                    int i19 = zzhbb.zza;
                    int size4 = r7.size();
                    if (size4 == 0) {
                        ZzD = z;
                    } else {
                        ZzD = zzgya.zzD(i7 << 3) * size4;
                        for (?? r8 = z; r8 < size4; r8++) {
                            Object obj3 = r7.get(r8);
                            if (obj3 instanceof zzgzr) {
                                int iZza2 = ((zzgzr) obj3).zza();
                                iZzA = (ZzD == true ? 1 : 0) + zzgya.zzD(iZza2) + iZza2;
                            } else {
                                iZzA = (ZzD == true ? 1 : 0) + zzgya.zzA((zzhag) obj3, zzhazVarZzx);
                            }
                            ZzD = iZzA;
                        }
                    }
                    i5 += ZzD;
                    i4 += 3;
                    i3 = i;
                    r2 = r16;
                    i2 = 1048575;
                    z = false;
                    break;
                case 28:
                    ?? r9 = (List) unsafe.getObject(obj, j);
                    int i20 = zzhbb.zza;
                    int size5 = r9.size();
                    if (size5 == 0) {
                        ZzD2 = z;
                    } else {
                        ZzD2 = size5 * zzgya.zzD(i7 << 3);
                        for (?? r10 = z; r10 < r9.size(); r10++) {
                            int iZzd4 = ((zzgxn) r9.get(r10)).zzd();
                            ZzD2 += zzgya.zzD(iZzd4) + iZzd4;
                        }
                    }
                    i5 += ZzD2;
                    i4 += 3;
                    i3 = i;
                    r2 = r16;
                    i2 = 1048575;
                    z = false;
                    break;
                case 29:
                    List list5 = (List) unsafe.getObject(obj, j);
                    int i21 = zzhbb.zza;
                    size = list5.size();
                    if (size == 0) {
                        Zzh = z;
                    } else {
                        iZzD3 = zzhbb.zzk(list5);
                        iZzD7 = zzgya.zzD(i7 << 3);
                        iZzE = size * iZzD7;
                        Zzh = iZzD3 + iZzE;
                    }
                    i5 += Zzh;
                    i4 += 3;
                    i3 = i;
                    r2 = r16;
                    i2 = 1048575;
                    z = false;
                    break;
                case 30:
                    List list6 = (List) unsafe.getObject(obj, j);
                    int i22 = zzhbb.zza;
                    size = list6.size();
                    if (size == 0) {
                        Zzh = z;
                    } else {
                        iZzD3 = zzhbb.zza(list6);
                        iZzD7 = zzgya.zzD(i7 << 3);
                        iZzE = size * iZzD7;
                        Zzh = iZzD3 + iZzE;
                    }
                    i5 += Zzh;
                    i4 += 3;
                    i3 = i;
                    r2 = r16;
                    i2 = 1048575;
                    z = false;
                    break;
                case 31:
                    Zzh = zzhbb.zzb(i7, (List) unsafe.getObject(obj, j), z);
                    i5 += Zzh;
                    i4 += 3;
                    i3 = i;
                    r2 = r16;
                    i2 = 1048575;
                    z = false;
                    break;
                case 32:
                    Zzh = zzhbb.zzd(i7, (List) unsafe.getObject(obj, j), z);
                    i5 += Zzh;
                    i4 += 3;
                    i3 = i;
                    r2 = r16;
                    i2 = 1048575;
                    z = false;
                    break;
                case 33:
                    List list7 = (List) unsafe.getObject(obj, j);
                    int i23 = zzhbb.zza;
                    size = list7.size();
                    if (size == 0) {
                        Zzh = z;
                    } else {
                        iZzD3 = zzhbb.zzi(list7);
                        iZzD7 = zzgya.zzD(i7 << 3);
                        iZzE = size * iZzD7;
                        Zzh = iZzD3 + iZzE;
                    }
                    i5 += Zzh;
                    i4 += 3;
                    i3 = i;
                    r2 = r16;
                    i2 = 1048575;
                    z = false;
                    break;
                case 34:
                    List list8 = (List) unsafe.getObject(obj, j);
                    int i24 = zzhbb.zza;
                    size = list8.size();
                    if (size == 0) {
                        Zzh = z;
                    } else {
                        iZzD3 = zzhbb.zzj(list8);
                        iZzD7 = zzgya.zzD(i7 << 3);
                        iZzE = size * iZzD7;
                        Zzh = iZzD3 + iZzE;
                    }
                    i5 += Zzh;
                    i4 += 3;
                    i3 = i;
                    r2 = r16;
                    i2 = 1048575;
                    z = false;
                    break;
                case 35:
                    iZze = zzhbb.zze((List) unsafe.getObject(obj, j));
                    if (iZze > 0) {
                        iZzD8 = zzgya.zzD(i7 << 3);
                        iZzD9 = zzgya.zzD(iZze);
                        ZzD2 = iZzD8 + iZzD9 + iZze;
                        i5 += ZzD2;
                    }
                    i4 += 3;
                    i3 = i;
                    r2 = r16;
                    i2 = 1048575;
                    z = false;
                    break;
                case 36:
                    iZze = zzhbb.zzc((List) unsafe.getObject(obj, j));
                    if (iZze > 0) {
                        iZzD8 = zzgya.zzD(i7 << 3);
                        iZzD9 = zzgya.zzD(iZze);
                        ZzD2 = iZzD8 + iZzD9 + iZze;
                        i5 += ZzD2;
                    }
                    i4 += 3;
                    i3 = i;
                    r2 = r16;
                    i2 = 1048575;
                    z = false;
                    break;
                case 37:
                    iZze = zzhbb.zzg((List) unsafe.getObject(obj, j));
                    if (iZze > 0) {
                        iZzD8 = zzgya.zzD(i7 << 3);
                        iZzD9 = zzgya.zzD(iZze);
                        ZzD2 = iZzD8 + iZzD9 + iZze;
                        i5 += ZzD2;
                    }
                    i4 += 3;
                    i3 = i;
                    r2 = r16;
                    i2 = 1048575;
                    z = false;
                    break;
                case 38:
                    iZze = zzhbb.zzl((List) unsafe.getObject(obj, j));
                    if (iZze > 0) {
                        iZzD8 = zzgya.zzD(i7 << 3);
                        iZzD9 = zzgya.zzD(iZze);
                        ZzD2 = iZzD8 + iZzD9 + iZze;
                        i5 += ZzD2;
                    }
                    i4 += 3;
                    i3 = i;
                    r2 = r16;
                    i2 = 1048575;
                    z = false;
                    break;
                case 39:
                    iZze = zzhbb.zzf((List) unsafe.getObject(obj, j));
                    if (iZze > 0) {
                        iZzD8 = zzgya.zzD(i7 << 3);
                        iZzD9 = zzgya.zzD(iZze);
                        ZzD2 = iZzD8 + iZzD9 + iZze;
                        i5 += ZzD2;
                    }
                    i4 += 3;
                    i3 = i;
                    r2 = r16;
                    i2 = 1048575;
                    z = false;
                    break;
                case 40:
                    iZze = zzhbb.zze((List) unsafe.getObject(obj, j));
                    if (iZze > 0) {
                        iZzD8 = zzgya.zzD(i7 << 3);
                        iZzD9 = zzgya.zzD(iZze);
                        ZzD2 = iZzD8 + iZzD9 + iZze;
                        i5 += ZzD2;
                    }
                    i4 += 3;
                    i3 = i;
                    r2 = r16;
                    i2 = 1048575;
                    z = false;
                    break;
                case 41:
                    iZze = zzhbb.zzc((List) unsafe.getObject(obj, j));
                    if (iZze > 0) {
                        iZzD8 = zzgya.zzD(i7 << 3);
                        iZzD9 = zzgya.zzD(iZze);
                        ZzD2 = iZzD8 + iZzD9 + iZze;
                        i5 += ZzD2;
                    }
                    i4 += 3;
                    i3 = i;
                    r2 = r16;
                    i2 = 1048575;
                    z = false;
                    break;
                case 42:
                    List list9 = (List) unsafe.getObject(obj, j);
                    int i25 = zzhbb.zza;
                    iZze = list9.size();
                    if (iZze > 0) {
                        iZzD8 = zzgya.zzD(i7 << 3);
                        iZzD9 = zzgya.zzD(iZze);
                        ZzD2 = iZzD8 + iZzD9 + iZze;
                        i5 += ZzD2;
                    }
                    i4 += 3;
                    i3 = i;
                    r2 = r16;
                    i2 = 1048575;
                    z = false;
                    break;
                case 43:
                    iZze = zzhbb.zzk((List) unsafe.getObject(obj, j));
                    if (iZze > 0) {
                        iZzD8 = zzgya.zzD(i7 << 3);
                        iZzD9 = zzgya.zzD(iZze);
                        ZzD2 = iZzD8 + iZzD9 + iZze;
                        i5 += ZzD2;
                    }
                    i4 += 3;
                    i3 = i;
                    r2 = r16;
                    i2 = 1048575;
                    z = false;
                    break;
                case 44:
                    iZze = zzhbb.zza((List) unsafe.getObject(obj, j));
                    if (iZze > 0) {
                        iZzD8 = zzgya.zzD(i7 << 3);
                        iZzD9 = zzgya.zzD(iZze);
                        ZzD2 = iZzD8 + iZzD9 + iZze;
                        i5 += ZzD2;
                    }
                    i4 += 3;
                    i3 = i;
                    r2 = r16;
                    i2 = 1048575;
                    z = false;
                    break;
                case 45:
                    iZze = zzhbb.zzc((List) unsafe.getObject(obj, j));
                    if (iZze > 0) {
                        iZzD8 = zzgya.zzD(i7 << 3);
                        iZzD9 = zzgya.zzD(iZze);
                        ZzD2 = iZzD8 + iZzD9 + iZze;
                        i5 += ZzD2;
                    }
                    i4 += 3;
                    i3 = i;
                    r2 = r16;
                    i2 = 1048575;
                    z = false;
                    break;
                case 46:
                    iZze = zzhbb.zze((List) unsafe.getObject(obj, j));
                    if (iZze > 0) {
                        iZzD8 = zzgya.zzD(i7 << 3);
                        iZzD9 = zzgya.zzD(iZze);
                        ZzD2 = iZzD8 + iZzD9 + iZze;
                        i5 += ZzD2;
                    }
                    i4 += 3;
                    i3 = i;
                    r2 = r16;
                    i2 = 1048575;
                    z = false;
                    break;
                case 47:
                    iZze = zzhbb.zzi((List) unsafe.getObject(obj, j));
                    if (iZze > 0) {
                        iZzD8 = zzgya.zzD(i7 << 3);
                        iZzD9 = zzgya.zzD(iZze);
                        ZzD2 = iZzD8 + iZzD9 + iZze;
                        i5 += ZzD2;
                    }
                    i4 += 3;
                    i3 = i;
                    r2 = r16;
                    i2 = 1048575;
                    z = false;
                    break;
                case 48:
                    iZze = zzhbb.zzj((List) unsafe.getObject(obj, j));
                    if (iZze > 0) {
                        iZzD8 = zzgya.zzD(i7 << 3);
                        iZzD9 = zzgya.zzD(iZze);
                        ZzD2 = iZzD8 + iZzD9 + iZze;
                        i5 += ZzD2;
                    }
                    i4 += 3;
                    i3 = i;
                    r2 = r16;
                    i2 = 1048575;
                    z = false;
                    break;
                case 49:
                    ?? r11 = (List) unsafe.getObject(obj, j);
                    zzhaz zzhazVarZzx2 = zzx(i4);
                    int i26 = zzhbb.zza;
                    int size6 = r11.size();
                    if (size6 == 0) {
                        r4 = z;
                    } else {
                        boolean z2 = z;
                        r4 = z2;
                        ?? r12 = z2;
                        while (r12 < size6) {
                            int iZzy = zzgya.zzy(i7, (zzhag) r11.get(r12), zzhazVarZzx2);
                            r12++;
                            r4 = (r4 == true ? 1 : 0) + iZzy;
                        }
                    }
                    i5 += r4;
                    i4 += 3;
                    i3 = i;
                    r2 = r16;
                    i2 = 1048575;
                    z = false;
                    break;
                case 50:
                    zzhaa zzhaaVar = (zzhaa) unsafe.getObject(obj, j);
                    if (zzhaaVar.isEmpty()) {
                        continue;
                    } else {
                        Iterator it = zzhaaVar.entrySet().iterator();
                        if (it.hasNext()) {
                            Map.Entry entry2 = (Map.Entry) it.next();
                            entry2.getKey();
                            entry2.getValue();
                            throw null;
                        }
                    }
                    i4 += 3;
                    i3 = i;
                    r2 = r16;
                    i2 = 1048575;
                    z = false;
                case 51:
                    if (zzR(obj, i7, i4)) {
                        iZzD = zzgya.zzD(i7 << 3);
                        Zzh = iZzD + 8;
                        i5 += Zzh;
                    }
                    i4 += 3;
                    i3 = i;
                    r2 = r16;
                    i2 = 1048575;
                    z = false;
                    break;
                case 52:
                    if (zzR(obj, i7, i4)) {
                        iZzD2 = zzgya.zzD(i7 << 3);
                        Zzh = iZzD2 + 4;
                        i5 += Zzh;
                    }
                    i4 += 3;
                    i3 = i;
                    r2 = r16;
                    i2 = 1048575;
                    z = false;
                    break;
                case 53:
                    if (zzR(obj, i7, i4)) {
                        long jZzv = zzv(obj, j);
                        iZzD3 = zzgya.zzD(i7 << 3);
                        iZzE = zzgya.zzE(jZzv);
                        Zzh = iZzD3 + iZzE;
                        i5 += Zzh;
                    }
                    i4 += 3;
                    i3 = i;
                    r2 = r16;
                    i2 = 1048575;
                    z = false;
                    break;
                case 54:
                    if (zzR(obj, i7, i4)) {
                        long jZzv2 = zzv(obj, j);
                        iZzD3 = zzgya.zzD(i7 << 3);
                        iZzE = zzgya.zzE(jZzv2);
                        Zzh = iZzD3 + iZzE;
                        i5 += Zzh;
                    }
                    i4 += 3;
                    i3 = i;
                    r2 = r16;
                    i2 = 1048575;
                    z = false;
                    break;
                case 55:
                    if (zzR(obj, i7, i4)) {
                        long jZzp = zzp(obj, j);
                        iZzD3 = zzgya.zzD(i7 << 3);
                        iZzE = zzgya.zzE(jZzp);
                        Zzh = iZzD3 + iZzE;
                        i5 += Zzh;
                    }
                    i4 += 3;
                    i3 = i;
                    r2 = r16;
                    i2 = 1048575;
                    z = false;
                    break;
                case 56:
                    if (zzR(obj, i7, i4)) {
                        iZzD = zzgya.zzD(i7 << 3);
                        Zzh = iZzD + 8;
                        i5 += Zzh;
                    }
                    i4 += 3;
                    i3 = i;
                    r2 = r16;
                    i2 = 1048575;
                    z = false;
                    break;
                case 57:
                    if (zzR(obj, i7, i4)) {
                        iZzD2 = zzgya.zzD(i7 << 3);
                        Zzh = iZzD2 + 4;
                        i5 += Zzh;
                    }
                    i4 += 3;
                    i3 = i;
                    r2 = r16;
                    i2 = 1048575;
                    z = false;
                    break;
                case 58:
                    if (zzR(obj, i7, i4)) {
                        iZzD4 = zzgya.zzD(i7 << 3);
                        Zzh = iZzD4 + 1;
                        i5 += Zzh;
                    }
                    i4 += 3;
                    i3 = i;
                    r2 = r16;
                    i2 = 1048575;
                    z = false;
                    break;
                case 59:
                    if (zzR(obj, i7, i4)) {
                        int i27 = i7 << 3;
                        Object object2 = unsafe.getObject(obj, j);
                        if (object2 instanceof zzgxn) {
                            iZzD5 = zzgya.zzD(i27);
                            iZzd = ((zzgxn) object2).zzd();
                            iZzD6 = zzgya.zzD(iZzd);
                            Zzh = iZzD5 + iZzD6 + iZzd;
                            i5 += Zzh;
                        } else {
                            iZzD3 = zzgya.zzD(i27);
                            iZzE = zzgya.zzC((String) object2);
                            Zzh = iZzD3 + iZzE;
                            i5 += Zzh;
                        }
                    }
                    i4 += 3;
                    i3 = i;
                    r2 = r16;
                    i2 = 1048575;
                    z = false;
                    break;
                case 60:
                    if (zzR(obj, i7, i4)) {
                        Zzh = zzhbb.zzh(i7, unsafe.getObject(obj, j), zzx(i4));
                        i5 += Zzh;
                    }
                    i4 += 3;
                    i3 = i;
                    r2 = r16;
                    i2 = 1048575;
                    z = false;
                    break;
                case 61:
                    if (zzR(obj, i7, i4)) {
                        zzgxn zzgxnVar2 = (zzgxn) unsafe.getObject(obj, j);
                        iZzD5 = zzgya.zzD(i7 << 3);
                        iZzd = zzgxnVar2.zzd();
                        iZzD6 = zzgya.zzD(iZzd);
                        Zzh = iZzD5 + iZzD6 + iZzd;
                        i5 += Zzh;
                    }
                    i4 += 3;
                    i3 = i;
                    r2 = r16;
                    i2 = 1048575;
                    z = false;
                    break;
                case 62:
                    if (zzR(obj, i7, i4)) {
                        int iZzp = zzp(obj, j);
                        iZzD3 = zzgya.zzD(i7 << 3);
                        iZzE = zzgya.zzD(iZzp);
                        Zzh = iZzD3 + iZzE;
                        i5 += Zzh;
                    }
                    i4 += 3;
                    i3 = i;
                    r2 = r16;
                    i2 = 1048575;
                    z = false;
                    break;
                case 63:
                    if (zzR(obj, i7, i4)) {
                        long jZzp2 = zzp(obj, j);
                        iZzD3 = zzgya.zzD(i7 << 3);
                        iZzE = zzgya.zzE(jZzp2);
                        Zzh = iZzD3 + iZzE;
                        i5 += Zzh;
                    }
                    i4 += 3;
                    i3 = i;
                    r2 = r16;
                    i2 = 1048575;
                    z = false;
                    break;
                case 64:
                    if (zzR(obj, i7, i4)) {
                        iZzD2 = zzgya.zzD(i7 << 3);
                        Zzh = iZzD2 + 4;
                        i5 += Zzh;
                    }
                    i4 += 3;
                    i3 = i;
                    r2 = r16;
                    i2 = 1048575;
                    z = false;
                    break;
                case 65:
                    if (zzR(obj, i7, i4)) {
                        iZzD = zzgya.zzD(i7 << 3);
                        Zzh = iZzD + 8;
                        i5 += Zzh;
                    }
                    i4 += 3;
                    i3 = i;
                    r2 = r16;
                    i2 = 1048575;
                    z = false;
                    break;
                case 66:
                    if (zzR(obj, i7, i4)) {
                        int iZzp2 = zzp(obj, j);
                        iZzD3 = zzgya.zzD(i7 << 3);
                        iZzE = zzgya.zzD((iZzp2 >> 31) ^ (iZzp2 + iZzp2));
                        Zzh = iZzD3 + iZzE;
                        i5 += Zzh;
                    }
                    i4 += 3;
                    i3 = i;
                    r2 = r16;
                    i2 = 1048575;
                    z = false;
                    break;
                case 67:
                    if (zzR(obj, i7, i4)) {
                        long jZzv3 = zzv(obj, j);
                        iZzD3 = zzgya.zzD(i7 << 3);
                        iZzE = zzgya.zzE((jZzv3 >> 63) ^ (jZzv3 + jZzv3));
                        Zzh = iZzD3 + iZzE;
                        i5 += Zzh;
                    }
                    i4 += 3;
                    i3 = i;
                    r2 = r16;
                    i2 = 1048575;
                    z = false;
                    break;
                case 68:
                    if (zzR(obj, i7, i4)) {
                        Zzh = zzgya.zzy(i7, (zzhag) unsafe.getObject(obj, j), zzx(i4));
                        i5 += Zzh;
                    }
                    i4 += 3;
                    i3 = i;
                    r2 = r16;
                    i2 = 1048575;
                    z = false;
                    break;
                default:
                    i4 += 3;
                    i3 = i;
                    r2 = r16;
                    i2 = 1048575;
                    z = false;
                    break;
            }
        }
    }

    public final int zzb(Object obj) {
        int i;
        long jDoubleToLongBits;
        int iFloatToIntBits;
        int i2;
        int i3 = 0;
        int i4 = 0;
        while (true) {
            int[] iArr = this.zzc;
            if (i3 >= iArr.length) {
                int iHashCode = (i4 * 53) + ((zzgyv) obj).zzt.hashCode();
                return this.zzh ? (iHashCode * 53) + ((zzgyr) obj).zza.zza.hashCode() : iHashCode;
            }
            int iZzu = zzu(i3);
            int i5 = 1048575 & iZzu;
            int iZzt = zzt(iZzu);
            int i6 = iArr[i3];
            long j = i5;
            int iHashCode2 = 37;
            switch (iZzt) {
                case 0:
                    i = i4 * 53;
                    jDoubleToLongBits = Double.doubleToLongBits(zzhbs.zzb(obj, j));
                    Charset charset = zzgzi.zza;
                    iFloatToIntBits = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                    i4 = i + iFloatToIntBits;
                    break;
                case 1:
                    i = i4 * 53;
                    iFloatToIntBits = Float.floatToIntBits(zzhbs.zzc(obj, j));
                    i4 = i + iFloatToIntBits;
                    break;
                case 2:
                    i = i4 * 53;
                    jDoubleToLongBits = zzhbs.zzf(obj, j);
                    Charset charset2 = zzgzi.zza;
                    iFloatToIntBits = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                    i4 = i + iFloatToIntBits;
                    break;
                case 3:
                    i = i4 * 53;
                    jDoubleToLongBits = zzhbs.zzf(obj, j);
                    Charset charset3 = zzgzi.zza;
                    iFloatToIntBits = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                    i4 = i + iFloatToIntBits;
                    break;
                case 4:
                    i = i4 * 53;
                    iFloatToIntBits = zzhbs.zzd(obj, j);
                    i4 = i + iFloatToIntBits;
                    break;
                case 5:
                    i = i4 * 53;
                    jDoubleToLongBits = zzhbs.zzf(obj, j);
                    Charset charset4 = zzgzi.zza;
                    iFloatToIntBits = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                    i4 = i + iFloatToIntBits;
                    break;
                case 6:
                    i = i4 * 53;
                    iFloatToIntBits = zzhbs.zzd(obj, j);
                    i4 = i + iFloatToIntBits;
                    break;
                case 7:
                    i = i4 * 53;
                    iFloatToIntBits = zzgzi.zza(zzhbs.zzz(obj, j));
                    i4 = i + iFloatToIntBits;
                    break;
                case 8:
                    i = i4 * 53;
                    iFloatToIntBits = ((String) zzhbs.zzh(obj, j)).hashCode();
                    i4 = i + iFloatToIntBits;
                    break;
                case 9:
                    i2 = i4 * 53;
                    Object objZzh = zzhbs.zzh(obj, j);
                    if (objZzh != null) {
                        iHashCode2 = objZzh.hashCode();
                    }
                    i4 = i2 + iHashCode2;
                    break;
                case 10:
                    i = i4 * 53;
                    iFloatToIntBits = zzhbs.zzh(obj, j).hashCode();
                    i4 = i + iFloatToIntBits;
                    break;
                case 11:
                    i = i4 * 53;
                    iFloatToIntBits = zzhbs.zzd(obj, j);
                    i4 = i + iFloatToIntBits;
                    break;
                case 12:
                    i = i4 * 53;
                    iFloatToIntBits = zzhbs.zzd(obj, j);
                    i4 = i + iFloatToIntBits;
                    break;
                case 13:
                    i = i4 * 53;
                    iFloatToIntBits = zzhbs.zzd(obj, j);
                    i4 = i + iFloatToIntBits;
                    break;
                case 14:
                    i = i4 * 53;
                    jDoubleToLongBits = zzhbs.zzf(obj, j);
                    Charset charset5 = zzgzi.zza;
                    iFloatToIntBits = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                    i4 = i + iFloatToIntBits;
                    break;
                case 15:
                    i = i4 * 53;
                    iFloatToIntBits = zzhbs.zzd(obj, j);
                    i4 = i + iFloatToIntBits;
                    break;
                case 16:
                    i = i4 * 53;
                    jDoubleToLongBits = zzhbs.zzf(obj, j);
                    Charset charset6 = zzgzi.zza;
                    iFloatToIntBits = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                    i4 = i + iFloatToIntBits;
                    break;
                case 17:
                    i2 = i4 * 53;
                    Object objZzh2 = zzhbs.zzh(obj, j);
                    if (objZzh2 != null) {
                        iHashCode2 = objZzh2.hashCode();
                    }
                    i4 = i2 + iHashCode2;
                    break;
                case 18:
                case 19:
                case 20:
                case 21:
                case 22:
                case 23:
                case 24:
                case 25:
                case 26:
                case 27:
                case 28:
                case 29:
                case 30:
                case 31:
                case 32:
                case 33:
                case 34:
                case 35:
                case 36:
                case 37:
                case 38:
                case 39:
                case 40:
                case 41:
                case 42:
                case 43:
                case 44:
                case 45:
                case 46:
                case 47:
                case 48:
                case 49:
                    i = i4 * 53;
                    iFloatToIntBits = zzhbs.zzh(obj, j).hashCode();
                    i4 = i + iFloatToIntBits;
                    break;
                case 50:
                    i = i4 * 53;
                    iFloatToIntBits = zzhbs.zzh(obj, j).hashCode();
                    i4 = i + iFloatToIntBits;
                    break;
                case 51:
                    if (zzR(obj, i6, i3)) {
                        i = i4 * 53;
                        jDoubleToLongBits = Double.doubleToLongBits(zzn(obj, j));
                        Charset charset7 = zzgzi.zza;
                        iFloatToIntBits = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                        i4 = i + iFloatToIntBits;
                    }
                    break;
                case 52:
                    if (zzR(obj, i6, i3)) {
                        i = i4 * 53;
                        iFloatToIntBits = Float.floatToIntBits(zzo(obj, j));
                        i4 = i + iFloatToIntBits;
                    }
                    break;
                case 53:
                    if (zzR(obj, i6, i3)) {
                        i = i4 * 53;
                        jDoubleToLongBits = zzv(obj, j);
                        Charset charset8 = zzgzi.zza;
                        iFloatToIntBits = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                        i4 = i + iFloatToIntBits;
                    }
                    break;
                case 54:
                    if (zzR(obj, i6, i3)) {
                        i = i4 * 53;
                        jDoubleToLongBits = zzv(obj, j);
                        Charset charset9 = zzgzi.zza;
                        iFloatToIntBits = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                        i4 = i + iFloatToIntBits;
                    }
                    break;
                case 55:
                    if (zzR(obj, i6, i3)) {
                        i = i4 * 53;
                        iFloatToIntBits = zzp(obj, j);
                        i4 = i + iFloatToIntBits;
                    }
                    break;
                case 56:
                    if (zzR(obj, i6, i3)) {
                        i = i4 * 53;
                        jDoubleToLongBits = zzv(obj, j);
                        Charset charset10 = zzgzi.zza;
                        iFloatToIntBits = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                        i4 = i + iFloatToIntBits;
                    }
                    break;
                case 57:
                    if (zzR(obj, i6, i3)) {
                        i = i4 * 53;
                        iFloatToIntBits = zzp(obj, j);
                        i4 = i + iFloatToIntBits;
                    }
                    break;
                case 58:
                    if (zzR(obj, i6, i3)) {
                        i = i4 * 53;
                        iFloatToIntBits = zzgzi.zza(zzS(obj, j));
                        i4 = i + iFloatToIntBits;
                    }
                    break;
                case 59:
                    if (zzR(obj, i6, i3)) {
                        i = i4 * 53;
                        iFloatToIntBits = ((String) zzhbs.zzh(obj, j)).hashCode();
                        i4 = i + iFloatToIntBits;
                    }
                    break;
                case 60:
                    if (zzR(obj, i6, i3)) {
                        i = i4 * 53;
                        iFloatToIntBits = zzhbs.zzh(obj, j).hashCode();
                        i4 = i + iFloatToIntBits;
                    }
                    break;
                case 61:
                    if (zzR(obj, i6, i3)) {
                        i = i4 * 53;
                        iFloatToIntBits = zzhbs.zzh(obj, j).hashCode();
                        i4 = i + iFloatToIntBits;
                    }
                    break;
                case 62:
                    if (zzR(obj, i6, i3)) {
                        i = i4 * 53;
                        iFloatToIntBits = zzp(obj, j);
                        i4 = i + iFloatToIntBits;
                    }
                    break;
                case 63:
                    if (zzR(obj, i6, i3)) {
                        i = i4 * 53;
                        iFloatToIntBits = zzp(obj, j);
                        i4 = i + iFloatToIntBits;
                    }
                    break;
                case 64:
                    if (zzR(obj, i6, i3)) {
                        i = i4 * 53;
                        iFloatToIntBits = zzp(obj, j);
                        i4 = i + iFloatToIntBits;
                    }
                    break;
                case 65:
                    if (zzR(obj, i6, i3)) {
                        i = i4 * 53;
                        jDoubleToLongBits = zzv(obj, j);
                        Charset charset11 = zzgzi.zza;
                        iFloatToIntBits = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                        i4 = i + iFloatToIntBits;
                    }
                    break;
                case 66:
                    if (zzR(obj, i6, i3)) {
                        i = i4 * 53;
                        iFloatToIntBits = zzp(obj, j);
                        i4 = i + iFloatToIntBits;
                    }
                    break;
                case 67:
                    if (zzR(obj, i6, i3)) {
                        i = i4 * 53;
                        jDoubleToLongBits = zzv(obj, j);
                        Charset charset12 = zzgzi.zza;
                        iFloatToIntBits = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                        i4 = i + iFloatToIntBits;
                    }
                    break;
                case 68:
                    if (zzR(obj, i6, i3)) {
                        i = i4 * 53;
                        iFloatToIntBits = zzhbs.zzh(obj, j).hashCode();
                        i4 = i + iFloatToIntBits;
                    }
                    break;
            }
            i3 += 3;
        }
    }

    /* JADX WARN: Code duplicated, block: B:397:0x08b3 */
    /* JADX WARN: Code duplicated, block: B:441:0x0a2c */
    /* JADX WARN: Code duplicated, block: B:482:0x0b60 */
    /* JADX WARN: Code duplicated, block: B:498:0x0bb6 */
    /* JADX WARN: Code duplicated, block: B:560:0x08b6 */
    /* JADX WARN: Code duplicated, block: B:563:0x0b63 */
    /* JADX WARN: Code duplicated, block: B:603:0x08c7 */
    /* JADX WARN: Code duplicated, block: B:605:0x0b74 */
    public final int zzc(Object obj, byte[] bArr, int i, int i2, int i3, zzgxb zzgxbVar) throws IOException {
        Unsafe unsafe;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        Unsafe unsafe2;
        zzgxb zzgxbVar2;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        int iZzk;
        int i18;
        int i19;
        Unsafe unsafe3;
        int i20;
        int i21;
        int i22;
        int i23;
        int i24;
        int iZzh;
        Object obj2;
        int i25;
        int iZzj;
        int i26;
        zzgxb zzgxbVar3;
        int i27;
        int iZza;
        Object obj3 = obj;
        i2 = i2;
        i3 = i3;
        zzgxb zzgxbVar4 = zzgxbVar;
        zzD(obj);
        Unsafe unsafe4 = zzb;
        int i28 = -1;
        int iZzg = i;
        int i29 = -1;
        int i30 = 0;
        int i31 = 0;
        int i32 = 0;
        int i33 = 1048575;
        while (true) {
            if (iZzg < i2) {
                int i34 = iZzg + 1;
                int i35 = bArr[iZzg];
                if (i35 < 0) {
                    int iZzi = zzgxc.zzi(i35, bArr, i34, zzgxbVar4);
                    i7 = zzgxbVar4.zza;
                    i34 = iZzi;
                } else {
                    i7 = i35;
                }
                int i36 = i7 >>> 3;
                int iZzs = i36 > i29 ? (i36 < this.zze || i36 > this.zzf) ? i28 : zzs(i36, i30 / 3) : zzq(i36);
                int i37 = iZzs;
                if (i37 != i28) {
                    int i38 = i7 & 7;
                    int[] iArr = this.zzc;
                    int i39 = iArr[i37 + 1];
                    int i40 = i36;
                    int iZzt = zzt(i39);
                    long j = i39 & 1048575;
                    int i41 = i7;
                    if (iZzt <= 17) {
                        int i42 = iArr[i37 + 2];
                        int i43 = 1 << (i42 >>> 20);
                        int i44 = 1048575;
                        int i45 = i42 & 1048575;
                        if (i45 != i33) {
                            if (i33 != 1048575) {
                                unsafe4.putInt(obj3, i33, i32);
                                i44 = 1048575;
                            }
                            i32 = i45 == i44 ? 0 : unsafe4.getInt(obj3, i45);
                            i10 = i45;
                        } else {
                            i10 = i33;
                        }
                        switch (iZzt) {
                            case 0:
                                i14 = i37;
                                i15 = i40;
                                i16 = i41;
                                if (i38 == 1) {
                                    iZzg = i34 + 8;
                                    i32 |= i43;
                                    zzhbs.zzr(obj3, j, Double.longBitsToDouble(zzgxc.zzn(bArr, i34)));
                                    i2 = i2;
                                    i3 = i3;
                                    i31 = i16;
                                    i29 = i15;
                                    i30 = i14;
                                    i33 = i10;
                                    i28 = -1;
                                } else {
                                    i32 = i32;
                                    i18 = i16;
                                    i40 = i15;
                                    i19 = i14;
                                    i11 = -1;
                                    i3 = i3;
                                    i9 = i32;
                                    i12 = i19;
                                    i7 = i18;
                                    i8 = i34;
                                    unsafe2 = unsafe4;
                                    zzgxbVar2 = zzgxbVar4;
                                    i13 = i40;
                                }
                                break;
                            case 1:
                                i14 = i37;
                                i15 = i40;
                                i16 = i41;
                                if (i38 == 5) {
                                    iZzg = i34 + 4;
                                    i32 |= i43;
                                    zzhbs.zzs(obj3, j, Float.intBitsToFloat(zzgxc.zzb(bArr, i34)));
                                    i2 = i2;
                                    i3 = i3;
                                    i31 = i16;
                                    i29 = i15;
                                    i30 = i14;
                                    i33 = i10;
                                    i28 = -1;
                                } else {
                                    i32 = i32;
                                    i18 = i16;
                                    i40 = i15;
                                    i19 = i14;
                                    i11 = -1;
                                    i3 = i3;
                                    i9 = i32;
                                    i12 = i19;
                                    i7 = i18;
                                    i8 = i34;
                                    unsafe2 = unsafe4;
                                    zzgxbVar2 = zzgxbVar4;
                                    i13 = i40;
                                }
                                break;
                            case 2:
                            case 3:
                                i14 = i37;
                                i15 = i40;
                                i16 = i41;
                                if (i38 == 0) {
                                    i17 = i32 | i43;
                                    iZzk = zzgxc.zzk(bArr, i34, zzgxbVar4);
                                    unsafe4.putLong(obj, j, zzgxbVar4.zzb);
                                    i2 = i2;
                                    i3 = i3;
                                    i31 = i16;
                                    i29 = i15;
                                    i30 = i14;
                                    i32 = i17;
                                    iZzg = iZzk;
                                    i33 = i10;
                                    i28 = -1;
                                } else {
                                    i32 = i32;
                                    i18 = i16;
                                    i40 = i15;
                                    i19 = i14;
                                    i11 = -1;
                                    i3 = i3;
                                    i9 = i32;
                                    i12 = i19;
                                    i7 = i18;
                                    i8 = i34;
                                    unsafe2 = unsafe4;
                                    zzgxbVar2 = zzgxbVar4;
                                    i13 = i40;
                                }
                                break;
                            case 4:
                            case 11:
                                i14 = i37;
                                i15 = i40;
                                i16 = i41;
                                if (i38 == 0) {
                                    i32 |= i43;
                                    iZzg = zzgxc.zzh(bArr, i34, zzgxbVar4);
                                    unsafe4.putInt(obj3, j, zzgxbVar4.zza);
                                    i2 = i2;
                                    i3 = i3;
                                    i31 = i16;
                                    i29 = i15;
                                    i30 = i14;
                                    i33 = i10;
                                    i28 = -1;
                                } else {
                                    i32 = i32;
                                    i18 = i16;
                                    i40 = i15;
                                    i19 = i14;
                                    i11 = -1;
                                    i3 = i3;
                                    i9 = i32;
                                    i12 = i19;
                                    i7 = i18;
                                    i8 = i34;
                                    unsafe2 = unsafe4;
                                    zzgxbVar2 = zzgxbVar4;
                                    i13 = i40;
                                }
                                break;
                            case 5:
                            case 14:
                                i14 = i37;
                                i15 = i40;
                                i16 = i41;
                                if (i38 == 1) {
                                    iZzk = i34 + 8;
                                    i17 = i32 | i43;
                                    unsafe4.putLong(obj, j, zzgxc.zzn(bArr, i34));
                                    i2 = i2;
                                    i3 = i3;
                                    i31 = i16;
                                    i29 = i15;
                                    i30 = i14;
                                    i32 = i17;
                                    iZzg = iZzk;
                                    i33 = i10;
                                    i28 = -1;
                                } else {
                                    i32 = i32;
                                    i18 = i16;
                                    i40 = i15;
                                    i19 = i14;
                                    i11 = -1;
                                    i3 = i3;
                                    i9 = i32;
                                    i12 = i19;
                                    i7 = i18;
                                    i8 = i34;
                                    unsafe2 = unsafe4;
                                    zzgxbVar2 = zzgxbVar4;
                                    i13 = i40;
                                }
                                break;
                            case 6:
                            case 13:
                                i14 = i37;
                                i15 = i40;
                                i16 = i41;
                                if (i38 == 5) {
                                    iZzg = i34 + 4;
                                    i32 |= i43;
                                    unsafe4.putInt(obj3, j, zzgxc.zzb(bArr, i34));
                                    i2 = i2;
                                    i3 = i3;
                                    i31 = i16;
                                    i29 = i15;
                                    i30 = i14;
                                    i33 = i10;
                                    i28 = -1;
                                } else {
                                    i32 = i32;
                                    i18 = i16;
                                    i40 = i15;
                                    i19 = i14;
                                    i11 = -1;
                                    i3 = i3;
                                    i9 = i32;
                                    i12 = i19;
                                    i7 = i18;
                                    i8 = i34;
                                    unsafe2 = unsafe4;
                                    zzgxbVar2 = zzgxbVar4;
                                    i13 = i40;
                                }
                                break;
                            case 7:
                                i14 = i37;
                                i15 = i40;
                                i16 = i41;
                                if (i38 == 0) {
                                    i32 |= i43;
                                    iZzg = zzgxc.zzk(bArr, i34, zzgxbVar4);
                                    zzhbs.zzp(obj3, j, zzgxbVar4.zzb != 0);
                                    i2 = i2;
                                    i3 = i3;
                                    i31 = i16;
                                    i29 = i15;
                                    i30 = i14;
                                    i33 = i10;
                                    i28 = -1;
                                } else {
                                    i32 = i32;
                                    i18 = i16;
                                    i40 = i15;
                                    i19 = i14;
                                    i11 = -1;
                                    i3 = i3;
                                    i9 = i32;
                                    i12 = i19;
                                    i7 = i18;
                                    i8 = i34;
                                    unsafe2 = unsafe4;
                                    zzgxbVar2 = zzgxbVar4;
                                    i13 = i40;
                                }
                                break;
                            case 8:
                                i14 = i37;
                                i15 = i40;
                                i16 = i41;
                                if (i38 == 2) {
                                    if (zzM(i39)) {
                                        iZzg = zzgxc.zzh(bArr, i34, zzgxbVar4);
                                        int i46 = zzgxbVar4.zza;
                                        if (i46 < 0) {
                                            throw new zzgzk("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
                                        }
                                        int i47 = i32 | i43;
                                        if (i46 == 0) {
                                            zzgxbVar4.zzc = "";
                                        } else {
                                            zzgxbVar4.zzc = zzhbx.zzh(bArr, iZzg, i46);
                                            iZzg += i46;
                                        }
                                        i32 = i47;
                                    } else {
                                        int i48 = i32 | i43;
                                        int iZzh2 = zzgxc.zzh(bArr, i34, zzgxbVar4);
                                        int i49 = zzgxbVar4.zza;
                                        if (i49 < 0) {
                                            throw new zzgzk("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
                                        }
                                        if (i49 == 0) {
                                            zzgxbVar4.zzc = "";
                                        } else {
                                            zzgxbVar4.zzc = new String(bArr, iZzh2, i49, zzgzi.zza);
                                            iZzh2 += i49;
                                        }
                                        i32 = i48;
                                        iZzg = iZzh2;
                                    }
                                    unsafe4.putObject(obj3, j, zzgxbVar4.zzc);
                                    i2 = i2;
                                    i3 = i3;
                                    i31 = i16;
                                    i29 = i15;
                                    i30 = i14;
                                    i33 = i10;
                                    i28 = -1;
                                } else {
                                    i32 = i32;
                                    i18 = i16;
                                    i40 = i15;
                                    i19 = i14;
                                    i11 = -1;
                                    i3 = i3;
                                    i9 = i32;
                                    i12 = i19;
                                    i7 = i18;
                                    i8 = i34;
                                    unsafe2 = unsafe4;
                                    zzgxbVar2 = zzgxbVar4;
                                    i13 = i40;
                                }
                                break;
                            case 9:
                                i14 = i37;
                                i15 = i40;
                                i16 = i41;
                                if (i38 == 2) {
                                    Object objZzA = zzA(obj3, i14);
                                    iZzg = zzgxc.zzm(objZzA, zzx(i14), bArr, i34, i2, zzgxbVar);
                                    zzJ(obj3, i14, objZzA);
                                    i2 = i2;
                                    i31 = i16;
                                    i29 = i15;
                                    i30 = i14;
                                    i32 |= i43;
                                    i33 = i10;
                                    i28 = -1;
                                    i3 = i3;
                                } else {
                                    i32 = i32;
                                    i18 = i16;
                                    i40 = i15;
                                    i19 = i14;
                                    i11 = -1;
                                    i3 = i3;
                                    i9 = i32;
                                    i12 = i19;
                                    i7 = i18;
                                    i8 = i34;
                                    unsafe2 = unsafe4;
                                    zzgxbVar2 = zzgxbVar4;
                                    i13 = i40;
                                }
                                break;
                            case 10:
                                i14 = i37;
                                i15 = i40;
                                i16 = i41;
                                if (i38 == 2) {
                                    i32 |= i43;
                                    iZzg = zzgxc.zza(bArr, i34, zzgxbVar4);
                                    unsafe4.putObject(obj3, j, zzgxbVar4.zzc);
                                    i2 = i2;
                                    i3 = i3;
                                    i31 = i16;
                                    i29 = i15;
                                    i30 = i14;
                                    i33 = i10;
                                    i28 = -1;
                                } else {
                                    i32 = i32;
                                    i18 = i16;
                                    i40 = i15;
                                    i19 = i14;
                                    i11 = -1;
                                    i3 = i3;
                                    i9 = i32;
                                    i12 = i19;
                                    i7 = i18;
                                    i8 = i34;
                                    unsafe2 = unsafe4;
                                    zzgxbVar2 = zzgxbVar4;
                                    i13 = i40;
                                }
                                break;
                            case 12:
                                i14 = i37;
                                i15 = i40;
                                if (i38 == 0) {
                                    iZzg = zzgxc.zzh(bArr, i34, zzgxbVar4);
                                    int i50 = zzgxbVar4.zza;
                                    zzgzb zzgzbVarZzw = zzw(i14);
                                    if ((i39 & Integer.MIN_VALUE) == 0 || zzgzbVarZzw == null || zzgzbVarZzw.zza(i50)) {
                                        i16 = i41;
                                        i32 |= i43;
                                        unsafe4.putInt(obj3, j, i50);
                                    } else {
                                        i16 = i41;
                                        zzd(obj).zzj(i16, Long.valueOf(i50));
                                    }
                                    i2 = i2;
                                    i3 = i3;
                                    i31 = i16;
                                    i29 = i15;
                                    i30 = i14;
                                    i33 = i10;
                                    i28 = -1;
                                } else {
                                    i40 = i15;
                                    i19 = i14;
                                    i18 = i41;
                                    i11 = -1;
                                    i3 = i3;
                                    i9 = i32;
                                    i12 = i19;
                                    i7 = i18;
                                    i8 = i34;
                                    unsafe2 = unsafe4;
                                    zzgxbVar2 = zzgxbVar4;
                                    i13 = i40;
                                }
                                break;
                            case 15:
                                i14 = i37;
                                i15 = i40;
                                if (i38 == 0) {
                                    i32 |= i43;
                                    iZzg = zzgxc.zzh(bArr, i34, zzgxbVar4);
                                    unsafe4.putInt(obj3, j, zzgxt.zzD(zzgxbVar4.zza));
                                    i29 = i15;
                                    i30 = i14;
                                    i31 = i41;
                                    i33 = i10;
                                    i28 = -1;
                                } else {
                                    i40 = i15;
                                    i19 = i14;
                                    i18 = i41;
                                    i11 = -1;
                                    i3 = i3;
                                    i9 = i32;
                                    i12 = i19;
                                    i7 = i18;
                                    i8 = i34;
                                    unsafe2 = unsafe4;
                                    zzgxbVar2 = zzgxbVar4;
                                    i13 = i40;
                                }
                                break;
                            case 16:
                                if (i38 == 0) {
                                    int i51 = i32 | i43;
                                    int iZzk2 = zzgxc.zzk(bArr, i34, zzgxbVar4);
                                    i15 = i40;
                                    i14 = i37;
                                    unsafe4.putLong(obj, j, zzgxt.zzF(zzgxbVar4.zzb));
                                    iZzg = iZzk2;
                                    i32 = i51;
                                    i29 = i15;
                                    i30 = i14;
                                    i31 = i41;
                                    i33 = i10;
                                    i28 = -1;
                                } else {
                                    i19 = i37;
                                    i18 = i41;
                                    i11 = -1;
                                    i3 = i3;
                                    i9 = i32;
                                    i12 = i19;
                                    i7 = i18;
                                    i8 = i34;
                                    unsafe2 = unsafe4;
                                    zzgxbVar2 = zzgxbVar4;
                                    i13 = i40;
                                }
                                break;
                            default:
                                i14 = i37;
                                i15 = i40;
                                i16 = i41;
                                if (i38 == 3) {
                                    int i52 = i32 | i43;
                                    Object objZzA2 = zzA(obj3, i14);
                                    int iZzl = zzgxc.zzl(objZzA2, zzx(i14), bArr, i34, i2, (i15 << 3) | 4, zzgxbVar);
                                    zzJ(obj3, i14, objZzA2);
                                    i3 = i3;
                                    zzgxbVar4 = zzgxbVar4;
                                    i2 = i2;
                                    unsafe4 = unsafe4;
                                    iZzg = iZzl;
                                    i28 = -1;
                                    i33 = i10;
                                    i32 = i52;
                                    i31 = i16;
                                    i30 = i14;
                                    i29 = i15;
                                } else {
                                    i32 = i32;
                                    i18 = i16;
                                    i40 = i15;
                                    i19 = i14;
                                    i11 = -1;
                                    i3 = i3;
                                    i9 = i32;
                                    i12 = i19;
                                    i7 = i18;
                                    i8 = i34;
                                    unsafe2 = unsafe4;
                                    zzgxbVar2 = zzgxbVar4;
                                    i13 = i40;
                                }
                                break;
                        }
                    } else {
                        iZzs = i37;
                        i9 = i32;
                        i10 = i33;
                        Unsafe unsafe5 = unsafe4;
                        int i53 = i41;
                        i11 = -1;
                        if (iZzt != 27) {
                            zzgxbVar4 = zzgxbVar;
                            if (iZzt <= 49) {
                                long j2 = i39;
                                zzgzh zzgzhVarZzf = (zzgzh) unsafe5.getObject(obj3, j);
                                if (!zzgzhVarZzf.zzc()) {
                                    int size = zzgzhVarZzf.size();
                                    zzgzhVarZzf = zzgzhVarZzf.zzf(size + size);
                                    unsafe5.putObject(obj3, j, zzgzhVarZzf);
                                }
                                zzgzh zzgzhVar = zzgzhVarZzf;
                                switch (iZzt) {
                                    case 18:
                                    case 35:
                                        i34 = i34;
                                        i2 = i2;
                                        unsafe3 = unsafe5;
                                        iZzs = iZzs;
                                        i20 = i40;
                                        if (i38 == 2) {
                                            int i54 = zzgxc.zza;
                                            zzgyc zzgycVar = (zzgyc) zzgzhVar;
                                            iZzg = zzgxc.zzh(bArr, i34, zzgxbVar4);
                                            int i55 = zzgxbVar4.zza;
                                            int i56 = iZzg + i55;
                                            if (i56 > bArr.length) {
                                                throw new zzgzk("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                                            }
                                            zzgycVar.zzi(zzgycVar.size() + (i55 / 8));
                                            while (iZzg < i56) {
                                                zzgycVar.zzh(Double.longBitsToDouble(zzgxc.zzn(bArr, iZzg)));
                                                iZzg += 8;
                                            }
                                            if (iZzg != i56) {
                                                throw new zzgzk("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                                            }
                                        } else if (i38 == 1) {
                                            i21 = i34 + 8;
                                            int i57 = zzgxc.zza;
                                            zzgyc zzgycVar2 = (zzgyc) zzgzhVar;
                                            zzgycVar2.zzh(Double.longBitsToDouble(zzgxc.zzn(bArr, i34)));
                                            while (i21 < i2) {
                                                int iZzh3 = zzgxc.zzh(bArr, i21, zzgxbVar4);
                                                if (i53 == zzgxbVar4.zza) {
                                                    zzgycVar2.zzh(Double.longBitsToDouble(zzgxc.zzn(bArr, iZzh3)));
                                                    i21 = iZzh3 + 8;
                                                } else {
                                                    iZzg = i21;
                                                }
                                            }
                                            iZzg = i21;
                                        } else {
                                            iZzg = i34;
                                        }
                                        if (iZzg != i34) {
                                            obj3 = obj;
                                            i3 = i3;
                                            i30 = iZzs;
                                            i29 = i20;
                                            i31 = i53;
                                            unsafe4 = unsafe3;
                                            i28 = -1;
                                            i32 = i9;
                                            i33 = i10;
                                            i2 = i2;
                                        } else {
                                            obj3 = obj;
                                            i8 = iZzg;
                                            i13 = i20;
                                            zzgxbVar2 = zzgxbVar4;
                                            unsafe2 = unsafe3;
                                            int i58 = i53;
                                            i12 = iZzs;
                                            i7 = i58;
                                        }
                                        break;
                                    case 19:
                                    case 36:
                                        i34 = i34;
                                        i2 = i2;
                                        unsafe3 = unsafe5;
                                        iZzs = iZzs;
                                        i20 = i40;
                                        if (i38 == 2) {
                                            int i59 = zzgxc.zza;
                                            zzgym zzgymVar = (zzgym) zzgzhVar;
                                            iZzg = zzgxc.zzh(bArr, i34, zzgxbVar4);
                                            int i60 = zzgxbVar4.zza;
                                            int i61 = iZzg + i60;
                                            if (i61 > bArr.length) {
                                                throw new zzgzk("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                                            }
                                            zzgymVar.zzi(zzgymVar.size() + (i60 / 4));
                                            while (iZzg < i61) {
                                                zzgymVar.zzh(Float.intBitsToFloat(zzgxc.zzb(bArr, iZzg)));
                                                iZzg += 4;
                                            }
                                            if (iZzg != i61) {
                                                throw new zzgzk("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                                            }
                                        } else if (i38 == 5) {
                                            i21 = i34 + 4;
                                            int i62 = zzgxc.zza;
                                            zzgym zzgymVar2 = (zzgym) zzgzhVar;
                                            zzgymVar2.zzh(Float.intBitsToFloat(zzgxc.zzb(bArr, i34)));
                                            while (i21 < i2) {
                                                int iZzh4 = zzgxc.zzh(bArr, i21, zzgxbVar4);
                                                if (i53 == zzgxbVar4.zza) {
                                                    zzgymVar2.zzh(Float.intBitsToFloat(zzgxc.zzb(bArr, iZzh4)));
                                                    i21 = iZzh4 + 4;
                                                } else {
                                                    iZzg = i21;
                                                }
                                            }
                                            iZzg = i21;
                                        } else {
                                            iZzg = i34;
                                        }
                                        if (iZzg != i34) {
                                            obj3 = obj;
                                            i3 = i3;
                                            i30 = iZzs;
                                            i29 = i20;
                                            i31 = i53;
                                            unsafe4 = unsafe3;
                                            i28 = -1;
                                            i32 = i9;
                                            i33 = i10;
                                            i2 = i2;
                                        } else {
                                            obj3 = obj;
                                            i8 = iZzg;
                                            i13 = i20;
                                            zzgxbVar2 = zzgxbVar4;
                                            unsafe2 = unsafe3;
                                            int i510 = i53;
                                            i12 = iZzs;
                                            i7 = i510;
                                        }
                                        break;
                                    case 20:
                                    case 21:
                                    case 37:
                                    case 38:
                                        i34 = i34;
                                        i2 = i2;
                                        unsafe3 = unsafe5;
                                        iZzs = iZzs;
                                        i20 = i40;
                                        if (i38 == 2) {
                                            int i63 = zzgxc.zza;
                                            zzgzv zzgzvVar = (zzgzv) zzgzhVar;
                                            iZzg = zzgxc.zzh(bArr, i34, zzgxbVar4);
                                            int i64 = zzgxbVar4.zza + iZzg;
                                            while (iZzg < i64) {
                                                iZzg = zzgxc.zzk(bArr, iZzg, zzgxbVar4);
                                                zzgzvVar.zzg(zzgxbVar4.zzb);
                                            }
                                            if (iZzg != i64) {
                                                throw new zzgzk("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                                            }
                                        } else if (i38 == 0) {
                                            int i65 = zzgxc.zza;
                                            zzgzv zzgzvVar2 = (zzgzv) zzgzhVar;
                                            iZzg = zzgxc.zzk(bArr, i34, zzgxbVar4);
                                            zzgzvVar2.zzg(zzgxbVar4.zzb);
                                            while (iZzg < i2) {
                                                int iZzh5 = zzgxc.zzh(bArr, iZzg, zzgxbVar4);
                                                if (i53 == zzgxbVar4.zza) {
                                                    iZzg = zzgxc.zzk(bArr, iZzh5, zzgxbVar4);
                                                    zzgzvVar2.zzg(zzgxbVar4.zzb);
                                                }
                                            }
                                        } else {
                                            iZzg = i34;
                                        }
                                        if (iZzg != i34) {
                                            obj3 = obj;
                                            i3 = i3;
                                            i30 = iZzs;
                                            i29 = i20;
                                            i31 = i53;
                                            unsafe4 = unsafe3;
                                            i28 = -1;
                                            i32 = i9;
                                            i33 = i10;
                                            i2 = i2;
                                        } else {
                                            obj3 = obj;
                                            i8 = iZzg;
                                            i13 = i20;
                                            zzgxbVar2 = zzgxbVar4;
                                            unsafe2 = unsafe3;
                                            int i511 = i53;
                                            i12 = iZzs;
                                            i7 = i511;
                                        }
                                        break;
                                    case 22:
                                    case 29:
                                    case 39:
                                    case 43:
                                        i34 = i34;
                                        i22 = i2;
                                        i23 = iZzs;
                                        i24 = i40;
                                        if (i38 == 2) {
                                            iZzg = zzgxc.zzf(bArr, i34, zzgzhVar, zzgxbVar4);
                                            iZzs = i23;
                                            i2 = i22;
                                            i20 = i24;
                                            unsafe3 = unsafe5;
                                        } else if (i38 == 0) {
                                            iZzs = i23;
                                            i2 = i22;
                                            i20 = i24;
                                            unsafe3 = unsafe5;
                                            iZzg = zzgxc.zzj(i53, bArr, i34, i2, zzgzhVar, zzgxbVar);
                                        } else {
                                            iZzs = i23;
                                            i2 = i22;
                                            i20 = i24;
                                            unsafe3 = unsafe5;
                                            iZzg = i34;
                                        }
                                        if (iZzg != i34) {
                                            obj3 = obj;
                                            i3 = i3;
                                            i30 = iZzs;
                                            i29 = i20;
                                            i31 = i53;
                                            unsafe4 = unsafe3;
                                            i28 = -1;
                                            i32 = i9;
                                            i33 = i10;
                                            i2 = i2;
                                        } else {
                                            obj3 = obj;
                                            i8 = iZzg;
                                            i13 = i20;
                                            zzgxbVar2 = zzgxbVar4;
                                            unsafe2 = unsafe3;
                                            int i512 = i53;
                                            i12 = iZzs;
                                            i7 = i512;
                                        }
                                        break;
                                    case 23:
                                    case 32:
                                    case 40:
                                    case 46:
                                        i34 = i34;
                                        i22 = i2;
                                        i23 = iZzs;
                                        i24 = i40;
                                        if (i38 != 2) {
                                            if (i38 == 1) {
                                                iZzg = i34 + 8;
                                                int i66 = zzgxc.zza;
                                                zzgzv zzgzvVar3 = (zzgzv) zzgzhVar;
                                                zzgzvVar3.zzg(zzgxc.zzn(bArr, i34));
                                                while (iZzg < i22) {
                                                    int iZzh6 = zzgxc.zzh(bArr, iZzg, zzgxbVar4);
                                                    if (i53 == zzgxbVar4.zza) {
                                                        zzgzvVar3.zzg(zzgxc.zzn(bArr, iZzh6));
                                                        iZzg = iZzh6 + 8;
                                                    }
                                                }
                                            }
                                            iZzs = i23;
                                            i2 = i22;
                                            i20 = i24;
                                            unsafe3 = unsafe5;
                                            iZzg = i34;
                                            if (iZzg != i34) {
                                                obj3 = obj;
                                                i3 = i3;
                                                i30 = iZzs;
                                                i29 = i20;
                                                i31 = i53;
                                                unsafe4 = unsafe3;
                                                i28 = -1;
                                                i32 = i9;
                                                i33 = i10;
                                                i2 = i2;
                                            } else {
                                                obj3 = obj;
                                                i8 = iZzg;
                                                i13 = i20;
                                                zzgxbVar2 = zzgxbVar4;
                                                unsafe2 = unsafe3;
                                                int i513 = i53;
                                                i12 = iZzs;
                                                i7 = i513;
                                            }
                                        } else {
                                            int i67 = zzgxc.zza;
                                            zzgzv zzgzvVar4 = (zzgzv) zzgzhVar;
                                            iZzg = zzgxc.zzh(bArr, i34, zzgxbVar4);
                                            int i68 = zzgxbVar4.zza;
                                            int i69 = iZzg + i68;
                                            if (i69 > bArr.length) {
                                                throw new zzgzk("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                                            }
                                            zzgzvVar4.zzi(zzgzvVar4.size() + (i68 / 8));
                                            while (iZzg < i69) {
                                                zzgzvVar4.zzg(zzgxc.zzn(bArr, iZzg));
                                                iZzg += 8;
                                            }
                                            if (iZzg != i69) {
                                                throw new zzgzk("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                                            }
                                        }
                                        iZzs = i23;
                                        i2 = i22;
                                        i20 = i24;
                                        unsafe3 = unsafe5;
                                        if (iZzg != i34) {
                                            obj3 = obj;
                                            i3 = i3;
                                            i30 = iZzs;
                                            i29 = i20;
                                            i31 = i53;
                                            unsafe4 = unsafe3;
                                            i28 = -1;
                                            i32 = i9;
                                            i33 = i10;
                                            i2 = i2;
                                        } else {
                                            obj3 = obj;
                                            i8 = iZzg;
                                            i13 = i20;
                                            zzgxbVar2 = zzgxbVar4;
                                            unsafe2 = unsafe3;
                                            int i514 = i53;
                                            i12 = iZzs;
                                            i7 = i514;
                                        }
                                        break;
                                    case 24:
                                    case 31:
                                    case 41:
                                    case 45:
                                        i34 = i34;
                                        i22 = i2;
                                        i23 = iZzs;
                                        i24 = i40;
                                        if (i38 != 2) {
                                            if (i38 == 5) {
                                                iZzg = i34 + 4;
                                                int i70 = zzgxc.zza;
                                                zzgyw zzgywVar = (zzgyw) zzgzhVar;
                                                zzgywVar.zzi(zzgxc.zzb(bArr, i34));
                                                while (iZzg < i22) {
                                                    int iZzh7 = zzgxc.zzh(bArr, iZzg, zzgxbVar4);
                                                    if (i53 == zzgxbVar4.zza) {
                                                        zzgywVar.zzi(zzgxc.zzb(bArr, iZzh7));
                                                        iZzg = iZzh7 + 4;
                                                    }
                                                }
                                            }
                                            iZzs = i23;
                                            i2 = i22;
                                            i20 = i24;
                                            unsafe3 = unsafe5;
                                            iZzg = i34;
                                            if (iZzg != i34) {
                                                obj3 = obj;
                                                i3 = i3;
                                                i30 = iZzs;
                                                i29 = i20;
                                                i31 = i53;
                                                unsafe4 = unsafe3;
                                                i28 = -1;
                                                i32 = i9;
                                                i33 = i10;
                                                i2 = i2;
                                            } else {
                                                obj3 = obj;
                                                i8 = iZzg;
                                                i13 = i20;
                                                zzgxbVar2 = zzgxbVar4;
                                                unsafe2 = unsafe3;
                                                int i515 = i53;
                                                i12 = iZzs;
                                                i7 = i515;
                                            }
                                        } else {
                                            int i71 = zzgxc.zza;
                                            zzgyw zzgywVar2 = (zzgyw) zzgzhVar;
                                            iZzg = zzgxc.zzh(bArr, i34, zzgxbVar4);
                                            int i72 = zzgxbVar4.zza;
                                            int i73 = iZzg + i72;
                                            if (i73 > bArr.length) {
                                                throw new zzgzk("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                                            }
                                            zzgywVar2.zzj(zzgywVar2.size() + (i72 / 4));
                                            while (iZzg < i73) {
                                                zzgywVar2.zzi(zzgxc.zzb(bArr, iZzg));
                                                iZzg += 4;
                                            }
                                            if (iZzg != i73) {
                                                throw new zzgzk("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                                            }
                                        }
                                        iZzs = i23;
                                        i2 = i22;
                                        i20 = i24;
                                        unsafe3 = unsafe5;
                                        if (iZzg != i34) {
                                            obj3 = obj;
                                            i3 = i3;
                                            i30 = iZzs;
                                            i29 = i20;
                                            i31 = i53;
                                            unsafe4 = unsafe3;
                                            i28 = -1;
                                            i32 = i9;
                                            i33 = i10;
                                            i2 = i2;
                                        } else {
                                            obj3 = obj;
                                            i8 = iZzg;
                                            i13 = i20;
                                            zzgxbVar2 = zzgxbVar4;
                                            unsafe2 = unsafe3;
                                            int i516 = i53;
                                            i12 = iZzs;
                                            i7 = i516;
                                        }
                                        break;
                                    case 25:
                                    case 42:
                                        i34 = i34;
                                        i22 = i2;
                                        i23 = iZzs;
                                        i24 = i40;
                                        if (i38 != 2) {
                                            if (i38 == 0) {
                                                int i74 = zzgxc.zza;
                                                zzgxd zzgxdVar = (zzgxd) zzgzhVar;
                                                iZzg = zzgxc.zzk(bArr, i34, zzgxbVar4);
                                                zzgxdVar.zzg(zzgxbVar4.zzb != 0);
                                                while (iZzg < i22) {
                                                    int iZzh8 = zzgxc.zzh(bArr, iZzg, zzgxbVar4);
                                                    if (i53 == zzgxbVar4.zza) {
                                                        iZzg = zzgxc.zzk(bArr, iZzh8, zzgxbVar4);
                                                        zzgxdVar.zzg(zzgxbVar4.zzb != 0);
                                                    }
                                                }
                                            }
                                            iZzs = i23;
                                            i2 = i22;
                                            i20 = i24;
                                            unsafe3 = unsafe5;
                                            iZzg = i34;
                                            if (iZzg != i34) {
                                                obj3 = obj;
                                                i3 = i3;
                                                i30 = iZzs;
                                                i29 = i20;
                                                i31 = i53;
                                                unsafe4 = unsafe3;
                                                i28 = -1;
                                                i32 = i9;
                                                i33 = i10;
                                                i2 = i2;
                                            } else {
                                                obj3 = obj;
                                                i8 = iZzg;
                                                i13 = i20;
                                                zzgxbVar2 = zzgxbVar4;
                                                unsafe2 = unsafe3;
                                                int i517 = i53;
                                                i12 = iZzs;
                                                i7 = i517;
                                            }
                                        } else {
                                            int i75 = zzgxc.zza;
                                            zzgxd zzgxdVar2 = (zzgxd) zzgzhVar;
                                            iZzg = zzgxc.zzh(bArr, i34, zzgxbVar4);
                                            int i76 = zzgxbVar4.zza + iZzg;
                                            while (iZzg < i76) {
                                                iZzg = zzgxc.zzk(bArr, iZzg, zzgxbVar4);
                                                zzgxdVar2.zzg(zzgxbVar4.zzb != 0);
                                            }
                                            if (iZzg != i76) {
                                                throw new zzgzk("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                                            }
                                        }
                                        iZzs = i23;
                                        i2 = i22;
                                        i20 = i24;
                                        unsafe3 = unsafe5;
                                        if (iZzg != i34) {
                                            obj3 = obj;
                                            i3 = i3;
                                            i30 = iZzs;
                                            i29 = i20;
                                            i31 = i53;
                                            unsafe4 = unsafe3;
                                            i28 = -1;
                                            i32 = i9;
                                            i33 = i10;
                                            i2 = i2;
                                        } else {
                                            obj3 = obj;
                                            i8 = iZzg;
                                            i13 = i20;
                                            zzgxbVar2 = zzgxbVar4;
                                            unsafe2 = unsafe3;
                                            int i518 = i53;
                                            i12 = iZzs;
                                            i7 = i518;
                                        }
                                        break;
                                    case 26:
                                        i34 = i34;
                                        i22 = i2;
                                        i24 = i40;
                                        if (i38 == 2) {
                                            if ((j2 & 536870912) == 0) {
                                                iZzh = zzgxc.zzh(bArr, i34, zzgxbVar4);
                                                int i77 = zzgxbVar4.zza;
                                                if (i77 < 0) {
                                                    throw new zzgzk("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
                                                }
                                                if (i77 == 0) {
                                                    obj2 = "";
                                                    zzgzhVar.add(obj2);
                                                } else {
                                                    obj2 = "";
                                                    zzgzhVar.add(new String(bArr, iZzh, i77, zzgzi.zza));
                                                    iZzh += i77;
                                                }
                                                while (iZzh < i22) {
                                                    int iZzh9 = zzgxc.zzh(bArr, iZzh, zzgxbVar4);
                                                    if (i53 == zzgxbVar4.zza) {
                                                        iZzh = zzgxc.zzh(bArr, iZzh9, zzgxbVar4);
                                                        int i78 = zzgxbVar4.zza;
                                                        if (i78 < 0) {
                                                            throw new zzgzk("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
                                                        }
                                                        if (i78 == 0) {
                                                            zzgzhVar.add(obj2);
                                                        } else {
                                                            zzgzhVar.add(new String(bArr, iZzh, i78, zzgzi.zza));
                                                            iZzh += i78;
                                                        }
                                                    }
                                                }
                                            } else {
                                                iZzh = zzgxc.zzh(bArr, i34, zzgxbVar4);
                                                int i79 = zzgxbVar4.zza;
                                                if (i79 < 0) {
                                                    throw new zzgzk("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
                                                }
                                                if (i79 == 0) {
                                                    zzgzhVar.add("");
                                                } else {
                                                    int i80 = iZzh + i79;
                                                    if (!zzhbx.zzi(bArr, iZzh, i80)) {
                                                        throw new zzgzk("Protocol message had invalid UTF-8.");
                                                    }
                                                    zzgzhVar.add(new String(bArr, iZzh, i79, zzgzi.zza));
                                                    iZzh = i80;
                                                }
                                                while (iZzh < i22) {
                                                    int iZzh10 = zzgxc.zzh(bArr, iZzh, zzgxbVar4);
                                                    if (i53 == zzgxbVar4.zza) {
                                                        iZzh = zzgxc.zzh(bArr, iZzh10, zzgxbVar4);
                                                        int i81 = zzgxbVar4.zza;
                                                        if (i81 < 0) {
                                                            throw new zzgzk("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
                                                        }
                                                        if (i81 == 0) {
                                                            zzgzhVar.add("");
                                                        } else {
                                                            int i82 = iZzh + i81;
                                                            if (!zzhbx.zzi(bArr, iZzh, i82)) {
                                                                throw new zzgzk("Protocol message had invalid UTF-8.");
                                                            }
                                                            zzgzhVar.add(new String(bArr, iZzh, i81, zzgzi.zza));
                                                            iZzh = i82;
                                                        }
                                                    }
                                                }
                                            }
                                            iZzg = iZzh;
                                            i2 = i22;
                                            i20 = i24;
                                            unsafe3 = unsafe5;
                                            if (iZzg != i34) {
                                                obj3 = obj;
                                                i3 = i3;
                                                i30 = iZzs;
                                                i29 = i20;
                                                i31 = i53;
                                                unsafe4 = unsafe3;
                                                i28 = -1;
                                                i32 = i9;
                                                i33 = i10;
                                                i2 = i2;
                                            } else {
                                                obj3 = obj;
                                                i8 = iZzg;
                                                i13 = i20;
                                                zzgxbVar2 = zzgxbVar4;
                                                unsafe2 = unsafe3;
                                                int i519 = i53;
                                                i12 = iZzs;
                                                i7 = i519;
                                            }
                                        } else {
                                            iZzs = iZzs;
                                            i2 = i22;
                                            i20 = i24;
                                            unsafe3 = unsafe5;
                                            iZzg = i34;
                                            if (iZzg != i34) {
                                                obj3 = obj;
                                                i3 = i3;
                                                i30 = iZzs;
                                                i29 = i20;
                                                i31 = i53;
                                                unsafe4 = unsafe3;
                                                i28 = -1;
                                                i32 = i9;
                                                i33 = i10;
                                                i2 = i2;
                                            } else {
                                                obj3 = obj;
                                                i8 = iZzg;
                                                i13 = i20;
                                                zzgxbVar2 = zzgxbVar4;
                                                unsafe2 = unsafe3;
                                                int i5110 = i53;
                                                i12 = iZzs;
                                                i7 = i5110;
                                            }
                                        }
                                        break;
                                    case 27:
                                        i25 = i34;
                                        i2 = i2;
                                        unsafe4 = unsafe5;
                                        if (i38 == 2) {
                                            i34 = i25;
                                            int iZze = zzgxc.zze(zzx(iZzs), i53, bArr, i25, i2, zzgzhVar, zzgxbVar);
                                            i53 = i53;
                                            zzgxbVar4 = zzgxbVar4;
                                            i2 = i2;
                                            i20 = i40;
                                            unsafe3 = unsafe4;
                                            iZzs = iZzs;
                                            iZzg = iZze;
                                        } else {
                                            i34 = i25;
                                            unsafe3 = unsafe4;
                                            iZzs = iZzs;
                                            i20 = i40;
                                            iZzg = i34;
                                        }
                                        if (iZzg != i34) {
                                            obj3 = obj;
                                            i3 = i3;
                                            i30 = iZzs;
                                            i29 = i20;
                                            i31 = i53;
                                            unsafe4 = unsafe3;
                                            i28 = -1;
                                            i32 = i9;
                                            i33 = i10;
                                            i2 = i2;
                                        } else {
                                            obj3 = obj;
                                            i8 = iZzg;
                                            i13 = i20;
                                            zzgxbVar2 = zzgxbVar4;
                                            unsafe2 = unsafe3;
                                            int i5111 = i53;
                                            i12 = iZzs;
                                            i7 = i5111;
                                        }
                                        break;
                                    case 28:
                                        i25 = i34;
                                        i2 = i2;
                                        unsafe4 = unsafe5;
                                        if (i38 == 2) {
                                            iZzg = zzgxc.zzh(bArr, i25, zzgxbVar4);
                                            int i83 = zzgxbVar4.zza;
                                            if (i83 < 0) {
                                                throw new zzgzk("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
                                            }
                                            if (i83 > bArr.length - iZzg) {
                                                throw new zzgzk("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                                            }
                                            if (i83 == 0) {
                                                zzgzhVar.add(zzgxn.zzb);
                                            } else {
                                                zzgzhVar.add(zzgxn.zzv(bArr, iZzg, i83));
                                                iZzg += i83;
                                            }
                                            while (iZzg < i2) {
                                                int iZzh11 = zzgxc.zzh(bArr, iZzg, zzgxbVar4);
                                                if (i53 != zzgxbVar4.zza) {
                                                    unsafe3 = unsafe4;
                                                    iZzs = iZzs;
                                                    i20 = i40;
                                                    if (iZzg != i34) {
                                                        obj3 = obj;
                                                        i3 = i3;
                                                        i30 = iZzs;
                                                        i29 = i20;
                                                        i31 = i53;
                                                        unsafe4 = unsafe3;
                                                        i28 = -1;
                                                        i32 = i9;
                                                        i33 = i10;
                                                        i2 = i2;
                                                    } else {
                                                        obj3 = obj;
                                                        i8 = iZzg;
                                                        i13 = i20;
                                                        zzgxbVar2 = zzgxbVar4;
                                                        unsafe2 = unsafe3;
                                                        int i5112 = i53;
                                                        i12 = iZzs;
                                                        i7 = i5112;
                                                    }
                                                    break;
                                                } else {
                                                    iZzg = zzgxc.zzh(bArr, iZzh11, zzgxbVar4);
                                                    int i84 = zzgxbVar4.zza;
                                                    if (i84 < 0) {
                                                        throw new zzgzk("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
                                                    }
                                                    if (i84 > bArr.length - iZzg) {
                                                        throw new zzgzk("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                                                    }
                                                    if (i84 == 0) {
                                                        zzgzhVar.add(zzgxn.zzb);
                                                    } else {
                                                        zzgzhVar.add(zzgxn.zzv(bArr, iZzg, i84));
                                                        iZzg += i84;
                                                    }
                                                }
                                            }
                                            unsafe3 = unsafe4;
                                            iZzs = iZzs;
                                            i20 = i40;
                                            if (iZzg != i34) {
                                                obj3 = obj;
                                                i3 = i3;
                                                i30 = iZzs;
                                                i29 = i20;
                                                i31 = i53;
                                                unsafe4 = unsafe3;
                                                i28 = -1;
                                                i32 = i9;
                                                i33 = i10;
                                                i2 = i2;
                                            } else {
                                                obj3 = obj;
                                                i8 = iZzg;
                                                i13 = i20;
                                                zzgxbVar2 = zzgxbVar4;
                                                unsafe2 = unsafe3;
                                                int i5113 = i53;
                                                i12 = iZzs;
                                                i7 = i5113;
                                            }
                                        }
                                        i34 = i25;
                                        unsafe3 = unsafe4;
                                        iZzs = iZzs;
                                        i20 = i40;
                                        iZzg = i34;
                                        if (iZzg != i34) {
                                            obj3 = obj;
                                            i3 = i3;
                                            i30 = iZzs;
                                            i29 = i20;
                                            i31 = i53;
                                            unsafe4 = unsafe3;
                                            i28 = -1;
                                            i32 = i9;
                                            i33 = i10;
                                            i2 = i2;
                                        } else {
                                            obj3 = obj;
                                            i8 = iZzg;
                                            i13 = i20;
                                            zzgxbVar2 = zzgxbVar4;
                                            unsafe2 = unsafe3;
                                            int i5114 = i53;
                                            i12 = iZzs;
                                            i7 = i5114;
                                        }
                                        break;
                                    case 30:
                                    case 44:
                                        if (i38 != 2) {
                                            if (i38 == 0) {
                                                iZzj = zzgxc.zzj(i53, bArr, i34, i2, zzgzhVar, zzgxbVar);
                                            }
                                            i34 = i34;
                                            i2 = i2;
                                            unsafe3 = unsafe5;
                                            iZzs = iZzs;
                                            i20 = i40;
                                            iZzg = i34;
                                            if (iZzg != i34) {
                                                obj3 = obj;
                                                i3 = i3;
                                                i30 = iZzs;
                                                i29 = i20;
                                                i31 = i53;
                                                unsafe4 = unsafe3;
                                                i28 = -1;
                                                i32 = i9;
                                                i33 = i10;
                                                i2 = i2;
                                            } else {
                                                obj3 = obj;
                                                i8 = iZzg;
                                                i13 = i20;
                                                zzgxbVar2 = zzgxbVar4;
                                                unsafe2 = unsafe3;
                                                int i5115 = i53;
                                                i12 = iZzs;
                                                i7 = i5115;
                                            }
                                        } else {
                                            iZzj = zzgxc.zzf(bArr, i34, zzgzhVar, zzgxbVar4);
                                        }
                                        zzhbb.zzn(obj, i40, zzgzhVar, zzw(iZzs), null, this.zzm);
                                        iZzg = iZzj;
                                        unsafe3 = unsafe4;
                                        iZzs = iZzs;
                                        i20 = i40;
                                        if (iZzg != i34) {
                                            obj3 = obj;
                                            i3 = i3;
                                            i30 = iZzs;
                                            i29 = i20;
                                            i31 = i53;
                                            unsafe4 = unsafe3;
                                            i28 = -1;
                                            i32 = i9;
                                            i33 = i10;
                                            i2 = i2;
                                        } else {
                                            obj3 = obj;
                                            i8 = iZzg;
                                            i13 = i20;
                                            zzgxbVar2 = zzgxbVar4;
                                            unsafe2 = unsafe3;
                                            int i5116 = i53;
                                            i12 = iZzs;
                                            i7 = i5116;
                                        }
                                        break;
                                    case 33:
                                    case 47:
                                        if (i38 != 2) {
                                            if (i38 == 0) {
                                                int i85 = zzgxc.zza;
                                                zzgyw zzgywVar3 = (zzgyw) zzgzhVar;
                                                iZzg = zzgxc.zzh(bArr, i34, zzgxbVar4);
                                                zzgywVar3.zzi(zzgxt.zzD(zzgxbVar4.zza));
                                                while (iZzg < i2) {
                                                    int iZzh12 = zzgxc.zzh(bArr, iZzg, zzgxbVar4);
                                                    if (i53 == zzgxbVar4.zza) {
                                                        iZzg = zzgxc.zzh(bArr, iZzh12, zzgxbVar4);
                                                        zzgywVar3.zzi(zzgxt.zzD(zzgxbVar4.zza));
                                                    }
                                                }
                                            }
                                            i34 = i34;
                                            i2 = i2;
                                            unsafe3 = unsafe5;
                                            iZzs = iZzs;
                                            i20 = i40;
                                            iZzg = i34;
                                            if (iZzg != i34) {
                                                obj3 = obj;
                                                i3 = i3;
                                                i30 = iZzs;
                                                i29 = i20;
                                                i31 = i53;
                                                unsafe4 = unsafe3;
                                                i28 = -1;
                                                i32 = i9;
                                                i33 = i10;
                                                i2 = i2;
                                            } else {
                                                obj3 = obj;
                                                i8 = iZzg;
                                                i13 = i20;
                                                zzgxbVar2 = zzgxbVar4;
                                                unsafe2 = unsafe3;
                                                int i5117 = i53;
                                                i12 = iZzs;
                                                i7 = i5117;
                                            }
                                        } else {
                                            int i86 = zzgxc.zza;
                                            zzgyw zzgywVar4 = (zzgyw) zzgzhVar;
                                            iZzg = zzgxc.zzh(bArr, i34, zzgxbVar4);
                                            int i87 = zzgxbVar4.zza + iZzg;
                                            while (iZzg < i87) {
                                                iZzg = zzgxc.zzh(bArr, iZzg, zzgxbVar4);
                                                zzgywVar4.zzi(zzgxt.zzD(zzgxbVar4.zza));
                                            }
                                            if (iZzg != i87) {
                                                throw new zzgzk("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                                            }
                                        }
                                        i34 = i34;
                                        i2 = i2;
                                        unsafe3 = unsafe5;
                                        iZzs = iZzs;
                                        i20 = i40;
                                        if (iZzg != i34) {
                                            obj3 = obj;
                                            i3 = i3;
                                            i30 = iZzs;
                                            i29 = i20;
                                            i31 = i53;
                                            unsafe4 = unsafe3;
                                            i28 = -1;
                                            i32 = i9;
                                            i33 = i10;
                                            i2 = i2;
                                        } else {
                                            obj3 = obj;
                                            i8 = iZzg;
                                            i13 = i20;
                                            zzgxbVar2 = zzgxbVar4;
                                            unsafe2 = unsafe3;
                                            int i5118 = i53;
                                            i12 = iZzs;
                                            i7 = i5118;
                                        }
                                        break;
                                    case 34:
                                    case 48:
                                        if (i38 != 2) {
                                            if (i38 == 0) {
                                                int i88 = zzgxc.zza;
                                                zzgzv zzgzvVar5 = (zzgzv) zzgzhVar;
                                                iZzg = zzgxc.zzk(bArr, i34, zzgxbVar4);
                                                zzgzvVar5.zzg(zzgxt.zzF(zzgxbVar4.zzb));
                                                while (iZzg < i2) {
                                                    int iZzh13 = zzgxc.zzh(bArr, iZzg, zzgxbVar4);
                                                    if (i53 == zzgxbVar4.zza) {
                                                        iZzg = zzgxc.zzk(bArr, iZzh13, zzgxbVar4);
                                                        zzgzvVar5.zzg(zzgxt.zzF(zzgxbVar4.zzb));
                                                    }
                                                }
                                            }
                                            i34 = i34;
                                            i2 = i2;
                                            unsafe3 = unsafe5;
                                            iZzs = iZzs;
                                            i20 = i40;
                                            iZzg = i34;
                                            if (iZzg != i34) {
                                                obj3 = obj;
                                                i3 = i3;
                                                i30 = iZzs;
                                                i29 = i20;
                                                i31 = i53;
                                                unsafe4 = unsafe3;
                                                i28 = -1;
                                                i32 = i9;
                                                i33 = i10;
                                                i2 = i2;
                                            } else {
                                                obj3 = obj;
                                                i8 = iZzg;
                                                i13 = i20;
                                                zzgxbVar2 = zzgxbVar4;
                                                unsafe2 = unsafe3;
                                                int i5119 = i53;
                                                i12 = iZzs;
                                                i7 = i5119;
                                            }
                                        } else {
                                            int i89 = zzgxc.zza;
                                            zzgzv zzgzvVar6 = (zzgzv) zzgzhVar;
                                            iZzg = zzgxc.zzh(bArr, i34, zzgxbVar4);
                                            int i90 = zzgxbVar4.zza + iZzg;
                                            while (iZzg < i90) {
                                                iZzg = zzgxc.zzk(bArr, iZzg, zzgxbVar4);
                                                zzgzvVar6.zzg(zzgxt.zzF(zzgxbVar4.zzb));
                                            }
                                            if (iZzg != i90) {
                                                throw new zzgzk("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                                            }
                                        }
                                        i34 = i34;
                                        i2 = i2;
                                        unsafe3 = unsafe5;
                                        iZzs = iZzs;
                                        i20 = i40;
                                        if (iZzg != i34) {
                                            obj3 = obj;
                                            i3 = i3;
                                            i30 = iZzs;
                                            i29 = i20;
                                            i31 = i53;
                                            unsafe4 = unsafe3;
                                            i28 = -1;
                                            i32 = i9;
                                            i33 = i10;
                                            i2 = i2;
                                        } else {
                                            obj3 = obj;
                                            i8 = iZzg;
                                            i13 = i20;
                                            zzgxbVar2 = zzgxbVar4;
                                            unsafe2 = unsafe3;
                                            int i51110 = i53;
                                            i12 = iZzs;
                                            i7 = i51110;
                                        }
                                        break;
                                    default:
                                        i34 = i34;
                                        i2 = i2;
                                        unsafe3 = unsafe5;
                                        iZzs = iZzs;
                                        i20 = i40;
                                        if (i38 == 3) {
                                            int i91 = (i53 & (-8)) | 4;
                                            zzhaz zzhazVarZzx = zzx(iZzs);
                                            iZzg = zzgxc.zzc(zzhazVarZzx, bArr, i34, i2, i91, zzgxbVar);
                                            zzgzhVar.add(zzgxbVar4.zzc);
                                            while (iZzg < i2) {
                                                int iZzh14 = zzgxc.zzh(bArr, iZzg, zzgxbVar4);
                                                if (i53 == zzgxbVar4.zza) {
                                                    iZzg = zzgxc.zzc(zzhazVarZzx, bArr, iZzh14, i2, i91, zzgxbVar);
                                                    zzgzhVar.add(zzgxbVar4.zzc);
                                                }
                                            }
                                        } else {
                                            iZzg = i34;
                                        }
                                        if (iZzg != i34) {
                                            obj3 = obj;
                                            i3 = i3;
                                            i30 = iZzs;
                                            i29 = i20;
                                            i31 = i53;
                                            unsafe4 = unsafe3;
                                            i28 = -1;
                                            i32 = i9;
                                            i33 = i10;
                                            i2 = i2;
                                        } else {
                                            obj3 = obj;
                                            i8 = iZzg;
                                            i13 = i20;
                                            zzgxbVar2 = zzgxbVar4;
                                            unsafe2 = unsafe3;
                                            int i51111 = i53;
                                            i12 = iZzs;
                                            i7 = i51111;
                                        }
                                        break;
                                }
                            } else {
                                int i92 = i34;
                                unsafe2 = unsafe5;
                                i13 = i40;
                                iZzs = iZzs;
                                if (iZzt != 50) {
                                    obj3 = obj;
                                    long j3 = iArr[iZzs + 2] & 1048575;
                                    switch (iZzt) {
                                        case 51:
                                            i26 = i92;
                                            i13 = i13;
                                            zzgxbVar2 = zzgxbVar;
                                            i12 = iZzs;
                                            i7 = i53;
                                            if (i38 == 1) {
                                                iZzg = i26 + 8;
                                                unsafe2.putObject(obj3, j, Double.valueOf(Double.longBitsToDouble(zzgxc.zzn(bArr, i26))));
                                                unsafe2.putInt(obj3, j3, i13);
                                            } else {
                                                iZzg = i26;
                                            }
                                            if (iZzg == i26) {
                                                i2 = i2;
                                                i3 = i3;
                                                i29 = i13;
                                                zzgxbVar4 = zzgxbVar2;
                                                i31 = i7;
                                                i30 = i12;
                                                i28 = -1;
                                                i33 = i10;
                                                unsafe4 = unsafe2;
                                                i32 = i9;
                                            } else {
                                                i3 = i3;
                                                i8 = iZzg;
                                            }
                                            break;
                                        case 52:
                                            i26 = i92;
                                            i13 = i13;
                                            zzgxbVar2 = zzgxbVar;
                                            i12 = iZzs;
                                            i7 = i53;
                                            if (i38 == 5) {
                                                iZzg = i26 + 4;
                                                unsafe2.putObject(obj3, j, Float.valueOf(Float.intBitsToFloat(zzgxc.zzb(bArr, i26))));
                                                unsafe2.putInt(obj3, j3, i13);
                                            } else {
                                                iZzg = i26;
                                            }
                                            if (iZzg == i26) {
                                                i2 = i2;
                                                i3 = i3;
                                                i29 = i13;
                                                zzgxbVar4 = zzgxbVar2;
                                                i31 = i7;
                                                i30 = i12;
                                                i28 = -1;
                                                i33 = i10;
                                                unsafe4 = unsafe2;
                                                i32 = i9;
                                            } else {
                                                i3 = i3;
                                                i8 = iZzg;
                                            }
                                            break;
                                        case 53:
                                        case 54:
                                            i26 = i92;
                                            i13 = i13;
                                            zzgxbVar2 = zzgxbVar;
                                            i12 = iZzs;
                                            i7 = i53;
                                            if (i38 == 0) {
                                                iZzg = zzgxc.zzk(bArr, i26, zzgxbVar2);
                                                unsafe2.putObject(obj3, j, Long.valueOf(zzgxbVar2.zzb));
                                                unsafe2.putInt(obj3, j3, i13);
                                            } else {
                                                iZzg = i26;
                                            }
                                            if (iZzg == i26) {
                                                i2 = i2;
                                                i3 = i3;
                                                i29 = i13;
                                                zzgxbVar4 = zzgxbVar2;
                                                i31 = i7;
                                                i30 = i12;
                                                i28 = -1;
                                                i33 = i10;
                                                unsafe4 = unsafe2;
                                                i32 = i9;
                                            } else {
                                                i3 = i3;
                                                i8 = iZzg;
                                            }
                                            break;
                                        case 55:
                                        case 62:
                                            i26 = i92;
                                            i13 = i13;
                                            zzgxbVar2 = zzgxbVar;
                                            i12 = iZzs;
                                            i7 = i53;
                                            if (i38 == 0) {
                                                iZzg = zzgxc.zzh(bArr, i26, zzgxbVar2);
                                                unsafe2.putObject(obj3, j, Integer.valueOf(zzgxbVar2.zza));
                                                unsafe2.putInt(obj3, j3, i13);
                                            } else {
                                                iZzg = i26;
                                            }
                                            if (iZzg == i26) {
                                                i2 = i2;
                                                i3 = i3;
                                                i29 = i13;
                                                zzgxbVar4 = zzgxbVar2;
                                                i31 = i7;
                                                i30 = i12;
                                                i28 = -1;
                                                i33 = i10;
                                                unsafe4 = unsafe2;
                                                i32 = i9;
                                            } else {
                                                i3 = i3;
                                                i8 = iZzg;
                                            }
                                            break;
                                        case 56:
                                        case 65:
                                            i26 = i92;
                                            i13 = i13;
                                            zzgxbVar2 = zzgxbVar;
                                            i12 = iZzs;
                                            i7 = i53;
                                            if (i38 == 1) {
                                                iZzg = i26 + 8;
                                                unsafe2.putObject(obj3, j, Long.valueOf(zzgxc.zzn(bArr, i26)));
                                                unsafe2.putInt(obj3, j3, i13);
                                            } else {
                                                iZzg = i26;
                                            }
                                            if (iZzg == i26) {
                                                i2 = i2;
                                                i3 = i3;
                                                i29 = i13;
                                                zzgxbVar4 = zzgxbVar2;
                                                i31 = i7;
                                                i30 = i12;
                                                i28 = -1;
                                                i33 = i10;
                                                unsafe4 = unsafe2;
                                                i32 = i9;
                                            } else {
                                                i3 = i3;
                                                i8 = iZzg;
                                            }
                                            break;
                                        case 57:
                                        case 64:
                                            i26 = i92;
                                            i13 = i13;
                                            zzgxbVar2 = zzgxbVar;
                                            i12 = iZzs;
                                            i7 = i53;
                                            if (i38 == 5) {
                                                iZzg = i26 + 4;
                                                unsafe2.putObject(obj3, j, Integer.valueOf(zzgxc.zzb(bArr, i26)));
                                                unsafe2.putInt(obj3, j3, i13);
                                            } else {
                                                iZzg = i26;
                                            }
                                            if (iZzg == i26) {
                                                i2 = i2;
                                                i3 = i3;
                                                i29 = i13;
                                                zzgxbVar4 = zzgxbVar2;
                                                i31 = i7;
                                                i30 = i12;
                                                i28 = -1;
                                                i33 = i10;
                                                unsafe4 = unsafe2;
                                                i32 = i9;
                                            } else {
                                                i3 = i3;
                                                i8 = iZzg;
                                            }
                                            break;
                                        case 58:
                                            i26 = i92;
                                            i13 = i13;
                                            zzgxbVar2 = zzgxbVar;
                                            i12 = iZzs;
                                            i7 = i53;
                                            if (i38 == 0) {
                                                iZzg = zzgxc.zzk(bArr, i26, zzgxbVar2);
                                                unsafe2.putObject(obj3, j, Boolean.valueOf(zzgxbVar2.zzb != 0));
                                                unsafe2.putInt(obj3, j3, i13);
                                            } else {
                                                iZzg = i26;
                                            }
                                            if (iZzg == i26) {
                                                i2 = i2;
                                                i3 = i3;
                                                i29 = i13;
                                                zzgxbVar4 = zzgxbVar2;
                                                i31 = i7;
                                                i30 = i12;
                                                i28 = -1;
                                                i33 = i10;
                                                unsafe4 = unsafe2;
                                                i32 = i9;
                                            } else {
                                                i3 = i3;
                                                i8 = iZzg;
                                            }
                                            break;
                                        case 59:
                                            i26 = i92;
                                            i13 = i13;
                                            zzgxbVar2 = zzgxbVar;
                                            i12 = iZzs;
                                            i7 = i53;
                                            if (i38 == 2) {
                                                iZzg = zzgxc.zzh(bArr, i26, zzgxbVar2);
                                                int i93 = zzgxbVar2.zza;
                                                if (i93 == 0) {
                                                    unsafe2.putObject(obj3, j, "");
                                                } else {
                                                    int i94 = iZzg + i93;
                                                    if ((i39 & 536870912) != 0 && !zzhbx.zzi(bArr, iZzg, i94)) {
                                                        throw new zzgzk("Protocol message had invalid UTF-8.");
                                                    }
                                                    unsafe2.putObject(obj3, j, new String(bArr, iZzg, i93, zzgzi.zza));
                                                    iZzg = i94;
                                                }
                                                unsafe2.putInt(obj3, j3, i13);
                                            } else {
                                                iZzg = i26;
                                            }
                                            if (iZzg == i26) {
                                                i2 = i2;
                                                i3 = i3;
                                                i29 = i13;
                                                zzgxbVar4 = zzgxbVar2;
                                                i31 = i7;
                                                i30 = i12;
                                                i28 = -1;
                                                i33 = i10;
                                                unsafe4 = unsafe2;
                                                i32 = i9;
                                            } else {
                                                i3 = i3;
                                                i8 = iZzg;
                                            }
                                            break;
                                        case 60:
                                            zzgxbVar3 = zzgxbVar;
                                            i27 = i13;
                                            i12 = iZzs;
                                            i7 = i53;
                                            if (i38 == 2) {
                                                Object objZzB = zzB(obj3, i27, i12);
                                                i26 = i92;
                                                iZzg = zzgxc.zzm(objZzB, zzx(i12), bArr, i92, i2, zzgxbVar);
                                                zzK(obj3, i27, i12, objZzB);
                                                zzgxbVar2 = zzgxbVar3;
                                                i13 = i27;
                                                unsafe2 = unsafe2;
                                            } else {
                                                i26 = i92;
                                                zzgxbVar2 = zzgxbVar3;
                                                i13 = i27;
                                                iZzg = i26;
                                            }
                                            if (iZzg == i26) {
                                                i2 = i2;
                                                i3 = i3;
                                                i29 = i13;
                                                zzgxbVar4 = zzgxbVar2;
                                                i31 = i7;
                                                i30 = i12;
                                                i28 = -1;
                                                i33 = i10;
                                                unsafe4 = unsafe2;
                                                i32 = i9;
                                            } else {
                                                i3 = i3;
                                                i8 = iZzg;
                                            }
                                            break;
                                        case 61:
                                            i27 = i13;
                                            zzgxbVar3 = zzgxbVar;
                                            i12 = iZzs;
                                            i7 = i53;
                                            if (i38 == 2) {
                                                iZza = zzgxc.zza(bArr, i92, zzgxbVar3);
                                                unsafe2.putObject(obj3, j, zzgxbVar3.zzc);
                                                unsafe2.putInt(obj3, j3, i27);
                                                i26 = i92;
                                                zzgxbVar2 = zzgxbVar3;
                                                i13 = i27;
                                                iZzg = iZza;
                                                if (iZzg == i26) {
                                                    i2 = i2;
                                                    i3 = i3;
                                                    i29 = i13;
                                                    zzgxbVar4 = zzgxbVar2;
                                                    i31 = i7;
                                                    i30 = i12;
                                                    i28 = -1;
                                                    i33 = i10;
                                                    unsafe4 = unsafe2;
                                                    i32 = i9;
                                                } else {
                                                    i3 = i3;
                                                    i8 = iZzg;
                                                }
                                            }
                                            i26 = i92;
                                            zzgxbVar2 = zzgxbVar3;
                                            i13 = i27;
                                            iZzg = i26;
                                            if (iZzg == i26) {
                                                i2 = i2;
                                                i3 = i3;
                                                i29 = i13;
                                                zzgxbVar4 = zzgxbVar2;
                                                i31 = i7;
                                                i30 = i12;
                                                i28 = -1;
                                                i33 = i10;
                                                unsafe4 = unsafe2;
                                                i32 = i9;
                                            } else {
                                                i3 = i3;
                                                i8 = iZzg;
                                            }
                                            break;
                                        case 63:
                                            i27 = i13;
                                            zzgxbVar3 = zzgxbVar;
                                            i12 = iZzs;
                                            i7 = i53;
                                            if (i38 == 0) {
                                                iZza = zzgxc.zzh(bArr, i92, zzgxbVar3);
                                                int i95 = zzgxbVar3.zza;
                                                zzgzb zzgzbVarZzw2 = zzw(i12);
                                                if (zzgzbVarZzw2 == null || zzgzbVarZzw2.zza(i95)) {
                                                    unsafe2.putObject(obj3, j, Integer.valueOf(i95));
                                                    unsafe2.putInt(obj3, j3, i27);
                                                } else {
                                                    zzd(obj).zzj(i7, Long.valueOf(i95));
                                                }
                                                i26 = i92;
                                                zzgxbVar2 = zzgxbVar3;
                                                i13 = i27;
                                                iZzg = iZza;
                                                if (iZzg == i26) {
                                                    i2 = i2;
                                                    i3 = i3;
                                                    i29 = i13;
                                                    zzgxbVar4 = zzgxbVar2;
                                                    i31 = i7;
                                                    i30 = i12;
                                                    i28 = -1;
                                                    i33 = i10;
                                                    unsafe4 = unsafe2;
                                                    i32 = i9;
                                                } else {
                                                    i3 = i3;
                                                    i8 = iZzg;
                                                }
                                            }
                                            i26 = i92;
                                            zzgxbVar2 = zzgxbVar3;
                                            i13 = i27;
                                            iZzg = i26;
                                            if (iZzg == i26) {
                                                i2 = i2;
                                                i3 = i3;
                                                i29 = i13;
                                                zzgxbVar4 = zzgxbVar2;
                                                i31 = i7;
                                                i30 = i12;
                                                i28 = -1;
                                                i33 = i10;
                                                unsafe4 = unsafe2;
                                                i32 = i9;
                                            } else {
                                                i3 = i3;
                                                i8 = iZzg;
                                            }
                                            break;
                                        case 66:
                                            i27 = i13;
                                            zzgxbVar3 = zzgxbVar;
                                            i12 = iZzs;
                                            i7 = i53;
                                            if (i38 == 0) {
                                                iZza = zzgxc.zzh(bArr, i92, zzgxbVar3);
                                                unsafe2.putObject(obj3, j, Integer.valueOf(zzgxt.zzD(zzgxbVar3.zza)));
                                                unsafe2.putInt(obj3, j3, i27);
                                                i26 = i92;
                                                zzgxbVar2 = zzgxbVar3;
                                                i13 = i27;
                                                iZzg = iZza;
                                                if (iZzg == i26) {
                                                    i2 = i2;
                                                    i3 = i3;
                                                    i29 = i13;
                                                    zzgxbVar4 = zzgxbVar2;
                                                    i31 = i7;
                                                    i30 = i12;
                                                    i28 = -1;
                                                    i33 = i10;
                                                    unsafe4 = unsafe2;
                                                    i32 = i9;
                                                } else {
                                                    i3 = i3;
                                                    i8 = iZzg;
                                                }
                                            }
                                            i26 = i92;
                                            zzgxbVar2 = zzgxbVar3;
                                            i13 = i27;
                                            iZzg = i26;
                                            if (iZzg == i26) {
                                                i2 = i2;
                                                i3 = i3;
                                                i29 = i13;
                                                zzgxbVar4 = zzgxbVar2;
                                                i31 = i7;
                                                i30 = i12;
                                                i28 = -1;
                                                i33 = i10;
                                                unsafe4 = unsafe2;
                                                i32 = i9;
                                            } else {
                                                i3 = i3;
                                                i8 = iZzg;
                                            }
                                            break;
                                        case 67:
                                            i27 = i13;
                                            zzgxbVar3 = zzgxbVar;
                                            i12 = iZzs;
                                            i7 = i53;
                                            if (i38 == 0) {
                                                int iZzk3 = zzgxc.zzk(bArr, i92, zzgxbVar3);
                                                unsafe2.putObject(obj3, j, Long.valueOf(zzgxt.zzF(zzgxbVar3.zzb)));
                                                unsafe2.putInt(obj3, j3, i27);
                                                i26 = i92;
                                                zzgxbVar2 = zzgxbVar3;
                                                i13 = i27;
                                                iZzg = iZzk3;
                                            } else {
                                                i26 = i92;
                                                zzgxbVar2 = zzgxbVar3;
                                                i13 = i27;
                                                iZzg = i26;
                                            }
                                            if (iZzg == i26) {
                                                i2 = i2;
                                                i3 = i3;
                                                i29 = i13;
                                                zzgxbVar4 = zzgxbVar2;
                                                i31 = i7;
                                                i30 = i12;
                                                i28 = -1;
                                                i33 = i10;
                                                unsafe4 = unsafe2;
                                                i32 = i9;
                                            } else {
                                                i3 = i3;
                                                i8 = iZzg;
                                            }
                                            break;
                                        case 68:
                                            if (i38 == 3) {
                                                Object objZzB2 = zzB(obj3, i13, iZzs);
                                                int iZzl2 = zzgxc.zzl(objZzB2, zzx(iZzs), bArr, i92, i2, (i53 & (-8)) | 4, zzgxbVar);
                                                zzK(obj3, i13, iZzs, objZzB2);
                                                i12 = iZzs;
                                                i26 = i92;
                                                zzgxbVar2 = zzgxbVar;
                                                i13 = i13;
                                                iZzg = iZzl2;
                                                i7 = i53;
                                            }
                                            if (iZzg == i26) {
                                                i3 = i3;
                                                i8 = iZzg;
                                                break;
                                            } else {
                                                i2 = i2;
                                                i3 = i3;
                                                i29 = i13;
                                                zzgxbVar4 = zzgxbVar2;
                                                i31 = i7;
                                                i30 = i12;
                                                i28 = -1;
                                                i33 = i10;
                                                unsafe4 = unsafe2;
                                                i32 = i9;
                                                break;
                                            }
                                        default:
                                            i26 = i92;
                                            i13 = i13;
                                            zzgxbVar2 = zzgxbVar;
                                            i12 = iZzs;
                                            i7 = i53;
                                            iZzg = i26;
                                            if (iZzg == i26) {
                                                i2 = i2;
                                                i3 = i3;
                                                i29 = i13;
                                                zzgxbVar4 = zzgxbVar2;
                                                i31 = i7;
                                                i30 = i12;
                                                i28 = -1;
                                                i33 = i10;
                                                unsafe4 = unsafe2;
                                                i32 = i9;
                                            } else {
                                                i3 = i3;
                                                i8 = iZzg;
                                            }
                                            break;
                                    }
                                } else {
                                    if (i38 == 2) {
                                        Object objZzz = zzz(iZzs);
                                        Object object = unsafe2.getObject(obj, j);
                                        if (zzhab.zza(object)) {
                                            zzhaa zzhaaVarZzb = zzhaa.zza().zzb();
                                            zzhab.zzb(zzhaaVarZzb, object);
                                            unsafe2.putObject(obj, j, zzhaaVarZzb);
                                        }
                                        throw null;
                                    }
                                    obj3 = obj;
                                    i8 = i34;
                                    zzgxbVar2 = zzgxbVar4;
                                    int i51112 = i53;
                                    i12 = iZzs;
                                    i7 = i51112;
                                }
                            }
                        } else if (i38 == 2) {
                            zzgzh zzgzhVarZzf2 = (zzgzh) unsafe5.getObject(obj3, j);
                            if (!zzgzhVarZzf2.zzc()) {
                                int size2 = zzgzhVarZzf2.size();
                                zzgzhVarZzf2 = zzgzhVarZzf2.zzf(size2 == 0 ? 10 : size2 + size2);
                                unsafe5.putObject(obj3, j, zzgzhVarZzf2);
                            }
                            int iZze2 = zzgxc.zze(zzx(iZzs), i53, bArr, i34, i2, zzgzhVarZzf2, zzgxbVar);
                            i3 = i3;
                            zzgxbVar4 = zzgxbVar;
                            i2 = i2;
                            unsafe4 = unsafe5;
                            i28 = -1;
                            i32 = i9;
                            i33 = i10;
                            i31 = i53;
                            i30 = iZzs;
                            i29 = i40;
                            iZzg = iZze2;
                        } else {
                            zzgxbVar4 = zzgxbVar;
                            unsafe2 = unsafe5;
                            i13 = i40;
                            i8 = i34;
                            zzgxbVar2 = zzgxbVar4;
                            int i51113 = i53;
                            i12 = iZzs;
                            i7 = i51113;
                        }
                    }
                } else {
                    i8 = i34;
                    i9 = i32;
                    i10 = i33;
                    i11 = i28;
                    unsafe2 = unsafe4;
                    zzgxbVar2 = zzgxbVar4;
                    i3 = i3;
                    i12 = 0;
                    i13 = i36;
                }
                if (i7 != i3 || i3 == 0) {
                    if (this.zzh) {
                        zzgyf zzgyfVar = zzgxbVar2.zzd;
                        zzgyf zzgyfVar2 = zzgyf.zza;
                        int i96 = zzhaq.zza;
                        if (zzgyfVar != zzgyf.zza) {
                            zzhag zzhagVar = this.zzg;
                            int i97 = zzgxc.zza;
                            if (zzgyfVar.zzc(zzhagVar, i13) != null) {
                                throw null;
                            }
                            iZzg = zzgxc.zzg(i7, bArr, i8, i2, zzd(obj), zzgxbVar);
                        } else {
                            iZzg = zzgxc.zzg(i7, bArr, i8, i2, zzd(obj), zzgxbVar);
                        }
                    } else {
                        iZzg = zzgxc.zzg(i7, bArr, i8, i2, zzd(obj), zzgxbVar);
                    }
                    i2 = i2;
                    i31 = i7;
                    i30 = i12;
                    i29 = i13;
                    unsafe4 = unsafe2;
                    i28 = i11;
                    i32 = i9;
                    i33 = i10;
                    zzgxbVar4 = zzgxbVar;
                    i3 = i3;
                } else {
                    unsafe = unsafe2;
                    i5 = i7;
                    i32 = i9;
                    i33 = i10;
                    i6 = 1048575;
                    i4 = i8;
                }
            } else {
                i3 = i3;
                unsafe = unsafe4;
                i4 = iZzg;
                i5 = i31;
                i6 = 1048575;
            }
        }
        if (i33 != i6) {
            unsafe.putInt(obj3, i33, i32);
        }
        for (int i98 = this.zzk; i98 < this.zzl; i98++) {
            zzy(obj, this.zzj[i98], null, this.zzm, obj);
        }
        if (i3 == 0) {
            if (i4 != i2) {
                throw new zzgzk("Failed to parse the message.");
            }
        } else if (i4 > i2 || i5 != i3) {
            throw new zzgzk("Failed to parse the message.");
        }
        return i4;
    }

    public final void zzi(Object obj, byte[] bArr, int i, int i2, zzgxb zzgxbVar) throws IOException {
        zzc(obj, bArr, i, i2, 0, zzgxbVar);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:100:0x0245 */
    /* JADX WARN: Code duplicated, block: B:101:0x0255 */
    /* JADX WARN: Code duplicated, block: B:102:0x0265 */
    /* JADX WARN: Code duplicated, block: B:103:0x0275 */
    /* JADX WARN: Code duplicated, block: B:104:0x0285 */
    /* JADX WARN: Code duplicated, block: B:105:0x0295 */
    /* JADX WARN: Code duplicated, block: B:106:0x02a5 */
    /* JADX WARN: Code duplicated, block: B:107:0x02b5 */
    /* JADX WARN: Code duplicated, block: B:108:0x02c5 */
    /* JADX WARN: Code duplicated, block: B:109:0x02d5 */
    /* JADX WARN: Code duplicated, block: B:110:0x02e5 */
    /* JADX WARN: Code duplicated, block: B:111:0x02f5 */
    /* JADX WARN: Code duplicated, block: B:112:0x0305 */
    /* JADX WARN: Code duplicated, block: B:113:0x0315 */
    /* JADX WARN: Code duplicated, block: B:114:0x0323 */
    /* JADX WARN: Code duplicated, block: B:115:0x0335 */
    /* JADX WARN: Code duplicated, block: B:117:0x034a */
    /* JADX WARN: Code duplicated, block: B:118:0x0359 */
    /* JADX WARN: Code duplicated, block: B:119:0x0368 */
    /* JADX WARN: Code duplicated, block: B:120:0x0377 */
    /* JADX WARN: Code duplicated, block: B:121:0x0386 */
    /* JADX WARN: Code duplicated, block: B:122:0x0395 */
    /* JADX WARN: Code duplicated, block: B:123:0x03a4 */
    /* JADX WARN: Code duplicated, block: B:124:0x03b3 */
    /* JADX WARN: Code duplicated, block: B:126:0x03cb */
    /* JADX WARN: Code duplicated, block: B:128:0x03e7 */
    /* JADX WARN: Code duplicated, block: B:129:0x03f4 */
    /* JADX WARN: Code duplicated, block: B:131:0x040f */
    /* JADX WARN: Code duplicated, block: B:132:0x0418 */
    /* JADX WARN: Code duplicated, block: B:134:0x0433 */
    /* JADX WARN: Code duplicated, block: B:135:0x043c */
    /* JADX WARN: Code duplicated, block: B:137:0x0457 */
    /* JADX WARN: Code duplicated, block: B:138:0x0460 */
    /* JADX WARN: Code duplicated, block: B:140:0x047b */
    /* JADX WARN: Code duplicated, block: B:141:0x0484 */
    /* JADX WARN: Code duplicated, block: B:143:0x049f */
    /* JADX WARN: Code duplicated, block: B:144:0x04a8 */
    /* JADX WARN: Code duplicated, block: B:146:0x04c3 */
    /* JADX WARN: Code duplicated, block: B:147:0x04cc */
    /* JADX WARN: Code duplicated, block: B:149:0x04e7 */
    /* JADX WARN: Code duplicated, block: B:150:0x04f2 */
    /* JADX WARN: Code duplicated, block: B:152:0x050d */
    /* JADX WARN: Code duplicated, block: B:153:0x051a */
    /* JADX WARN: Code duplicated, block: B:155:0x0535 */
    /* JADX WARN: Code duplicated, block: B:156:0x053e */
    /* JADX WARN: Code duplicated, block: B:158:0x0559 */
    /* JADX WARN: Code duplicated, block: B:159:0x0562 */
    /* JADX WARN: Code duplicated, block: B:161:0x057d */
    /* JADX WARN: Code duplicated, block: B:162:0x0586 */
    /* JADX WARN: Code duplicated, block: B:164:0x05a1 */
    /* JADX WARN: Code duplicated, block: B:165:0x05aa */
    /* JADX WARN: Code duplicated, block: B:167:0x05c5 */
    /* JADX WARN: Code duplicated, block: B:168:0x05ce */
    /* JADX WARN: Code duplicated, block: B:170:0x05e9 */
    /* JADX WARN: Code duplicated, block: B:171:0x05f2 */
    /* JADX WARN: Code duplicated, block: B:173:0x060d */
    /* JADX WARN: Code duplicated, block: B:174:0x0615 */
    /* JADX WARN: Code duplicated, block: B:176:0x0630 */
    /* JADX WARN: Code duplicated, block: B:177:0x0638 */
    /* JADX WARN: Code duplicated, block: B:179:0x0653 */
    /* JADX WARN: Code duplicated, block: B:190:0x01b9 */
    /* JADX WARN: Code duplicated, block: B:194:0x065a */
    /* JADX WARN: Code duplicated, block: B:196:0x065a */
    /* JADX WARN: Code duplicated, block: B:198:0x065a */
    /* JADX WARN: Code duplicated, block: B:200:0x065a */
    /* JADX WARN: Code duplicated, block: B:202:0x065a */
    /* JADX WARN: Code duplicated, block: B:204:0x065a */
    /* JADX WARN: Code duplicated, block: B:206:0x065a */
    /* JADX WARN: Code duplicated, block: B:208:0x065a */
    /* JADX WARN: Code duplicated, block: B:210:0x065a */
    /* JADX WARN: Code duplicated, block: B:212:0x065a */
    /* JADX WARN: Code duplicated, block: B:214:0x065a */
    /* JADX WARN: Code duplicated, block: B:216:0x065a */
    /* JADX WARN: Code duplicated, block: B:218:0x065a */
    /* JADX WARN: Code duplicated, block: B:220:0x065a */
    /* JADX WARN: Code duplicated, block: B:222:0x065a */
    /* JADX WARN: Code duplicated, block: B:224:0x065a */
    /* JADX WARN: Code duplicated, block: B:226:0x065a */
    /* JADX WARN: Code duplicated, block: B:228:0x065a */
    /* JADX WARN: Code duplicated, block: B:31:0x0094 */
    /* JADX WARN: Code duplicated, block: B:33:0x00a0 */
    /* JADX WARN: Code duplicated, block: B:35:0x00a6 */
    /* JADX WARN: Code duplicated, block: B:36:0x00b2 */
    /* JADX WARN: Code duplicated, block: B:38:0x00b8 */
    /* JADX WARN: Code duplicated, block: B:39:0x00c0 */
    /* JADX WARN: Code duplicated, block: B:41:0x00c6 */
    /* JADX WARN: Code duplicated, block: B:42:0x00ce */
    /* JADX WARN: Code duplicated, block: B:44:0x00d4 */
    /* JADX WARN: Code duplicated, block: B:45:0x00dc */
    /* JADX WARN: Code duplicated, block: B:47:0x00e2 */
    /* JADX WARN: Code duplicated, block: B:48:0x00ea */
    /* JADX WARN: Code duplicated, block: B:50:0x00f0 */
    /* JADX WARN: Code duplicated, block: B:51:0x00f8 */
    /* JADX WARN: Code duplicated, block: B:53:0x00fe */
    /* JADX WARN: Code duplicated, block: B:54:0x0106 */
    /* JADX WARN: Code duplicated, block: B:56:0x010c */
    /* JADX WARN: Code duplicated, block: B:57:0x0117 */
    /* JADX WARN: Code duplicated, block: B:59:0x011d */
    /* JADX WARN: Code duplicated, block: B:60:0x012a */
    /* JADX WARN: Code duplicated, block: B:62:0x0130 */
    /* JADX WARN: Code duplicated, block: B:63:0x0139 */
    /* JADX WARN: Code duplicated, block: B:65:0x013f */
    /* JADX WARN: Code duplicated, block: B:66:0x0148 */
    /* JADX WARN: Code duplicated, block: B:68:0x014e */
    /* JADX WARN: Code duplicated, block: B:69:0x0157 */
    /* JADX WARN: Code duplicated, block: B:71:0x015d */
    /* JADX WARN: Code duplicated, block: B:72:0x0166 */
    /* JADX WARN: Code duplicated, block: B:74:0x016c */
    /* JADX WARN: Code duplicated, block: B:75:0x0175 */
    /* JADX WARN: Code duplicated, block: B:77:0x017b */
    /* JADX WARN: Code duplicated, block: B:78:0x0184 */
    /* JADX WARN: Code duplicated, block: B:7:0x0023 */
    /* JADX WARN: Code duplicated, block: B:80:0x018a */
    /* JADX WARN: Code duplicated, block: B:81:0x0193 */
    /* JADX WARN: Code duplicated, block: B:83:0x0199 */
    /* JADX WARN: Code duplicated, block: B:84:0x01a2 */
    /* JADX WARN: Code duplicated, block: B:86:0x01a8 */
    /* JADX WARN: Code duplicated, block: B:87:0x01b1 */
    /* JADX WARN: Code duplicated, block: B:92:0x01c2 */
    /* JADX WARN: Code duplicated, block: B:93:0x01d5 */
    /* JADX WARN: Code duplicated, block: B:94:0x01e5 */
    /* JADX WARN: Code duplicated, block: B:95:0x01f5 */
    /* JADX WARN: Code duplicated, block: B:96:0x0205 */
    /* JADX WARN: Code duplicated, block: B:97:0x0215 */
    /* JADX WARN: Code duplicated, block: B:98:0x0225 */
    /* JADX WARN: Code duplicated, block: B:99:0x0235 */
    public final void zzj(Object obj, zzhca zzhcaVar) throws IOException {
        Map.Entry entry;
        Iterator it;
        int i;
        int i2;
        int i3;
        long j;
        boolean z;
        if (this.zzh) {
            zzgyk zzgykVar = ((zzgyr) obj).zza;
            if (zzgykVar.zza.isEmpty()) {
                entry = null;
                it = null;
            } else {
                Iterator itZzf = zzgykVar.zzf();
                entry = (Map.Entry) itZzf.next();
                it = itZzf;
            }
        } else {
            entry = null;
            it = null;
        }
        int[] iArr = this.zzc;
        Unsafe unsafe = zzb;
        int i4 = 1048575;
        int i5 = 1048575;
        int i6 = 0;
        int i7 = 0;
        while (i7 < iArr.length) {
            int iZzu = zzu(i7);
            int iZzt = zzt(iZzu);
            int i8 = iArr[i7];
            if (iZzt <= 17) {
                int i9 = iArr[i7 + 2];
                int i10 = i9 & i4;
                if (i10 != i5) {
                    i6 = i10 == i4 ? 0 : unsafe.getInt(obj, i10);
                    i5 = i10;
                } else {
                    i9 = i9;
                }
                i2 = i6;
                i3 = 1 << (i9 >>> 20);
                i = i5;
            } else {
                i = i5;
                i2 = i6;
                i3 = 0;
            }
            while (entry != null) {
                zzgyg zzgygVar = this.zzn;
                if (((zzgys) entry.getKey()).zza > i8) {
                    j = iZzu & 1048575;
                    switch (iZzt) {
                        case 0:
                            it = it;
                            iArr = iArr;
                            entry = entry;
                            if (zzO(obj, i7, i, i2, i3)) {
                                zzhcaVar.zzf(i8, zzhbs.zzb(obj, j));
                            }
                            i7 += 3;
                            i5 = i;
                            i6 = i2;
                            it = it;
                            iArr = iArr;
                            i4 = 1048575;
                            entry = entry;
                            break;
                        case 1:
                            it = it;
                            iArr = iArr;
                            entry = entry;
                            if (zzO(obj, i7, i, i2, i3)) {
                                zzhcaVar.zzo(i8, zzhbs.zzc(obj, j));
                            }
                            i7 += 3;
                            i5 = i;
                            i6 = i2;
                            it = it;
                            iArr = iArr;
                            i4 = 1048575;
                            entry = entry;
                            break;
                        case 2:
                            it = it;
                            iArr = iArr;
                            entry = entry;
                            if (zzO(obj, i7, i, i2, i3)) {
                                zzhcaVar.zzt(i8, unsafe.getLong(obj, j));
                            }
                            i7 += 3;
                            i5 = i;
                            i6 = i2;
                            it = it;
                            iArr = iArr;
                            i4 = 1048575;
                            entry = entry;
                            break;
                        case 3:
                            it = it;
                            iArr = iArr;
                            entry = entry;
                            if (zzO(obj, i7, i, i2, i3)) {
                                zzhcaVar.zzK(i8, unsafe.getLong(obj, j));
                            }
                            i7 += 3;
                            i5 = i;
                            i6 = i2;
                            it = it;
                            iArr = iArr;
                            i4 = 1048575;
                            entry = entry;
                            break;
                        case 4:
                            it = it;
                            iArr = iArr;
                            entry = entry;
                            if (zzO(obj, i7, i, i2, i3)) {
                                zzhcaVar.zzr(i8, unsafe.getInt(obj, j));
                            }
                            i7 += 3;
                            i5 = i;
                            i6 = i2;
                            it = it;
                            iArr = iArr;
                            i4 = 1048575;
                            entry = entry;
                            break;
                        case 5:
                            it = it;
                            iArr = iArr;
                            entry = entry;
                            if (zzO(obj, i7, i, i2, i3)) {
                                zzhcaVar.zzm(i8, unsafe.getLong(obj, j));
                            }
                            i7 += 3;
                            i5 = i;
                            i6 = i2;
                            it = it;
                            iArr = iArr;
                            i4 = 1048575;
                            entry = entry;
                            break;
                        case 6:
                            it = it;
                            iArr = iArr;
                            entry = entry;
                            if (zzO(obj, i7, i, i2, i3)) {
                                zzhcaVar.zzk(i8, unsafe.getInt(obj, j));
                            }
                            i7 += 3;
                            i5 = i;
                            i6 = i2;
                            it = it;
                            iArr = iArr;
                            i4 = 1048575;
                            entry = entry;
                            break;
                        case 7:
                            it = it;
                            iArr = iArr;
                            entry = entry;
                            if (zzO(obj, i7, i, i2, i3)) {
                                zzhcaVar.zzb(i8, zzhbs.zzz(obj, j));
                            }
                            i7 += 3;
                            i5 = i;
                            i6 = i2;
                            it = it;
                            iArr = iArr;
                            i4 = 1048575;
                            entry = entry;
                            break;
                        case 8:
                            it = it;
                            iArr = iArr;
                            entry = entry;
                            if (zzO(obj, i7, i, i2, i3)) {
                                zzT(i8, unsafe.getObject(obj, j), zzhcaVar);
                            }
                            i7 += 3;
                            i5 = i;
                            i6 = i2;
                            it = it;
                            iArr = iArr;
                            i4 = 1048575;
                            entry = entry;
                            break;
                        case 9:
                            it = it;
                            iArr = iArr;
                            entry = entry;
                            if (zzO(obj, i7, i, i2, i3)) {
                                zzhcaVar.zzv(i8, unsafe.getObject(obj, j), zzx(i7));
                            }
                            i7 += 3;
                            i5 = i;
                            i6 = i2;
                            it = it;
                            iArr = iArr;
                            i4 = 1048575;
                            entry = entry;
                            break;
                        case 10:
                            it = it;
                            iArr = iArr;
                            entry = entry;
                            if (zzO(obj, i7, i, i2, i3)) {
                                zzhcaVar.zzd(i8, (zzgxn) unsafe.getObject(obj, j));
                            }
                            i7 += 3;
                            i5 = i;
                            i6 = i2;
                            it = it;
                            iArr = iArr;
                            i4 = 1048575;
                            entry = entry;
                            break;
                        case 11:
                            it = it;
                            iArr = iArr;
                            entry = entry;
                            if (zzO(obj, i7, i, i2, i3)) {
                                zzhcaVar.zzI(i8, unsafe.getInt(obj, j));
                            }
                            i7 += 3;
                            i5 = i;
                            i6 = i2;
                            it = it;
                            iArr = iArr;
                            i4 = 1048575;
                            entry = entry;
                            break;
                        case 12:
                            it = it;
                            iArr = iArr;
                            entry = entry;
                            if (zzO(obj, i7, i, i2, i3)) {
                                zzhcaVar.zzi(i8, unsafe.getInt(obj, j));
                            }
                            i7 += 3;
                            i5 = i;
                            i6 = i2;
                            it = it;
                            iArr = iArr;
                            i4 = 1048575;
                            entry = entry;
                            break;
                        case 13:
                            it = it;
                            iArr = iArr;
                            entry = entry;
                            if (zzO(obj, i7, i, i2, i3)) {
                                zzhcaVar.zzx(i8, unsafe.getInt(obj, j));
                            }
                            i7 += 3;
                            i5 = i;
                            i6 = i2;
                            it = it;
                            iArr = iArr;
                            i4 = 1048575;
                            entry = entry;
                            break;
                        case 14:
                            it = it;
                            iArr = iArr;
                            entry = entry;
                            if (zzO(obj, i7, i, i2, i3)) {
                                zzhcaVar.zzz(i8, unsafe.getLong(obj, j));
                            }
                            i7 += 3;
                            i5 = i;
                            i6 = i2;
                            it = it;
                            iArr = iArr;
                            i4 = 1048575;
                            entry = entry;
                            break;
                        case 15:
                            it = it;
                            iArr = iArr;
                            entry = entry;
                            if (zzO(obj, i7, i, i2, i3)) {
                                zzhcaVar.zzB(i8, unsafe.getInt(obj, j));
                            }
                            i7 += 3;
                            i5 = i;
                            i6 = i2;
                            it = it;
                            iArr = iArr;
                            i4 = 1048575;
                            entry = entry;
                            break;
                        case 16:
                            it = it;
                            iArr = iArr;
                            entry = entry;
                            if (zzO(obj, i7, i, i2, i3)) {
                                zzhcaVar.zzD(i8, unsafe.getLong(obj, j));
                            }
                            i7 += 3;
                            i5 = i;
                            i6 = i2;
                            it = it;
                            iArr = iArr;
                            i4 = 1048575;
                            entry = entry;
                            break;
                        case 17:
                            it = it;
                            iArr = iArr;
                            entry = entry;
                            if (zzO(obj, i7, i, i2, i3)) {
                                zzhcaVar.zzq(i8, unsafe.getObject(obj, j), zzx(i7));
                            }
                            i7 += 3;
                            i5 = i;
                            i6 = i2;
                            it = it;
                            iArr = iArr;
                            i4 = 1048575;
                            entry = entry;
                            break;
                        case 18:
                            z = false;
                            zzhbb.zzt(iArr[i7], (List) unsafe.getObject(obj, j), zzhcaVar, false);
                            it = it;
                            iArr = iArr;
                            entry = entry;
                            i7 += 3;
                            i5 = i;
                            i6 = i2;
                            it = it;
                            iArr = iArr;
                            i4 = 1048575;
                            entry = entry;
                            break;
                        case 19:
                            z = false;
                            zzhbb.zzx(iArr[i7], (List) unsafe.getObject(obj, j), zzhcaVar, false);
                            it = it;
                            iArr = iArr;
                            entry = entry;
                            i7 += 3;
                            i5 = i;
                            i6 = i2;
                            it = it;
                            iArr = iArr;
                            i4 = 1048575;
                            entry = entry;
                            break;
                        case 20:
                            z = false;
                            zzhbb.zzA(iArr[i7], (List) unsafe.getObject(obj, j), zzhcaVar, false);
                            it = it;
                            iArr = iArr;
                            entry = entry;
                            i7 += 3;
                            i5 = i;
                            i6 = i2;
                            it = it;
                            iArr = iArr;
                            i4 = 1048575;
                            entry = entry;
                            break;
                        case 21:
                            z = false;
                            zzhbb.zzI(iArr[i7], (List) unsafe.getObject(obj, j), zzhcaVar, false);
                            it = it;
                            iArr = iArr;
                            entry = entry;
                            i7 += 3;
                            i5 = i;
                            i6 = i2;
                            it = it;
                            iArr = iArr;
                            i4 = 1048575;
                            entry = entry;
                            break;
                        case 22:
                            z = false;
                            zzhbb.zzz(iArr[i7], (List) unsafe.getObject(obj, j), zzhcaVar, false);
                            it = it;
                            iArr = iArr;
                            entry = entry;
                            i7 += 3;
                            i5 = i;
                            i6 = i2;
                            it = it;
                            iArr = iArr;
                            i4 = 1048575;
                            entry = entry;
                            break;
                        case 23:
                            z = false;
                            zzhbb.zzw(iArr[i7], (List) unsafe.getObject(obj, j), zzhcaVar, false);
                            it = it;
                            iArr = iArr;
                            entry = entry;
                            i7 += 3;
                            i5 = i;
                            i6 = i2;
                            it = it;
                            iArr = iArr;
                            i4 = 1048575;
                            entry = entry;
                            break;
                        case 24:
                            z = false;
                            zzhbb.zzv(iArr[i7], (List) unsafe.getObject(obj, j), zzhcaVar, false);
                            it = it;
                            iArr = iArr;
                            entry = entry;
                            i7 += 3;
                            i5 = i;
                            i6 = i2;
                            it = it;
                            iArr = iArr;
                            i4 = 1048575;
                            entry = entry;
                            break;
                        case 25:
                            z = false;
                            zzhbb.zzr(iArr[i7], (List) unsafe.getObject(obj, j), zzhcaVar, false);
                            it = it;
                            iArr = iArr;
                            entry = entry;
                            i7 += 3;
                            i5 = i;
                            i6 = i2;
                            it = it;
                            iArr = iArr;
                            i4 = 1048575;
                            entry = entry;
                            break;
                        case 26:
                            zzhbb.zzG(iArr[i7], (List) unsafe.getObject(obj, j), zzhcaVar);
                            i7 += 3;
                            i5 = i;
                            i6 = i2;
                            it = it;
                            iArr = iArr;
                            i4 = 1048575;
                            entry = entry;
                            break;
                        case 27:
                            zzhbb.zzB(iArr[i7], (List) unsafe.getObject(obj, j), zzhcaVar, zzx(i7));
                            i7 += 3;
                            i5 = i;
                            i6 = i2;
                            it = it;
                            iArr = iArr;
                            i4 = 1048575;
                            entry = entry;
                            break;
                        case 28:
                            zzhbb.zzs(iArr[i7], (List) unsafe.getObject(obj, j), zzhcaVar);
                            i7 += 3;
                            i5 = i;
                            i6 = i2;
                            it = it;
                            iArr = iArr;
                            i4 = 1048575;
                            entry = entry;
                            break;
                        case 29:
                            z = false;
                            zzhbb.zzH(iArr[i7], (List) unsafe.getObject(obj, j), zzhcaVar, false);
                            it = it;
                            iArr = iArr;
                            entry = entry;
                            i7 += 3;
                            i5 = i;
                            i6 = i2;
                            it = it;
                            iArr = iArr;
                            i4 = 1048575;
                            entry = entry;
                            break;
                        case 30:
                            z = false;
                            zzhbb.zzu(iArr[i7], (List) unsafe.getObject(obj, j), zzhcaVar, false);
                            it = it;
                            iArr = iArr;
                            entry = entry;
                            i7 += 3;
                            i5 = i;
                            i6 = i2;
                            it = it;
                            iArr = iArr;
                            i4 = 1048575;
                            entry = entry;
                            break;
                        case 31:
                            z = false;
                            zzhbb.zzC(iArr[i7], (List) unsafe.getObject(obj, j), zzhcaVar, false);
                            it = it;
                            iArr = iArr;
                            entry = entry;
                            i7 += 3;
                            i5 = i;
                            i6 = i2;
                            it = it;
                            iArr = iArr;
                            i4 = 1048575;
                            entry = entry;
                            break;
                        case 32:
                            z = false;
                            zzhbb.zzD(iArr[i7], (List) unsafe.getObject(obj, j), zzhcaVar, false);
                            it = it;
                            iArr = iArr;
                            entry = entry;
                            i7 += 3;
                            i5 = i;
                            i6 = i2;
                            it = it;
                            iArr = iArr;
                            i4 = 1048575;
                            entry = entry;
                            break;
                        case 33:
                            z = false;
                            zzhbb.zzE(iArr[i7], (List) unsafe.getObject(obj, j), zzhcaVar, false);
                            it = it;
                            iArr = iArr;
                            entry = entry;
                            i7 += 3;
                            i5 = i;
                            i6 = i2;
                            it = it;
                            iArr = iArr;
                            i4 = 1048575;
                            entry = entry;
                            break;
                        case 34:
                            z = false;
                            zzhbb.zzF(iArr[i7], (List) unsafe.getObject(obj, j), zzhcaVar, false);
                            it = it;
                            iArr = iArr;
                            entry = entry;
                            i7 += 3;
                            i5 = i;
                            i6 = i2;
                            it = it;
                            iArr = iArr;
                            i4 = 1048575;
                            entry = entry;
                            break;
                        case 35:
                            zzhbb.zzt(iArr[i7], (List) unsafe.getObject(obj, j), zzhcaVar, true);
                            i7 += 3;
                            i5 = i;
                            i6 = i2;
                            it = it;
                            iArr = iArr;
                            i4 = 1048575;
                            entry = entry;
                            break;
                        case 36:
                            zzhbb.zzx(iArr[i7], (List) unsafe.getObject(obj, j), zzhcaVar, true);
                            i7 += 3;
                            i5 = i;
                            i6 = i2;
                            it = it;
                            iArr = iArr;
                            i4 = 1048575;
                            entry = entry;
                            break;
                        case 37:
                            zzhbb.zzA(iArr[i7], (List) unsafe.getObject(obj, j), zzhcaVar, true);
                            i7 += 3;
                            i5 = i;
                            i6 = i2;
                            it = it;
                            iArr = iArr;
                            i4 = 1048575;
                            entry = entry;
                            break;
                        case 38:
                            zzhbb.zzI(iArr[i7], (List) unsafe.getObject(obj, j), zzhcaVar, true);
                            i7 += 3;
                            i5 = i;
                            i6 = i2;
                            it = it;
                            iArr = iArr;
                            i4 = 1048575;
                            entry = entry;
                            break;
                        case 39:
                            zzhbb.zzz(iArr[i7], (List) unsafe.getObject(obj, j), zzhcaVar, true);
                            i7 += 3;
                            i5 = i;
                            i6 = i2;
                            it = it;
                            iArr = iArr;
                            i4 = 1048575;
                            entry = entry;
                            break;
                        case 40:
                            zzhbb.zzw(iArr[i7], (List) unsafe.getObject(obj, j), zzhcaVar, true);
                            i7 += 3;
                            i5 = i;
                            i6 = i2;
                            it = it;
                            iArr = iArr;
                            i4 = 1048575;
                            entry = entry;
                            break;
                        case 41:
                            zzhbb.zzv(iArr[i7], (List) unsafe.getObject(obj, j), zzhcaVar, true);
                            i7 += 3;
                            i5 = i;
                            i6 = i2;
                            it = it;
                            iArr = iArr;
                            i4 = 1048575;
                            entry = entry;
                            break;
                        case 42:
                            zzhbb.zzr(iArr[i7], (List) unsafe.getObject(obj, j), zzhcaVar, true);
                            i7 += 3;
                            i5 = i;
                            i6 = i2;
                            it = it;
                            iArr = iArr;
                            i4 = 1048575;
                            entry = entry;
                            break;
                        case 43:
                            zzhbb.zzH(iArr[i7], (List) unsafe.getObject(obj, j), zzhcaVar, true);
                            i7 += 3;
                            i5 = i;
                            i6 = i2;
                            it = it;
                            iArr = iArr;
                            i4 = 1048575;
                            entry = entry;
                            break;
                        case 44:
                            zzhbb.zzu(iArr[i7], (List) unsafe.getObject(obj, j), zzhcaVar, true);
                            i7 += 3;
                            i5 = i;
                            i6 = i2;
                            it = it;
                            iArr = iArr;
                            i4 = 1048575;
                            entry = entry;
                            break;
                        case 45:
                            zzhbb.zzC(iArr[i7], (List) unsafe.getObject(obj, j), zzhcaVar, true);
                            i7 += 3;
                            i5 = i;
                            i6 = i2;
                            it = it;
                            iArr = iArr;
                            i4 = 1048575;
                            entry = entry;
                            break;
                        case 46:
                            zzhbb.zzD(iArr[i7], (List) unsafe.getObject(obj, j), zzhcaVar, true);
                            i7 += 3;
                            i5 = i;
                            i6 = i2;
                            it = it;
                            iArr = iArr;
                            i4 = 1048575;
                            entry = entry;
                            break;
                        case 47:
                            zzhbb.zzE(iArr[i7], (List) unsafe.getObject(obj, j), zzhcaVar, true);
                            i7 += 3;
                            i5 = i;
                            i6 = i2;
                            it = it;
                            iArr = iArr;
                            i4 = 1048575;
                            entry = entry;
                            break;
                        case 48:
                            zzhbb.zzF(iArr[i7], (List) unsafe.getObject(obj, j), zzhcaVar, true);
                            i7 += 3;
                            i5 = i;
                            i6 = i2;
                            it = it;
                            iArr = iArr;
                            i4 = 1048575;
                            entry = entry;
                            break;
                        case 49:
                            zzhbb.zzy(iArr[i7], (List) unsafe.getObject(obj, j), zzhcaVar, zzx(i7));
                            i7 += 3;
                            i5 = i;
                            i6 = i2;
                            it = it;
                            iArr = iArr;
                            i4 = 1048575;
                            entry = entry;
                            break;
                        case 50:
                            if (unsafe.getObject(obj, j) != null) {
                                throw null;
                            }
                            i7 += 3;
                            i5 = i;
                            i6 = i2;
                            it = it;
                            iArr = iArr;
                            i4 = 1048575;
                            entry = entry;
                            break;
                        case 51:
                            if (zzR(obj, i8, i7)) {
                                zzhcaVar.zzf(i8, zzn(obj, j));
                            }
                            i7 += 3;
                            i5 = i;
                            i6 = i2;
                            it = it;
                            iArr = iArr;
                            i4 = 1048575;
                            entry = entry;
                            break;
                        case 52:
                            if (zzR(obj, i8, i7)) {
                                zzhcaVar.zzo(i8, zzo(obj, j));
                            }
                            i7 += 3;
                            i5 = i;
                            i6 = i2;
                            it = it;
                            iArr = iArr;
                            i4 = 1048575;
                            entry = entry;
                            break;
                        case 53:
                            if (zzR(obj, i8, i7)) {
                                zzhcaVar.zzt(i8, zzv(obj, j));
                            }
                            i7 += 3;
                            i5 = i;
                            i6 = i2;
                            it = it;
                            iArr = iArr;
                            i4 = 1048575;
                            entry = entry;
                            break;
                        case 54:
                            if (zzR(obj, i8, i7)) {
                                zzhcaVar.zzK(i8, zzv(obj, j));
                            }
                            i7 += 3;
                            i5 = i;
                            i6 = i2;
                            it = it;
                            iArr = iArr;
                            i4 = 1048575;
                            entry = entry;
                            break;
                        case 55:
                            if (zzR(obj, i8, i7)) {
                                zzhcaVar.zzr(i8, zzp(obj, j));
                            }
                            i7 += 3;
                            i5 = i;
                            i6 = i2;
                            it = it;
                            iArr = iArr;
                            i4 = 1048575;
                            entry = entry;
                            break;
                        case 56:
                            if (zzR(obj, i8, i7)) {
                                zzhcaVar.zzm(i8, zzv(obj, j));
                            }
                            i7 += 3;
                            i5 = i;
                            i6 = i2;
                            it = it;
                            iArr = iArr;
                            i4 = 1048575;
                            entry = entry;
                            break;
                        case 57:
                            if (zzR(obj, i8, i7)) {
                                zzhcaVar.zzk(i8, zzp(obj, j));
                            }
                            i7 += 3;
                            i5 = i;
                            i6 = i2;
                            it = it;
                            iArr = iArr;
                            i4 = 1048575;
                            entry = entry;
                            break;
                        case 58:
                            if (zzR(obj, i8, i7)) {
                                zzhcaVar.zzb(i8, zzS(obj, j));
                            }
                            i7 += 3;
                            i5 = i;
                            i6 = i2;
                            it = it;
                            iArr = iArr;
                            i4 = 1048575;
                            entry = entry;
                            break;
                        case 59:
                            if (zzR(obj, i8, i7)) {
                                zzT(i8, unsafe.getObject(obj, j), zzhcaVar);
                            }
                            i7 += 3;
                            i5 = i;
                            i6 = i2;
                            it = it;
                            iArr = iArr;
                            i4 = 1048575;
                            entry = entry;
                            break;
                        case 60:
                            if (zzR(obj, i8, i7)) {
                                zzhcaVar.zzv(i8, unsafe.getObject(obj, j), zzx(i7));
                            }
                            i7 += 3;
                            i5 = i;
                            i6 = i2;
                            it = it;
                            iArr = iArr;
                            i4 = 1048575;
                            entry = entry;
                            break;
                        case 61:
                            if (zzR(obj, i8, i7)) {
                                zzhcaVar.zzd(i8, (zzgxn) unsafe.getObject(obj, j));
                            }
                            i7 += 3;
                            i5 = i;
                            i6 = i2;
                            it = it;
                            iArr = iArr;
                            i4 = 1048575;
                            entry = entry;
                            break;
                        case 62:
                            if (zzR(obj, i8, i7)) {
                                zzhcaVar.zzI(i8, zzp(obj, j));
                            }
                            i7 += 3;
                            i5 = i;
                            i6 = i2;
                            it = it;
                            iArr = iArr;
                            i4 = 1048575;
                            entry = entry;
                            break;
                        case 63:
                            if (zzR(obj, i8, i7)) {
                                zzhcaVar.zzi(i8, zzp(obj, j));
                            }
                            i7 += 3;
                            i5 = i;
                            i6 = i2;
                            it = it;
                            iArr = iArr;
                            i4 = 1048575;
                            entry = entry;
                            break;
                        case 64:
                            if (zzR(obj, i8, i7)) {
                                zzhcaVar.zzx(i8, zzp(obj, j));
                            }
                            i7 += 3;
                            i5 = i;
                            i6 = i2;
                            it = it;
                            iArr = iArr;
                            i4 = 1048575;
                            entry = entry;
                            break;
                        case 65:
                            if (zzR(obj, i8, i7)) {
                                zzhcaVar.zzz(i8, zzv(obj, j));
                            }
                            i7 += 3;
                            i5 = i;
                            i6 = i2;
                            it = it;
                            iArr = iArr;
                            i4 = 1048575;
                            entry = entry;
                            break;
                        case 66:
                            if (zzR(obj, i8, i7)) {
                                zzhcaVar.zzB(i8, zzp(obj, j));
                            }
                            i7 += 3;
                            i5 = i;
                            i6 = i2;
                            it = it;
                            iArr = iArr;
                            i4 = 1048575;
                            entry = entry;
                            break;
                        case 67:
                            if (zzR(obj, i8, i7)) {
                                zzhcaVar.zzD(i8, zzv(obj, j));
                            }
                            i7 += 3;
                            i5 = i;
                            i6 = i2;
                            it = it;
                            iArr = iArr;
                            i4 = 1048575;
                            entry = entry;
                            break;
                        case 68:
                            if (zzR(obj, i8, i7)) {
                                zzhcaVar.zzq(i8, unsafe.getObject(obj, j), zzx(i7));
                            }
                            i7 += 3;
                            i5 = i;
                            i6 = i2;
                            it = it;
                            iArr = iArr;
                            i4 = 1048575;
                            entry = entry;
                            break;
                        default:
                            i7 += 3;
                            i5 = i;
                            i6 = i2;
                            it = it;
                            iArr = iArr;
                            i4 = 1048575;
                            entry = entry;
                            break;
                    }
                } else {
                    zzgygVar.zzb(zzhcaVar, entry);
                    entry = it.hasNext() ? (Map.Entry) it.next() : null;
                }
            }
            j = iZzu & 1048575;
            switch (iZzt) {
                case 0:
                    it = it;
                    iArr = iArr;
                    entry = entry;
                    if (zzO(obj, i7, i, i2, i3)) {
                        zzhcaVar.zzf(i8, zzhbs.zzb(obj, j));
                    }
                    i7 += 3;
                    i5 = i;
                    i6 = i2;
                    it = it;
                    iArr = iArr;
                    i4 = 1048575;
                    entry = entry;
                    break;
                case 1:
                    it = it;
                    iArr = iArr;
                    entry = entry;
                    if (zzO(obj, i7, i, i2, i3)) {
                        zzhcaVar.zzo(i8, zzhbs.zzc(obj, j));
                    }
                    i7 += 3;
                    i5 = i;
                    i6 = i2;
                    it = it;
                    iArr = iArr;
                    i4 = 1048575;
                    entry = entry;
                    break;
                case 2:
                    it = it;
                    iArr = iArr;
                    entry = entry;
                    if (zzO(obj, i7, i, i2, i3)) {
                        zzhcaVar.zzt(i8, unsafe.getLong(obj, j));
                    }
                    i7 += 3;
                    i5 = i;
                    i6 = i2;
                    it = it;
                    iArr = iArr;
                    i4 = 1048575;
                    entry = entry;
                    break;
                case 3:
                    it = it;
                    iArr = iArr;
                    entry = entry;
                    if (zzO(obj, i7, i, i2, i3)) {
                        zzhcaVar.zzK(i8, unsafe.getLong(obj, j));
                    }
                    i7 += 3;
                    i5 = i;
                    i6 = i2;
                    it = it;
                    iArr = iArr;
                    i4 = 1048575;
                    entry = entry;
                    break;
                case 4:
                    it = it;
                    iArr = iArr;
                    entry = entry;
                    if (zzO(obj, i7, i, i2, i3)) {
                        zzhcaVar.zzr(i8, unsafe.getInt(obj, j));
                    }
                    i7 += 3;
                    i5 = i;
                    i6 = i2;
                    it = it;
                    iArr = iArr;
                    i4 = 1048575;
                    entry = entry;
                    break;
                case 5:
                    it = it;
                    iArr = iArr;
                    entry = entry;
                    if (zzO(obj, i7, i, i2, i3)) {
                        zzhcaVar.zzm(i8, unsafe.getLong(obj, j));
                    }
                    i7 += 3;
                    i5 = i;
                    i6 = i2;
                    it = it;
                    iArr = iArr;
                    i4 = 1048575;
                    entry = entry;
                    break;
                case 6:
                    it = it;
                    iArr = iArr;
                    entry = entry;
                    if (zzO(obj, i7, i, i2, i3)) {
                        zzhcaVar.zzk(i8, unsafe.getInt(obj, j));
                    }
                    i7 += 3;
                    i5 = i;
                    i6 = i2;
                    it = it;
                    iArr = iArr;
                    i4 = 1048575;
                    entry = entry;
                    break;
                case 7:
                    it = it;
                    iArr = iArr;
                    entry = entry;
                    if (zzO(obj, i7, i, i2, i3)) {
                        zzhcaVar.zzb(i8, zzhbs.zzz(obj, j));
                    }
                    i7 += 3;
                    i5 = i;
                    i6 = i2;
                    it = it;
                    iArr = iArr;
                    i4 = 1048575;
                    entry = entry;
                    break;
                case 8:
                    it = it;
                    iArr = iArr;
                    entry = entry;
                    if (zzO(obj, i7, i, i2, i3)) {
                        zzT(i8, unsafe.getObject(obj, j), zzhcaVar);
                    }
                    i7 += 3;
                    i5 = i;
                    i6 = i2;
                    it = it;
                    iArr = iArr;
                    i4 = 1048575;
                    entry = entry;
                    break;
                case 9:
                    it = it;
                    iArr = iArr;
                    entry = entry;
                    if (zzO(obj, i7, i, i2, i3)) {
                        zzhcaVar.zzv(i8, unsafe.getObject(obj, j), zzx(i7));
                    }
                    i7 += 3;
                    i5 = i;
                    i6 = i2;
                    it = it;
                    iArr = iArr;
                    i4 = 1048575;
                    entry = entry;
                    break;
                case 10:
                    it = it;
                    iArr = iArr;
                    entry = entry;
                    if (zzO(obj, i7, i, i2, i3)) {
                        zzhcaVar.zzd(i8, (zzgxn) unsafe.getObject(obj, j));
                    }
                    i7 += 3;
                    i5 = i;
                    i6 = i2;
                    it = it;
                    iArr = iArr;
                    i4 = 1048575;
                    entry = entry;
                    break;
                case 11:
                    it = it;
                    iArr = iArr;
                    entry = entry;
                    if (zzO(obj, i7, i, i2, i3)) {
                        zzhcaVar.zzI(i8, unsafe.getInt(obj, j));
                    }
                    i7 += 3;
                    i5 = i;
                    i6 = i2;
                    it = it;
                    iArr = iArr;
                    i4 = 1048575;
                    entry = entry;
                    break;
                case 12:
                    it = it;
                    iArr = iArr;
                    entry = entry;
                    if (zzO(obj, i7, i, i2, i3)) {
                        zzhcaVar.zzi(i8, unsafe.getInt(obj, j));
                    }
                    i7 += 3;
                    i5 = i;
                    i6 = i2;
                    it = it;
                    iArr = iArr;
                    i4 = 1048575;
                    entry = entry;
                    break;
                case 13:
                    it = it;
                    iArr = iArr;
                    entry = entry;
                    if (zzO(obj, i7, i, i2, i3)) {
                        zzhcaVar.zzx(i8, unsafe.getInt(obj, j));
                    }
                    i7 += 3;
                    i5 = i;
                    i6 = i2;
                    it = it;
                    iArr = iArr;
                    i4 = 1048575;
                    entry = entry;
                    break;
                case 14:
                    it = it;
                    iArr = iArr;
                    entry = entry;
                    if (zzO(obj, i7, i, i2, i3)) {
                        zzhcaVar.zzz(i8, unsafe.getLong(obj, j));
                    }
                    i7 += 3;
                    i5 = i;
                    i6 = i2;
                    it = it;
                    iArr = iArr;
                    i4 = 1048575;
                    entry = entry;
                    break;
                case 15:
                    it = it;
                    iArr = iArr;
                    entry = entry;
                    if (zzO(obj, i7, i, i2, i3)) {
                        zzhcaVar.zzB(i8, unsafe.getInt(obj, j));
                    }
                    i7 += 3;
                    i5 = i;
                    i6 = i2;
                    it = it;
                    iArr = iArr;
                    i4 = 1048575;
                    entry = entry;
                    break;
                case 16:
                    it = it;
                    iArr = iArr;
                    entry = entry;
                    if (zzO(obj, i7, i, i2, i3)) {
                        zzhcaVar.zzD(i8, unsafe.getLong(obj, j));
                    }
                    i7 += 3;
                    i5 = i;
                    i6 = i2;
                    it = it;
                    iArr = iArr;
                    i4 = 1048575;
                    entry = entry;
                    break;
                case 17:
                    it = it;
                    iArr = iArr;
                    entry = entry;
                    if (zzO(obj, i7, i, i2, i3)) {
                        zzhcaVar.zzq(i8, unsafe.getObject(obj, j), zzx(i7));
                    }
                    i7 += 3;
                    i5 = i;
                    i6 = i2;
                    it = it;
                    iArr = iArr;
                    i4 = 1048575;
                    entry = entry;
                    break;
                case 18:
                    z = false;
                    zzhbb.zzt(iArr[i7], (List) unsafe.getObject(obj, j), zzhcaVar, false);
                    it = it;
                    iArr = iArr;
                    entry = entry;
                    i7 += 3;
                    i5 = i;
                    i6 = i2;
                    it = it;
                    iArr = iArr;
                    i4 = 1048575;
                    entry = entry;
                    break;
                case 19:
                    z = false;
                    zzhbb.zzx(iArr[i7], (List) unsafe.getObject(obj, j), zzhcaVar, false);
                    it = it;
                    iArr = iArr;
                    entry = entry;
                    i7 += 3;
                    i5 = i;
                    i6 = i2;
                    it = it;
                    iArr = iArr;
                    i4 = 1048575;
                    entry = entry;
                    break;
                case 20:
                    z = false;
                    zzhbb.zzA(iArr[i7], (List) unsafe.getObject(obj, j), zzhcaVar, false);
                    it = it;
                    iArr = iArr;
                    entry = entry;
                    i7 += 3;
                    i5 = i;
                    i6 = i2;
                    it = it;
                    iArr = iArr;
                    i4 = 1048575;
                    entry = entry;
                    break;
                case 21:
                    z = false;
                    zzhbb.zzI(iArr[i7], (List) unsafe.getObject(obj, j), zzhcaVar, false);
                    it = it;
                    iArr = iArr;
                    entry = entry;
                    i7 += 3;
                    i5 = i;
                    i6 = i2;
                    it = it;
                    iArr = iArr;
                    i4 = 1048575;
                    entry = entry;
                    break;
                case 22:
                    z = false;
                    zzhbb.zzz(iArr[i7], (List) unsafe.getObject(obj, j), zzhcaVar, false);
                    it = it;
                    iArr = iArr;
                    entry = entry;
                    i7 += 3;
                    i5 = i;
                    i6 = i2;
                    it = it;
                    iArr = iArr;
                    i4 = 1048575;
                    entry = entry;
                    break;
                case 23:
                    z = false;
                    zzhbb.zzw(iArr[i7], (List) unsafe.getObject(obj, j), zzhcaVar, false);
                    it = it;
                    iArr = iArr;
                    entry = entry;
                    i7 += 3;
                    i5 = i;
                    i6 = i2;
                    it = it;
                    iArr = iArr;
                    i4 = 1048575;
                    entry = entry;
                    break;
                case 24:
                    z = false;
                    zzhbb.zzv(iArr[i7], (List) unsafe.getObject(obj, j), zzhcaVar, false);
                    it = it;
                    iArr = iArr;
                    entry = entry;
                    i7 += 3;
                    i5 = i;
                    i6 = i2;
                    it = it;
                    iArr = iArr;
                    i4 = 1048575;
                    entry = entry;
                    break;
                case 25:
                    z = false;
                    zzhbb.zzr(iArr[i7], (List) unsafe.getObject(obj, j), zzhcaVar, false);
                    it = it;
                    iArr = iArr;
                    entry = entry;
                    i7 += 3;
                    i5 = i;
                    i6 = i2;
                    it = it;
                    iArr = iArr;
                    i4 = 1048575;
                    entry = entry;
                    break;
                case 26:
                    zzhbb.zzG(iArr[i7], (List) unsafe.getObject(obj, j), zzhcaVar);
                    i7 += 3;
                    i5 = i;
                    i6 = i2;
                    it = it;
                    iArr = iArr;
                    i4 = 1048575;
                    entry = entry;
                    break;
                case 27:
                    zzhbb.zzB(iArr[i7], (List) unsafe.getObject(obj, j), zzhcaVar, zzx(i7));
                    i7 += 3;
                    i5 = i;
                    i6 = i2;
                    it = it;
                    iArr = iArr;
                    i4 = 1048575;
                    entry = entry;
                    break;
                case 28:
                    zzhbb.zzs(iArr[i7], (List) unsafe.getObject(obj, j), zzhcaVar);
                    i7 += 3;
                    i5 = i;
                    i6 = i2;
                    it = it;
                    iArr = iArr;
                    i4 = 1048575;
                    entry = entry;
                    break;
                case 29:
                    z = false;
                    zzhbb.zzH(iArr[i7], (List) unsafe.getObject(obj, j), zzhcaVar, false);
                    it = it;
                    iArr = iArr;
                    entry = entry;
                    i7 += 3;
                    i5 = i;
                    i6 = i2;
                    it = it;
                    iArr = iArr;
                    i4 = 1048575;
                    entry = entry;
                    break;
                case 30:
                    z = false;
                    zzhbb.zzu(iArr[i7], (List) unsafe.getObject(obj, j), zzhcaVar, false);
                    it = it;
                    iArr = iArr;
                    entry = entry;
                    i7 += 3;
                    i5 = i;
                    i6 = i2;
                    it = it;
                    iArr = iArr;
                    i4 = 1048575;
                    entry = entry;
                    break;
                case 31:
                    z = false;
                    zzhbb.zzC(iArr[i7], (List) unsafe.getObject(obj, j), zzhcaVar, false);
                    it = it;
                    iArr = iArr;
                    entry = entry;
                    i7 += 3;
                    i5 = i;
                    i6 = i2;
                    it = it;
                    iArr = iArr;
                    i4 = 1048575;
                    entry = entry;
                    break;
                case 32:
                    z = false;
                    zzhbb.zzD(iArr[i7], (List) unsafe.getObject(obj, j), zzhcaVar, false);
                    it = it;
                    iArr = iArr;
                    entry = entry;
                    i7 += 3;
                    i5 = i;
                    i6 = i2;
                    it = it;
                    iArr = iArr;
                    i4 = 1048575;
                    entry = entry;
                    break;
                case 33:
                    z = false;
                    zzhbb.zzE(iArr[i7], (List) unsafe.getObject(obj, j), zzhcaVar, false);
                    it = it;
                    iArr = iArr;
                    entry = entry;
                    i7 += 3;
                    i5 = i;
                    i6 = i2;
                    it = it;
                    iArr = iArr;
                    i4 = 1048575;
                    entry = entry;
                    break;
                case 34:
                    z = false;
                    zzhbb.zzF(iArr[i7], (List) unsafe.getObject(obj, j), zzhcaVar, false);
                    it = it;
                    iArr = iArr;
                    entry = entry;
                    i7 += 3;
                    i5 = i;
                    i6 = i2;
                    it = it;
                    iArr = iArr;
                    i4 = 1048575;
                    entry = entry;
                    break;
                case 35:
                    zzhbb.zzt(iArr[i7], (List) unsafe.getObject(obj, j), zzhcaVar, true);
                    i7 += 3;
                    i5 = i;
                    i6 = i2;
                    it = it;
                    iArr = iArr;
                    i4 = 1048575;
                    entry = entry;
                    break;
                case 36:
                    zzhbb.zzx(iArr[i7], (List) unsafe.getObject(obj, j), zzhcaVar, true);
                    i7 += 3;
                    i5 = i;
                    i6 = i2;
                    it = it;
                    iArr = iArr;
                    i4 = 1048575;
                    entry = entry;
                    break;
                case 37:
                    zzhbb.zzA(iArr[i7], (List) unsafe.getObject(obj, j), zzhcaVar, true);
                    i7 += 3;
                    i5 = i;
                    i6 = i2;
                    it = it;
                    iArr = iArr;
                    i4 = 1048575;
                    entry = entry;
                    break;
                case 38:
                    zzhbb.zzI(iArr[i7], (List) unsafe.getObject(obj, j), zzhcaVar, true);
                    i7 += 3;
                    i5 = i;
                    i6 = i2;
                    it = it;
                    iArr = iArr;
                    i4 = 1048575;
                    entry = entry;
                    break;
                case 39:
                    zzhbb.zzz(iArr[i7], (List) unsafe.getObject(obj, j), zzhcaVar, true);
                    i7 += 3;
                    i5 = i;
                    i6 = i2;
                    it = it;
                    iArr = iArr;
                    i4 = 1048575;
                    entry = entry;
                    break;
                case 40:
                    zzhbb.zzw(iArr[i7], (List) unsafe.getObject(obj, j), zzhcaVar, true);
                    i7 += 3;
                    i5 = i;
                    i6 = i2;
                    it = it;
                    iArr = iArr;
                    i4 = 1048575;
                    entry = entry;
                    break;
                case 41:
                    zzhbb.zzv(iArr[i7], (List) unsafe.getObject(obj, j), zzhcaVar, true);
                    i7 += 3;
                    i5 = i;
                    i6 = i2;
                    it = it;
                    iArr = iArr;
                    i4 = 1048575;
                    entry = entry;
                    break;
                case 42:
                    zzhbb.zzr(iArr[i7], (List) unsafe.getObject(obj, j), zzhcaVar, true);
                    i7 += 3;
                    i5 = i;
                    i6 = i2;
                    it = it;
                    iArr = iArr;
                    i4 = 1048575;
                    entry = entry;
                    break;
                case 43:
                    zzhbb.zzH(iArr[i7], (List) unsafe.getObject(obj, j), zzhcaVar, true);
                    i7 += 3;
                    i5 = i;
                    i6 = i2;
                    it = it;
                    iArr = iArr;
                    i4 = 1048575;
                    entry = entry;
                    break;
                case 44:
                    zzhbb.zzu(iArr[i7], (List) unsafe.getObject(obj, j), zzhcaVar, true);
                    i7 += 3;
                    i5 = i;
                    i6 = i2;
                    it = it;
                    iArr = iArr;
                    i4 = 1048575;
                    entry = entry;
                    break;
                case 45:
                    zzhbb.zzC(iArr[i7], (List) unsafe.getObject(obj, j), zzhcaVar, true);
                    i7 += 3;
                    i5 = i;
                    i6 = i2;
                    it = it;
                    iArr = iArr;
                    i4 = 1048575;
                    entry = entry;
                    break;
                case 46:
                    zzhbb.zzD(iArr[i7], (List) unsafe.getObject(obj, j), zzhcaVar, true);
                    i7 += 3;
                    i5 = i;
                    i6 = i2;
                    it = it;
                    iArr = iArr;
                    i4 = 1048575;
                    entry = entry;
                    break;
                case 47:
                    zzhbb.zzE(iArr[i7], (List) unsafe.getObject(obj, j), zzhcaVar, true);
                    i7 += 3;
                    i5 = i;
                    i6 = i2;
                    it = it;
                    iArr = iArr;
                    i4 = 1048575;
                    entry = entry;
                    break;
                case 48:
                    zzhbb.zzF(iArr[i7], (List) unsafe.getObject(obj, j), zzhcaVar, true);
                    i7 += 3;
                    i5 = i;
                    i6 = i2;
                    it = it;
                    iArr = iArr;
                    i4 = 1048575;
                    entry = entry;
                    break;
                case 49:
                    zzhbb.zzy(iArr[i7], (List) unsafe.getObject(obj, j), zzhcaVar, zzx(i7));
                    i7 += 3;
                    i5 = i;
                    i6 = i2;
                    it = it;
                    iArr = iArr;
                    i4 = 1048575;
                    entry = entry;
                    break;
                case 50:
                    if (unsafe.getObject(obj, j) != null) {
                        throw null;
                    }
                    i7 += 3;
                    i5 = i;
                    i6 = i2;
                    it = it;
                    iArr = iArr;
                    i4 = 1048575;
                    entry = entry;
                    break;
                case 51:
                    if (zzR(obj, i8, i7)) {
                        zzhcaVar.zzf(i8, zzn(obj, j));
                    }
                    i7 += 3;
                    i5 = i;
                    i6 = i2;
                    it = it;
                    iArr = iArr;
                    i4 = 1048575;
                    entry = entry;
                    break;
                case 52:
                    if (zzR(obj, i8, i7)) {
                        zzhcaVar.zzo(i8, zzo(obj, j));
                    }
                    i7 += 3;
                    i5 = i;
                    i6 = i2;
                    it = it;
                    iArr = iArr;
                    i4 = 1048575;
                    entry = entry;
                    break;
                case 53:
                    if (zzR(obj, i8, i7)) {
                        zzhcaVar.zzt(i8, zzv(obj, j));
                    }
                    i7 += 3;
                    i5 = i;
                    i6 = i2;
                    it = it;
                    iArr = iArr;
                    i4 = 1048575;
                    entry = entry;
                    break;
                case 54:
                    if (zzR(obj, i8, i7)) {
                        zzhcaVar.zzK(i8, zzv(obj, j));
                    }
                    i7 += 3;
                    i5 = i;
                    i6 = i2;
                    it = it;
                    iArr = iArr;
                    i4 = 1048575;
                    entry = entry;
                    break;
                case 55:
                    if (zzR(obj, i8, i7)) {
                        zzhcaVar.zzr(i8, zzp(obj, j));
                    }
                    i7 += 3;
                    i5 = i;
                    i6 = i2;
                    it = it;
                    iArr = iArr;
                    i4 = 1048575;
                    entry = entry;
                    break;
                case 56:
                    if (zzR(obj, i8, i7)) {
                        zzhcaVar.zzm(i8, zzv(obj, j));
                    }
                    i7 += 3;
                    i5 = i;
                    i6 = i2;
                    it = it;
                    iArr = iArr;
                    i4 = 1048575;
                    entry = entry;
                    break;
                case 57:
                    if (zzR(obj, i8, i7)) {
                        zzhcaVar.zzk(i8, zzp(obj, j));
                    }
                    i7 += 3;
                    i5 = i;
                    i6 = i2;
                    it = it;
                    iArr = iArr;
                    i4 = 1048575;
                    entry = entry;
                    break;
                case 58:
                    if (zzR(obj, i8, i7)) {
                        zzhcaVar.zzb(i8, zzS(obj, j));
                    }
                    i7 += 3;
                    i5 = i;
                    i6 = i2;
                    it = it;
                    iArr = iArr;
                    i4 = 1048575;
                    entry = entry;
                    break;
                case 59:
                    if (zzR(obj, i8, i7)) {
                        zzT(i8, unsafe.getObject(obj, j), zzhcaVar);
                    }
                    i7 += 3;
                    i5 = i;
                    i6 = i2;
                    it = it;
                    iArr = iArr;
                    i4 = 1048575;
                    entry = entry;
                    break;
                case 60:
                    if (zzR(obj, i8, i7)) {
                        zzhcaVar.zzv(i8, unsafe.getObject(obj, j), zzx(i7));
                    }
                    i7 += 3;
                    i5 = i;
                    i6 = i2;
                    it = it;
                    iArr = iArr;
                    i4 = 1048575;
                    entry = entry;
                    break;
                case 61:
                    if (zzR(obj, i8, i7)) {
                        zzhcaVar.zzd(i8, (zzgxn) unsafe.getObject(obj, j));
                    }
                    i7 += 3;
                    i5 = i;
                    i6 = i2;
                    it = it;
                    iArr = iArr;
                    i4 = 1048575;
                    entry = entry;
                    break;
                case 62:
                    if (zzR(obj, i8, i7)) {
                        zzhcaVar.zzI(i8, zzp(obj, j));
                    }
                    i7 += 3;
                    i5 = i;
                    i6 = i2;
                    it = it;
                    iArr = iArr;
                    i4 = 1048575;
                    entry = entry;
                    break;
                case 63:
                    if (zzR(obj, i8, i7)) {
                        zzhcaVar.zzi(i8, zzp(obj, j));
                    }
                    i7 += 3;
                    i5 = i;
                    i6 = i2;
                    it = it;
                    iArr = iArr;
                    i4 = 1048575;
                    entry = entry;
                    break;
                case 64:
                    if (zzR(obj, i8, i7)) {
                        zzhcaVar.zzx(i8, zzp(obj, j));
                    }
                    i7 += 3;
                    i5 = i;
                    i6 = i2;
                    it = it;
                    iArr = iArr;
                    i4 = 1048575;
                    entry = entry;
                    break;
                case 65:
                    if (zzR(obj, i8, i7)) {
                        zzhcaVar.zzz(i8, zzv(obj, j));
                    }
                    i7 += 3;
                    i5 = i;
                    i6 = i2;
                    it = it;
                    iArr = iArr;
                    i4 = 1048575;
                    entry = entry;
                    break;
                case 66:
                    if (zzR(obj, i8, i7)) {
                        zzhcaVar.zzB(i8, zzp(obj, j));
                    }
                    i7 += 3;
                    i5 = i;
                    i6 = i2;
                    it = it;
                    iArr = iArr;
                    i4 = 1048575;
                    entry = entry;
                    break;
                case 67:
                    if (zzR(obj, i8, i7)) {
                        zzhcaVar.zzD(i8, zzv(obj, j));
                    }
                    i7 += 3;
                    i5 = i;
                    i6 = i2;
                    it = it;
                    iArr = iArr;
                    i4 = 1048575;
                    entry = entry;
                    break;
                case 68:
                    if (zzR(obj, i8, i7)) {
                        zzhcaVar.zzq(i8, unsafe.getObject(obj, j), zzx(i7));
                    }
                    i7 += 3;
                    i5 = i;
                    i6 = i2;
                    it = it;
                    iArr = iArr;
                    i4 = 1048575;
                    entry = entry;
                    break;
                default:
                    i7 += 3;
                    i5 = i;
                    i6 = i2;
                    it = it;
                    iArr = iArr;
                    i4 = 1048575;
                    entry = entry;
                    break;
            }
        }
        Iterator it2 = it;
        while (entry != null) {
            this.zzn.zzb(zzhcaVar, entry);
            entry = it2.hasNext() ? (Map.Entry) it2.next() : null;
        }
        ((zzgyv) obj).zzt.zzl(zzhcaVar);
    }

    public final boolean zzk(Object obj, Object obj2) {
        boolean zZzJ;
        for (int i = 0; i < this.zzc.length; i += 3) {
            int iZzu = zzu(i);
            long j = iZzu & 1048575;
            switch (zzt(iZzu)) {
                case 0:
                    if (!zzL(obj, obj2, i) || Double.doubleToLongBits(zzhbs.zzb(obj, j)) != Double.doubleToLongBits(zzhbs.zzb(obj2, j))) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 1:
                    if (!zzL(obj, obj2, i) || Float.floatToIntBits(zzhbs.zzc(obj, j)) != Float.floatToIntBits(zzhbs.zzc(obj2, j))) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 2:
                    if (!zzL(obj, obj2, i) || zzhbs.zzf(obj, j) != zzhbs.zzf(obj2, j)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 3:
                    if (!zzL(obj, obj2, i) || zzhbs.zzf(obj, j) != zzhbs.zzf(obj2, j)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 4:
                    if (!zzL(obj, obj2, i) || zzhbs.zzd(obj, j) != zzhbs.zzd(obj2, j)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 5:
                    if (!zzL(obj, obj2, i) || zzhbs.zzf(obj, j) != zzhbs.zzf(obj2, j)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 6:
                    if (!zzL(obj, obj2, i) || zzhbs.zzd(obj, j) != zzhbs.zzd(obj2, j)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 7:
                    if (!zzL(obj, obj2, i) || zzhbs.zzz(obj, j) != zzhbs.zzz(obj2, j)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 8:
                    if (!zzL(obj, obj2, i) || !zzhbb.zzJ(zzhbs.zzh(obj, j), zzhbs.zzh(obj2, j))) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 9:
                    if (!zzL(obj, obj2, i) || !zzhbb.zzJ(zzhbs.zzh(obj, j), zzhbs.zzh(obj2, j))) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 10:
                    if (!zzL(obj, obj2, i) || !zzhbb.zzJ(zzhbs.zzh(obj, j), zzhbs.zzh(obj2, j))) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 11:
                    if (!zzL(obj, obj2, i) || zzhbs.zzd(obj, j) != zzhbs.zzd(obj2, j)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 12:
                    if (!zzL(obj, obj2, i) || zzhbs.zzd(obj, j) != zzhbs.zzd(obj2, j)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 13:
                    if (!zzL(obj, obj2, i) || zzhbs.zzd(obj, j) != zzhbs.zzd(obj2, j)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 14:
                    if (!zzL(obj, obj2, i) || zzhbs.zzf(obj, j) != zzhbs.zzf(obj2, j)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 15:
                    if (!zzL(obj, obj2, i) || zzhbs.zzd(obj, j) != zzhbs.zzd(obj2, j)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 16:
                    if (!zzL(obj, obj2, i) || zzhbs.zzf(obj, j) != zzhbs.zzf(obj2, j)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 17:
                    if (!zzL(obj, obj2, i) || !zzhbb.zzJ(zzhbs.zzh(obj, j), zzhbs.zzh(obj2, j))) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 18:
                case 19:
                case 20:
                case 21:
                case 22:
                case 23:
                case 24:
                case 25:
                case 26:
                case 27:
                case 28:
                case 29:
                case 30:
                case 31:
                case 32:
                case 33:
                case 34:
                case 35:
                case 36:
                case 37:
                case 38:
                case 39:
                case 40:
                case 41:
                case 42:
                case 43:
                case 44:
                case 45:
                case 46:
                case 47:
                case 48:
                case 49:
                    zZzJ = zzhbb.zzJ(zzhbs.zzh(obj, j), zzhbs.zzh(obj2, j));
                    break;
                case 50:
                    zZzJ = zzhbb.zzJ(zzhbs.zzh(obj, j), zzhbs.zzh(obj2, j));
                    break;
                case 51:
                case 52:
                case 53:
                case 54:
                case 55:
                case 56:
                case 57:
                case 58:
                case 59:
                case 60:
                case 61:
                case 62:
                case 63:
                case 64:
                case 65:
                case 66:
                case 67:
                case 68:
                    long jZzr = zzr(i) & 1048575;
                    if (zzhbs.zzd(obj, jZzr) != zzhbs.zzd(obj2, jZzr) || !zzhbb.zzJ(zzhbs.zzh(obj, j), zzhbs.zzh(obj2, j))) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                default:
                    continue;
                    break;
            }
            if (!zZzJ) {
                return false;
            }
        }
        if (!((zzgyv) obj).zzt.equals(((zzgyv) obj2).zzt)) {
            return false;
        }
        if (this.zzh) {
            return ((zzgyr) obj).zza.equals(((zzgyr) obj2).zza);
        }
        return true;
    }

    private final void zzF(Object obj, Object obj2, int i) {
        int[] iArr = this.zzc;
        int i2 = iArr[i];
        if (zzR(obj2, i2, i)) {
            int iZzu = zzu(i) & 1048575;
            Unsafe unsafe = zzb;
            long j = iZzu;
            Object object = unsafe.getObject(obj2, j);
            if (object == null) {
                throw new IllegalStateException("Source subfield " + iArr[i] + " is present but null: " + obj2.toString());
            }
            zzhaz zzhazVarZzx = zzx(i);
            if (!zzR(obj, i2, i)) {
                if (zzQ(object)) {
                    Object objZze = zzhazVarZzx.zze();
                    zzhazVarZzx.zzg(objZze, object);
                    unsafe.putObject(obj, j, objZze);
                } else {
                    unsafe.putObject(obj, j, object);
                }
                zzI(obj, i2, i);
                return;
            }
            Object object2 = unsafe.getObject(obj, j);
            if (!zzQ(object2)) {
                Object objZze2 = zzhazVarZzx.zze();
                zzhazVarZzx.zzg(objZze2, object2);
                unsafe.putObject(obj, j, objZze2);
                object2 = objZze2;
            }
            zzhazVarZzx.zzg(object2, object);
        }
    }

    private final void zzJ(Object obj, int i, Object obj2) {
        zzb.putObject(obj, zzu(i) & 1048575, obj2);
        zzH(obj, i);
    }

    private final void zzK(Object obj, int i, int i2, Object obj2) {
        zzb.putObject(obj, zzu(i2) & 1048575, obj2);
        zzI(obj, i, i2);
    }

    private static boolean zzQ(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj instanceof zzgyv) {
            return ((zzgyv) obj).zzcd();
        }
        return true;
    }

    private static final void zzT(int i, Object obj, zzhca zzhcaVar) throws IOException {
        if (obj instanceof String) {
            zzhcaVar.zzG(i, (String) obj);
        } else {
            zzhcaVar.zzd(i, (zzgxn) obj);
        }
    }

    public static zzhbm zzd(Object obj) {
        zzgyv zzgyvVar = (zzgyv) obj;
        zzhbm zzhbmVar = zzgyvVar.zzt;
        if (zzhbmVar != zzhbm.zzc()) {
            return zzhbmVar;
        }
        zzhbm zzhbmVarZzf = zzhbm.zzf();
        zzgyvVar.zzt = zzhbmVarZzf;
        return zzhbmVarZzf;
    }

    /* JADX WARN: Code duplicated, block: B:125:0x0265 */
    /* JADX WARN: Code duplicated, block: B:126:0x0268 */
    /* JADX WARN: Code duplicated, block: B:129:0x027f */
    /* JADX WARN: Code duplicated, block: B:130:0x0282 */
    /* JADX WARN: Code duplicated, block: B:184:0x0398 */
    public static zzhaj zzm(Class cls, zzhad zzhadVar, zzham zzhamVar, zzgzt zzgztVar, zzhbl zzhblVar, zzgyg zzgygVar, zzhab zzhabVar) {
        int i;
        int iCharAt;
        int iCharAt2;
        int i2;
        int i3;
        int i4;
        int[] iArr;
        int i5;
        int i6;
        int i7;
        char cCharAt;
        int i8;
        char cCharAt2;
        int i9;
        char cCharAt3;
        int i10;
        char cCharAt4;
        int i11;
        char cCharAt5;
        int i12;
        char cCharAt6;
        int i13;
        char cCharAt7;
        int i14;
        char cCharAt8;
        int i15;
        int i16;
        int i17;
        int i18;
        int iObjectFieldOffset;
        int iObjectFieldOffset2;
        int i19;
        int i20;
        int i21;
        Field fieldZzC;
        char cCharAt9;
        int i22;
        int i23;
        int i24;
        int i25;
        Object obj;
        Field fieldZzC2;
        int i26;
        Object obj2;
        Field fieldZzC3;
        int i27;
        char cCharAt10;
        int i28;
        char cCharAt11;
        int i29;
        char cCharAt12;
        int i30;
        char cCharAt13;
        if (!(zzhadVar instanceof zzhas)) {
            throw null;
        }
        zzhas zzhasVar = (zzhas) zzhadVar;
        String strZzd = zzhasVar.zzd();
        int length = strZzd.length();
        char c = 55296;
        if (strZzd.charAt(0) >= 55296) {
            int i31 = 1;
            while (true) {
                i = i31 + 1;
                if (strZzd.charAt(i31) < 55296) {
                    break;
                }
                i31 = i;
            }
        } else {
            i = 1;
        }
        int i32 = i + 1;
        int iCharAt3 = strZzd.charAt(i);
        if (iCharAt3 >= 55296) {
            int i33 = iCharAt3 & 8191;
            int i34 = 13;
            while (true) {
                i30 = i32 + 1;
                cCharAt13 = strZzd.charAt(i32);
                if (cCharAt13 < 55296) {
                    break;
                }
                i33 |= (cCharAt13 & 8191) << i34;
                i34 += 13;
                i32 = i30;
            }
            iCharAt3 = i33 | (cCharAt13 << i34);
            i32 = i30;
        }
        if (iCharAt3 == 0) {
            i4 = 0;
            iCharAt = 0;
            iCharAt2 = 0;
            i2 = 0;
            i5 = 0;
            i3 = 0;
            iArr = zza;
            i6 = 0;
        } else {
            int i35 = i32 + 1;
            int iCharAt4 = strZzd.charAt(i32);
            if (iCharAt4 >= 55296) {
                int i36 = iCharAt4 & 8191;
                int i37 = 13;
                while (true) {
                    i14 = i35 + 1;
                    cCharAt8 = strZzd.charAt(i35);
                    if (cCharAt8 < 55296) {
                        break;
                    }
                    i36 |= (cCharAt8 & 8191) << i37;
                    i37 += 13;
                    i35 = i14;
                }
                iCharAt4 = i36 | (cCharAt8 << i37);
                i35 = i14;
            }
            int i38 = i35 + 1;
            int iCharAt5 = strZzd.charAt(i35);
            if (iCharAt5 >= 55296) {
                int i39 = iCharAt5 & 8191;
                int i40 = 13;
                while (true) {
                    i13 = i38 + 1;
                    cCharAt7 = strZzd.charAt(i38);
                    if (cCharAt7 < 55296) {
                        break;
                    }
                    i39 |= (cCharAt7 & 8191) << i40;
                    i40 += 13;
                    i38 = i13;
                }
                iCharAt5 = i39 | (cCharAt7 << i40);
                i38 = i13;
            }
            int i41 = i38 + 1;
            int iCharAt6 = strZzd.charAt(i38);
            if (iCharAt6 >= 55296) {
                int i42 = iCharAt6 & 8191;
                int i43 = 13;
                while (true) {
                    i12 = i41 + 1;
                    cCharAt6 = strZzd.charAt(i41);
                    if (cCharAt6 < 55296) {
                        break;
                    }
                    i42 |= (cCharAt6 & 8191) << i43;
                    i43 += 13;
                    i41 = i12;
                }
                iCharAt6 = i42 | (cCharAt6 << i43);
                i41 = i12;
            }
            int i44 = i41 + 1;
            int iCharAt7 = strZzd.charAt(i41);
            if (iCharAt7 >= 55296) {
                int i45 = iCharAt7 & 8191;
                int i46 = 13;
                while (true) {
                    i11 = i44 + 1;
                    cCharAt5 = strZzd.charAt(i44);
                    if (cCharAt5 < 55296) {
                        break;
                    }
                    i45 |= (cCharAt5 & 8191) << i46;
                    i46 += 13;
                    i44 = i11;
                }
                iCharAt7 = i45 | (cCharAt5 << i46);
                i44 = i11;
            }
            int i47 = i44 + 1;
            iCharAt = strZzd.charAt(i44);
            if (iCharAt >= 55296) {
                int i48 = iCharAt & 8191;
                int i49 = 13;
                while (true) {
                    i10 = i47 + 1;
                    cCharAt4 = strZzd.charAt(i47);
                    if (cCharAt4 < 55296) {
                        break;
                    }
                    i48 |= (cCharAt4 & 8191) << i49;
                    i49 += 13;
                    i47 = i10;
                }
                iCharAt = i48 | (cCharAt4 << i49);
                i47 = i10;
            }
            int i50 = i47 + 1;
            iCharAt2 = strZzd.charAt(i47);
            if (iCharAt2 >= 55296) {
                int i51 = iCharAt2 & 8191;
                int i52 = 13;
                while (true) {
                    i9 = i50 + 1;
                    cCharAt3 = strZzd.charAt(i50);
                    if (cCharAt3 < 55296) {
                        break;
                    }
                    i51 |= (cCharAt3 & 8191) << i52;
                    i52 += 13;
                    i50 = i9;
                }
                iCharAt2 = i51 | (cCharAt3 << i52);
                i50 = i9;
            }
            int i53 = i50 + 1;
            int iCharAt8 = strZzd.charAt(i50);
            if (iCharAt8 >= 55296) {
                int i54 = iCharAt8 & 8191;
                int i55 = 13;
                while (true) {
                    i8 = i53 + 1;
                    cCharAt2 = strZzd.charAt(i53);
                    if (cCharAt2 < 55296) {
                        break;
                    }
                    i54 |= (cCharAt2 & 8191) << i55;
                    i55 += 13;
                    i53 = i8;
                }
                iCharAt8 = i54 | (cCharAt2 << i55);
                i53 = i8;
            }
            int i56 = i53 + 1;
            int iCharAt9 = strZzd.charAt(i53);
            if (iCharAt9 >= 55296) {
                int i57 = iCharAt9 & 8191;
                int i58 = 13;
                while (true) {
                    i7 = i56 + 1;
                    cCharAt = strZzd.charAt(i56);
                    if (cCharAt < 55296) {
                        break;
                    }
                    i57 |= (cCharAt & 8191) << i58;
                    i58 += 13;
                    i56 = i7;
                }
                iCharAt9 = i57 | (cCharAt << i58);
                i56 = i7;
            }
            int i59 = iCharAt4 + iCharAt4 + iCharAt5;
            int[] iArr2 = new int[iCharAt9 + iCharAt2 + iCharAt8];
            i2 = iCharAt6;
            i3 = iCharAt9;
            i4 = i59;
            iArr = iArr2;
            i5 = iCharAt7;
            i6 = iCharAt4;
            i32 = i56;
        }
        Unsafe unsafe = zzb;
        Object[] objArrZze = zzhasVar.zze();
        Class<?> cls2 = zzhasVar.zza().getClass();
        int i60 = i3 + iCharAt2;
        int i61 = iCharAt + iCharAt;
        int[] iArr3 = new int[iCharAt * 3];
        Object[] objArr = new Object[i61];
        int i62 = i3;
        int i63 = i60;
        int i64 = 0;
        int i65 = 0;
        while (i32 < length) {
            int i66 = i32 + 1;
            int iCharAt10 = strZzd.charAt(i32);
            if (iCharAt10 >= c) {
                int i67 = iCharAt10 & 8191;
                int i68 = i66;
                int i69 = 13;
                while (true) {
                    i29 = i68 + 1;
                    cCharAt12 = strZzd.charAt(i68);
                    if (cCharAt12 < c) {
                        break;
                    }
                    i67 |= (cCharAt12 & 8191) << i69;
                    i69 += 13;
                    i68 = i29;
                }
                iCharAt10 = i67 | (cCharAt12 << i69);
                i15 = i29;
            } else {
                i15 = i66;
            }
            int i70 = i15 + 1;
            int iCharAt11 = strZzd.charAt(i15);
            if (iCharAt11 >= c) {
                int i71 = iCharAt11 & 8191;
                int i72 = i70;
                int i73 = 13;
                while (true) {
                    i28 = i72 + 1;
                    cCharAt11 = strZzd.charAt(i72);
                    if (cCharAt11 < c) {
                        break;
                    }
                    i71 |= (cCharAt11 & 8191) << i73;
                    i73 += 13;
                    i72 = i28;
                }
                iCharAt11 = i71 | (cCharAt11 << i73);
                i16 = i28;
            } else {
                i16 = i70;
            }
            if ((iCharAt11 & 1024) != 0) {
                iArr[i64] = i65;
                i64++;
            }
            int i74 = iCharAt11 & 255;
            int i75 = length;
            int i76 = iCharAt11 & 2048;
            int i77 = i5;
            if (i74 >= 51) {
                int i78 = i16 + 1;
                int iCharAt12 = strZzd.charAt(i16);
                if (iCharAt12 >= 55296) {
                    int i79 = iCharAt12 & 8191;
                    int i80 = i78;
                    int i81 = 13;
                    while (true) {
                        i27 = i80 + 1;
                        cCharAt10 = strZzd.charAt(i80);
                        i17 = i2;
                        if (cCharAt10 < 55296) {
                            break;
                        }
                        i79 |= (cCharAt10 & 8191) << i81;
                        i81 += 13;
                        i80 = i27;
                        i2 = i17;
                    }
                    iCharAt12 = i79 | (cCharAt10 << i81);
                    i23 = i27;
                } else {
                    i17 = i2;
                    i23 = i78;
                }
                int i82 = i74 - 51;
                int i83 = i23;
                if (i82 == 9 || i82 == 17) {
                    i24 = i4 + 1;
                    int i84 = i65 / 3;
                    objArr[i84 + i84 + 1] = objArrZze[i4];
                } else {
                    if (i82 == 12) {
                        if (zzhasVar.zzc() == 1 || i76 != 0) {
                            i24 = i4 + 1;
                            int i85 = i65 / 3;
                            objArr[i85 + i85 + 1] = objArrZze[i4];
                        } else {
                            i76 = 0;
                        }
                    }
                    i25 = iCharAt12 + iCharAt12;
                    obj = objArrZze[i25];
                    if (obj instanceof Field) {
                        fieldZzC2 = (Field) obj;
                    } else {
                        fieldZzC2 = zzC(cls2, (String) obj);
                        objArrZze[i25] = fieldZzC2;
                    }
                    int iObjectFieldOffset3 = (int) unsafe.objectFieldOffset(fieldZzC2);
                    i26 = i25 + 1;
                    obj2 = objArrZze[i26];
                    int i86 = i76;
                    if (obj2 instanceof Field) {
                        fieldZzC3 = (Field) obj2;
                    } else {
                        fieldZzC3 = zzC(cls2, (String) obj2);
                        objArrZze[i26] = fieldZzC3;
                    }
                    int iObjectFieldOffset4 = (int) unsafe.objectFieldOffset(fieldZzC3);
                    strZzd = strZzd;
                    i18 = i4;
                    i19 = i83;
                    iObjectFieldOffset2 = iObjectFieldOffset4;
                    i20 = 0;
                    zzhasVar = zzhasVar;
                    iObjectFieldOffset = iObjectFieldOffset3;
                    i21 = i86;
                }
                i4 = i24;
                i25 = iCharAt12 + iCharAt12;
                obj = objArrZze[i25];
                if (obj instanceof Field) {
                    fieldZzC2 = (Field) obj;
                } else {
                    fieldZzC2 = zzC(cls2, (String) obj);
                    objArrZze[i25] = fieldZzC2;
                }
                int iObjectFieldOffset5 = (int) unsafe.objectFieldOffset(fieldZzC2);
                i26 = i25 + 1;
                obj2 = objArrZze[i26];
                int i87 = i76;
                if (obj2 instanceof Field) {
                    fieldZzC3 = (Field) obj2;
                } else {
                    fieldZzC3 = zzC(cls2, (String) obj2);
                    objArrZze[i26] = fieldZzC3;
                }
                int iObjectFieldOffset6 = (int) unsafe.objectFieldOffset(fieldZzC3);
                strZzd = strZzd;
                i18 = i4;
                i19 = i83;
                iObjectFieldOffset2 = iObjectFieldOffset6;
                i20 = 0;
                zzhasVar = zzhasVar;
                iObjectFieldOffset = iObjectFieldOffset5;
                i21 = i87;
            } else {
                i17 = i2;
                i18 = i4 + 1;
                Field fieldZzC4 = zzC(cls2, (String) objArrZze[i4]);
                if (i74 == 9 || i74 == 17) {
                    zzhasVar = zzhasVar;
                    int i88 = i65 / 3;
                    objArr[i88 + i88 + 1] = fieldZzC4.getType();
                } else {
                    if (i74 == 27 || i74 == 49) {
                        i22 = i18 + 1;
                        int i89 = i65 / 3;
                        objArr[i89 + i89 + 1] = objArrZze[i18];
                        i18 = i22;
                    } else if (i74 == 12 || i74 == 30 || i74 == 44) {
                        zzhasVar = zzhasVar;
                        if (zzhasVar.zzc() == 1 || i76 != 0) {
                            i22 = i18 + 1;
                            int i90 = i65 / 3;
                            objArr[i90 + i90 + 1] = objArrZze[i18];
                            i18 = i22;
                        } else {
                            i76 = 0;
                        }
                    } else if (i74 == 50) {
                        int i91 = i18 + 1;
                        int i92 = i62 + 1;
                        iArr[i62] = i65;
                        int i93 = i65 / 3;
                        int i94 = i93 + i93;
                        objArr[i94] = objArrZze[i18];
                        if (i76 != 0) {
                            i18 = i91 + 1;
                            objArr[i94 + 1] = objArrZze[i91];
                            i62 = i92;
                            zzhasVar = zzhasVar;
                        } else {
                            i18 = i91;
                            i62 = i92;
                            i76 = 0;
                            zzhasVar = zzhasVar;
                        }
                    } else {
                        zzhasVar = zzhasVar;
                    }
                    iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldZzC4);
                    iObjectFieldOffset2 = 1048575;
                    if ((iCharAt11 & 4096) != 0 || i74 > 17) {
                        i19 = i16;
                        i20 = 0;
                    } else {
                        int i95 = i16 + 1;
                        int iCharAt13 = strZzd.charAt(i16);
                        if (iCharAt13 >= 55296) {
                            int i96 = iCharAt13 & 8191;
                            int i97 = 13;
                            while (true) {
                                i19 = i95 + 1;
                                cCharAt9 = strZzd.charAt(i95);
                                if (cCharAt9 < 55296) {
                                    break;
                                }
                                i96 |= (cCharAt9 & 8191) << i97;
                                i97 += 13;
                                i95 = i19;
                            }
                            iCharAt13 = i96 | (cCharAt9 << i97);
                        } else {
                            i19 = i95;
                        }
                        int i98 = i6 + i6 + (iCharAt13 / 32);
                        Object obj3 = objArrZze[i98];
                        if (obj3 instanceof Field) {
                            fieldZzC = (Field) obj3;
                        } else {
                            fieldZzC = zzC(cls2, (String) obj3);
                            objArrZze[i98] = fieldZzC;
                        }
                        i20 = iCharAt13 % 32;
                        iObjectFieldOffset2 = (int) unsafe.objectFieldOffset(fieldZzC);
                    }
                    if (i74 >= 18 && i74 <= 49) {
                        iArr[i63] = iObjectFieldOffset;
                        i63++;
                    }
                    i21 = i76;
                }
                iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldZzC4);
                iObjectFieldOffset2 = 1048575;
                if ((iCharAt11 & 4096) != 0) {
                    i19 = i16;
                    i20 = 0;
                } else {
                    i19 = i16;
                    i20 = 0;
                }
                if (i74 >= 18) {
                    iArr[i63] = iObjectFieldOffset;
                    i63++;
                }
                i21 = i76;
            }
            int i99 = i65 + 1;
            iArr3[i65] = iCharAt10;
            int i100 = i99 + 1;
            iArr3[i99] = iObjectFieldOffset | ((iCharAt11 & 512) != 0 ? 536870912 : 0) | ((iCharAt11 & 256) != 0 ? 268435456 : 0) | (i21 != 0 ? Integer.MIN_VALUE : 0) | (i74 << 20);
            iArr3[i100] = (i20 << 20) | iObjectFieldOffset2;
            i65 = i100 + 1;
            i4 = i18;
            strZzd = strZzd;
            length = i75;
            i5 = i77;
            zzhasVar = zzhasVar;
            i32 = i19;
            i2 = i17;
            c = 55296;
        }
        return new zzhaj(iArr3, objArr, i2, i5, zzhasVar.zza(), false, iArr, i3, i60, zzhamVar, zzgztVar, zzhblVar, zzgygVar, zzhabVar);
    }

    private final int zzq(int i) {
        if (i < this.zze || i > this.zzf) {
            return -1;
        }
        return zzs(i, 0);
    }

    private final int zzr(int i) {
        return this.zzc[i + 2];
    }

    private final int zzs(int i, int i2) {
        int[] iArr = this.zzc;
        int length = (iArr.length / 3) - 1;
        while (i2 <= length) {
            int i3 = (length + i2) >>> 1;
            int i4 = i3 * 3;
            int i5 = iArr[i4];
            if (i == i5) {
                return i4;
            }
            if (i < i5) {
                length = i3 - 1;
            } else {
                i2 = i3 + 1;
            }
        }
        return -1;
    }

    private final int zzu(int i) {
        return this.zzc[i + 1];
    }

    private final zzgzb zzw(int i) {
        int i2 = i / 3;
        return (zzgzb) this.zzd[i2 + i2 + 1];
    }

    private final zzhaz zzx(int i) {
        Object[] objArr = this.zzd;
        int i2 = i / 3;
        int i3 = i2 + i2;
        zzhaz zzhazVar = (zzhaz) objArr[i3];
        if (zzhazVar != null) {
            return zzhazVar;
        }
        zzhaz zzhazVarZzb = zzhaq.zza().zzb((Class) objArr[i3 + 1]);
        objArr[i3] = zzhazVarZzb;
        return zzhazVarZzb;
    }

    private final Object zzy(Object obj, int i, Object obj2, zzhbl zzhblVar, Object obj3) {
        int i2 = this.zzc[i];
        Object objZzh = zzhbs.zzh(obj, zzu(i) & 1048575);
        if (objZzh == null || zzw(i) == null) {
            return obj2;
        }
        throw null;
    }

    private final Object zzz(int i) {
        int i2 = i / 3;
        return this.zzd[i2 + i2];
    }

    public final Object zze() {
        return ((zzgyv) this.zzg).zzbj();
    }

    /* JADX WARN: Code duplicated, block: B:42:0x0099 */
    /* JADX WARN: Code duplicated, block: B:44:0x00a8 */
    /* JADX WARN: Code duplicated, block: B:47:0x00b3 */
    /* JADX WARN: Code duplicated, block: B:50:0x00be */
    /* JADX WARN: Code duplicated, block: B:67:0x00bd */
    /* JADX WARN: Code duplicated, block: B:71:0x00db */
    public final boolean zzl(Object obj) {
        int i;
        int i2;
        List list;
        zzhaz zzhazVarZzx;
        int i3;
        int i4 = 1048575;
        int i5 = 0;
        int i6 = 0;
        while (i6 < this.zzk) {
            int[] iArr = this.zzj;
            int[] iArr2 = this.zzc;
            int i7 = iArr[i6];
            int i8 = iArr2[i7];
            int iZzu = zzu(i7);
            int i9 = iArr2[i7 + 2];
            int i10 = i9 & 1048575;
            int i11 = 1 << (i9 >>> 20);
            if (i10 != i4) {
                if (i10 != 1048575) {
                    i5 = zzb.getInt(obj, i10);
                }
                i2 = i5;
                i = i10;
            } else {
                i = i4;
                i2 = i5;
            }
            if ((268435456 & iZzu) != 0 && !zzO(obj, i7, i, i2, i11)) {
                return false;
            }
            int iZzt = zzt(iZzu);
            if (iZzt == 9 || iZzt == 17) {
                if (zzO(obj, i7, i, i2, i11) && !zzP(obj, iZzu, zzx(i7))) {
                    return false;
                }
            } else if (iZzt == 27) {
                list = (List) zzhbs.zzh(obj, iZzu & 1048575);
                if (list.isEmpty()) {
                    continue;
                } else {
                    zzhazVarZzx = zzx(i7);
                    for (i3 = 0; i3 < list.size(); i3++) {
                        if (!zzhazVarZzx.zzl(list.get(i3))) {
                            return false;
                        }
                    }
                }
            } else if (iZzt == 60 || iZzt == 68) {
                if (zzR(obj, i8, i7) && !zzP(obj, iZzu, zzx(i7))) {
                    return false;
                }
            } else if (iZzt == 49) {
                list = (List) zzhbs.zzh(obj, iZzu & 1048575);
                if (list.isEmpty()) {
                    zzhazVarZzx = zzx(i7);
                    while (i3 < list.size()) {
                        if (!zzhazVarZzx.zzl(list.get(i3))) {
                            return false;
                        }
                    }
                } else {
                    continue;
                }
            } else if (iZzt == 50 && !((zzhaa) zzhbs.zzh(obj, iZzu & 1048575)).isEmpty()) {
                throw null;
            }
            i6++;
            i4 = i;
            i5 = i2;
        }
        return !this.zzh || ((zzgyr) obj).zza.zzi();
    }

    private final Object zzA(Object obj, int i) {
        zzhaz zzhazVarZzx = zzx(i);
        int iZzu = zzu(i) & 1048575;
        if (!zzN(obj, i)) {
            return zzhazVarZzx.zze();
        }
        Object object = zzb.getObject(obj, iZzu);
        if (zzQ(object)) {
            return object;
        }
        Object objZze = zzhazVarZzx.zze();
        if (object != null) {
            zzhazVarZzx.zzg(objZze, object);
        }
        return objZze;
    }

    private final Object zzB(Object obj, int i, int i2) {
        zzhaz zzhazVarZzx = zzx(i2);
        if (!zzR(obj, i, i2)) {
            return zzhazVarZzx.zze();
        }
        Object object = zzb.getObject(obj, zzu(i2) & 1048575);
        if (zzQ(object)) {
            return object;
        }
        Object objZze = zzhazVarZzx.zze();
        if (object != null) {
            zzhazVarZzx.zzg(objZze, object);
        }
        return objZze;
    }

    private static Field zzC(Class cls, String str) {
        try {
            return cls.getDeclaredField(str);
        } catch (NoSuchFieldException e) {
            Field[] declaredFields = cls.getDeclaredFields();
            for (Field field : declaredFields) {
                if (str.equals(field.getName())) {
                    return field;
                }
            }
            throw new RuntimeException("Field " + str + " for " + cls.getName() + " not found. Known fields are " + Arrays.toString(declaredFields), e);
        }
    }

    private static void zzD(Object obj) {
        if (zzQ(obj)) {
        } else {
            throw new IllegalArgumentException("Mutating immutable message: ".concat(String.valueOf(obj)));
        }
    }

    private final void zzE(Object obj, Object obj2, int i) {
        if (!zzN(obj2, i)) {
            return;
        }
        int iZzu = zzu(i) & 1048575;
        Unsafe unsafe = zzb;
        long j = iZzu;
        Object object = unsafe.getObject(obj2, j);
        if (object != null) {
            zzhaz zzhazVarZzx = zzx(i);
            if (!zzN(obj, i)) {
                if (!zzQ(object)) {
                    unsafe.putObject(obj, j, object);
                } else {
                    Object objZze = zzhazVarZzx.zze();
                    zzhazVarZzx.zzg(objZze, object);
                    unsafe.putObject(obj, j, objZze);
                }
                zzH(obj, i);
                return;
            }
            Object object2 = unsafe.getObject(obj, j);
            if (!zzQ(object2)) {
                Object objZze2 = zzhazVarZzx.zze();
                zzhazVarZzx.zzg(objZze2, object2);
                unsafe.putObject(obj, j, objZze2);
                object2 = objZze2;
            }
            zzhazVarZzx.zzg(object2, object);
            return;
        }
        throw new IllegalStateException("Source subfield " + this.zzc[i] + " is present but null: " + obj2.toString());
    }

    private final void zzG(Object obj, int i, zzhat zzhatVar) throws IOException {
        long j = i & 1048575;
        if (zzM(i)) {
            zzhbs.zzv(obj, j, zzhatVar.zzs());
        } else if (this.zzi) {
            zzhbs.zzv(obj, j, zzhatVar.zzr());
        } else {
            zzhbs.zzv(obj, j, zzhatVar.zzp());
        }
    }

    private final void zzH(Object obj, int i) {
        int iZzr = zzr(i);
        long j = 1048575 & iZzr;
        if (j == 1048575) {
            return;
        }
        zzhbs.zzt(obj, j, (1 << (iZzr >>> 20)) | zzhbs.zzd(obj, j));
    }

    private final void zzI(Object obj, int i, int i2) {
        zzhbs.zzt(obj, zzr(i2) & 1048575, i);
    }

    private final boolean zzL(Object obj, Object obj2, int i) {
        if (zzN(obj, i) == zzN(obj2, i)) {
            return true;
        }
        return false;
    }

    private final boolean zzN(Object obj, int i) {
        int iZzr = zzr(i);
        long j = iZzr & 1048575;
        if (j == 1048575) {
            int iZzu = zzu(i);
            long j2 = iZzu & 1048575;
            switch (zzt(iZzu)) {
                case 0:
                    if (Double.doubleToRawLongBits(zzhbs.zzb(obj, j2)) == 0) {
                        return false;
                    }
                    return true;
                case 1:
                    if (Float.floatToRawIntBits(zzhbs.zzc(obj, j2)) == 0) {
                        return false;
                    }
                    return true;
                case 2:
                    if (zzhbs.zzf(obj, j2) == 0) {
                        return false;
                    }
                    return true;
                case 3:
                    if (zzhbs.zzf(obj, j2) == 0) {
                        return false;
                    }
                    return true;
                case 4:
                    if (zzhbs.zzd(obj, j2) == 0) {
                        return false;
                    }
                    return true;
                case 5:
                    if (zzhbs.zzf(obj, j2) == 0) {
                        return false;
                    }
                    return true;
                case 6:
                    if (zzhbs.zzd(obj, j2) == 0) {
                        return false;
                    }
                    return true;
                case 7:
                    return zzhbs.zzz(obj, j2);
                case 8:
                    Object objZzh = zzhbs.zzh(obj, j2);
                    if (objZzh instanceof String) {
                        if (((String) objZzh).isEmpty()) {
                            return false;
                        }
                        return true;
                    }
                    if (objZzh instanceof zzgxn) {
                        if (zzgxn.zzb.equals(objZzh)) {
                            return false;
                        }
                        return true;
                    }
                    throw new IllegalArgumentException();
                case 9:
                    if (zzhbs.zzh(obj, j2) == null) {
                        return false;
                    }
                    return true;
                case 10:
                    if (zzgxn.zzb.equals(zzhbs.zzh(obj, j2))) {
                        return false;
                    }
                    return true;
                case 11:
                    if (zzhbs.zzd(obj, j2) == 0) {
                        return false;
                    }
                    return true;
                case 12:
                    if (zzhbs.zzd(obj, j2) == 0) {
                        return false;
                    }
                    return true;
                case 13:
                    if (zzhbs.zzd(obj, j2) == 0) {
                        return false;
                    }
                    return true;
                case 14:
                    if (zzhbs.zzf(obj, j2) == 0) {
                        return false;
                    }
                    return true;
                case 15:
                    if (zzhbs.zzd(obj, j2) == 0) {
                        return false;
                    }
                    return true;
                case 16:
                    if (zzhbs.zzf(obj, j2) == 0) {
                        return false;
                    }
                    return true;
                case 17:
                    if (zzhbs.zzh(obj, j2) == null) {
                        return false;
                    }
                    return true;
                default:
                    throw new IllegalArgumentException();
            }
        }
        if ((zzhbs.zzd(obj, j) & (1 << (iZzr >>> 20))) == 0) {
            return false;
        }
        return true;
    }

    private final boolean zzO(Object obj, int i, int i2, int i3, int i4) {
        if (i2 == 1048575) {
            return zzN(obj, i);
        }
        if ((i3 & i4) != 0) {
            return true;
        }
        return false;
    }

    private static boolean zzP(Object obj, int i, zzhaz zzhazVar) {
        return zzhazVar.zzl(zzhbs.zzh(obj, i & 1048575));
    }

    private final boolean zzR(Object obj, int i, int i2) {
        if (zzhbs.zzd(obj, zzr(i2) & 1048575) == i) {
            return true;
        }
        return false;
    }

    private static boolean zzS(Object obj, long j) {
        return ((Boolean) zzhbs.zzh(obj, j)).booleanValue();
    }

    private static double zzn(Object obj, long j) {
        return ((Double) zzhbs.zzh(obj, j)).doubleValue();
    }

    private static float zzo(Object obj, long j) {
        return ((Float) zzhbs.zzh(obj, j)).floatValue();
    }

    private static int zzp(Object obj, long j) {
        return ((Integer) zzhbs.zzh(obj, j)).intValue();
    }

    private static long zzv(Object obj, long j) {
        return ((Long) zzhbs.zzh(obj, j)).longValue();
    }

    /* JADX WARN: Code duplicated, block: B:26:0x006d */
    /* JADX WARN: Code duplicated, block: B:28:0x0073 */
    /* JADX WARN: Code duplicated, block: B:41:0x0080 */
    public final void zzf(Object obj) {
        if (zzQ(obj)) {
            if (obj instanceof zzgyv) {
                zzgyv zzgyvVar = (zzgyv) obj;
                zzgyvVar.zzbT();
                zzgyvVar.zzbS();
                zzgyvVar.zzbV();
            }
            int[] iArr = this.zzc;
            for (int i = 0; i < iArr.length; i += 3) {
                int iZzu = zzu(i);
                int i2 = 1048575 & iZzu;
                int iZzt = zzt(iZzu);
                long j = i2;
                if (iZzt != 9) {
                    if (iZzt == 60 || iZzt == 68) {
                        if (zzR(obj, iArr[i], i)) {
                            zzx(i).zzf(zzb.getObject(obj, j));
                        }
                    } else {
                        switch (iZzt) {
                            case 17:
                                if (zzN(obj, i)) {
                                    zzx(i).zzf(zzb.getObject(obj, j));
                                }
                                break;
                            case 18:
                            case 19:
                            case 20:
                            case 21:
                            case 22:
                            case 23:
                            case 24:
                            case 25:
                            case 26:
                            case 27:
                            case 28:
                            case 29:
                            case 30:
                            case 31:
                            case 32:
                            case 33:
                            case 34:
                            case 35:
                            case 36:
                            case 37:
                            case 38:
                            case 39:
                            case 40:
                            case 41:
                            case 42:
                            case 43:
                            case 44:
                            case 45:
                            case 46:
                            case 47:
                            case 48:
                            case 49:
                                ((zzgzh) zzhbs.zzh(obj, j)).zzb();
                                break;
                            case 50:
                                Unsafe unsafe = zzb;
                                Object object = unsafe.getObject(obj, j);
                                if (object != null) {
                                    ((zzhaa) object).zzc();
                                    unsafe.putObject(obj, j, object);
                                }
                                break;
                        }
                    }
                } else if (zzN(obj, i)) {
                    zzx(i).zzf(zzb.getObject(obj, j));
                }
            }
            this.zzm.zzi(obj);
            if (this.zzh) {
                this.zzn.zza(obj);
            }
        }
    }

    public final void zzg(Object obj, Object obj2) {
        zzD(obj);
        obj2.getClass();
        int i = 0;
        while (true) {
            int[] iArr = this.zzc;
            if (i < iArr.length) {
                int iZzu = zzu(i);
                int i2 = 1048575 & iZzu;
                int iZzt = zzt(iZzu);
                int i3 = iArr[i];
                long j = i2;
                switch (iZzt) {
                    case 0:
                        if (zzN(obj2, i)) {
                            zzhbs.zzr(obj, j, zzhbs.zzb(obj2, j));
                            zzH(obj, i);
                        }
                        break;
                    case 1:
                        if (zzN(obj2, i)) {
                            zzhbs.zzs(obj, j, zzhbs.zzc(obj2, j));
                            zzH(obj, i);
                        }
                        break;
                    case 2:
                        if (zzN(obj2, i)) {
                            zzhbs.zzu(obj, j, zzhbs.zzf(obj2, j));
                            zzH(obj, i);
                        }
                        break;
                    case 3:
                        if (zzN(obj2, i)) {
                            zzhbs.zzu(obj, j, zzhbs.zzf(obj2, j));
                            zzH(obj, i);
                        }
                        break;
                    case 4:
                        if (zzN(obj2, i)) {
                            zzhbs.zzt(obj, j, zzhbs.zzd(obj2, j));
                            zzH(obj, i);
                        }
                        break;
                    case 5:
                        if (zzN(obj2, i)) {
                            zzhbs.zzu(obj, j, zzhbs.zzf(obj2, j));
                            zzH(obj, i);
                        }
                        break;
                    case 6:
                        if (zzN(obj2, i)) {
                            zzhbs.zzt(obj, j, zzhbs.zzd(obj2, j));
                            zzH(obj, i);
                        }
                        break;
                    case 7:
                        if (zzN(obj2, i)) {
                            zzhbs.zzp(obj, j, zzhbs.zzz(obj2, j));
                            zzH(obj, i);
                        }
                        break;
                    case 8:
                        if (zzN(obj2, i)) {
                            zzhbs.zzv(obj, j, zzhbs.zzh(obj2, j));
                            zzH(obj, i);
                        }
                        break;
                    case 9:
                        zzE(obj, obj2, i);
                        break;
                    case 10:
                        if (zzN(obj2, i)) {
                            zzhbs.zzv(obj, j, zzhbs.zzh(obj2, j));
                            zzH(obj, i);
                        }
                        break;
                    case 11:
                        if (zzN(obj2, i)) {
                            zzhbs.zzt(obj, j, zzhbs.zzd(obj2, j));
                            zzH(obj, i);
                        }
                        break;
                    case 12:
                        if (zzN(obj2, i)) {
                            zzhbs.zzt(obj, j, zzhbs.zzd(obj2, j));
                            zzH(obj, i);
                        }
                        break;
                    case 13:
                        if (zzN(obj2, i)) {
                            zzhbs.zzt(obj, j, zzhbs.zzd(obj2, j));
                            zzH(obj, i);
                        }
                        break;
                    case 14:
                        if (zzN(obj2, i)) {
                            zzhbs.zzu(obj, j, zzhbs.zzf(obj2, j));
                            zzH(obj, i);
                        }
                        break;
                    case 15:
                        if (zzN(obj2, i)) {
                            zzhbs.zzt(obj, j, zzhbs.zzd(obj2, j));
                            zzH(obj, i);
                        }
                        break;
                    case 16:
                        if (zzN(obj2, i)) {
                            zzhbs.zzu(obj, j, zzhbs.zzf(obj2, j));
                            zzH(obj, i);
                        }
                        break;
                    case 17:
                        zzE(obj, obj2, i);
                        break;
                    case 18:
                    case 19:
                    case 20:
                    case 21:
                    case 22:
                    case 23:
                    case 24:
                    case 25:
                    case 26:
                    case 27:
                    case 28:
                    case 29:
                    case 30:
                    case 31:
                    case 32:
                    case 33:
                    case 34:
                    case 35:
                    case 36:
                    case 37:
                    case 38:
                    case 39:
                    case 40:
                    case 41:
                    case 42:
                    case 43:
                    case 44:
                    case 45:
                    case 46:
                    case 47:
                    case 48:
                    case 49:
                        zzgzh zzgzhVarZzf = (zzgzh) zzhbs.zzh(obj, j);
                        zzgzh zzgzhVar = (zzgzh) zzhbs.zzh(obj2, j);
                        int size = zzgzhVarZzf.size();
                        int size2 = zzgzhVar.size();
                        if (size > 0 && size2 > 0) {
                            if (!zzgzhVarZzf.zzc()) {
                                zzgzhVarZzf = zzgzhVarZzf.zzf(size2 + size);
                            }
                            zzgzhVarZzf.addAll(zzgzhVar);
                        }
                        if (size > 0) {
                            zzgzhVar = zzgzhVarZzf;
                        }
                        zzhbs.zzv(obj, j, zzgzhVar);
                        break;
                    case 50:
                        int i4 = zzhbb.zza;
                        zzhbs.zzv(obj, j, zzhab.zzb(zzhbs.zzh(obj, j), zzhbs.zzh(obj2, j)));
                        break;
                    case 51:
                    case 52:
                    case 53:
                    case 54:
                    case 55:
                    case 56:
                    case 57:
                    case 58:
                    case 59:
                        if (zzR(obj2, i3, i)) {
                            zzhbs.zzv(obj, j, zzhbs.zzh(obj2, j));
                            zzI(obj, i3, i);
                        }
                        break;
                    case 60:
                        zzF(obj, obj2, i);
                        break;
                    case 61:
                    case 62:
                    case 63:
                    case 64:
                    case 65:
                    case 66:
                    case 67:
                        if (zzR(obj2, i3, i)) {
                            zzhbs.zzv(obj, j, zzhbs.zzh(obj2, j));
                            zzI(obj, i3, i);
                        }
                        break;
                    case 68:
                        zzF(obj, obj2, i);
                        break;
                }
                i += 3;
            } else {
                zzhbb.zzq(this.zzm, obj, obj2);
                if (this.zzh) {
                    zzhbb.zzp(this.zzn, obj, obj2);
                    return;
                }
                return;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:141:0x0510 */
    /* JADX WARN: Code duplicated, block: B:320:? */
    public final void zzh(Object obj, zzhat zzhatVar, zzgyf zzgyfVar) throws IOException {
        zzgyt zzgytVarZzc;
        zzgyfVar.getClass();
        zzD(obj);
        zzhbl zzhblVar = this.zzm;
        Object objZza = null;
        while (true) {
            try {
                int iZzc = zzhatVar.zzc();
                int iZzq = zzq(iZzc);
                if (iZzq < 0) {
                    if (iZzc == Integer.MAX_VALUE) {
                        for (int i = this.zzk; i < this.zzl; i++) {
                            zzy(obj, this.zzj[i], objZza, zzhblVar, obj);
                        }
                    } else {
                        if (!this.zzh) {
                            zzgytVarZzc = null;
                        } else {
                            zzgytVarZzc = zzgyfVar.zzc(this.zzg, iZzc);
                        }
                        if (zzgytVarZzc == null) {
                            if (objZza == null) {
                                objZza = zzhblVar.zza(obj);
                            }
                            if (!zzhblVar.zzk(objZza, zzhatVar, 0)) {
                                for (int i2 = this.zzk; i2 < this.zzl; i2++) {
                                    zzy(obj, this.zzj[i2], objZza, zzhblVar, obj);
                                }
                            }
                        } else {
                            throw null;
                        }
                    }
                } else {
                    int iZzu = zzu(iZzq);
                    try {
                        switch (zzt(iZzu)) {
                            case 0:
                                zzhbs.zzr(obj, iZzu & 1048575, zzhatVar.zza());
                                zzH(obj, iZzq);
                                break;
                            case 1:
                                zzhbs.zzs(obj, iZzu & 1048575, zzhatVar.zzb());
                                zzH(obj, iZzq);
                                break;
                            case 2:
                                zzhbs.zzu(obj, iZzu & 1048575, zzhatVar.zzl());
                                zzH(obj, iZzq);
                                break;
                            case 3:
                                zzhbs.zzu(obj, iZzu & 1048575, zzhatVar.zzo());
                                zzH(obj, iZzq);
                                break;
                            case 4:
                                zzhbs.zzt(obj, iZzu & 1048575, zzhatVar.zzg());
                                zzH(obj, iZzq);
                                break;
                            case 5:
                                zzhbs.zzu(obj, iZzu & 1048575, zzhatVar.zzk());
                                zzH(obj, iZzq);
                                break;
                            case 6:
                                zzhbs.zzt(obj, iZzu & 1048575, zzhatVar.zzf());
                                zzH(obj, iZzq);
                                break;
                            case 7:
                                zzhbs.zzp(obj, iZzu & 1048575, zzhatVar.zzN());
                                zzH(obj, iZzq);
                                break;
                            case 8:
                                zzG(obj, iZzu, zzhatVar);
                                zzH(obj, iZzq);
                                break;
                            case 9:
                                zzhag zzhagVar = (zzhag) zzA(obj, iZzq);
                                zzhatVar.zzu(zzhagVar, zzx(iZzq), zzgyfVar);
                                zzJ(obj, iZzq, zzhagVar);
                                break;
                            case 10:
                                zzhbs.zzv(obj, iZzu & 1048575, zzhatVar.zzp());
                                zzH(obj, iZzq);
                                break;
                            case 11:
                                zzhbs.zzt(obj, iZzu & 1048575, zzhatVar.zzj());
                                zzH(obj, iZzq);
                                break;
                            case 12:
                                int iZze = zzhatVar.zze();
                                zzgzb zzgzbVarZzw = zzw(iZzq);
                                if (zzgzbVarZzw != null && !zzgzbVarZzw.zza(iZze)) {
                                    objZza = zzhbb.zzo(obj, iZzc, iZze, objZza, zzhblVar);
                                } else {
                                    zzhbs.zzt(obj, iZzu & 1048575, iZze);
                                    zzH(obj, iZzq);
                                }
                                break;
                            case 13:
                                zzhbs.zzt(obj, iZzu & 1048575, zzhatVar.zzh());
                                zzH(obj, iZzq);
                                break;
                            case 14:
                                zzhbs.zzu(obj, iZzu & 1048575, zzhatVar.zzm());
                                zzH(obj, iZzq);
                                break;
                            case 15:
                                zzhbs.zzt(obj, iZzu & 1048575, zzhatVar.zzi());
                                zzH(obj, iZzq);
                                break;
                            case 16:
                                zzhbs.zzu(obj, iZzu & 1048575, zzhatVar.zzn());
                                zzH(obj, iZzq);
                                break;
                            case 17:
                                zzhag zzhagVar2 = (zzhag) zzA(obj, iZzq);
                                zzhatVar.zzt(zzhagVar2, zzx(iZzq), zzgyfVar);
                                zzJ(obj, iZzq, zzhagVar2);
                                break;
                            case 18:
                                zzhatVar.zzx(zzgzt.zza(obj, iZzu & 1048575));
                                break;
                            case 19:
                                zzhatVar.zzB(zzgzt.zza(obj, iZzu & 1048575));
                                break;
                            case 20:
                                zzhatVar.zzE(zzgzt.zza(obj, iZzu & 1048575));
                                break;
                            case 21:
                                zzhatVar.zzM(zzgzt.zza(obj, iZzu & 1048575));
                                break;
                            case 22:
                                zzhatVar.zzD(zzgzt.zza(obj, iZzu & 1048575));
                                break;
                            case 23:
                                zzhatVar.zzA(zzgzt.zza(obj, iZzu & 1048575));
                                break;
                            case 24:
                                zzhatVar.zzz(zzgzt.zza(obj, iZzu & 1048575));
                                break;
                            case 25:
                                zzhatVar.zzv(zzgzt.zza(obj, iZzu & 1048575));
                                break;
                            case 26:
                                if (zzM(iZzu)) {
                                    ((zzgxu) zzhatVar).zzK(zzgzt.zza(obj, iZzu & 1048575), true);
                                } else {
                                    ((zzgxu) zzhatVar).zzK(zzgzt.zza(obj, iZzu & 1048575), false);
                                }
                                break;
                            case 27:
                                zzhatVar.zzF(zzgzt.zza(obj, iZzu & 1048575), zzx(iZzq), zzgyfVar);
                                break;
                            case 28:
                                zzhatVar.zzw(zzgzt.zza(obj, iZzu & 1048575));
                                break;
                            case 29:
                                zzhatVar.zzL(zzgzt.zza(obj, iZzu & 1048575));
                                break;
                            case 30:
                                List listZza = zzgzt.zza(obj, iZzu & 1048575);
                                zzhatVar.zzy(listZza);
                                objZza = zzhbb.zzn(obj, iZzc, listZza, zzw(iZzq), objZza, zzhblVar);
                                break;
                            case 31:
                                zzhatVar.zzG(zzgzt.zza(obj, iZzu & 1048575));
                                break;
                            case 32:
                                zzhatVar.zzH(zzgzt.zza(obj, iZzu & 1048575));
                                break;
                            case 33:
                                zzhatVar.zzI(zzgzt.zza(obj, iZzu & 1048575));
                                break;
                            case 34:
                                zzhatVar.zzJ(zzgzt.zza(obj, iZzu & 1048575));
                                break;
                            case 35:
                                zzhatVar.zzx(zzgzt.zza(obj, iZzu & 1048575));
                                break;
                            case 36:
                                zzhatVar.zzB(zzgzt.zza(obj, iZzu & 1048575));
                                break;
                            case 37:
                                zzhatVar.zzE(zzgzt.zza(obj, iZzu & 1048575));
                                break;
                            case 38:
                                zzhatVar.zzM(zzgzt.zza(obj, iZzu & 1048575));
                                break;
                            case 39:
                                zzhatVar.zzD(zzgzt.zza(obj, iZzu & 1048575));
                                break;
                            case 40:
                                zzhatVar.zzA(zzgzt.zza(obj, iZzu & 1048575));
                                break;
                            case 41:
                                zzhatVar.zzz(zzgzt.zza(obj, iZzu & 1048575));
                                break;
                            case 42:
                                zzhatVar.zzv(zzgzt.zza(obj, iZzu & 1048575));
                                break;
                            case 43:
                                zzhatVar.zzL(zzgzt.zza(obj, iZzu & 1048575));
                                break;
                            case 44:
                                List listZza2 = zzgzt.zza(obj, iZzu & 1048575);
                                zzhatVar.zzy(listZza2);
                                objZza = zzhbb.zzn(obj, iZzc, listZza2, zzw(iZzq), objZza, zzhblVar);
                                break;
                            case 45:
                                zzhatVar.zzG(zzgzt.zza(obj, iZzu & 1048575));
                                break;
                            case 46:
                                zzhatVar.zzH(zzgzt.zza(obj, iZzu & 1048575));
                                break;
                            case 47:
                                zzhatVar.zzI(zzgzt.zza(obj, iZzu & 1048575));
                                break;
                            case 48:
                                zzhatVar.zzJ(zzgzt.zza(obj, iZzu & 1048575));
                                break;
                            case 49:
                                zzhatVar.zzC(zzgzt.zza(obj, iZzu & 1048575), zzx(iZzq), zzgyfVar);
                                break;
                            case 50:
                                Object objZzz = zzz(iZzq);
                                long jZzu = zzu(iZzq) & 1048575;
                                Object objZzh = zzhbs.zzh(obj, jZzu);
                                if (objZzh != null) {
                                    if (zzhab.zza(objZzh)) {
                                        Object objZzb = zzhaa.zza().zzb();
                                        zzhab.zzb(objZzb, objZzh);
                                        zzhbs.zzv(obj, jZzu, objZzb);
                                        objZzh = objZzb;
                                    }
                                } else {
                                    objZzh = zzhaa.zza().zzb();
                                    zzhbs.zzv(obj, jZzu, objZzh);
                                }
                                throw null;
                            case 51:
                                zzhbs.zzv(obj, iZzu & 1048575, Double.valueOf(zzhatVar.zza()));
                                zzI(obj, iZzc, iZzq);
                                break;
                            case 52:
                                zzhbs.zzv(obj, iZzu & 1048575, Float.valueOf(zzhatVar.zzb()));
                                zzI(obj, iZzc, iZzq);
                                break;
                            case 53:
                                zzhbs.zzv(obj, iZzu & 1048575, Long.valueOf(zzhatVar.zzl()));
                                zzI(obj, iZzc, iZzq);
                                break;
                            case 54:
                                zzhbs.zzv(obj, iZzu & 1048575, Long.valueOf(zzhatVar.zzo()));
                                zzI(obj, iZzc, iZzq);
                                break;
                            case 55:
                                zzhbs.zzv(obj, iZzu & 1048575, Integer.valueOf(zzhatVar.zzg()));
                                zzI(obj, iZzc, iZzq);
                                break;
                            case 56:
                                zzhbs.zzv(obj, iZzu & 1048575, Long.valueOf(zzhatVar.zzk()));
                                zzI(obj, iZzc, iZzq);
                                break;
                            case 57:
                                zzhbs.zzv(obj, iZzu & 1048575, Integer.valueOf(zzhatVar.zzf()));
                                zzI(obj, iZzc, iZzq);
                                break;
                            case 58:
                                zzhbs.zzv(obj, iZzu & 1048575, Boolean.valueOf(zzhatVar.zzN()));
                                zzI(obj, iZzc, iZzq);
                                break;
                            case 59:
                                zzG(obj, iZzu, zzhatVar);
                                zzI(obj, iZzc, iZzq);
                                break;
                            case 60:
                                zzhag zzhagVar3 = (zzhag) zzB(obj, iZzc, iZzq);
                                zzhatVar.zzu(zzhagVar3, zzx(iZzq), zzgyfVar);
                                zzK(obj, iZzc, iZzq, zzhagVar3);
                                break;
                            case 61:
                                zzhbs.zzv(obj, iZzu & 1048575, zzhatVar.zzp());
                                zzI(obj, iZzc, iZzq);
                                break;
                            case 62:
                                zzhbs.zzv(obj, iZzu & 1048575, Integer.valueOf(zzhatVar.zzj()));
                                zzI(obj, iZzc, iZzq);
                                break;
                            case 63:
                                int iZze2 = zzhatVar.zze();
                                zzgzb zzgzbVarZzw2 = zzw(iZzq);
                                if (zzgzbVarZzw2 != null && !zzgzbVarZzw2.zza(iZze2)) {
                                    objZza = zzhbb.zzo(obj, iZzc, iZze2, objZza, zzhblVar);
                                } else {
                                    zzhbs.zzv(obj, iZzu & 1048575, Integer.valueOf(iZze2));
                                    zzI(obj, iZzc, iZzq);
                                }
                                break;
                            case 64:
                                zzhbs.zzv(obj, iZzu & 1048575, Integer.valueOf(zzhatVar.zzh()));
                                zzI(obj, iZzc, iZzq);
                                break;
                            case 65:
                                zzhbs.zzv(obj, iZzu & 1048575, Long.valueOf(zzhatVar.zzm()));
                                zzI(obj, iZzc, iZzq);
                                break;
                            case 66:
                                zzhbs.zzv(obj, iZzu & 1048575, Integer.valueOf(zzhatVar.zzi()));
                                zzI(obj, iZzc, iZzq);
                                break;
                            case 67:
                                zzhbs.zzv(obj, iZzu & 1048575, Long.valueOf(zzhatVar.zzn()));
                                zzI(obj, iZzc, iZzq);
                                break;
                            case 68:
                                zzhag zzhagVar4 = (zzhag) zzB(obj, iZzc, iZzq);
                                zzhatVar.zzt(zzhagVar4, zzx(iZzq), zzgyfVar);
                                zzK(obj, iZzc, iZzq, zzhagVar4);
                                break;
                            default:
                                if (objZza == null) {
                                    objZza = zzhblVar.zza(obj);
                                }
                                if (!zzhblVar.zzk(objZza, zzhatVar, 0)) {
                                    for (int i3 = this.zzk; i3 < this.zzl; i3++) {
                                        zzy(obj, this.zzj[i3], objZza, zzhblVar, obj);
                                    }
                                }
                                break;
                        }
                    } catch (zzgzj unused) {
                        if (objZza == null) {
                            objZza = zzhblVar.zza(obj);
                        }
                        if (!zzhblVar.zzk(objZza, zzhatVar, 0)) {
                            for (int i4 = this.zzk; i4 < this.zzl; i4++) {
                                zzy(obj, this.zzj[i4], objZza, zzhblVar, obj);
                            }
                            if (objZza != null) {
                                zzhblVar.zzj(obj, objZza);
                            }
                        }
                    }
                }
            } catch (Throwable th) {
                for (int i5 = this.zzk; i5 < this.zzl; i5++) {
                    zzy(obj, this.zzj[i5], objZza, zzhblVar, obj);
                }
                if (objZza != null) {
                    zzhblVar.zzj(obj, objZza);
                }
                throw th;
            }
        }
        if (objZza != null) {
            zzhblVar.zzj(obj, objZza);
        }
    }
}
