package com.google.android.gms.internal.ads;

import android.util.Pair;
import androidx.annotation.Nullable;
import java.math.RoundingMode;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class zzaiv {
    public static final /* synthetic */ int zza = 0;
    private static final byte[] zzb;

    public static int zza(int i) {
        return (i >> 24) & 255;
    }

    /* JADX WARN: Code duplicated, block: B:587:0x0d33 */
    /* JADX WARN: Code duplicated, block: B:588:0x0d37 */
    /* JADX WARN: Code duplicated, block: B:590:0x0d3d */
    /* JADX WARN: Code duplicated, block: B:592:0x0d4e */
    /* JADX WARN: Code duplicated, block: B:593:0x0d59 */
    /* JADX WARN: Code duplicated, block: B:595:0x0d71 */
    /* JADX WARN: Code duplicated, block: B:599:0x0da2 */
    /* JADX WARN: Code duplicated, block: B:600:0x0dcc */
    /* JADX WARN: Code duplicated, block: B:65:0x012d */
    /* JADX WARN: Code duplicated, block: B:66:0x012f */
    /* JADX WARN: Code duplicated, block: B:67:0x0131 */
    /* JADX WARN: Code duplicated, block: B:68:0x0133 */
    /* JADX WARN: Code duplicated, block: B:69:0x0136 */
    /* JADX WARN: Code duplicated, block: B:70:0x0138 */
    /* JADX WARN: Code duplicated, block: B:71:0x0139 */
    /* JADX WARN: Code duplicated, block: B:73:0x013c */
    public static List zzf(zzfc zzfcVar, zzaeh zzaehVar, long j, @Nullable zzs zzsVar, boolean z, boolean z2, zzfut zzfutVar) throws zzaz {
        int i;
        int i2;
        long j2;
        int i3;
        int i4;
        long jZzu;
        ArrayList arrayList;
        zzfc zzfcVar2;
        long[] jArr;
        long[] jArr2;
        zzz zzzVarZzan;
        zzajn zzajnVar;
        zzfb zzfbVar;
        zzav zzavVar;
        zzav zzavVar2;
        Pair pairCreate;
        zzaiq zzaiqVar;
        zzs zzsVarZzb;
        int i5;
        String str;
        int i6;
        int i7;
        zzfs zzfsVar;
        zzaiq zzaiqVar2;
        String str2;
        int i8;
        int i9;
        List listZzo;
        int i10;
        int i11;
        zzfyf zzfyfVarZzi;
        int i12;
        boolean z3;
        String str3;
        boolean z4;
        List listZzo2;
        int i13;
        String str4;
        boolean z5;
        zzfyf zzfyfVarZzi2;
        String str5;
        boolean z6;
        boolean z7;
        String str6;
        boolean z8;
        boolean z9;
        String str7;
        long j3;
        zzfyf zzfyfVarZzo;
        zzajn zzajnVar2;
        ArrayList arrayList2;
        ArrayList arrayList3 = new ArrayList();
        int i14 = 0;
        while (true) {
            List list = zzfcVar.zzc;
            if (i14 >= list.size()) {
                return arrayList3;
            }
            zzfc zzfcVar3 = (zzfc) list.get(i14);
            if (((zzff) zzfcVar3).zzd != 1953653099) {
                arrayList2 = arrayList3;
                i2 = i14;
            } else {
                zzfd zzfdVarZzb = zzfcVar.zzb(1836476516);
                zzfdVarZzb.getClass();
                zzfc zzfcVarZza = zzfcVar3.zza(1835297121);
                zzfcVarZza.getClass();
                zzfd zzfdVarZzb2 = zzfcVarZza.zzb(1751411826);
                zzfdVarZzb2.getClass();
                int iZzi = zzi(zzfdVarZzb2.zza);
                if (iZzi == 1936684398) {
                    i = 1;
                } else if (iZzi == 1986618469) {
                    i = 2;
                } else if (iZzi == 1952807028 || iZzi == 1935832172 || iZzi == 1937072756 || iZzi == 1668047728) {
                    i = 3;
                } else {
                    i = iZzi == 1835365473 ? 5 : -1;
                }
                if (i == -1) {
                    arrayList = arrayList3;
                    i2 = i14;
                    zzfcVar2 = zzfcVar3;
                } else {
                    zzfd zzfdVarZzb3 = zzfcVar3.zzb(1953196132);
                    zzfdVarZzb3.getClass();
                    zzen zzenVar = zzfdVarZzb3.zza;
                    zzenVar.zzL(8);
                    int iZza = zza(zzenVar.zzg());
                    zzenVar.zzM(iZza == 0 ? 8 : 16);
                    int iZzg = zzenVar.zzg();
                    zzenVar.zzM(4);
                    int iZzc = zzenVar.zzc();
                    int i15 = 0;
                    while (true) {
                        int i16 = iZza == 0 ? 4 : 8;
                        i2 = i14;
                        if (i15 >= i16) {
                            zzenVar.zzM(i16);
                        } else {
                            if (zzenVar.zzN()[iZzc + i15] != -1) {
                                long jZzu2 = iZza == 0 ? zzenVar.zzu() : zzenVar.zzw();
                                if (jZzu2 != 0) {
                                    j2 = jZzu2;
                                    break;
                                }
                                break;
                            }
                            i15++;
                            i14 = i2;
                        }
                        j2 = -9223372036854775807L;
                        break;
                    }
                    zzenVar.zzM(10);
                    int iZzq = zzenVar.zzq();
                    zzenVar.zzM(4);
                    int iZzg2 = zzenVar.zzg();
                    int iZzg3 = zzenVar.zzg();
                    zzenVar.zzM(4);
                    int iZzg4 = zzenVar.zzg();
                    int iZzg5 = zzenVar.zzg();
                    int i17 = 65536;
                    if (iZzg2 != 0) {
                        if (iZzg2 == 0) {
                            if (iZzg3 != -65536) {
                                i17 = iZzg4;
                                iZzg2 = 0;
                            } else if (iZzg4 == 65536) {
                                iZzg3 = -65536;
                                i17 = iZzg4;
                                iZzg2 = 0;
                            } else if (iZzg5 == 0) {
                                i4 = 270;
                            } else {
                                iZzg3 = -65536;
                                iZzg2 = 0;
                            }
                            i3 = i4;
                        } else {
                            i17 = iZzg4;
                        }
                        if (iZzg2 != -65536 && iZzg3 == 0 && i17 == 0 && iZzg5 == -65536) {
                            i4 = 180;
                            i3 = i4;
                        } else {
                            i3 = 0;
                        }
                    } else {
                        if (iZzg3 == 65536) {
                            if (iZzg4 == -65536) {
                                if (iZzg5 == 0) {
                                    i4 = 90;
                                } else {
                                    iZzg4 = -65536;
                                }
                                i3 = i4;
                            }
                            iZzg3 = 65536;
                        }
                        iZzg2 = 0;
                        if (iZzg2 == 0) {
                            if (iZzg3 != -65536) {
                                i17 = iZzg4;
                                iZzg2 = 0;
                            } else if (iZzg4 == 65536) {
                                iZzg3 = -65536;
                                i17 = iZzg4;
                                iZzg2 = 0;
                            } else if (iZzg5 == 0) {
                                i4 = 270;
                            } else {
                                iZzg3 = -65536;
                                iZzg2 = 0;
                            }
                            i3 = i4;
                        } else {
                            i17 = iZzg4;
                        }
                        if (iZzg2 != -65536) {
                        }
                        i3 = 0;
                    }
                    zzait zzaitVar = new zzait(iZzg, j2, iZzq, i3);
                    long jZzd = j == -9223372036854775807L ? zzait.zzd(zzaitVar) : j;
                    long j4 = zzd(zzfdVarZzb.zza).zzc;
                    long jZzu3 = jZzd == -9223372036854775807L ? -9223372036854775807L : zzex.zzu(jZzd, 1000000L, j4, RoundingMode.DOWN);
                    zzfc zzfcVarZza2 = zzfcVarZza.zza(1835626086);
                    zzfcVarZza2.getClass();
                    zzfc zzfcVarZza3 = zzfcVarZza2.zza(1937007212);
                    zzfcVarZza3.getClass();
                    zzfd zzfdVarZzb4 = zzfcVarZza.zzb(1835296868);
                    zzfdVarZzb4.getClass();
                    zzen zzenVar2 = zzfdVarZzb4.zza;
                    int i18 = 8;
                    zzenVar2.zzL(8);
                    int iZza2 = zza(zzenVar2.zzg());
                    zzenVar2.zzM(iZza2 == 0 ? 8 : 16);
                    long jZzu4 = zzenVar2.zzu();
                    int iZzc2 = zzenVar2.zzc();
                    int i19 = 0;
                    while (true) {
                        if (iZza2 == 0) {
                            i18 = 4;
                        }
                        if (i19 >= i18) {
                            zzenVar2.zzM(i18);
                        } else {
                            if (zzenVar2.zzN()[iZzc2 + i19] != -1) {
                                long jZzu5 = iZza2 == 0 ? zzenVar2.zzu() : zzenVar2.zzw();
                                if (jZzu5 != 0) {
                                    jZzu = zzex.zzu(jZzu5, 1000000L, jZzu4, RoundingMode.DOWN);
                                    break;
                                }
                                break;
                            }
                            i19++;
                            i18 = 8;
                        }
                        jZzu = -9223372036854775807L;
                        break;
                    }
                    zzain zzainVar = new zzain(jZzu4, jZzu, zzo(zzenVar2.zzq()));
                    zzfd zzfdVarZzb5 = zzfcVarZza3.zzb(1937011556);
                    if (zzfdVarZzb5 == null) {
                        throw zzaz.zza("Malformed sample table (stbl) missing sample description (stsd)", null);
                    }
                    int iZzb = zzait.zzb(zzaitVar);
                    int iZzc3 = zzait.zzc(zzaitVar);
                    String strZzc = zzain.zzc(zzainVar);
                    zzen zzenVar3 = zzfdVarZzb5.zza;
                    zzenVar3.zzL(12);
                    int iZzg6 = zzenVar3.zzg();
                    zzaiq zzaiqVar3 = new zzaiq(iZzg6);
                    int i20 = 0;
                    while (i20 < iZzg6) {
                        int iZzc4 = zzenVar3.zzc();
                        ArrayList arrayList4 = arrayList3;
                        int iZzg7 = zzenVar3.zzg();
                        String str8 = "childAtomSize must be positive";
                        zzadx.zzb(iZzg7 > 0, "childAtomSize must be positive");
                        int iZzg8 = zzenVar3.zzg();
                        int i21 = i;
                        int i22 = iZzc3;
                        if (iZzg8 == 1635148593 || iZzg8 == 1635148595 || iZzg8 == 1701733238 || iZzg8 == 1831958048 || iZzg8 == 1836070006 || iZzg8 == 1752589105 || iZzg8 == 1751479857 || iZzg8 == 1932670515 || iZzg8 == 1211250227 || iZzg8 == 1748121139 || iZzg8 == 1987063864 || iZzg8 == 1987063865 || iZzg8 == 1635135537 || iZzg8 == 1685479798 || iZzg8 == 1685479729 || iZzg8 == 1685481573 || iZzg8 == 1685481521 || iZzg8 == 1634760241) {
                            zzaiq zzaiqVar4 = zzaiqVar3;
                            String str9 = strZzc;
                            int i23 = iZzb;
                            j4 = j4;
                            zzainVar = zzainVar;
                            zzfcVar3 = zzfcVar3;
                            i = i21;
                            zzenVar3 = zzenVar3;
                            zzenVar3.zzL(iZzc4 + 16);
                            zzenVar3.zzM(16);
                            int iZzq2 = zzenVar3.zzq();
                            int iZzq3 = zzenVar3.zzq();
                            zzenVar3.zzM(50);
                            int iZzc5 = zzenVar3.zzc();
                            if (iZzg8 == 1701733238) {
                                Pair pairZzj = zzj(zzenVar3, iZzc4, iZzg7);
                                if (pairZzj != null) {
                                    int iIntValue = ((Integer) pairZzj.first).intValue();
                                    zzsVarZzb = zzsVar == null ? null : zzsVar.zzb(((zzajo) pairZzj.second).zzb);
                                    zzaiqVar = zzaiqVar4;
                                    zzaiqVar.zza[i20] = (zzajo) pairZzj.second;
                                    iZzg8 = iIntValue;
                                } else {
                                    zzaiqVar = zzaiqVar4;
                                    iZzg8 = 1701733238;
                                    zzsVarZzb = zzsVar;
                                }
                                zzenVar3.zzL(iZzc5);
                            } else {
                                zzaiqVar = zzaiqVar4;
                                zzsVarZzb = zzsVar;
                            }
                            if (iZzg8 == 1831958048) {
                                i5 = iZzg8;
                                str = "video/mpeg";
                            } else {
                                i5 = 1211250227;
                                if (iZzg8 == 1211250227) {
                                    str = "video/3gpp";
                                } else {
                                    i5 = iZzg8;
                                    str = null;
                                }
                            }
                            String strZzc2 = str;
                            zzs zzsVar2 = zzsVarZzb;
                            float fZzp = 1.0f;
                            i20 = i20;
                            ByteBuffer byteBufferZzp = null;
                            zzaij zzaijVarZzm = null;
                            zzail zzailVar = null;
                            byte[] bArrCopyOfRange = null;
                            List list2 = null;
                            zzfs zzfsVar2 = null;
                            String str10 = null;
                            int i24 = -1;
                            int iZzb2 = -1;
                            int i25 = -1;
                            int i26 = 8;
                            int i27 = 8;
                            boolean z10 = false;
                            int i28 = -1;
                            int i29 = -1;
                            int i30 = -1;
                            int i31 = -1;
                            int i32 = iZzc5;
                            int iZza3 = -1;
                            while (i32 - iZzc4 < iZzg7) {
                                zzenVar3.zzL(i32);
                                int iZzc6 = zzenVar3.zzc();
                                int iZzg9 = zzenVar3.zzg();
                                if (iZzg9 != 0) {
                                    i6 = iZzg9;
                                } else {
                                    if (zzenVar3.zzc() - iZzc4 == iZzg7) {
                                        break;
                                    }
                                    i6 = 0;
                                }
                                zzadx.zzb(i6 > 0, str8);
                                int iZzg10 = zzenVar3.zzg();
                                int i33 = iZzg7;
                                if (iZzg10 == 1635148611) {
                                    int i34 = iZzc6 + 8;
                                    if (strZzc2 == null) {
                                        str6 = null;
                                        z8 = true;
                                    } else {
                                        str6 = null;
                                        z8 = false;
                                    }
                                    zzadx.zzb(z8, str6);
                                    zzenVar3.zzL(i34);
                                    zzacy zzacyVarZza = zzacy.zza(zzenVar3);
                                    List list3 = zzacyVarZza.zza;
                                    zzaiqVar.zzc = zzacyVarZza.zzb;
                                    if (z10) {
                                        z9 = true;
                                    } else {
                                        fZzp = zzacyVarZza.zzk;
                                        z9 = false;
                                    }
                                    String str11 = zzacyVarZza.zzl;
                                    int i35 = zzacyVarZza.zzj;
                                    int i36 = zzacyVarZza.zzg;
                                    int i37 = zzacyVarZza.zzh;
                                    int i38 = zzacyVarZza.zzi;
                                    int i39 = zzacyVarZza.zze;
                                    i7 = zzacyVarZza.zzf;
                                    listZzo = list3;
                                    str2 = str8;
                                    str10 = str11;
                                    i28 = i35;
                                    i11 = i5;
                                    zzaiqVar2 = zzaiqVar;
                                    iZzb2 = i38;
                                    strZzc2 = "video/avc";
                                    zzfsVar = zzfsVar2;
                                    z10 = z9;
                                    iZza3 = i36;
                                    i25 = i37;
                                    i26 = i39;
                                } else {
                                    if (iZzg10 == 1752589123) {
                                        int i40 = iZzc6 + 8;
                                        if (strZzc2 == null) {
                                            str5 = null;
                                            z6 = true;
                                        } else {
                                            str5 = null;
                                            z6 = false;
                                        }
                                        zzadx.zzb(z6, str5);
                                        zzenVar3.zzL(i40);
                                        zzaei zzaeiVarZza = zzaei.zza(zzenVar3);
                                        List list4 = zzaeiVarZza.zza;
                                        zzaiqVar.zzc = zzaeiVarZza.zzb;
                                        if (z10) {
                                            z7 = true;
                                        } else {
                                            fZzp = zzaeiVarZza.zzl;
                                            z7 = false;
                                        }
                                        int i41 = zzaeiVarZza.zzm;
                                        int i42 = zzaeiVarZza.zzc;
                                        String str12 = zzaeiVarZza.zzn;
                                        int i43 = zzaeiVarZza.zzk;
                                        if (i43 == -1) {
                                            i43 = i24;
                                        }
                                        int i44 = zzaeiVarZza.zzd;
                                        int i45 = zzaeiVarZza.zze;
                                        int i46 = zzaeiVarZza.zzh;
                                        int i47 = zzaeiVarZza.zzi;
                                        int i48 = zzaeiVarZza.zzj;
                                        int i49 = zzaeiVarZza.zzf;
                                        i7 = zzaeiVarZza.zzg;
                                        str2 = str8;
                                        i31 = i42;
                                        i11 = i5;
                                        str10 = str12;
                                        i25 = i47;
                                        listZzo = list4;
                                        iZzb2 = i48;
                                        strZzc2 = "video/hevc";
                                        i28 = i41;
                                        z10 = z7;
                                        zzaiqVar2 = zzaiqVar;
                                        i29 = i45;
                                        iZza3 = i46;
                                        zzfsVar = zzaeiVarZza.zzo;
                                        i30 = i44;
                                        i24 = i43;
                                        i26 = i49;
                                    } else if (iZzg10 == 1818785347) {
                                        int i50 = iZzc6 + 8;
                                        zzadx.zzb("video/hevc".equals(strZzc2), "lhvC must follow hvcC atom");
                                        zzfsVar = zzfsVar2;
                                        if (zzfsVar != null) {
                                            z5 = zzfsVar.zza.size() >= 2;
                                        } else {
                                            z5 = false;
                                            zzfsVar = null;
                                        }
                                        zzadx.zzb(z5, "must have at least two layers");
                                        zzenVar3.zzL(i50);
                                        zzfsVar.getClass();
                                        zzaei zzaeiVarZzb = zzaei.zzb(zzenVar3, zzfsVar);
                                        zzadx.zzb(zzaiqVar.zzc == zzaeiVarZzb.zzb, "nalUnitLengthFieldLength must be same for both hvcC and lhvC atoms");
                                        int i51 = zzaeiVarZzb.zzh;
                                        if (i51 != -1) {
                                            zzadx.zzb(iZza3 == i51, "colorSpace must be the same for both views");
                                        }
                                        int i52 = zzaeiVarZzb.zzi;
                                        if (i52 != -1) {
                                            zzadx.zzb(i25 == i52, "colorRange must be the same for both views");
                                        }
                                        int i53 = zzaeiVarZzb.zzj;
                                        if (i53 != -1) {
                                            zzadx.zzb(iZzb2 == i53, "colorTransfer must be the same for both views");
                                        }
                                        zzadx.zzb(i26 == zzaeiVarZzb.zzf, "bitdepthLuma must be the same for both views");
                                        zzadx.zzb(i27 == zzaeiVarZzb.zzg, "bitdepthChroma must be the same for both views");
                                        List list5 = list2;
                                        if (list5 != null) {
                                            int i54 = zzfyf.zzd;
                                            zzfyc zzfycVar = new zzfyc();
                                            zzfycVar.zzh(list5);
                                            zzfycVar.zzh(zzaeiVarZzb.zza);
                                            zzfyfVarZzi2 = zzfycVar.zzi();
                                        } else {
                                            zzadx.zzb(false, "initializationData must be already set from hvcC atom");
                                            zzfyfVarZzi2 = null;
                                        }
                                        strZzc2 = "video/mv-hevc";
                                        str10 = zzaeiVarZzb.zzn;
                                        str2 = str8;
                                        listZzo = zzfyfVarZzi2;
                                        i11 = i5;
                                        zzaiqVar2 = zzaiqVar;
                                        i7 = i27;
                                    } else {
                                        i7 = i27;
                                        zzfsVar = zzfsVar2;
                                        List list6 = list2;
                                        zzaiqVar2 = zzaiqVar;
                                        List list7 = list6;
                                        if (iZzg10 == 1986361461) {
                                            zzenVar3.zzL(iZzc6 + 8);
                                            int iZzc7 = zzenVar3.zzc();
                                            i10 = i26;
                                            zzaim zzaimVar = null;
                                            while (iZzc7 - iZzc6 < i6) {
                                                zzenVar3.zzL(iZzc7);
                                                int iZzg11 = zzenVar3.zzg();
                                                zzadx.zzb(iZzg11 > 0, str8);
                                                List list8 = list7;
                                                if (zzenVar3.zzg() == 1702454643) {
                                                    zzenVar3.zzL(iZzc7 + 8);
                                                    int iZzc8 = zzenVar3.zzc();
                                                    while (true) {
                                                        if (iZzc8 - iZzc7 >= iZzg11) {
                                                            str4 = str8;
                                                            iZzb2 = iZzb2;
                                                            zzaimVar = null;
                                                            break;
                                                        }
                                                        zzenVar3.zzL(iZzc8);
                                                        int iZzg12 = zzenVar3.zzg();
                                                        zzadx.zzb(iZzg12 > 0, str8);
                                                        str4 = str8;
                                                        if (zzenVar3.zzg() == 1937011305) {
                                                            zzenVar3.zzM(4);
                                                            int iZzm = zzenVar3.zzm() & 15;
                                                            zzaimVar = new zzaim(new zzaip(1 == (iZzm & 1), (iZzm & 2) == 2, (iZzm & 8) == 8));
                                                        } else {
                                                            iZzc8 += iZzg12;
                                                            str8 = str4;
                                                        }
                                                    }
                                                    iZzc7 += iZzg11;
                                                    i25 = i25;
                                                    list7 = list8;
                                                    str8 = str4;
                                                    iZzb2 = iZzb2;
                                                } else {
                                                    str4 = str8;
                                                }
                                                iZzc7 += iZzg11;
                                                i25 = i25;
                                                list7 = list8;
                                                str8 = str4;
                                                iZzb2 = iZzb2;
                                            }
                                            str2 = str8;
                                            i8 = iZzb2;
                                            i9 = i25;
                                            listZzo = list7;
                                            zzaiu zzaiuVar = zzaimVar == null ? null : new zzaiu(zzaimVar);
                                            if (zzaiuVar != null) {
                                                if (zzfsVar == null) {
                                                    i13 = -1;
                                                    zzfsVar = null;
                                                } else if (zzfsVar.zza.size() >= 2) {
                                                    zzadx.zzb(zzaiuVar.zzb(), "both eye views must be marked as available");
                                                    zzadx.zzb(!zzaip.zza(zzaim.zza(zzaiu.zza(zzaiuVar))), "for MV-HEVC, eye_views_reversed must be set to false");
                                                } else {
                                                    i13 = -1;
                                                }
                                                if (i24 == i13) {
                                                    i11 = i5;
                                                    if (true != zzaip.zza(zzaim.zza(zzaiu.zza(zzaiuVar)))) {
                                                        i26 = i10;
                                                        i25 = i9;
                                                        iZzb2 = i8;
                                                        i24 = 4;
                                                    } else {
                                                        i24 = 5;
                                                        i26 = i10;
                                                        i25 = i9;
                                                        iZzb2 = i8;
                                                    }
                                                } else {
                                                    i11 = i5;
                                                    i26 = i10;
                                                    i25 = i9;
                                                    iZzb2 = i8;
                                                }
                                            }
                                            i11 = i5;
                                            i12 = i8;
                                            iZzb2 = i12;
                                            i26 = i10;
                                            i25 = i9;
                                        } else {
                                            str2 = str8;
                                            i8 = iZzb2;
                                            i9 = i25;
                                            listZzo = list7;
                                            i10 = i26;
                                            if (iZzg10 == 1685480259 || iZzg10 == 1685485123 || iZzg10 == 1685485379) {
                                                i11 = i5;
                                                int i55 = i6 - 8;
                                                int i56 = iZzc6 + 8;
                                                byte[] bArr = new byte[i55];
                                                zzenVar3.zzH(bArr, 0, i55);
                                                if (listZzo != null) {
                                                    int i57 = zzfyf.zzd;
                                                    zzfyc zzfycVar2 = new zzfyc();
                                                    zzfycVar2.zzh(listZzo);
                                                    zzfycVar2.zzf(bArr);
                                                    zzfyfVarZzi = zzfycVar2.zzi();
                                                } else {
                                                    zzadx.zzb(false, "initializationData must already be set from hvcC or avcC atom");
                                                    zzfyfVarZzi = null;
                                                }
                                                zzenVar3.zzL(i56);
                                                zzez zzezVarZza = zzez.zza(zzenVar3);
                                                if (zzezVarZza != null) {
                                                    str10 = zzezVarZza.zza;
                                                    strZzc2 = "video/dolby-vision";
                                                }
                                                listZzo = zzfyfVarZzi;
                                                i26 = i10;
                                                i25 = i9;
                                                iZzb2 = i8;
                                            } else if (iZzg10 == 1987076931) {
                                                int i58 = iZzc6 + 12;
                                                if (strZzc2 == null) {
                                                    z4 = true;
                                                    str3 = null;
                                                } else {
                                                    str3 = null;
                                                    z4 = false;
                                                }
                                                zzadx.zzb(z4, str3);
                                                zzenVar3.zzL(i58);
                                                byte bZzm = (byte) zzenVar3.zzm();
                                                byte bZzm2 = (byte) zzenVar3.zzm();
                                                int iZzm2 = zzenVar3.zzm();
                                                int i59 = iZzm2 >> 4;
                                                int i60 = iZzm2 >> 1;
                                                String str13 = i5 == 1987063864 ? "video/x-vnd.on2.vp8" : "video/x-vnd.on2.vp9";
                                                if (str13.equals("video/x-vnd.on2.vp9")) {
                                                    int i61 = zzdk.zza;
                                                    listZzo2 = zzfyf.zzo(new byte[]{1, 1, bZzm, 2, 1, bZzm2, 3, 1, (byte) i59, 4, 1, (byte) (i60 & 7)});
                                                } else {
                                                    listZzo2 = listZzo;
                                                }
                                                int i62 = iZzm2 & 1;
                                                int iZzm3 = zzenVar3.zzm();
                                                int iZzm4 = zzenVar3.zzm();
                                                iZza3 = zzk.zza(iZzm3);
                                                int i63 = 1 != i62 ? 2 : 1;
                                                listZzo = listZzo2;
                                                i26 = i59;
                                                i7 = i26;
                                                i11 = i5;
                                                strZzc2 = str13;
                                                iZzb2 = zzk.zzb(iZzm4);
                                                i25 = i63;
                                            } else if (iZzg10 == 1635135811) {
                                                int i64 = i6 - 8;
                                                byte[] bArr2 = new byte[i64];
                                                zzenVar3.zzH(bArr2, 0, i64);
                                                zzfyf zzfyfVarZzo2 = zzfyf.zzo(bArr2);
                                                zzenVar3.zzL(iZzc6 + 8);
                                                zzk zzkVarZzk = zzk(zzenVar3);
                                                int i65 = zzkVarZzk.zzf;
                                                int i66 = zzkVarZzk.zzg;
                                                int i67 = zzkVarZzk.zzb;
                                                int i68 = zzkVarZzk.zzc;
                                                listZzo = zzfyfVarZzo2;
                                                iZzb2 = zzkVarZzk.zzd;
                                                i7 = i66;
                                                i11 = i5;
                                                iZza3 = i67;
                                                i25 = i68;
                                                strZzc2 = "video/av01";
                                                i26 = i65;
                                            } else {
                                                if (iZzg10 == 1668050025) {
                                                    if (byteBufferZzp == null) {
                                                        byteBufferZzp = zzp();
                                                    }
                                                    byteBufferZzp.position(21);
                                                    byteBufferZzp.putShort(zzenVar3.zzE());
                                                    byteBufferZzp.putShort(zzenVar3.zzE());
                                                    i11 = i5;
                                                } else if (iZzg10 == 1835295606) {
                                                    if (byteBufferZzp == null) {
                                                        byteBufferZzp = zzp();
                                                    }
                                                    short sZzE = zzenVar3.zzE();
                                                    short sZzE2 = zzenVar3.zzE();
                                                    short sZzE3 = zzenVar3.zzE();
                                                    short sZzE4 = zzenVar3.zzE();
                                                    short sZzE5 = zzenVar3.zzE();
                                                    short sZzE6 = zzenVar3.zzE();
                                                    short sZzE7 = zzenVar3.zzE();
                                                    short sZzE8 = zzenVar3.zzE();
                                                    long jZzu6 = zzenVar3.zzu();
                                                    long jZzu7 = zzenVar3.zzu();
                                                    i11 = i5;
                                                    byteBufferZzp.position(1);
                                                    byteBufferZzp.putShort(sZzE5);
                                                    byteBufferZzp.putShort(sZzE6);
                                                    byteBufferZzp.putShort(sZzE);
                                                    byteBufferZzp.putShort(sZzE2);
                                                    byteBufferZzp.putShort(sZzE3);
                                                    byteBufferZzp.putShort(sZzE4);
                                                    byteBufferZzp.putShort(sZzE7);
                                                    byteBufferZzp.putShort(sZzE8);
                                                    byteBufferZzp.putShort((short) (jZzu6 / 10000));
                                                    byteBufferZzp.putShort((short) (jZzu7 / 10000));
                                                } else {
                                                    i11 = i5;
                                                    if (iZzg10 == 1681012275) {
                                                        zzadx.zzb(strZzc2 == null, null);
                                                        strZzc2 = "video/3gpp";
                                                    } else if (iZzg10 == 1702061171) {
                                                        zzadx.zzb(strZzc2 == null, null);
                                                        zzail zzailVarZzn = zzn(zzenVar3, iZzc6);
                                                        strZzc2 = zzail.zzc(zzailVarZzn);
                                                        byte[] bArrZzd = zzail.zzd(zzailVarZzn);
                                                        if (bArrZzd != null) {
                                                            zzailVar = zzailVarZzn;
                                                            listZzo = zzfyf.zzo(bArrZzd);
                                                        } else {
                                                            zzailVar = zzailVarZzn;
                                                        }
                                                    } else if (iZzg10 == 1651798644) {
                                                        zzaijVarZzm = zzm(zzenVar3, iZzc6);
                                                    } else if (iZzg10 == 1885434736) {
                                                        zzenVar3.zzL(iZzc6 + 8);
                                                        fZzp = zzenVar3.zzp() / zzenVar3.zzp();
                                                        i26 = i10;
                                                        i25 = i9;
                                                        iZzb2 = i8;
                                                        z10 = true;
                                                    } else if (iZzg10 == 1937126244) {
                                                        int i69 = iZzc6 + 8;
                                                        while (true) {
                                                            if (i69 - iZzc6 < i6) {
                                                                zzenVar3.zzL(i69);
                                                                int iZzg13 = zzenVar3.zzg() + i69;
                                                                if (zzenVar3.zzg() == 1886547818) {
                                                                    bArrCopyOfRange = Arrays.copyOfRange(zzenVar3.zzN(), i69, iZzg13);
                                                                } else {
                                                                    i69 = iZzg13;
                                                                }
                                                            } else {
                                                                i26 = i10;
                                                                i25 = i9;
                                                                iZzb2 = i8;
                                                                bArrCopyOfRange = null;
                                                            }
                                                        }
                                                    } else if (iZzg10 == 1936995172) {
                                                        int iZzm5 = zzenVar3.zzm();
                                                        zzenVar3.zzM(3);
                                                        if (iZzm5 == 0) {
                                                            int iZzm6 = zzenVar3.zzm();
                                                            if (iZzm6 == 0) {
                                                                i26 = i10;
                                                                i25 = i9;
                                                                iZzb2 = i8;
                                                                i24 = 0;
                                                            } else if (iZzm6 == 1) {
                                                                i26 = i10;
                                                                i25 = i9;
                                                                iZzb2 = i8;
                                                                i24 = 1;
                                                            } else if (iZzm6 == 2) {
                                                                i26 = i10;
                                                                i25 = i9;
                                                                iZzb2 = i8;
                                                                i24 = 2;
                                                            } else if (iZzm6 == 3) {
                                                                i24 = 3;
                                                            }
                                                        }
                                                        i12 = i8;
                                                        iZzb2 = i12;
                                                        i26 = i10;
                                                        i25 = i9;
                                                    } else if (iZzg10 == 1634760259) {
                                                        int i70 = i6 - 12;
                                                        byte[] bArr3 = new byte[i70];
                                                        zzenVar3.zzL(iZzc6 + 12);
                                                        zzenVar3.zzH(bArr3, 0, i70);
                                                        zzfyf zzfyfVarZzo3 = zzfyf.zzo(bArr3);
                                                        zzen zzenVar4 = new zzen(bArr3);
                                                        zzi zziVar = new zzi();
                                                        byte[] bArrZzN = zzenVar4.zzN();
                                                        zzem zzemVar = new zzem(bArrZzN, bArrZzN.length);
                                                        int i71 = 8;
                                                        zzemVar.zzl(zzenVar4.zzc() * 8);
                                                        int i72 = 1;
                                                        zzemVar.zzo(1);
                                                        int iZzd = zzemVar.zzd(8);
                                                        int i73 = 0;
                                                        while (i73 < iZzd) {
                                                            zzemVar.zzo(i72);
                                                            int iZzd2 = zzemVar.zzd(i71);
                                                            int i74 = 0;
                                                            while (i74 < iZzd2) {
                                                                zzemVar.zzn(6);
                                                                boolean zZzp = zzemVar.zzp();
                                                                zzemVar.zzm();
                                                                zzemVar.zzo(11);
                                                                zzemVar.zzn(4);
                                                                int iZzd3 = zzemVar.zzd(4) + 8;
                                                                zziVar.zzf(iZzd3);
                                                                zziVar.zza(iZzd3);
                                                                zzemVar.zzo(1);
                                                                if (zZzp) {
                                                                    int iZzd4 = zzemVar.zzd(i71);
                                                                    int iZzd5 = zzemVar.zzd(i71);
                                                                    zzemVar.zzo(1);
                                                                    boolean zZzp2 = zzemVar.zzp();
                                                                    zziVar.zzc(zzk.zza(iZzd4));
                                                                    zziVar.zzb(true != zZzp2 ? 2 : 1);
                                                                    zziVar.zzd(zzk.zzb(iZzd5));
                                                                }
                                                                i74++;
                                                                i71 = 8;
                                                            }
                                                            i73++;
                                                            i72 = 1;
                                                            i71 = 8;
                                                        }
                                                        zzk zzkVarZzg = zziVar.zzg();
                                                        int i75 = zzkVarZzg.zzf;
                                                        int i76 = zzkVarZzg.zzg;
                                                        int i77 = zzkVarZzg.zzb;
                                                        listZzo = zzfyfVarZzo3;
                                                        i26 = i75;
                                                        i7 = i76;
                                                        i25 = zzkVarZzg.zzc;
                                                        iZza3 = i77;
                                                        iZzb2 = zzkVarZzg.zzd;
                                                        strZzc2 = "video/apv";
                                                    } else {
                                                        if (iZzg10 == 1668246642) {
                                                            i12 = i8;
                                                            if (iZza3 == -1) {
                                                                if (i12 == -1) {
                                                                    int iZzg14 = zzenVar3.zzg();
                                                                    if (iZzg14 == 1852009592 || iZzg14 == 1852009571) {
                                                                        int iZzq4 = zzenVar3.zzq();
                                                                        int iZzq5 = zzenVar3.zzq();
                                                                        zzenVar3.zzM(2);
                                                                        if (i6 != 19) {
                                                                            z3 = false;
                                                                        } else if ((zzenVar3.zzm() & 128) != 0) {
                                                                            i6 = 19;
                                                                            z3 = true;
                                                                        } else {
                                                                            i6 = 19;
                                                                            z3 = false;
                                                                        }
                                                                        int iZza4 = zzk.zza(iZzq4);
                                                                        i25 = true != z3 ? 2 : 1;
                                                                        iZza3 = iZza4;
                                                                        iZzb2 = zzk.zzb(iZzq5);
                                                                        i26 = i10;
                                                                    } else {
                                                                        zzea.zzf("BoxParsers", "Unsupported color type: ".concat(zzff.zze(iZzg14)));
                                                                        iZzb2 = -1;
                                                                        iZza3 = -1;
                                                                        i26 = i10;
                                                                        i25 = i9;
                                                                    }
                                                                } else {
                                                                    iZza3 = -1;
                                                                }
                                                            }
                                                        } else {
                                                            i12 = i8;
                                                        }
                                                        iZzb2 = i12;
                                                        i26 = i10;
                                                        i25 = i9;
                                                    }
                                                }
                                                i26 = i10;
                                                i25 = i9;
                                                iZzb2 = i8;
                                            }
                                        }
                                    }
                                    i32 += i6;
                                    zzfsVar2 = zzfsVar;
                                    i27 = i7;
                                    zzaiqVar = zzaiqVar2;
                                    iZzc4 = iZzc4;
                                    iZzg7 = i33;
                                    list2 = listZzo;
                                    str8 = str2;
                                    i5 = i11;
                                }
                                i32 += i6;
                                zzfsVar2 = zzfsVar;
                                i27 = i7;
                                zzaiqVar = zzaiqVar2;
                                iZzc4 = iZzc4;
                                iZzg7 = i33;
                                list2 = listZzo;
                                str8 = str2;
                                i5 = i11;
                            }
                            iZzc4 = iZzc4;
                            int i78 = iZzb2;
                            int i79 = i25;
                            int i80 = i26;
                            iZzg7 = iZzg7;
                            int i81 = i27;
                            List list9 = list2;
                            zzaiq zzaiqVar5 = zzaiqVar;
                            if (strZzc2 == null) {
                                strZzc = str9;
                                iZzc3 = i22;
                                iZzb = i23;
                                zzaiqVar3 = zzaiqVar5;
                            } else {
                                zzx zzxVar = new zzx();
                                iZzb = i23;
                                zzxVar.zzR(iZzb);
                                zzxVar.zzah(strZzc2);
                                zzxVar.zzE(str10);
                                zzxVar.zzam(iZzq2);
                                zzxVar.zzQ(iZzq3);
                                zzxVar.zzK(i30);
                                zzxVar.zzJ(i29);
                                zzxVar.zzad(fZzp);
                                iZzc3 = i22;
                                zzxVar.zzag(iZzc3);
                                zzxVar.zzae(bArrCopyOfRange);
                                zzxVar.zzak(i24);
                                zzxVar.zzT(list9);
                                zzxVar.zzY(i28);
                                zzxVar.zzZ(i31);
                                zzxVar.zzL(zzsVar2);
                                strZzc = str9;
                                zzxVar.zzW(strZzc);
                                zzi zziVar2 = new zzi();
                                zziVar2.zzc(iZza3);
                                zziVar2.zzb(i79);
                                zziVar2.zzd(i78);
                                zziVar2.zze(byteBufferZzp != null ? byteBufferZzp.array() : null);
                                zziVar2.zzf(i80);
                                zziVar2.zza(i81);
                                zzxVar.zzF(zziVar2.zzg());
                                if (zzaijVarZzm != null) {
                                    zzxVar.zzC(zzgbi.zzf(zzaij.zza(zzaijVarZzm)));
                                    zzxVar.zzac(zzgbi.zzf(zzaij.zzb(zzaijVarZzm)));
                                } else if (zzailVar != null) {
                                    zzxVar.zzC(zzgbi.zzf(zzail.zza(zzailVar)));
                                    zzxVar.zzac(zzgbi.zzf(zzail.zzb(zzailVar)));
                                }
                                zzz zzzVarZzan2 = zzxVar.zzan();
                                zzaiqVar3 = zzaiqVar5;
                                zzaiqVar3.zzb = zzzVarZzan2;
                            }
                        } else if (iZzg8 == 1836069985 || iZzg8 == 1701733217 || iZzg8 == 1633889587 || iZzg8 == 1700998451 || iZzg8 == 1633889588 || iZzg8 == 1835823201 || iZzg8 == 1685353315 || iZzg8 == 1685353317 || iZzg8 == 1685353320 || iZzg8 == 1685353324 || iZzg8 == 1685353336 || iZzg8 == 1935764850 || iZzg8 == 1935767394 || iZzg8 == 1819304813 || iZzg8 == 1936684916 || iZzg8 == 1953984371 || iZzg8 == 778924082 || iZzg8 == 778924083 || iZzg8 == 1835557169 || iZzg8 == 1835560241 || iZzg8 == 1634492771 || iZzg8 == 1634492791 || iZzg8 == 1970037111 || iZzg8 == 1332770163 || iZzg8 == 1716281667 || iZzg8 == 1767992678) {
                            int i82 = iZzb;
                            zzaiq zzaiqVar6 = zzaiqVar3;
                            zzainVar = zzainVar;
                            zzfcVar3 = zzfcVar3;
                            j4 = j4;
                            zzq(zzenVar3, iZzg8, iZzc4, iZzg7, i82, strZzc, z2, zzsVar, zzaiqVar6, i20);
                            iZzc4 = iZzc4;
                            iZzg7 = iZzg7;
                            zzaiqVar3 = zzaiqVar6;
                            iZzb = i82;
                        } else if (iZzg8 == 1414810956 || iZzg8 == 1954034535 || iZzg8 == 2004251764 || iZzg8 == 1937010800 || iZzg8 == 1664495672) {
                            zzenVar3.zzL(iZzc4 + 16);
                            if (iZzg8 == 1414810956) {
                                str7 = "application/ttml+xml";
                            } else {
                                if (iZzg8 == 1954034535) {
                                    int i83 = iZzg7 - 16;
                                    byte[] bArr4 = new byte[i83];
                                    zzenVar3.zzH(bArr4, 0, i83);
                                    j3 = Long.MAX_VALUE;
                                    zzfyfVarZzo = zzfyf.zzo(bArr4);
                                    str7 = "application/x-quicktime-tx3g";
                                } else if (iZzg8 == 2004251764) {
                                    str7 = "application/x-mp4-vtt";
                                } else if (iZzg8 == 1937010800) {
                                    str7 = "application/ttml+xml";
                                    j3 = 0;
                                    zzfyfVarZzo = null;
                                } else {
                                    zzaiqVar3.zzd = 1;
                                    str7 = "application/x-mp4-cea-608";
                                    j3 = Long.MAX_VALUE;
                                    zzfyfVarZzo = null;
                                }
                                zzx zzxVar2 = new zzx();
                                zzxVar2.zzR(iZzb);
                                zzxVar2.zzah(str7);
                                zzxVar2.zzW(strZzc);
                                zzxVar2.zzal(j3);
                                zzxVar2.zzT(zzfyfVarZzo);
                                zzaiqVar3.zzb = zzxVar2.zzan();
                            }
                            j3 = Long.MAX_VALUE;
                            zzfyfVarZzo = null;
                            zzx zzxVar3 = new zzx();
                            zzxVar3.zzR(iZzb);
                            zzxVar3.zzah(str7);
                            zzxVar3.zzW(strZzc);
                            zzxVar3.zzal(j3);
                            zzxVar3.zzT(zzfyfVarZzo);
                            zzaiqVar3.zzb = zzxVar3.zzan();
                        } else if (iZzg8 == 1835365492) {
                            zzenVar3.zzL(iZzc4 + 16);
                            zzenVar3.zzy((char) 0);
                            String strZzy = zzenVar3.zzy((char) 0);
                            if (strZzy != null) {
                                zzx zzxVar4 = new zzx();
                                zzxVar4.zzR(iZzb);
                                zzxVar4.zzah(strZzy);
                                zzaiqVar3.zzb = zzxVar4.zzan();
                            }
                        } else if (iZzg8 == 1667329389) {
                            zzx zzxVar5 = new zzx();
                            zzxVar5.zzR(iZzb);
                            zzxVar5.zzah("application/x-camera-motion");
                            zzaiqVar3.zzb = zzxVar5.zzan();
                        }
                        zzenVar3.zzL(iZzc4 + iZzg7);
                        zzsVar = zzsVar;
                        iZzc3 = iZzc3;
                        i20++;
                        zzaiqVar3 = zzaiqVar3;
                        strZzc = strZzc;
                        iZzb = iZzb;
                        zzenVar3 = zzenVar3;
                        i = i;
                        iZzg6 = iZzg6;
                        arrayList3 = arrayList4;
                        zzainVar = zzainVar;
                        zzfcVar3 = zzfcVar3;
                        j4 = j4;
                    }
                    zzaiq zzaiqVar7 = zzaiqVar3;
                    int i84 = i;
                    long j5 = j4;
                    arrayList = arrayList3;
                    zzain zzainVar2 = zzainVar;
                    zzfc zzfcVar4 = zzfcVar3;
                    if (z) {
                        zzfcVar2 = zzfcVar4;
                    } else {
                        zzfcVar2 = zzfcVar4;
                        zzfc zzfcVarZza4 = zzfcVar2.zza(1701082227);
                        if (zzfcVarZza4 != null) {
                            zzfd zzfdVarZzb6 = zzfcVarZza4.zzb(1701606260);
                            if (zzfdVarZzb6 == null) {
                                pairCreate = null;
                            } else {
                                zzen zzenVar5 = zzfdVarZzb6.zza;
                                zzenVar5.zzL(8);
                                int iZza5 = zza(zzenVar5.zzg());
                                int iZzp = zzenVar5.zzp();
                                long[] jArr3 = new long[iZzp];
                                long[] jArr4 = new long[iZzp];
                                for (int i85 = 0; i85 < iZzp; i85++) {
                                    jArr3[i85] = iZza5 == 1 ? zzenVar5.zzw() : zzenVar5.zzu();
                                    jArr4[i85] = iZza5 == 1 ? zzenVar5.zzt() : zzenVar5.zzg();
                                    if (zzenVar5.zzE() != 1) {
                                        throw new IllegalArgumentException("Unsupported media rate.");
                                    }
                                    zzenVar5.zzM(2);
                                }
                                pairCreate = Pair.create(jArr3, jArr4);
                            }
                            if (pairCreate != null) {
                                long[] jArr5 = (long[]) pairCreate.first;
                                jArr2 = (long[]) pairCreate.second;
                                jArr = jArr5;
                            }
                        }
                        zzzVarZzan = zzaiqVar7.zzb;
                        if (zzzVarZzan == null) {
                            if (zzait.zza(zzaitVar) != 0) {
                                zzfbVar = new zzfb(zzait.zza(zzaitVar));
                                zzx zzxVarZzb = zzzVarZzan.zzb();
                                zzavVar = zzzVarZzan.zzl;
                                if (zzavVar != null) {
                                    zzavVar2 = zzavVar.zzc(new zzau[]{zzfbVar});
                                } else {
                                    zzavVar2 = new zzav(-9223372036854775807L, new zzau[]{zzfbVar});
                                }
                                zzxVarZzb.zzaa(zzavVar2);
                                zzzVarZzan = zzxVarZzb.zzan();
                            }
                            zzajnVar = new zzajn(zzait.zzb(zzaitVar), i84, zzain.zzb(zzainVar2), j5, jZzu3, zzain.zza(zzainVar2), zzzVarZzan, zzaiqVar7.zzd, zzaiqVar7.zza, zzaiqVar7.zzc, jArr, jArr2);
                            zzfutVar = zzfutVar;
                        }
                        zzajnVar2 = (zzajn) zzfutVar.apply(zzajnVar);
                        if (zzajnVar2 != null) {
                            zzfc zzfcVarZza5 = zzfcVar2.zza(1835297121);
                            zzfcVarZza5.getClass();
                            zzfc zzfcVarZza6 = zzfcVarZza5.zza(1835626086);
                            zzfcVarZza6.getClass();
                            zzfc zzfcVarZza7 = zzfcVarZza6.zza(1937007212);
                            zzfcVarZza7.getClass();
                            zzajq zzajqVarZze = zze(zzajnVar2, zzfcVarZza7, zzaehVar);
                            arrayList2 = arrayList;
                            arrayList2.add(zzajqVarZze);
                        } else {
                            arrayList2 = arrayList;
                        }
                    }
                    jArr = null;
                    jArr2 = null;
                    zzzVarZzan = zzaiqVar7.zzb;
                    if (zzzVarZzan == null) {
                        if (zzait.zza(zzaitVar) != 0) {
                            zzfbVar = new zzfb(zzait.zza(zzaitVar));
                            zzx zzxVarZzb2 = zzzVarZzan.zzb();
                            zzavVar = zzzVarZzan.zzl;
                            if (zzavVar != null) {
                                zzavVar2 = zzavVar.zzc(new zzau[]{zzfbVar});
                            } else {
                                zzavVar2 = new zzav(-9223372036854775807L, new zzau[]{zzfbVar});
                            }
                            zzxVarZzb2.zzaa(zzavVar2);
                            zzzVarZzan = zzxVarZzb2.zzan();
                        }
                        zzajnVar = new zzajn(zzait.zzb(zzaitVar), i84, zzain.zzb(zzainVar2), j5, jZzu3, zzain.zza(zzainVar2), zzzVarZzan, zzaiqVar7.zzd, zzaiqVar7.zza, zzaiqVar7.zzc, jArr, jArr2);
                        zzfutVar = zzfutVar;
                    }
                    zzajnVar2 = (zzajn) zzfutVar.apply(zzajnVar);
                    if (zzajnVar2 != null) {
                        zzfc zzfcVarZza8 = zzfcVar2.zza(1835297121);
                        zzfcVarZza8.getClass();
                        zzfc zzfcVarZza9 = zzfcVarZza8.zza(1835626086);
                        zzfcVarZza9.getClass();
                        zzfc zzfcVarZza10 = zzfcVarZza9.zza(1937007212);
                        zzfcVarZza10.getClass();
                        zzajq zzajqVarZze2 = zze(zzajnVar2, zzfcVarZza10, zzaehVar);
                        arrayList2 = arrayList;
                        arrayList2.add(zzajqVarZze2);
                    } else {
                        arrayList2 = arrayList;
                    }
                }
                zzajnVar = null;
                zzajnVar2 = (zzajn) zzfutVar.apply(zzajnVar);
                if (zzajnVar2 != null) {
                    zzfc zzfcVarZza11 = zzfcVar2.zza(1835297121);
                    zzfcVarZza11.getClass();
                    zzfc zzfcVarZza12 = zzfcVarZza11.zza(1835626086);
                    zzfcVarZza12.getClass();
                    zzfc zzfcVarZza13 = zzfcVarZza12.zza(1937007212);
                    zzfcVarZza13.getClass();
                    zzajq zzajqVarZze3 = zze(zzajnVar2, zzfcVarZza13, zzaehVar);
                    arrayList2 = arrayList;
                    arrayList2.add(zzajqVarZze3);
                } else {
                    arrayList2 = arrayList;
                }
            }
            i14 = i2 + 1;
            arrayList3 = arrayList2;
        }
    }

    /* JADX WARN: Code duplicated, block: B:133:0x01d4 */
    /* JADX WARN: Code duplicated, block: B:135:0x01dd */
    /* JADX WARN: Code duplicated, block: B:136:0x01df */
    /* JADX WARN: Code duplicated, block: B:139:0x01f0 */
    /* JADX WARN: Code duplicated, block: B:141:0x0206 */
    /* JADX WARN: Code duplicated, block: B:142:0x0219 */
    /* JADX WARN: Code duplicated, block: B:145:0x0237 */
    /* JADX WARN: Code duplicated, block: B:146:0x023d */
    /* JADX WARN: Code duplicated, block: B:147:0x0248 */
    /* JADX WARN: Code duplicated, block: B:149:0x024f */
    /* JADX WARN: Code duplicated, block: B:151:0x025a */
    /* JADX WARN: Code duplicated, block: B:153:0x0262 */
    /* JADX WARN: Code duplicated, block: B:154:0x026a */
    /* JADX WARN: Code duplicated, block: B:159:0x0284 */
    /* JADX WARN: Code duplicated, block: B:161:0x0289 */
    /* JADX WARN: Code duplicated, block: B:182:0x02d1 */
    /* JADX WARN: Code duplicated, block: B:183:0x02d6 */
    /* JADX WARN: Code duplicated, block: B:185:0x02db */
    /* JADX WARN: Code duplicated, block: B:186:0x02eb */
    /* JADX WARN: Code duplicated, block: B:188:0x02f0 */
    /* JADX WARN: Code duplicated, block: B:189:0x0301 */
    /* JADX WARN: Code duplicated, block: B:191:0x0306 */
    /* JADX WARN: Code duplicated, block: B:192:0x0317 */
    /* JADX WARN: Code duplicated, block: B:194:0x031c */
    /* JADX WARN: Code duplicated, block: B:195:0x031e */
    /* JADX WARN: Code duplicated, block: B:198:0x033c */
    /* JADX WARN: Code duplicated, block: B:216:0x0409 */
    /* JADX WARN: Code duplicated, block: B:217:0x0430 */
    /* JADX WARN: Code duplicated, block: B:219:0x043c */
    /* JADX WARN: Code duplicated, block: B:221:0x044a */
    /* JADX WARN: Code duplicated, block: B:223:0x0452 */
    /* JADX WARN: Code duplicated, block: B:236:0x04ab */
    /* JADX WARN: Code duplicated, block: B:238:0x04b4 */
    /* JADX WARN: Code duplicated, block: B:239:0x04bf */
    /* JADX WARN: Code duplicated, block: B:241:0x04c6 */
    /* JADX WARN: Code duplicated, block: B:255:0x0325 */
    /* JADX WARN: Code duplicated, block: B:30:0x0080 */
    /* JADX WARN: Code duplicated, block: B:85:0x0145 */
    private static void zzq(zzen zzenVar, int i, int i2, int i3, int i4, @Nullable String str, boolean z, @Nullable zzs zzsVar, zzaiq zzaiqVar, int i5) throws zzaz {
        int iZzq;
        int iZzq2;
        int iZzn;
        int iZzg;
        int i6;
        String strZzc;
        int i7;
        String str2;
        List listZzo;
        zzail zzailVarZzn;
        zzaij zzaijVarZzm;
        int iZzg2;
        boolean z2;
        int iZzg3;
        String str3;
        int iZzc;
        int i8;
        byte[] bArrZzd;
        zzen zzenVar2;
        int i9;
        int i10;
        int i11;
        String str4;
        boolean z3;
        int iZzm;
        byte[] bArr;
        int iZzm2;
        int i12;
        byte[] bArr2;
        zzen zzenVar3 = zzenVar;
        int i13 = i;
        int i14 = i2;
        int i15 = i3;
        zzs zzsVarZzb = zzsVar;
        zzenVar3.zzL(i14 + 16);
        if (z) {
            iZzq = zzenVar.zzq();
            zzenVar3.zzM(6);
        } else {
            zzenVar3.zzM(8);
            iZzq = 0;
        }
        if (iZzq == 0 || iZzq == 1) {
            iZzq2 = zzenVar.zzq();
            zzenVar3.zzM(6);
            iZzn = zzenVar.zzn();
            zzenVar3.zzL(zzenVar.zzc() - 4);
            iZzg = zzenVar.zzg();
            if (iZzq == 1) {
                zzenVar3.zzM(16);
            }
            i6 = -1;
        } else {
            if (iZzq != 2) {
                return;
            }
            zzenVar3.zzM(16);
            iZzn = (int) Math.round(Double.longBitsToDouble(zzenVar.zzt()));
            int iZzp = zzenVar.zzp();
            zzenVar3.zzM(4);
            int iZzp2 = zzenVar.zzp();
            int iZzp3 = zzenVar.zzp();
            int i16 = iZzp3 & 1;
            int i17 = iZzp3 & 2;
            if (i16 == 0) {
                if (iZzp2 == 8) {
                    i6 = 3;
                } else if (iZzp2 == 16) {
                    i6 = i17 != 0 ? 268435456 : 2;
                } else if (iZzp2 == 24) {
                    i6 = i17 != 0 ? 1342177280 : 21;
                } else if (iZzp2 == 32) {
                    i6 = i17 != 0 ? 1610612736 : 22;
                } else {
                    i6 = -1;
                }
            } else if (iZzp2 == 32) {
                i6 = 4;
            } else {
                i6 = -1;
            }
            zzenVar3.zzM(8);
            iZzq2 = iZzp;
            iZzg = 0;
        }
        if (i13 == 1767992678) {
            iZzn = -1;
            iZzq2 = -1;
        } else {
            if (i13 == 1935764850) {
                iZzn = 8000;
            } else if (i13 == 1935767394) {
                iZzn = 16000;
                i13 = 1935767394;
            }
            iZzq2 = 1;
        }
        int iZzc2 = zzenVar.zzc();
        int iIntValue = 1701733217;
        if (i13 == 1701733217) {
            Pair pairZzj = zzj(zzenVar3, i14, i15);
            if (pairZzj != null) {
                iIntValue = ((Integer) pairZzj.first).intValue();
                zzsVarZzb = zzsVarZzb == null ? null : zzsVarZzb.zzb(((zzajo) pairZzj.second).zzb);
                zzaiqVar.zza[i5] = (zzajo) pairZzj.second;
            }
            i13 = iIntValue;
            zzenVar3.zzL(iZzc2);
        }
        String str5 = "audio/mhm1";
        if (i13 == 1633889587) {
            strZzc = "audio/ac3";
        } else if (i13 == 1700998451) {
            strZzc = "audio/eac3";
        } else if (i13 == 1633889588) {
            strZzc = "audio/ac4";
        } else if (i13 == 1685353315) {
            strZzc = "audio/vnd.dts";
        } else if (i13 == 1685353320 || i13 == 1685353324) {
            strZzc = "audio/vnd.dts.hd";
        } else if (i13 == 1685353317) {
            strZzc = "audio/vnd.dts.hd;profile=lbr";
        } else if (i13 == 1685353336) {
            strZzc = "audio/vnd.dts.uhd;profile=p2";
        } else if (i13 == 1935764850) {
            strZzc = "audio/3gpp";
        } else {
            if (i13 != 1935767394) {
                if (i13 == 1936684916) {
                    strZzc = "audio/raw";
                    i7 = 2;
                } else if (i13 == 1953984371) {
                    strZzc = "audio/raw";
                    i7 = 268435456;
                } else if (i13 == 1819304813) {
                    if (i6 == -1) {
                        strZzc = "audio/raw";
                        i7 = 2;
                    } else {
                        i7 = i6;
                        strZzc = "audio/raw";
                    }
                } else if (i13 == 778924082 || i13 == 778924083) {
                    strZzc = "audio/mpeg";
                } else if (i13 == 1835557169) {
                    strZzc = "audio/mha1";
                } else if (i13 == 1835560241) {
                    i7 = i6;
                    strZzc = "audio/mhm1";
                } else if (i13 == 1634492771) {
                    strZzc = "audio/alac";
                } else if (i13 == 1634492791) {
                    strZzc = "audio/g711-alaw";
                } else if (i13 == 1970037111) {
                    strZzc = "audio/g711-mlaw";
                } else if (i13 == 1332770163) {
                    strZzc = "audio/opus";
                } else if (i13 == 1716281667) {
                    strZzc = "audio/flac";
                } else if (i13 == 1835823201) {
                    strZzc = "audio/true-hd";
                } else if (i13 == 1767992678) {
                    strZzc = "audio/iamf";
                } else {
                    i7 = i6;
                    strZzc = null;
                }
                int i18 = i7;
                str2 = null;
                listZzo = null;
                zzailVarZzn = null;
                zzaijVarZzm = null;
                while (iZzc2 - i14 < i15) {
                    zzenVar3.zzL(iZzc2);
                    iZzg2 = zzenVar.zzg();
                    if (iZzg2 > 0) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    String str6 = "childAtomSize must be positive";
                    zzadx.zzb(z2, "childAtomSize must be positive");
                    iZzg3 = zzenVar.zzg();
                    str3 = str2;
                    if (iZzg3 == 1835557187) {
                        zzenVar3.zzL(iZzc2 + 8);
                        zzenVar3.zzM(1);
                        iZzm2 = zzenVar.zzm();
                        zzenVar3.zzM(1);
                        if (Objects.equals(strZzc, str5)) {
                            i12 = 0;
                            str2 = String.format("mhm1.%02X", Integer.valueOf(iZzm2));
                        } else {
                            i12 = 0;
                            str2 = String.format("mha1.%02X", Integer.valueOf(iZzm2));
                        }
                        int iZzq3 = zzenVar.zzq();
                        bArr2 = new byte[iZzq3];
                        zzenVar3.zzH(bArr2, i12, iZzq3);
                        if (listZzo == null) {
                            listZzo = zzfyf.zzo(bArr2);
                        } else {
                            listZzo = zzfyf.zzp(bArr2, (byte[]) listZzo.get(i12));
                        }
                    } else {
                        str5 = str5;
                        if (iZzg3 == 1835557200) {
                            zzenVar3.zzL(iZzc2 + 8);
                            iZzm = zzenVar.zzm();
                            if (iZzm > 0) {
                                bArr = new byte[iZzm];
                                zzenVar3.zzH(bArr, 0, iZzm);
                                if (listZzo == null) {
                                    listZzo = zzfyf.zzo(bArr);
                                    str2 = str3;
                                } else {
                                    listZzo = zzfyf.zzp((byte[]) listZzo.get(0), bArr);
                                    str2 = str3;
                                }
                            }
                            str2 = str3;
                        } else {
                            if (iZzg3 == 1702061171) {
                                iZzc = iZzc2;
                                i8 = -1;
                            } else if (z || iZzg3 != 2002876005) {
                                if (iZzg3 == 1651798644) {
                                    zzaijVarZzm = zzm(zzenVar3, iZzc2);
                                } else {
                                    if (iZzg3 == 1684103987) {
                                        zzenVar3.zzL(iZzc2 + 8);
                                        zzaiqVar.zzb = zzact.zzc(zzenVar3, Integer.toString(i4), str, zzsVarZzb);
                                    } else if (iZzg3 == 1684366131) {
                                        zzenVar3.zzL(iZzc2 + 8);
                                        zzaiqVar.zzb = zzact.zzd(zzenVar3, Integer.toString(i4), str, zzsVarZzb);
                                    } else if (iZzg3 == 1684103988) {
                                        zzenVar3.zzL(iZzc2 + 8);
                                        zzaiqVar.zzb = zzacx.zza(zzenVar3, Integer.toString(i4), str, zzsVarZzb);
                                    } else if (iZzg3 != 1684892784) {
                                        if (iZzg3 != 1684305011 || iZzg3 == 1969517683) {
                                            zzx zzxVar = new zzx();
                                            zzxVar.zzR(i4);
                                            zzxVar.zzah(strZzc);
                                            zzxVar.zzD(iZzq2);
                                            zzxVar.zzai(iZzn);
                                            zzxVar.zzL(zzsVarZzb);
                                            zzxVar.zzW(str);
                                            zzaiqVar.zzb = zzxVar.zzan();
                                        } else if (iZzg3 == 1682927731) {
                                            int i19 = iZzg2 - 8;
                                            byte[] bArr3 = zzb;
                                            int length = bArr3.length;
                                            byte[] bArrCopyOf = Arrays.copyOf(bArr3, length + i19);
                                            zzenVar3.zzL(iZzc2 + 8);
                                            zzenVar3.zzH(bArrCopyOf, length, i19);
                                            listZzo = zzaeo.zze(bArrCopyOf);
                                        } else {
                                            if (iZzg3 == 1684425825) {
                                                int i20 = iZzg2 - 12;
                                                byte[] bArr4 = new byte[i20 + 4];
                                                bArr4[0] = 102;
                                                bArr4[1] = 76;
                                                bArr4[2] = 97;
                                                bArr4[3] = 67;
                                                zzenVar3.zzL(iZzc2 + 12);
                                                zzenVar3.zzH(bArr4, 4, i20);
                                                listZzo = zzfyf.zzo(bArr4);
                                            } else if (iZzg3 == 1634492771) {
                                                int i21 = iZzg2 - 12;
                                                byte[] bArr5 = new byte[i21];
                                                zzenVar3.zzL(iZzc2 + 12);
                                                zzenVar3.zzH(bArr5, 0, i21);
                                                int i22 = zzdk.zza;
                                                zzen zzenVar4 = new zzen(bArr5);
                                                zzenVar4.zzL(9);
                                                int iZzm3 = zzenVar4.zzm();
                                                zzenVar4.zzL(20);
                                                Pair pairCreate = Pair.create(Integer.valueOf(zzenVar4.zzp()), Integer.valueOf(iZzm3));
                                                iZzn = ((Integer) pairCreate.first).intValue();
                                                int iIntValue2 = ((Integer) pairCreate.second).intValue();
                                                listZzo = zzfyf.zzo(bArr5);
                                                iZzq2 = iIntValue2;
                                            } else if (iZzg3 == 1767990114) {
                                                zzenVar3.zzL(iZzc2 + 9);
                                                int iZzb = zzgbi.zzb(zzenVar.zzv());
                                                byte[] bArr6 = new byte[iZzb];
                                                zzenVar3.zzH(bArr6, 0, iZzb);
                                                listZzo = zzfyf.zzo(bArr6);
                                            }
                                            str2 = str3;
                                        }
                                        str2 = str3;
                                    } else {
                                        if (iZzg > 0) {
                                            throw zzaz.zza("Invalid sample rate for Dolby TrueHD MLP stream: " + iZzg, null);
                                        }
                                        iZzn = iZzg;
                                        str2 = str3;
                                        iZzq2 = 2;
                                    }
                                    str2 = str3;
                                }
                                str2 = str3;
                            } else {
                                iZzc = zzenVar.zzc();
                                if (iZzc >= iZzc2) {
                                    str4 = null;
                                    z3 = true;
                                } else {
                                    str4 = null;
                                    z3 = false;
                                }
                                zzadx.zzb(z3, str4);
                                while (true) {
                                    if (iZzc - iZzc2 >= iZzg2) {
                                        iZzc = -1;
                                        break;
                                    }
                                    zzenVar3.zzL(iZzc);
                                    int iZzg4 = zzenVar.zzg();
                                    zzadx.zzb(iZzg4 > 0, str6);
                                    String str7 = str6;
                                    if (zzenVar.zzg() == 1702061171) {
                                        break;
                                    }
                                    iZzc += iZzg4;
                                    str6 = str7;
                                }
                                i8 = -1;
                            }
                            if (iZzc != i8) {
                                zzailVarZzn = zzn(zzenVar3, iZzc);
                                strZzc = zzail.zzc(zzailVarZzn);
                                bArrZzd = zzail.zzd(zzailVarZzn);
                                if (bArrZzd != null) {
                                    if ("audio/vorbis".equals(strZzc)) {
                                        zzenVar2 = new zzen(bArrZzd);
                                        i9 = 1;
                                        zzenVar2.zzM(1);
                                        i10 = 0;
                                        while (zzenVar2.zza() > 0 && zzenVar2.zzf() == 255) {
                                            zzenVar2.zzM(i9);
                                            i10 += 255;
                                            i9 = 1;
                                        }
                                        int iZzm4 = i10 + zzenVar2.zzm();
                                        i11 = 0;
                                        while (zzenVar2.zza() > 0 && zzenVar2.zzf() == 255) {
                                            zzenVar2.zzM(1);
                                            i11 += 255;
                                        }
                                        int iZzm5 = i11 + zzenVar2.zzm();
                                        byte[] bArr7 = new byte[iZzm4];
                                        int iZzc3 = zzenVar2.zzc();
                                        System.arraycopy(bArrZzd, iZzc3, bArr7, 0, iZzm4);
                                        int i23 = iZzc3 + iZzm4 + iZzm5;
                                        int length2 = bArrZzd.length - i23;
                                        byte[] bArr8 = new byte[length2];
                                        System.arraycopy(bArrZzd, i23, bArr8, 0, length2);
                                        listZzo = zzfyf.zzp(bArr7, bArr8);
                                    } else {
                                        if ("audio/mp4a-latm".equals(strZzc)) {
                                            zzaco zzacoVarZza = zzacq.zza(bArrZzd);
                                            iZzn = zzacoVarZza.zza;
                                            iZzq2 = zzacoVarZza.zzb;
                                            str2 = zzacoVarZza.zzc;
                                        } else {
                                            str2 = str3;
                                        }
                                        listZzo = zzfyf.zzo(bArrZzd);
                                    }
                                }
                                str2 = str3;
                            } else {
                                str2 = str3;
                            }
                        }
                    }
                    iZzc2 += iZzg2;
                    zzenVar3 = zzenVar;
                    i14 = i2;
                    i15 = i3;
                    str5 = str5;
                }
                String str8 = str2;
                if (zzaiqVar.zzb == null || strZzc == null) {
                }
                zzx zzxVar2 = new zzx();
                zzxVar2.zzR(i4);
                zzxVar2.zzah(strZzc);
                zzxVar2.zzE(str8);
                zzxVar2.zzD(iZzq2);
                zzxVar2.zzai(iZzn);
                zzxVar2.zzab(i18);
                zzxVar2.zzT(listZzo);
                zzxVar2.zzL(zzsVarZzb);
                zzxVar2.zzW(str);
                if (zzailVarZzn != null) {
                    zzxVar2.zzC(zzgbi.zzf(zzail.zza(zzailVarZzn)));
                    zzxVar2.zzac(zzgbi.zzf(zzail.zzb(zzailVarZzn)));
                } else if (zzaijVarZzm != null) {
                    zzxVar2.zzC(zzgbi.zzf(zzaij.zza(zzaijVarZzm)));
                    zzxVar2.zzac(zzgbi.zzf(zzaij.zzb(zzaijVarZzm)));
                }
                zzaiqVar.zzb = zzxVar2.zzan();
                return;
            }
            strZzc = "audio/amr-wb";
        }
        i7 = i6;
        int i110 = i7;
        str2 = null;
        listZzo = null;
        zzailVarZzn = null;
        zzaijVarZzm = null;
        while (iZzc2 - i14 < i15) {
            zzenVar3.zzL(iZzc2);
            iZzg2 = zzenVar.zzg();
            if (iZzg2 > 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            String str9 = "childAtomSize must be positive";
            zzadx.zzb(z2, "childAtomSize must be positive");
            iZzg3 = zzenVar.zzg();
            str3 = str2;
            if (iZzg3 == 1835557187) {
                zzenVar3.zzL(iZzc2 + 8);
                zzenVar3.zzM(1);
                iZzm2 = zzenVar.zzm();
                zzenVar3.zzM(1);
                if (Objects.equals(strZzc, str5)) {
                    i12 = 0;
                    str2 = String.format("mhm1.%02X", Integer.valueOf(iZzm2));
                } else {
                    i12 = 0;
                    str2 = String.format("mha1.%02X", Integer.valueOf(iZzm2));
                }
                int iZzq4 = zzenVar.zzq();
                bArr2 = new byte[iZzq4];
                zzenVar3.zzH(bArr2, i12, iZzq4);
                if (listZzo == null) {
                    listZzo = zzfyf.zzo(bArr2);
                } else {
                    listZzo = zzfyf.zzp(bArr2, (byte[]) listZzo.get(i12));
                }
            } else {
                str5 = str5;
                if (iZzg3 == 1835557200) {
                    zzenVar3.zzL(iZzc2 + 8);
                    iZzm = zzenVar.zzm();
                    if (iZzm > 0) {
                        bArr = new byte[iZzm];
                        zzenVar3.zzH(bArr, 0, iZzm);
                        if (listZzo == null) {
                            listZzo = zzfyf.zzo(bArr);
                            str2 = str3;
                        } else {
                            listZzo = zzfyf.zzp((byte[]) listZzo.get(0), bArr);
                            str2 = str3;
                        }
                    }
                    str2 = str3;
                } else {
                    if (iZzg3 == 1702061171) {
                        if (z) {
                        }
                        if (iZzg3 == 1651798644) {
                            zzaijVarZzm = zzm(zzenVar3, iZzc2);
                        } else {
                            if (iZzg3 == 1684103987) {
                                zzenVar3.zzL(iZzc2 + 8);
                                zzaiqVar.zzb = zzact.zzc(zzenVar3, Integer.toString(i4), str, zzsVarZzb);
                            } else if (iZzg3 == 1684366131) {
                                zzenVar3.zzL(iZzc2 + 8);
                                zzaiqVar.zzb = zzact.zzd(zzenVar3, Integer.toString(i4), str, zzsVarZzb);
                            } else if (iZzg3 == 1684103988) {
                                zzenVar3.zzL(iZzc2 + 8);
                                zzaiqVar.zzb = zzacx.zza(zzenVar3, Integer.toString(i4), str, zzsVarZzb);
                            } else if (iZzg3 != 1684892784) {
                                if (iZzg > 0) {
                                    throw zzaz.zza("Invalid sample rate for Dolby TrueHD MLP stream: " + iZzg, null);
                                }
                                iZzn = iZzg;
                                str2 = str3;
                                iZzq2 = 2;
                            } else if (iZzg3 != 1684305011) {
                                zzx zzxVar3 = new zzx();
                                zzxVar3.zzR(i4);
                                zzxVar3.zzah(strZzc);
                                zzxVar3.zzD(iZzq2);
                                zzxVar3.zzai(iZzn);
                                zzxVar3.zzL(zzsVarZzb);
                                zzxVar3.zzW(str);
                                zzaiqVar.zzb = zzxVar3.zzan();
                                str2 = str3;
                            } else {
                                zzx zzxVar4 = new zzx();
                                zzxVar4.zzR(i4);
                                zzxVar4.zzah(strZzc);
                                zzxVar4.zzD(iZzq2);
                                zzxVar4.zzai(iZzn);
                                zzxVar4.zzL(zzsVarZzb);
                                zzxVar4.zzW(str);
                                zzaiqVar.zzb = zzxVar4.zzan();
                                str2 = str3;
                            }
                            str2 = str3;
                        }
                        str2 = str3;
                    } else {
                        iZzc = iZzc2;
                        i8 = -1;
                    }
                    if (iZzc != i8) {
                        zzailVarZzn = zzn(zzenVar3, iZzc);
                        strZzc = zzail.zzc(zzailVarZzn);
                        bArrZzd = zzail.zzd(zzailVarZzn);
                        if (bArrZzd != null) {
                            if ("audio/vorbis".equals(strZzc)) {
                                zzenVar2 = new zzen(bArrZzd);
                                i9 = 1;
                                zzenVar2.zzM(1);
                                i10 = 0;
                                while (zzenVar2.zza() > 0) {
                                    zzenVar2.zzM(i9);
                                    i10 += 255;
                                    i9 = 1;
                                }
                                int iZzm6 = i10 + zzenVar2.zzm();
                                i11 = 0;
                                while (zzenVar2.zza() > 0) {
                                    zzenVar2.zzM(1);
                                    i11 += 255;
                                }
                                int iZzm7 = i11 + zzenVar2.zzm();
                                byte[] bArr9 = new byte[iZzm6];
                                int iZzc4 = zzenVar2.zzc();
                                System.arraycopy(bArrZzd, iZzc4, bArr9, 0, iZzm6);
                                int i24 = iZzc4 + iZzm6 + iZzm7;
                                int length3 = bArrZzd.length - i24;
                                byte[] bArr10 = new byte[length3];
                                System.arraycopy(bArrZzd, i24, bArr10, 0, length3);
                                listZzo = zzfyf.zzp(bArr9, bArr10);
                            } else {
                                if ("audio/mp4a-latm".equals(strZzc)) {
                                    zzaco zzacoVarZza2 = zzacq.zza(bArrZzd);
                                    iZzn = zzacoVarZza2.zza;
                                    iZzq2 = zzacoVarZza2.zzb;
                                    str2 = zzacoVarZza2.zzc;
                                } else {
                                    str2 = str3;
                                }
                                listZzo = zzfyf.zzo(bArrZzd);
                            }
                        }
                        str2 = str3;
                    } else {
                        str2 = str3;
                    }
                }
            }
            iZzc2 += iZzg2;
            zzenVar3 = zzenVar;
            i14 = i2;
            i15 = i3;
            str5 = str5;
        }
        String str10 = str2;
        if (zzaiqVar.zzb == null) {
        }
    }

    static {
        String str = zzex.zza;
        zzb = "OpusHead".getBytes(StandardCharsets.UTF_8);
    }

    /* JADX WARN: Code duplicated, block: B:51:0x00da */
    public static zzav zzc(zzfd zzfdVar) {
        int iZzn;
        zzen zzenVar = zzfdVar.zza;
        zzenVar.zzL(8);
        zzav zzavVar = new zzav(-9223372036854775807L, new zzau[0]);
        while (zzenVar.zza() >= 8) {
            int iZzc = zzenVar.zzc();
            int iZzg = zzenVar.zzg() + iZzc;
            int iZzg2 = zzenVar.zzg();
            zzav zzavVar2 = null;
            if (iZzg2 == 1835365473) {
                zzenVar.zzL(iZzc);
                zzenVar.zzM(8);
                zzg(zzenVar);
                while (zzenVar.zzc() < iZzg) {
                    int iZzc2 = zzenVar.zzc();
                    int iZzg3 = zzenVar.zzg() + iZzc2;
                    if (zzenVar.zzg() == 1768715124) {
                        zzenVar.zzL(iZzc2);
                        zzenVar.zzM(8);
                        ArrayList arrayList = new ArrayList();
                        while (zzenVar.zzc() < iZzg3) {
                            zzau zzauVarZza = zzajd.zza(zzenVar);
                            if (zzauVarZza != null) {
                                arrayList.add(zzauVarZza);
                            }
                        }
                        if (!arrayList.isEmpty()) {
                            zzavVar2 = new zzav(arrayList);
                            break;
                        }
                        break;
                    }
                    zzenVar.zzL(iZzg3);
                }
                zzavVar = zzavVar.zzd(zzavVar2);
            } else if (iZzg2 == 1936553057) {
                zzenVar.zzL(iZzc);
                zzenVar.zzM(12);
                while (zzenVar.zzc() < iZzg) {
                    int iZzc3 = zzenVar.zzc();
                    int iZzg4 = zzenVar.zzg();
                    if (zzenVar.zzg() == 1935766900) {
                        if (iZzg4 < 16) {
                            break;
                        }
                        zzenVar.zzM(4);
                        int i = -1;
                        int i2 = 0;
                        for (int i3 = 0; i3 < 2; i3++) {
                            int iZzm = zzenVar.zzm();
                            int iZzm2 = zzenVar.zzm();
                            if (iZzm == 0) {
                                i = iZzm2;
                            } else if (iZzm == 1) {
                                i2 = iZzm2;
                            }
                        }
                        if (i == 12) {
                            iZzn = 240;
                        } else if (i == 13) {
                            iZzn = 120;
                        } else if (i == 21 && zzenVar.zza() >= 8 && zzenVar.zzc() + 8 <= iZzg) {
                            int iZzg5 = zzenVar.zzg();
                            int iZzg6 = zzenVar.zzg();
                            if (iZzg5 < 12 || iZzg6 != 1936877170) {
                                iZzn = -2147483647;
                            } else {
                                iZzn = zzenVar.zzn();
                            }
                        } else {
                            iZzn = -2147483647;
                        }
                        if (iZzn == -2147483647) {
                            break;
                        }
                        zzavVar2 = new zzav(-9223372036854775807L, new zzau[]{new zzahn(iZzn, i2)});
                        break;
                    }
                    zzenVar.zzL(iZzc3 + iZzg4);
                }
                zzavVar = zzavVar.zzd(zzavVar2);
            } else if (iZzg2 == -1451722374) {
                zzavVar = zzavVar.zzd(zzl(zzenVar));
            }
            zzenVar.zzL(iZzg);
        }
        return zzavVar;
    }

    public static zzfh zzd(zzen zzenVar) {
        long jZzt;
        long jZzt2;
        zzenVar.zzL(8);
        if (zza(zzenVar.zzg()) == 0) {
            jZzt = zzenVar.zzu();
            jZzt2 = zzenVar.zzu();
        } else {
            jZzt = zzenVar.zzt();
            jZzt2 = zzenVar.zzt();
        }
        return new zzfh(jZzt, jZzt2, zzenVar.zzu());
    }

    /* JADX WARN: Code duplicated, block: B:101:0x0287 */
    /* JADX WARN: Code duplicated, block: B:102:0x0289 */
    /* JADX WARN: Code duplicated, block: B:103:0x0296 */
    /* JADX WARN: Code duplicated, block: B:108:0x02bb */
    /* JADX WARN: Code duplicated, block: B:109:0x02bd */
    /* JADX WARN: Code duplicated, block: B:112:0x02c5 */
    /* JADX WARN: Code duplicated, block: B:113:0x02cb */
    /* JADX WARN: Code duplicated, block: B:115:0x02ce */
    /* JADX WARN: Code duplicated, block: B:116:0x02d0 */
    /* JADX WARN: Code duplicated, block: B:117:0x02d2 */
    /* JADX WARN: Code duplicated, block: B:118:0x02d4 */
    /* JADX WARN: Code duplicated, block: B:119:0x02d6 */
    /* JADX WARN: Code duplicated, block: B:120:0x02d8 */
    /* JADX WARN: Code duplicated, block: B:121:0x02e4 */
    /* JADX WARN: Code duplicated, block: B:122:0x02ee */
    /* JADX WARN: Code duplicated, block: B:123:0x02fa */
    /* JADX WARN: Code duplicated, block: B:124:0x0307 */
    /* JADX WARN: Code duplicated, block: B:125:0x0315 */
    /* JADX WARN: Code duplicated, block: B:126:0x0324 */
    /* JADX WARN: Code duplicated, block: B:129:0x0371 */
    /* JADX WARN: Code duplicated, block: B:130:0x0374 */
    /* JADX WARN: Code duplicated, block: B:140:0x03bd */
    /* JADX WARN: Code duplicated, block: B:286:0x02af */
    /* JADX WARN: Code duplicated, block: B:287:0x0215 */
    /* JADX WARN: Code duplicated, block: B:289:0x0298 */
    /* JADX WARN: Code duplicated, block: B:291:0x020b */
    /* JADX WARN: Code duplicated, block: B:292:0x0203 */
    /* JADX WARN: Code duplicated, block: B:294:0x0249 */
    /* JADX WARN: Code duplicated, block: B:295:0x02cb */
    /* JADX WARN: Code duplicated, block: B:296:0x02c3 */
    /* JADX WARN: Code duplicated, block: B:65:0x01bb */
    /* JADX WARN: Code duplicated, block: B:69:0x01e0 */
    /* JADX WARN: Code duplicated, block: B:71:0x01e8 */
    /* JADX WARN: Code duplicated, block: B:73:0x01ee */
    /* JADX WARN: Code duplicated, block: B:78:0x0235 */
    /* JADX WARN: Code duplicated, block: B:81:0x023a */
    /* JADX WARN: Code duplicated, block: B:82:0x023c */
    /* JADX WARN: Code duplicated, block: B:83:0x023e */
    /* JADX WARN: Code duplicated, block: B:89:0x0260 */
    /* JADX WARN: Code duplicated, block: B:92:0x0268 */
    /* JADX WARN: Code duplicated, block: B:93:0x026a */
    /* JADX WARN: Code duplicated, block: B:96:0x026f */
    /* JADX WARN: Code duplicated, block: B:98:0x0276 */
    public static zzajq zze(zzajn zzajnVar, zzfc zzfcVar, zzaeh zzaehVar) throws zzaz {
        zzaio zzaisVar;
        boolean z;
        int iZzp;
        int iZzp2;
        zzen zzenVar;
        int i;
        long[] jArr;
        int[] iArr;
        long[] jArr2;
        int[] iArr2;
        zzajn zzajnVar2;
        int iZzp3;
        int i2;
        int i3;
        int i4;
        int iZzp4;
        long j;
        long j2;
        long j3;
        int i5;
        int i6;
        int i7;
        int iZzg;
        long[] jArrCopyOf;
        int[] iArrCopyOf;
        int[] iArrCopyOf2;
        int i8;
        long[] jArrCopyOf2;
        long j4;
        boolean z2;
        boolean z3;
        int i9;
        int i10;
        int i11;
        int i12;
        int i13;
        int[] iArr3;
        int i14;
        int[] iArr4;
        long[] jArr3;
        long[] jArr4;
        long j5;
        String str;
        long j6;
        int i15;
        boolean zZza;
        int i16;
        int iZzc;
        int i17;
        zzajn zzajnVarZza;
        int[] iArr5;
        int i18;
        int i19;
        int[] iArr6;
        int[] iArr7;
        int i20;
        int[] iArr8;
        int[] iArr9;
        int i21;
        boolean z4;
        int i22;
        int i23;
        int length;
        long j7;
        zzajn zzajnVarZza2 = zzajnVar;
        zzfd zzfdVarZzb = zzfcVar.zzb(1937011578);
        if (zzfdVarZzb != null) {
            zzaisVar = new zzair(zzfdVarZzb, zzajnVarZza2.zzg);
        } else {
            zzfd zzfdVarZzb2 = zzfcVar.zzb(1937013298);
            if (zzfdVarZzb2 == null) {
                throw zzaz.zza("Track has no sample table size information", null);
            }
            zzaisVar = new zzais(zzfdVarZzb2);
        }
        int iZzb = zzaisVar.zzb();
        if (iZzb == 0) {
            return new zzajq(zzajnVar, new long[0], new int[0], 0, new long[0], new int[0], 0L);
        }
        if (zzajnVarZza2.zzb == 2) {
            long j8 = zzajnVarZza2.zzf;
            if (j8 > 0) {
                zzx zzxVarZzb = zzajnVarZza2.zzg.zzb();
                zzxVarZzb.zzO(iZzb / (j8 / 1000000.0f));
                zzajnVarZza2 = zzajnVarZza2.zza(zzxVarZzb.zzan());
            }
        }
        zzfd zzfdVarZzb3 = zzfcVar.zzb(1937007471);
        if (zzfdVarZzb3 == null) {
            zzfdVarZzb3 = zzfcVar.zzb(1668232756);
            zzfdVarZzb3.getClass();
            z = true;
        } else {
            z = false;
        }
        zzfd zzfdVarZzb4 = zzfcVar.zzb(1937011555);
        zzfdVarZzb4.getClass();
        zzen zzenVar2 = zzfdVarZzb4.zza;
        zzfd zzfdVarZzb5 = zzfcVar.zzb(1937011827);
        zzfdVarZzb5.getClass();
        zzen zzenVar3 = zzfdVarZzb5.zza;
        zzfd zzfdVarZzb6 = zzfcVar.zzb(1937011571);
        zzen zzenVar4 = zzfdVarZzb6 != null ? zzfdVarZzb6.zza : null;
        zzfd zzfdVarZzb7 = zzfcVar.zzb(1668576371);
        zzen zzenVar5 = zzfdVarZzb7 != null ? zzfdVarZzb7.zza : null;
        zzaik zzaikVar = new zzaik(zzenVar2, zzfdVarZzb3.zza, z);
        zzenVar3.zzL(12);
        int iZzp5 = zzenVar3.zzp() - 1;
        int iZzp6 = zzenVar3.zzp();
        int iZzp7 = zzenVar3.zzp();
        if (zzenVar5 != null) {
            zzenVar5.zzL(12);
            iZzp = zzenVar5.zzp();
        } else {
            iZzp = 0;
        }
        if (zzenVar4 != null) {
            zzenVar4.zzL(12);
            int iZzp8 = zzenVar4.zzp();
            if (iZzp8 > 0) {
                iZzp2 = zzenVar4.zzp() - 1;
                zzen zzenVar6 = zzenVar4;
                i = iZzp8;
                zzenVar = zzenVar6;
            } else {
                i = iZzp8;
                iZzp2 = -1;
                zzenVar = null;
            }
        } else {
            iZzp2 = -1;
            zzenVar = zzenVar4;
            i = 0;
        }
        int iZza = zzaisVar.zza();
        zzz zzzVar = zzajnVarZza2.zzg;
        if (iZza != -1) {
            String str2 = zzzVar.zzo;
            if (("audio/raw".equals(str2) || "audio/g711-mlaw".equals(str2) || "audio/g711-alaw".equals(str2)) && iZzp5 == 0) {
                if (iZzp == 0 && i == 0) {
                    int i24 = zzaikVar.zza;
                    long[] jArr5 = new long[i24];
                    int[] iArr10 = new int[i24];
                    while (zzaikVar.zza()) {
                        int i25 = zzaikVar.zzb;
                        jArr5[i25] = zzaikVar.zzd;
                        iArr10[i25] = zzaikVar.zzc;
                    }
                    long j9 = iZzp7;
                    int i26 = 8192 / iZza;
                    int i27 = 0;
                    for (int i28 = 0; i28 < i24; i28++) {
                        int i29 = iArr10[i28];
                        String str3 = zzex.zza;
                        i27 += ((i29 + i26) - 1) / i26;
                    }
                    jArr4 = new long[i27];
                    int[] iArr11 = new int[i27];
                    long[] jArr6 = new long[i27];
                    int[] iArr12 = new int[i27];
                    zzzVar = zzzVar;
                    int i30 = 0;
                    int i31 = 0;
                    int i32 = 0;
                    int i33 = 0;
                    int i34 = 0;
                    while (i32 < i24) {
                        int i35 = iArr10[i32];
                        long j10 = jArr5[i32];
                        int i36 = i34;
                        int i37 = i24;
                        int iMax = i33;
                        int i38 = i36;
                        long[] jArr7 = jArr5;
                        int i39 = i35;
                        while (i39 > 0) {
                            int iMin = Math.min(i26, i39);
                            jArr4[i38] = j10;
                            int i40 = i26;
                            int i41 = iZza * iMin;
                            iArr11[i38] = i41;
                            i31 += i41;
                            iMax = Math.max(iMax, i41);
                            jArr6[i38] = ((long) i30) * j9;
                            iArr12[i38] = 1;
                            j10 += (long) iArr11[i38];
                            i30 += iMin;
                            i39 -= iMin;
                            i38++;
                            i26 = i40;
                            iArr10 = iArr10;
                        }
                        i32++;
                        jArr5 = jArr7;
                        int i42 = i38;
                        i33 = iMax;
                        i24 = i37;
                        i34 = i42;
                    }
                    j5 = i31;
                    zzajnVarZza2 = zzajnVarZza2;
                    j4 = j9 * ((long) i30);
                    iArr3 = iArr12;
                    iArr4 = iArr11;
                    jArr3 = jArr6;
                    i14 = i33;
                } else {
                    iZzp5 = 0;
                }
            }
            jArr = new long[iZzb];
            iArr = new int[iZzb];
            jArr2 = new long[iZzb];
            iArr2 = new int[iZzb];
            zzajnVar2 = zzajnVarZza2;
            iZzp3 = iZzp2;
            i2 = iZzp;
            i3 = 0;
            i4 = 0;
            iZzp4 = 0;
            j = 0;
            j2 = 0;
            j3 = 0;
            i5 = iZzp5;
            i6 = i;
            i7 = 0;
            iZzg = 0;
            while (true) {
                if (i7 < iZzb) {
                    jArrCopyOf = jArr;
                    iArrCopyOf = iArr;
                    iArrCopyOf2 = iArr2;
                    i8 = iZzg;
                    jArrCopyOf2 = jArr2;
                    break;
                }
                j6 = j;
                i15 = i4;
                zZza = true;
                while (true) {
                    if (i15 != 0) {
                        i16 = i15;
                        break;
                    }
                    zZza = zzaikVar.zza();
                    if (zZza) {
                        i16 = 0;
                        break;
                    }
                    zzen zzenVar7 = zzenVar3;
                    long j11 = zzaikVar.zzd;
                    i15 = zzaikVar.zzc;
                    j6 = j11;
                    zzenVar3 = zzenVar7;
                    iZzg = iZzg;
                    iZzb = iZzb;
                }
                if (!zZza) {
                    zzea.zzf("BoxParsers", "Unexpected end of chunk data");
                    jArrCopyOf = Arrays.copyOf(jArr, i7);
                    iArrCopyOf = Arrays.copyOf(iArr, i7);
                    jArrCopyOf2 = Arrays.copyOf(jArr2, i7);
                    iZzb = i7;
                    i4 = i15;
                    i8 = iZzg;
                    iArrCopyOf2 = Arrays.copyOf(iArr2, i7);
                    break;
                }
                iZzg = iZzg;
                if (zzenVar5 != null) {
                    while (iZzp4 == 0) {
                        if (i2 > 0) {
                            iZzp4 = 0;
                            break;
                        }
                        i2--;
                        iZzp4 = zzenVar5.zzp();
                        iZzg = zzenVar5.zzg();
                    }
                    iZzp4--;
                }
                jArr[i7] = j6;
                iZzc = zzaisVar.zzc();
                iArr[i7] = iZzc;
                zzaio zzaioVar = zzaisVar;
                zzaik zzaikVar2 = zzaikVar;
                j3 += (long) iZzc;
                if (iZzc > i3) {
                    i3 = iZzc;
                }
                jArr2[i7] = j2 + ((long) iZzg);
                if (zzenVar == null) {
                    i17 = 1;
                } else {
                    i17 = 0;
                }
                iArr2[i7] = i17;
                if (i7 == iZzp3) {
                    iArr2[i7] = 1;
                    i6--;
                    if (i6 > 0) {
                        zzenVar.getClass();
                        iZzp3 = zzenVar.zzp() - 1;
                    }
                }
                j2 += (long) iZzp7;
                iZzp6--;
                if (iZzp6 != 0) {
                    if (i5 > 0) {
                        int iZzp9 = zzenVar3.zzp();
                        iZzp7 = zzenVar3.zzg();
                        i5--;
                        iZzp6 = iZzp9;
                    } else {
                        iZzp6 = 0;
                    }
                }
                long j12 = j6 + ((long) iArr[i7]);
                i4 = i16 - 1;
                i7++;
                iZzb = iZzb;
                zzaisVar = zzaioVar;
                zzaikVar = zzaikVar2;
                zzenVar3 = zzenVar3;
                j = j12;
            }
            j4 = j2 + ((long) i8);
            if (zzenVar5 != null) {
                z2 = true;
                break;
            }
            while (true) {
                if (i2 > 0) {
                    z2 = true;
                    break;
                }
                if (zzenVar5.zzp() != 0) {
                    z2 = false;
                    break;
                }
                zzenVar5.zzg();
                i2--;
            }
            if (i6 == 0) {
                z3 = z2;
                i9 = i6;
                i10 = iZzp6;
                i11 = i5;
                i12 = i4;
                i13 = iZzp4;
            } else if (iZzp6 == 0) {
                z3 = z2;
                i10 = iZzp6;
                i11 = i5;
                i12 = i4;
                i13 = iZzp4;
                i9 = 0;
            } else if (i4 == 0) {
                z3 = z2;
                i11 = i5;
                i12 = i4;
                i13 = iZzp4;
                i9 = 0;
                i10 = 0;
            } else if (i5 == 0) {
                z3 = z2;
                i11 = i5;
                i13 = iZzp4;
                i9 = 0;
                i10 = 0;
                i12 = 0;
            } else if (iZzp4 == 0) {
                if (z2) {
                    iZzb = iZzb;
                    zzajnVarZza2 = zzajnVar2;
                } else {
                    i9 = 0;
                    i10 = 0;
                    i12 = 0;
                    i11 = 0;
                    i13 = 0;
                    z3 = false;
                }
                iArr3 = iArrCopyOf2;
                i14 = i3;
                iArr4 = iArrCopyOf;
                jArr3 = jArrCopyOf2;
                iZzb = iZzb;
                jArr4 = jArrCopyOf;
                j5 = j3;
            } else {
                z3 = z2;
                i13 = iZzp4;
                i9 = 0;
                i10 = 0;
                i12 = 0;
                i11 = 0;
            }
            int i43 = zzajnVarZza2.zza;
            StringBuilder sb = new StringBuilder();
            sb.append("Inconsistent stbl box for track ");
            sb.append(i43);
            sb.append(": remainingSynchronizationSamples ");
            sb.append(i9);
            sb.append(", remainingSamplesAtTimestampDelta ");
            sb.append(i10);
            sb.append(", remainingSamplesInChunk ");
            sb.append(i12);
            sb.append(", remainingTimestampDeltaChanges ");
            sb.append(i11);
            sb.append(", remainingSamplesAtTimestampOffset ");
            sb.append(i13);
            if (true != z3) {
                str = ", ctts invalid";
            } else {
                str = "";
            }
            sb.append(str);
            zzea.zzf("BoxParsers", sb.toString());
            iArr3 = iArrCopyOf2;
            i14 = i3;
            iArr4 = iArrCopyOf;
            jArr3 = jArrCopyOf2;
            iZzb = iZzb;
            jArr4 = jArrCopyOf;
            j5 = j3;
        } else {
            jArr = new long[iZzb];
            iArr = new int[iZzb];
            jArr2 = new long[iZzb];
            iArr2 = new int[iZzb];
            zzajnVar2 = zzajnVarZza2;
            iZzp3 = iZzp2;
            i2 = iZzp;
            i3 = 0;
            i4 = 0;
            iZzp4 = 0;
            j = 0;
            j2 = 0;
            j3 = 0;
            i5 = iZzp5;
            i6 = i;
            i7 = 0;
            iZzg = 0;
            while (true) {
                if (i7 < iZzb) {
                    jArrCopyOf = jArr;
                    iArrCopyOf = iArr;
                    iArrCopyOf2 = iArr2;
                    i8 = iZzg;
                    jArrCopyOf2 = jArr2;
                    break;
                }
                j6 = j;
                i15 = i4;
                zZza = true;
                while (true) {
                    if (i15 != 0) {
                        i16 = i15;
                        break;
                    }
                    zZza = zzaikVar.zza();
                    if (zZza) {
                        i16 = 0;
                        break;
                    }
                    zzen zzenVar8 = zzenVar3;
                    long j13 = zzaikVar.zzd;
                    i15 = zzaikVar.zzc;
                    j6 = j13;
                    zzenVar3 = zzenVar8;
                    iZzg = iZzg;
                    iZzb = iZzb;
                }
                if (!zZza) {
                    zzea.zzf("BoxParsers", "Unexpected end of chunk data");
                    jArrCopyOf = Arrays.copyOf(jArr, i7);
                    iArrCopyOf = Arrays.copyOf(iArr, i7);
                    jArrCopyOf2 = Arrays.copyOf(jArr2, i7);
                    iZzb = i7;
                    i4 = i15;
                    i8 = iZzg;
                    iArrCopyOf2 = Arrays.copyOf(iArr2, i7);
                    break;
                }
                iZzg = iZzg;
                if (zzenVar5 != null) {
                    while (iZzp4 == 0) {
                        if (i2 > 0) {
                            iZzp4 = 0;
                            break;
                        }
                        i2--;
                        iZzp4 = zzenVar5.zzp();
                        iZzg = zzenVar5.zzg();
                    }
                    iZzp4--;
                }
                jArr[i7] = j6;
                iZzc = zzaisVar.zzc();
                iArr[i7] = iZzc;
                zzaio zzaioVar2 = zzaisVar;
                zzaik zzaikVar3 = zzaikVar;
                j3 += (long) iZzc;
                if (iZzc > i3) {
                    i3 = iZzc;
                }
                jArr2[i7] = j2 + ((long) iZzg);
                if (zzenVar == null) {
                    i17 = 1;
                } else {
                    i17 = 0;
                }
                iArr2[i7] = i17;
                if (i7 == iZzp3) {
                    iArr2[i7] = 1;
                    i6--;
                    if (i6 > 0) {
                        zzenVar.getClass();
                        iZzp3 = zzenVar.zzp() - 1;
                    }
                }
                j2 += (long) iZzp7;
                iZzp6--;
                if (iZzp6 != 0) {
                    if (i5 > 0) {
                        int iZzp10 = zzenVar3.zzp();
                        iZzp7 = zzenVar3.zzg();
                        i5--;
                        iZzp6 = iZzp10;
                    } else {
                        iZzp6 = 0;
                    }
                }
                long j14 = j6 + ((long) iArr[i7]);
                i4 = i16 - 1;
                i7++;
                iZzb = iZzb;
                zzaisVar = zzaioVar2;
                zzaikVar = zzaikVar3;
                zzenVar3 = zzenVar3;
                j = j14;
            }
            j4 = j2 + ((long) i8);
            if (zzenVar5 != null) {
                z2 = true;
                break;
            }
            while (true) {
                if (i2 > 0) {
                    z2 = true;
                    break;
                }
                if (zzenVar5.zzp() != 0) {
                    z2 = false;
                    break;
                }
                zzenVar5.zzg();
                i2--;
            }
            if (i6 == 0) {
                z3 = z2;
                i9 = i6;
                i10 = iZzp6;
                i11 = i5;
                i12 = i4;
                i13 = iZzp4;
            } else if (iZzp6 == 0) {
                z3 = z2;
                i10 = iZzp6;
                i11 = i5;
                i12 = i4;
                i13 = iZzp4;
                i9 = 0;
            } else if (i4 == 0) {
                z3 = z2;
                i11 = i5;
                i12 = i4;
                i13 = iZzp4;
                i9 = 0;
                i10 = 0;
            } else if (i5 == 0) {
                z3 = z2;
                i11 = i5;
                i13 = iZzp4;
                i9 = 0;
                i10 = 0;
                i12 = 0;
            } else if (iZzp4 == 0) {
                if (z2) {
                    i9 = 0;
                    i10 = 0;
                    i12 = 0;
                    i11 = 0;
                    i13 = 0;
                    z3 = false;
                } else {
                    iZzb = iZzb;
                    zzajnVarZza2 = zzajnVar2;
                }
                iArr3 = iArrCopyOf2;
                i14 = i3;
                iArr4 = iArrCopyOf;
                jArr3 = jArrCopyOf2;
                iZzb = iZzb;
                jArr4 = jArrCopyOf;
                j5 = j3;
            } else {
                z3 = z2;
                i13 = iZzp4;
                i9 = 0;
                i10 = 0;
                i12 = 0;
                i11 = 0;
            }
            int i44 = zzajnVarZza2.zza;
            StringBuilder sb2 = new StringBuilder();
            sb2.append("Inconsistent stbl box for track ");
            sb2.append(i44);
            sb2.append(": remainingSynchronizationSamples ");
            sb2.append(i9);
            sb2.append(", remainingSamplesAtTimestampDelta ");
            sb2.append(i10);
            sb2.append(", remainingSamplesInChunk ");
            sb2.append(i12);
            sb2.append(", remainingTimestampDeltaChanges ");
            sb2.append(i11);
            sb2.append(", remainingSamplesAtTimestampOffset ");
            sb2.append(i13);
            if (true != z3) {
                str = ", ctts invalid";
            } else {
                str = "";
            }
            sb2.append(str);
            zzea.zzf("BoxParsers", sb2.toString());
            iArr3 = iArrCopyOf2;
            i14 = i3;
            iArr4 = iArrCopyOf;
            jArr3 = jArrCopyOf2;
            iZzb = iZzb;
            jArr4 = jArrCopyOf;
            j5 = j3;
        }
        long j15 = zzajnVarZza2.zzf;
        if (j15 > 0) {
            long jZzu = zzex.zzu(8 * j5, 1000000L, j15, RoundingMode.HALF_DOWN);
            if (jZzu <= 0 || jZzu >= 2147483647L) {
                zzajnVarZza = zzajnVarZza2;
            } else {
                zzx zzxVarZzb2 = zzzVar.zzb();
                zzxVarZzb2.zzC((int) jZzu);
                zzajnVarZza = zzajnVarZza2.zza(zzxVarZzb2.zzan());
            }
        } else {
            zzajnVarZza = zzajnVarZza2;
        }
        long j16 = zzajnVarZza.zzc;
        long jZzu2 = zzex.zzu(j4, 1000000L, j16, RoundingMode.DOWN);
        long[] jArr8 = zzajnVarZza.zzi;
        if (jArr8 == null) {
            zzex.zzG(jArr3, 1000000L, j16);
            return new zzajq(zzajnVarZza, jArr4, iArr4, i14, jArr3, iArr3, jZzu2);
        }
        int length2 = jArr8.length;
        if (length2 == 1) {
            if (zzajnVarZza.zzb != 1 || (length = jArr3.length) < 2) {
                iArr5 = iArr3;
                i18 = iZzb;
            } else {
                long[] jArr9 = zzajnVarZza.zzj;
                jArr9.getClass();
                long j17 = jArr9[0];
                long j18 = jArr8[0];
                long j19 = zzajnVarZza.zzd;
                iArr5 = iArr3;
                i18 = iZzb;
                long jZzu3 = j17 + zzex.zzu(j18, j16, j19, RoundingMode.DOWN);
                int i45 = length - 1;
                int iMax2 = Math.max(0, Math.min(4, i45));
                int iMax3 = Math.max(0, Math.min(length - 4, i45));
                long j20 = jArr3[0];
                if (j20 <= j17 && j17 < jArr3[iMax2] && jArr3[iMax3] < jZzu3 && jZzu3 <= j4) {
                    long j21 = zzajnVarZza.zzg.zzH;
                    long jZzu4 = zzex.zzu(j17 - j20, j21, j16, RoundingMode.DOWN);
                    long jZzu5 = zzex.zzu(j4 - jZzu3, j21, j16, RoundingMode.DOWN);
                    if (jZzu4 != 0) {
                        j7 = jZzu4;
                    } else if (jZzu5 != 0) {
                        j7 = 0;
                    }
                    if (j7 <= 2147483647L && jZzu5 <= 2147483647L) {
                        zzaehVar.zza = (int) j7;
                        zzaehVar.zzb = (int) jZzu5;
                        zzex.zzG(jArr3, 1000000L, j16);
                        return new zzajq(zzajnVarZza, jArr4, iArr4, i14, jArr3, iArr5, zzex.zzu(jArr8[0], 1000000L, j19, RoundingMode.DOWN));
                    }
                }
            }
            i19 = 1;
            length2 = 1;
        } else {
            iArr5 = iArr3;
            i18 = iZzb;
            i19 = 1;
        }
        if (length2 == i19 && jArr8[0] == 0) {
            long[] jArr10 = zzajnVarZza.zzj;
            jArr10.getClass();
            long j22 = jArr10[0];
            for (int i46 = 0; i46 < jArr3.length; i46++) {
                jArr3[i46] = zzex.zzu(jArr3[i46] - j22, 1000000L, j16, RoundingMode.DOWN);
            }
            return new zzajq(zzajnVarZza, jArr4, iArr4, i14, jArr3, iArr5, zzex.zzu(j4 - j22, 1000000L, j16, RoundingMode.DOWN));
        }
        int i47 = zzajnVarZza.zzb;
        boolean z5 = i47 == 1;
        long[] jArr11 = zzajnVarZza.zzj;
        int[] iArr13 = new int[length2];
        int[] iArr14 = new int[length2];
        jArr11.getClass();
        int i48 = 0;
        int i49 = 0;
        int i50 = 0;
        boolean z6 = false;
        while (i49 < jArr8.length) {
            int i51 = i47;
            boolean z7 = z5;
            long j23 = jArr11[i49];
            if (j23 != -1) {
                iArr8 = iArr13;
                iArr9 = iArr14;
                int i52 = i48;
                i20 = i49;
                int i53 = i50;
                long jZzu6 = zzex.zzu(jArr8[i49], j16, zzajnVarZza.zzd, RoundingMode.DOWN);
                int i54 = 1;
                iArr8[i20] = zzex.zzd(jArr3, j23, true, true);
                long j24 = j23 + jZzu6;
                z4 = z7;
                iArr9[i20] = zzex.zza(jArr3, j24, z4, false);
                int i55 = iArr8[i20];
                while (true) {
                    i23 = iArr8[i20];
                    if (i23 < 0 || (iArr5[i23] & i54) != 0) {
                        break;
                    }
                    iArr8[i20] = i23 - 1;
                    i54 = 1;
                }
                if (i23 < 0) {
                    iArr8[i20] = i55;
                    while (true) {
                        i23 = iArr8[i20];
                        if (i23 >= iArr9[i20] || (iArr5[i23] & 1) != 0) {
                            break;
                        }
                        iArr8[i20] = i23 + 1;
                    }
                }
                i21 = i51;
                if (i21 == 2 && i23 != iArr9[i20]) {
                    while (true) {
                        int i56 = iArr9[i20];
                        if (i56 >= jArr3.length - 1) {
                            break;
                        }
                        int i57 = i56 + 1;
                        if (jArr3[i57] > j24) {
                            break;
                        }
                        iArr9[i20] = i57;
                    }
                }
                i22 = iArr9[i20];
                int i58 = iArr8[i20];
                i50 = (i22 - i58) + i53;
                z6 |= i52 != i58;
            } else {
                int i59 = i48;
                i20 = i49;
                iArr8 = iArr13;
                iArr9 = iArr14;
                i21 = i51;
                z4 = z7;
                i22 = i59;
            }
            i49 = i20 + 1;
            z5 = z4;
            iArr4 = iArr4;
            iArr13 = iArr8;
            iArr14 = iArr9;
            zzajnVarZza = zzajnVarZza;
            jArr11 = jArr11;
            i48 = i22;
            i47 = i21;
        }
        int[] iArr15 = iArr4;
        zzajn zzajnVar3 = zzajnVarZza;
        int i60 = i50;
        int[] iArr16 = iArr13;
        int[] iArr17 = iArr14;
        long[] jArr12 = jArr11;
        boolean z8 = z6 | (i60 != i18);
        long[] jArr13 = z8 ? new long[i60] : jArr4;
        int[] iArr18 = z8 ? new int[i60] : iArr15;
        if (true == z8) {
            i14 = 0;
        }
        int[] iArr19 = z8 ? new int[i60] : iArr5;
        long[] jArr14 = new long[i60];
        int i61 = 0;
        boolean z9 = false;
        int i62 = 0;
        long j25 = 0;
        while (i62 < jArr8.length) {
            long j26 = jArr12[i62];
            int i63 = iArr16[i62];
            int i64 = iArr17[i62];
            if (z8) {
                int i65 = i64 - i63;
                System.arraycopy(jArr4, i63, jArr13, i61, i65);
                iArr7 = iArr15;
                System.arraycopy(iArr7, i63, iArr18, i61, i65);
                iArr6 = iArr5;
                System.arraycopy(iArr6, i63, iArr19, i61, i65);
            } else {
                iArr6 = iArr5;
                iArr7 = iArr15;
            }
            int i66 = i61;
            boolean z10 = z9;
            int i67 = i63;
            int i68 = i14;
            while (i67 < i64) {
                zzajn zzajnVar4 = zzajnVar3;
                long jZzu7 = zzex.zzu(j25, 1000000L, zzajnVar4.zzd, RoundingMode.DOWN);
                long[] jArr15 = jArr3;
                int[] iArr20 = iArr6;
                int i69 = i64;
                int i70 = i68;
                int[] iArr21 = iArr19;
                int i71 = i62;
                int i72 = i67;
                long jZzu8 = zzex.zzu(jArr3[i67] - j26, 1000000L, j16, RoundingMode.DOWN);
                z10 = (!(jZzu8 >= 0)) | z10;
                jArr14[i66] = jZzu7 + jZzu8;
                if (z8 && iArr18[i66] > i70) {
                    i70 = iArr7[i72];
                }
                i66++;
                i67 = i72 + 1;
                i68 = i70;
                i62 = i71;
                iArr19 = iArr21;
                i64 = i69;
                iArr6 = iArr20;
                zzajnVar3 = zzajnVar4;
                jArr3 = jArr15;
            }
            int[] iArr22 = iArr6;
            int i73 = i62;
            j25 += jArr8[i73];
            i62 = i73 + 1;
            i14 = i68;
            i61 = i66;
            jArr13 = jArr13;
            z9 = z10;
            iArr5 = iArr22;
            zzajnVar3 = zzajnVar3;
            iArr15 = iArr7;
            jArr3 = jArr3;
            jArr4 = jArr4;
        }
        long[] jArr16 = jArr13;
        zzajn zzajnVarZza3 = zzajnVar3;
        int[] iArr23 = iArr19;
        long jZzu9 = zzex.zzu(j25, 1000000L, zzajnVarZza3.zzd, RoundingMode.DOWN);
        if (z9) {
            zzx zzxVarZzb3 = zzajnVarZza3.zzg.zzb();
            zzxVarZzb3.zzP(true);
            zzajnVarZza3 = zzajnVarZza3.zza(zzxVarZzb3.zzan());
        }
        return new zzajq(zzajnVarZza3, jArr16, iArr18, i14, jArr14, iArr23, jZzu9);
    }

    private static int zzi(zzen zzenVar) {
        zzenVar.zzL(16);
        return zzenVar.zzg();
    }

    @Nullable
    private static Pair zzj(zzen zzenVar, int i, int i2) throws zzaz {
        zzajo zzajoVar;
        Pair pairCreate;
        int i3;
        int i4;
        byte[] bArr;
        int iZzc = zzenVar.zzc();
        while (iZzc - i < i2) {
            zzenVar.zzL(iZzc);
            int iZzg = zzenVar.zzg();
            zzadx.zzb(iZzg > 0, "childAtomSize must be positive");
            if (zzenVar.zzg() == 1936289382) {
                int i5 = iZzc + 8;
                int i6 = 0;
                int i7 = -1;
                String strZzB = null;
                Integer numValueOf = null;
                while (i5 - iZzc < iZzg) {
                    zzenVar.zzL(i5);
                    int iZzg2 = zzenVar.zzg();
                    int iZzg3 = zzenVar.zzg();
                    if (iZzg3 == 1718775137) {
                        numValueOf = Integer.valueOf(zzenVar.zzg());
                    } else if (iZzg3 == 1935894637) {
                        zzenVar.zzM(4);
                        strZzB = zzenVar.zzB(4, StandardCharsets.UTF_8);
                    } else if (iZzg3 == 1935894633) {
                        i7 = i5;
                        i6 = iZzg2;
                    }
                    i5 += iZzg2;
                }
                if ("cenc".equals(strZzB) || "cbc1".equals(strZzB) || "cens".equals(strZzB) || "cbcs".equals(strZzB)) {
                    zzadx.zzb(numValueOf != null, "frma atom is mandatory");
                    zzadx.zzb(i7 != -1, "schi atom is mandatory");
                    int i8 = i7 + 8;
                    while (true) {
                        if (i8 - i7 >= i6) {
                            zzajoVar = null;
                            break;
                        }
                        zzenVar.zzL(i8);
                        int iZzg4 = zzenVar.zzg();
                        if (zzenVar.zzg() == 1952804451) {
                            int iZza = zza(zzenVar.zzg());
                            zzenVar.zzM(1);
                            if (iZza == 0) {
                                zzenVar.zzM(1);
                                i3 = 0;
                                i4 = 0;
                            } else {
                                int iZzm = zzenVar.zzm();
                                int i9 = (iZzm & 240) >> 4;
                                i3 = iZzm & 15;
                                i4 = i9;
                            }
                            boolean z = zzenVar.zzm() == 1;
                            int iZzm2 = zzenVar.zzm();
                            byte[] bArr2 = new byte[16];
                            zzenVar.zzH(bArr2, 0, 16);
                            if (z && iZzm2 == 0) {
                                int iZzm3 = zzenVar.zzm();
                                byte[] bArr3 = new byte[iZzm3];
                                zzenVar.zzH(bArr3, 0, iZzm3);
                                bArr = bArr3;
                            } else {
                                bArr = null;
                            }
                            zzajoVar = new zzajo(z, strZzB, iZzm2, bArr2, i4, i3, bArr);
                            break;
                        }
                        i8 += iZzg4;
                    }
                    zzadx.zzb(zzajoVar != null, "tenc atom is mandatory");
                    String str = zzex.zza;
                    pairCreate = Pair.create(numValueOf, zzajoVar);
                } else {
                    pairCreate = null;
                }
                if (pairCreate != null) {
                    return pairCreate;
                }
            }
            iZzc += iZzg;
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0047 */
    /* JADX WARN: Code duplicated, block: B:12:0x0049 */
    /* JADX WARN: Code duplicated, block: B:75:0x0154 */
    /* JADX WARN: Code duplicated, block: B:83:0x016e */
    /* JADX WARN: Code duplicated, block: B:88:0x017d */
    private static zzk zzk(zzen zzenVar) {
        int i;
        int iZzd;
        int iZzd2;
        zzi zziVar = new zzi();
        byte[] bArrZzN = zzenVar.zzN();
        zzem zzemVar = new zzem(bArrZzN, bArrZzN.length);
        zzemVar.zzl(zzenVar.zzc() * 8);
        zzemVar.zzo(1);
        int iZzd3 = zzemVar.zzd(3);
        zzemVar.zzn(6);
        boolean zZzp = zzemVar.zzp();
        boolean zZzp2 = zzemVar.zzp();
        boolean z = false;
        if (iZzd3 != 2) {
            if (iZzd3 <= 2) {
                i = true != zZzp ? 8 : 10;
                zziVar.zzf(i);
                zziVar.zza(i);
            }
        } else if (zZzp) {
            i = true == zZzp2 ? 12 : 10;
            zziVar.zzf(i);
            zziVar.zza(i);
        } else {
            zZzp = false;
            iZzd3 = 2;
            if (iZzd3 <= 2) {
                if (true != zZzp) {
                }
                zziVar.zzf(i);
                zziVar.zza(i);
            }
        }
        int i2 = 13;
        zzemVar.zzn(13);
        zzemVar.zzm();
        int iZzd4 = zzemVar.zzd(4);
        if (iZzd4 != 1) {
            zzea.zze("BoxParsers", "Unsupported obu_type: " + iZzd4);
            return zziVar.zzg();
        }
        if (zzemVar.zzp()) {
            zzea.zze("BoxParsers", "Unsupported obu_extension_flag");
            return zziVar.zzg();
        }
        boolean zZzp3 = zzemVar.zzp();
        zzemVar.zzm();
        if (zZzp3 && zzemVar.zzd(8) > 127) {
            zzea.zze("BoxParsers", "Excessive obu_size");
            return zziVar.zzg();
        }
        int iZzd5 = zzemVar.zzd(3);
        zzemVar.zzm();
        if (zzemVar.zzp()) {
            zzea.zze("BoxParsers", "Unsupported reduced_still_picture_header");
            return zziVar.zzg();
        }
        if (zzemVar.zzp()) {
            zzea.zze("BoxParsers", "Unsupported timing_info_present_flag");
            return zziVar.zzg();
        }
        if (zzemVar.zzp()) {
            zzea.zze("BoxParsers", "Unsupported initial_display_delay_present_flag");
            return zziVar.zzg();
        }
        int iZzd6 = zzemVar.zzd(5);
        for (int i3 = 0; i3 <= iZzd6; i3++) {
            zzemVar.zzn(12);
            if (zzemVar.zzd(5) > 7) {
                zzemVar.zzm();
            }
        }
        int iZzd7 = zzemVar.zzd(4);
        int iZzd8 = zzemVar.zzd(4);
        zzemVar.zzn(iZzd7 + 1);
        zzemVar.zzn(iZzd8 + 1);
        if (zzemVar.zzp()) {
            zzemVar.zzn(7);
        }
        zzemVar.zzn(7);
        boolean zZzp4 = zzemVar.zzp();
        if (zZzp4) {
            zzemVar.zzn(2);
        }
        if ((zzemVar.zzp() || zzemVar.zzd(1) > 0) && !zzemVar.zzp()) {
            zzemVar.zzn(1);
        }
        if (zZzp4) {
            zzemVar.zzn(3);
        }
        zzemVar.zzn(3);
        boolean zZzp5 = zzemVar.zzp();
        if (iZzd5 != 2) {
            if (iZzd5 != 1) {
            }
            if (zzemVar.zzp()) {
                int iZzd9 = zzemVar.zzd(8);
                iZzd = zzemVar.zzd(8);
                int iZzd10 = zzemVar.zzd(8);
                if (!z || iZzd9 != 1) {
                    i2 = iZzd;
                    iZzd2 = zzemVar.zzd(1);
                } else if (iZzd != 13) {
                    iZzd9 = 1;
                    i2 = iZzd;
                    iZzd2 = zzemVar.zzd(1);
                } else if (iZzd10 == 0) {
                    iZzd2 = 1;
                    iZzd9 = 1;
                } else {
                    iZzd9 = 1;
                    iZzd2 = zzemVar.zzd(1);
                }
                zziVar.zzc(zzk.zza(iZzd9));
                zziVar.zzb(iZzd2 != 1 ? 2 : 1);
                zziVar.zzd(zzk.zzb(i2));
            }
            return zziVar.zzg();
        }
        if (zZzp5) {
            zzemVar.zzm();
        }
        if (zzemVar.zzp()) {
            z = true;
        }
        if (zzemVar.zzp()) {
            int iZzd11 = zzemVar.zzd(8);
            iZzd = zzemVar.zzd(8);
            int iZzd12 = zzemVar.zzd(8);
            if (!z) {
                i2 = iZzd;
                iZzd2 = zzemVar.zzd(1);
            } else {
                i2 = iZzd;
                iZzd2 = zzemVar.zzd(1);
            }
            zziVar.zzc(zzk.zza(iZzd11));
            zziVar.zzb(iZzd2 != 1 ? 2 : 1);
            zziVar.zzd(zzk.zzb(i2));
        }
        return zziVar.zzg();
    }

    private static zzaij zzm(zzen zzenVar, int i) {
        zzenVar.zzL(i + 8);
        zzenVar.zzM(4);
        return new zzaij(zzenVar.zzu(), zzenVar.zzu());
    }

    private static zzail zzn(zzen zzenVar, int i) {
        zzenVar.zzL(i + 12);
        zzenVar.zzM(1);
        zzh(zzenVar);
        zzenVar.zzM(2);
        int iZzm = zzenVar.zzm();
        if ((iZzm & 128) != 0) {
            zzenVar.zzM(2);
        }
        if ((iZzm & 64) != 0) {
            zzenVar.zzM(zzenVar.zzm());
        }
        if ((iZzm & 32) != 0) {
            zzenVar.zzM(2);
        }
        zzenVar.zzM(1);
        zzh(zzenVar);
        String strZzd = zzay.zzd(zzenVar.zzm());
        if ("audio/mpeg".equals(strZzd) || "audio/vnd.dts".equals(strZzd) || "audio/vnd.dts.hd".equals(strZzd)) {
            return new zzail(strZzd, null, -1L, -1L);
        }
        zzenVar.zzM(4);
        long jZzu = zzenVar.zzu();
        long jZzu2 = zzenVar.zzu();
        zzenVar.zzM(1);
        int iZzh = zzh(zzenVar);
        byte[] bArr = new byte[iZzh];
        zzenVar.zzH(bArr, 0, iZzh);
        return new zzail(strZzd, bArr, jZzu2 <= 0 ? -1L : jZzu2, jZzu > 0 ? jZzu : -1L);
    }

    @Nullable
    private static String zzo(int i) {
        char[] cArr = {(char) (((i >> 10) & 31) + 96), (char) (((i >> 5) & 31) + 96), (char) ((i & 31) + 96)};
        for (int i2 = 0; i2 < 3; i2++) {
            char c = cArr[i2];
            if (c < 'a' || c > 'z') {
                return null;
            }
        }
        return new String(cArr);
    }

    private static ByteBuffer zzp() {
        return ByteBuffer.allocate(25).order(ByteOrder.LITTLE_ENDIAN);
    }

    @Nullable
    public static zzav zzb(zzfc zzfcVar) {
        zzfa zzfaVar;
        zzfd zzfdVarZzb = zzfcVar.zzb(1751411826);
        zzfd zzfdVarZzb2 = zzfcVar.zzb(1801812339);
        zzfd zzfdVarZzb3 = zzfcVar.zzb(1768715124);
        if (zzfdVarZzb != null && zzfdVarZzb2 != null && zzfdVarZzb3 != null && zzi(zzfdVarZzb.zza) == 1835299937) {
            zzen zzenVar = zzfdVarZzb2.zza;
            zzenVar.zzL(12);
            int iZzg = zzenVar.zzg();
            String[] strArr = new String[iZzg];
            for (int i = 0; i < iZzg; i++) {
                int iZzg2 = zzenVar.zzg();
                zzenVar.zzM(4);
                strArr[i] = zzenVar.zzB(iZzg2 - 8, StandardCharsets.UTF_8);
            }
            zzen zzenVar2 = zzfdVarZzb3.zza;
            zzenVar2.zzL(8);
            ArrayList arrayList = new ArrayList();
            while (zzenVar2.zza() > 8) {
                int iZzc = zzenVar2.zzc() + zzenVar2.zzg();
                int iZzg3 = zzenVar2.zzg() - 1;
                if (iZzg3 >= 0 && iZzg3 < iZzg) {
                    String str = strArr[iZzg3];
                    while (true) {
                        int iZzc2 = zzenVar2.zzc();
                        if (iZzc2 < iZzc) {
                            int iZzg4 = zzenVar2.zzg();
                            if (zzenVar2.zzg() == 1684108385) {
                                int iZzg5 = zzenVar2.zzg();
                                int iZzg6 = zzenVar2.zzg();
                                int i2 = iZzg4 - 16;
                                byte[] bArr = new byte[i2];
                                zzenVar2.zzH(bArr, 0, i2);
                                zzfaVar = new zzfa(str, bArr, iZzg6, iZzg5);
                                break;
                            }
                            zzenVar2.zzL(iZzc2 + iZzg4);
                        } else {
                            zzfaVar = null;
                            break;
                        }
                    }
                    if (zzfaVar != null) {
                        arrayList.add(zzfaVar);
                    }
                } else {
                    zzea.zzf("BoxParsers", "Skipped metadata with unknown key index: " + iZzg3);
                }
                zzenVar2.zzL(iZzc);
            }
            if (!arrayList.isEmpty()) {
                return new zzav(arrayList);
            }
        }
        return null;
    }

    public static void zzg(zzen zzenVar) {
        int iZzc = zzenVar.zzc();
        zzenVar.zzM(4);
        if (zzenVar.zzg() != 1751411826) {
            iZzc += 4;
        }
        zzenVar.zzL(iZzc);
    }

    private static int zzh(zzen zzenVar) {
        int iZzm = zzenVar.zzm();
        int i = iZzm & 127;
        while ((iZzm & 128) == 128) {
            iZzm = zzenVar.zzm();
            i = (i << 7) | (iZzm & 127);
        }
        return i;
    }

    @Nullable
    private static zzav zzl(zzen zzenVar) {
        short sZzE = zzenVar.zzE();
        zzenVar.zzM(2);
        String strZzB = zzenVar.zzB(sZzE, StandardCharsets.UTF_8);
        int iMax = Math.max(strZzB.lastIndexOf(43), strZzB.lastIndexOf(45));
        try {
            return new zzav(-9223372036854775807L, new zzau[]{new zzfg(Float.parseFloat(strZzB.substring(0, iMax)), Float.parseFloat(strZzB.substring(iMax, strZzB.length() - 1)))});
        } catch (IndexOutOfBoundsException | NumberFormatException unused) {
            return null;
        }
    }
}
