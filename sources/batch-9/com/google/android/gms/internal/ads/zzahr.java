package com.google.android.gms.internal.ads;

import java.io.IOException;
import java.util.ArrayDeque;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
final class zzahr {
    private final byte[] zza = new byte[8];
    private final ArrayDeque zzb = new ArrayDeque();
    private final zzahy zzc = new zzahy();
    private zzahs zzd;
    private int zze;
    private int zzf;
    private long zzg;

    public final void zza(zzahs zzahsVar) {
        this.zzd = zzahsVar;
    }

    public final void zzb() {
        this.zze = 0;
        this.zzb.clear();
        this.zzc.zze();
    }

    private final long zzd(zzadu zzaduVar, int i) throws IOException {
        byte[] bArr = this.zza;
        zzaduVar.zzi(bArr, 0, i);
        long j = 0;
        for (int i2 = 0; i2 < i; i2++) {
            j = (j << 8) | ((long) (bArr[i2] & 255));
        }
        return j;
    }

    /* JADX WARN: Code duplicated, block: B:36:0x00a9 */
    /* JADX WARN: Code duplicated, block: B:46:0x00dd */
    /* JADX WARN: Code duplicated, block: B:47:0x00e4 */
    /* JADX WARN: Code duplicated, block: B:56:0x0121 */
    /* JADX WARN: Code duplicated, block: B:58:0x0124 */
    /* JADX WARN: Code duplicated, block: B:59:0x0127 */
    /* JADX WARN: Code duplicated, block: B:61:0x012e */
    /* JADX WARN: Code duplicated, block: B:63:0x0134 */
    /* JADX WARN: Code duplicated, block: B:67:0x0141 */
    /* JADX WARN: Code duplicated, block: B:71:0x015d */
    /* JADX WARN: Code duplicated, block: B:73:0x0168 */
    /* JADX WARN: Code duplicated, block: B:77:0x00b3 */
    /* JADX WARN: Code duplicated, block: B:78:0x00ee */
    /* JADX WARN: Code duplicated, block: B:79:0x00f7 */
    /* JADX WARN: Code duplicated, block: B:80:0x0118 */
    /* JADX WARN: Code duplicated, block: B:81:0x0157 */
    /* JADX WARN: Code duplicated, block: B:90:0x0136 */
    /* JADX WARN: Instruction removed from duplicated block: B:67:0x0141, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:73:0x0168, please report this as an issue */
    public final boolean zzc(zzadu zzaduVar) throws IOException {
        int i;
        zzahw zzahwVar;
        long j;
        long j2;
        int i2;
        byte[] bArr;
        String str;
        int i3;
        long j3;
        int i4;
        long jZzd;
        double dLongBitsToDouble;
        int iZzb;
        int iZzc;
        zzdd.zzb(this.zzd);
        while (true) {
            ArrayDeque arrayDeque = this.zzb;
            zzahp zzahpVar = (zzahp) arrayDeque.peek();
            if (zzahpVar != null && zzaduVar.zzf() >= zzahpVar.zzb) {
                ((zzaht) this.zzd).zza.zzj(((zzahp) arrayDeque.pop()).zza);
                return true;
            }
            int i5 = this.zze;
            if (i5 != 0) {
                if (i5 == 1) {
                }
                zzahs zzahsVar = this.zzd;
                i = this.zzf;
                zzahwVar = ((zzaht) zzahsVar).zza;
                switch (i) {
                    case 131:
                    case 136:
                    case 155:
                    case 159:
                    case 176:
                    case 179:
                    case 186:
                    case 215:
                    case 231:
                    case 238:
                    case 241:
                    case 251:
                    case 16871:
                    case 16980:
                    case 17029:
                    case 17143:
                    case 18401:
                    case 18408:
                    case 20529:
                    case 20530:
                    case 21420:
                    case 21432:
                    case 21680:
                    case 21682:
                    case 21690:
                    case 21930:
                    case 21938:
                    case 21945:
                    case 21946:
                    case 21947:
                    case 21948:
                    case 21949:
                    case 21998:
                    case 22186:
                    case 22203:
                    case 25188:
                    case 30114:
                    case 30321:
                    case 2352003:
                    case 2807729:
                        j = this.zzg;
                        if (j <= 8) {
                            zzahwVar.zzl(i, zzd(zzaduVar, (int) j));
                            this.zze = 0;
                            return true;
                        }
                        throw zzaz.zza("Invalid integer size: " + j, null);
                    case 134:
                    case 17026:
                    case 21358:
                    case 2274716:
                        j2 = this.zzg;
                        if (j2 <= 2147483647L) {
                            throw zzaz.zza("String element size: " + j2, null);
                        }
                        i2 = (int) j2;
                        if (i2 == 0) {
                            str = "";
                        } else {
                            bArr = new byte[i2];
                            zzaduVar.zzi(bArr, 0, i2);
                            while (i2 > 0) {
                                i3 = i2 - 1;
                                if (bArr[i3] == 0) {
                                    i2 = i3;
                                } else {
                                    str = new String(bArr, 0, i2);
                                }
                            }
                            str = new String(bArr, 0, i2);
                        }
                        zzahwVar.zzn(i, str);
                        this.zze = 0;
                        return true;
                    case 160:
                    case 166:
                    case 174:
                    case 183:
                    case 187:
                    case 224:
                    case 225:
                    case 16868:
                    case 18407:
                    case 19899:
                    case 20532:
                    case 20533:
                    case 21936:
                    case 21968:
                    case 25152:
                    case 28032:
                    case 30113:
                    case 30320:
                    case 290298740:
                    case 357149030:
                    case 374648427:
                    case 408125543:
                    case 440786851:
                    case 475249515:
                    case 524531317:
                        long jZzf = zzaduVar.zzf();
                        arrayDeque.push(new zzahp(i, this.zzg + jZzf, null));
                        ((zzaht) this.zzd).zza.zzm(this.zzf, jZzf, this.zzg);
                        this.zze = 0;
                        return true;
                    case 161:
                    case 163:
                    case 165:
                    case 16877:
                    case 16981:
                    case 18402:
                    case 21419:
                    case 25506:
                    case 30322:
                        zzahwVar.zzh(i, (int) this.zzg, zzaduVar);
                        this.zze = 0;
                        return true;
                    case 181:
                    case 17545:
                    case 21969:
                    case 21970:
                    case 21971:
                    case 21972:
                    case 21973:
                    case 21974:
                    case 21975:
                    case 21976:
                    case 21977:
                    case 21978:
                    case 30323:
                    case 30324:
                    case 30325:
                        j3 = this.zzg;
                        if (j3 == 4 && j3 != 8) {
                            throw zzaz.zza("Invalid float size: " + j3, null);
                        }
                        i4 = (int) j3;
                        jZzd = zzd(zzaduVar, i4);
                        if (i4 == 4) {
                            dLongBitsToDouble = Float.intBitsToFloat((int) jZzd);
                        } else {
                            dLongBitsToDouble = Double.longBitsToDouble(jZzd);
                        }
                        zzahwVar.zzk(i, dLongBitsToDouble);
                        this.zze = 0;
                        return true;
                    default:
                        zzaduVar.zzk((int) this.zzg);
                        this.zze = 0;
                        break;
                }
            } else {
                long jZzd2 = this.zzc.zzd(zzaduVar, true, false, 4);
                if (jZzd2 == -2) {
                    zzaduVar.zzj();
                    while (true) {
                        byte[] bArr2 = this.zza;
                        zzaduVar.zzh(bArr2, 0, 4);
                        iZzb = zzahy.zzb(bArr2[0]);
                        if (iZzb != -1 && iZzb <= 4) {
                            iZzc = (int) zzahy.zzc(bArr2, iZzb, false);
                            zzahw zzahwVar2 = ((zzaht) this.zzd).zza;
                            if (iZzc != 357149030 && iZzc != 524531317 && iZzc != 475249515) {
                                if (iZzc == 374648427) {
                                    iZzc = 374648427;
                                }
                            }
                        }
                        zzaduVar.zzk(1);
                    }
                    zzaduVar.zzk(iZzb);
                    jZzd2 = iZzc;
                }
                if (jZzd2 == -1) {
                    return false;
                }
                this.zzf = (int) jZzd2;
                this.zze = 1;
            }
            this.zzg = this.zzc.zzd(zzaduVar, false, true, 8);
            this.zze = 2;
            zzahs zzahsVar2 = this.zzd;
            i = this.zzf;
            zzahwVar = ((zzaht) zzahsVar2).zza;
            switch (i) {
                case 131:
                case 136:
                case 155:
                case 159:
                case 176:
                case 179:
                case 186:
                case 215:
                case 231:
                case 238:
                case 241:
                case 251:
                case 16871:
                case 16980:
                case 17029:
                case 17143:
                case 18401:
                case 18408:
                case 20529:
                case 20530:
                case 21420:
                case 21432:
                case 21680:
                case 21682:
                case 21690:
                case 21930:
                case 21938:
                case 21945:
                case 21946:
                case 21947:
                case 21948:
                case 21949:
                case 21998:
                case 22186:
                case 22203:
                case 25188:
                case 30114:
                case 30321:
                case 2352003:
                case 2807729:
                    j = this.zzg;
                    if (j <= 8) {
                        zzahwVar.zzl(i, zzd(zzaduVar, (int) j));
                        this.zze = 0;
                        return true;
                    }
                    throw zzaz.zza("Invalid integer size: " + j, null);
                case 134:
                case 17026:
                case 21358:
                case 2274716:
                    j2 = this.zzg;
                    if (j2 <= 2147483647L) {
                        throw zzaz.zza("String element size: " + j2, null);
                    }
                    i2 = (int) j2;
                    if (i2 == 0) {
                        str = "";
                    } else {
                        bArr = new byte[i2];
                        zzaduVar.zzi(bArr, 0, i2);
                        while (i2 > 0) {
                            i3 = i2 - 1;
                            if (bArr[i3] == 0) {
                                i2 = i3;
                            } else {
                                str = new String(bArr, 0, i2);
                            }
                        }
                        str = new String(bArr, 0, i2);
                    }
                    zzahwVar.zzn(i, str);
                    this.zze = 0;
                    return true;
                case 160:
                case 166:
                case 174:
                case 183:
                case 187:
                case 224:
                case 225:
                case 16868:
                case 18407:
                case 19899:
                case 20532:
                case 20533:
                case 21936:
                case 21968:
                case 25152:
                case 28032:
                case 30113:
                case 30320:
                case 290298740:
                case 357149030:
                case 374648427:
                case 408125543:
                case 440786851:
                case 475249515:
                case 524531317:
                    long jZzf2 = zzaduVar.zzf();
                    arrayDeque.push(new zzahp(i, this.zzg + jZzf2, null));
                    ((zzaht) this.zzd).zza.zzm(this.zzf, jZzf2, this.zzg);
                    this.zze = 0;
                    return true;
                case 161:
                case 163:
                case 165:
                case 16877:
                case 16981:
                case 18402:
                case 21419:
                case 25506:
                case 30322:
                    zzahwVar.zzh(i, (int) this.zzg, zzaduVar);
                    this.zze = 0;
                    return true;
                case 181:
                case 17545:
                case 21969:
                case 21970:
                case 21971:
                case 21972:
                case 21973:
                case 21974:
                case 21975:
                case 21976:
                case 21977:
                case 21978:
                case 30323:
                case 30324:
                case 30325:
                    j3 = this.zzg;
                    if (j3 == 4) {
                        break;
                    }
                    i4 = (int) j3;
                    jZzd = zzd(zzaduVar, i4);
                    if (i4 == 4) {
                        dLongBitsToDouble = Float.intBitsToFloat((int) jZzd);
                    } else {
                        dLongBitsToDouble = Double.longBitsToDouble(jZzd);
                    }
                    zzahwVar.zzk(i, dLongBitsToDouble);
                    this.zze = 0;
                    return true;
                default:
                    zzaduVar.zzk((int) this.zzg);
                    this.zze = 0;
                    break;
            }
        }
    }
}
