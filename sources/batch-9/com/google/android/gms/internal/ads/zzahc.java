package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Locale;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class zzahc {
    public static final zzaha zza = new zzaha();

    private static int zzb(int i) {
        return (i == 0 || i == 3) ? 1 : 2;
    }

    private static int zzd(byte[] bArr, int i) {
        while (true) {
            int length = bArr.length;
            if (i >= length) {
                return length;
            }
            if (bArr[i] == 0) {
                return i;
            }
            i++;
        }
    }

    private static zzfyf zzf(byte[] bArr, int i, int i2) {
        if (i2 >= bArr.length) {
            return zzfyf.zzo("");
        }
        int i3 = zzfyf.zzd;
        zzfyc zzfycVar = new zzfyc();
        int iZzc = zzc(bArr, i2, i);
        while (i2 < iZzc) {
            zzfycVar.zzf(new String(bArr, i2, iZzc - i2, zzi(i)));
            i2 = zzb(i) + iZzc;
            iZzc = zzc(bArr, i2, i);
        }
        zzfyf zzfyfVarZzi = zzfycVar.zzi();
        return zzfyfVarZzi.isEmpty() ? zzfyf.zzo("") : zzfyfVarZzi;
    }

    private static String zzg(byte[] bArr, int i, int i2, Charset charset) {
        return (i2 <= i || i2 > bArr.length) ? "" : new String(bArr, i, i2 - i, charset);
    }

    private static String zzh(int i, int i2, int i3, int i4, int i5) {
        return i == 2 ? String.format(Locale.US, "%c%c%c", Integer.valueOf(i2), Integer.valueOf(i3), Integer.valueOf(i4)) : String.format(Locale.US, "%c%c%c%c", Integer.valueOf(i2), Integer.valueOf(i3), Integer.valueOf(i4), Integer.valueOf(i5));
    }

    private static Charset zzi(int i) {
        if (i == 1) {
            return StandardCharsets.UTF_16;
        }
        if (i != 2) {
            return i != 3 ? StandardCharsets.ISO_8859_1 : StandardCharsets.UTF_8;
        }
        return StandardCharsets.UTF_16BE;
    }

    /*  JADX ERROR: Type inference failed
        ny4cht.kjvsq2: Type inference error: updates count limit reached with updateSeq = 15151. Try increasing type updates limit count.
        	at eate3n.ngr4dr.w888ba(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:52)
        	at eate3n.ngr4dr.mye8t4(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:9)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.aq9rv5(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:26)
        */
    @androidx.annotation.Nullable
    private static com.google.android.gms.internal.ads.zzahd zzl(int r35, com.google.android.gms.internal.ads.zzen r36, boolean r37, int r38, @androidx.annotation.Nullable com.google.android.gms.internal.ads.zzaha r39) {
        /*
            Method dump skipped, instruction units count: 1515
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzahc.zzl(int, com.google.android.gms.internal.ads.zzen, boolean, int, com.google.android.gms.internal.ads.zzaha):com.google.android.gms.internal.ads.zzahd");
    }

    /* JADX WARN: Code duplicated, block: B:30:0x0090 */
    /* JADX WARN: Code duplicated, block: B:34:0x00af */
    /* JADX WARN: Code duplicated, block: B:35:0x00b0 */
    /* JADX WARN: Code duplicated, block: B:37:0x00ba */
    /* JADX WARN: Code duplicated, block: B:40:0x00c5 */
    /* JADX WARN: Code duplicated, block: B:43:0x00db */
    /* JADX WARN: Code duplicated, block: B:52:0x0108 */
    /* JADX WARN: Code duplicated, block: B:58:0x0112 */
    /* JADX WARN: Code duplicated, block: B:60:0x0102 */
    @Nullable
    public static final zzav zza(byte[] bArr, int i, zzaha zzahaVar, zzago zzagoVar) {
        boolean z;
        zzahb zzahbVar;
        int i2;
        int iZza;
        zzahd zzahdVarZzl;
        ArrayList arrayList = new ArrayList();
        zzen zzenVar = new zzen(bArr, i);
        boolean z2 = false;
        if (zzenVar.zza() < 10) {
            zzea.zzf("Id3Decoder", "Data too short to be an ID3 tag");
        } else {
            int iZzo = zzenVar.zzo();
            if (iZzo == 4801587) {
                int iZzm = zzenVar.zzm();
                zzenVar.zzM(1);
                int iZzm2 = zzenVar.zzm();
                int iZzl = zzenVar.zzl();
                if (iZzm != 2) {
                    if (iZzm == 3) {
                        if ((iZzm2 & 64) != 0) {
                            int iZzg = zzenVar.zzg();
                            zzenVar.zzM(iZzg);
                            iZzl -= iZzg + 4;
                        }
                    } else if (iZzm == 4) {
                        if ((iZzm2 & 64) != 0) {
                            int iZzl2 = zzenVar.zzl();
                            zzenVar.zzM(iZzl2 - 4);
                            iZzl -= iZzl2;
                        }
                        if ((iZzm2 & 16) != 0) {
                            iZzl -= 10;
                        }
                    } else {
                        zzea.zzf("Id3Decoder", "Skipped ID3 tag with unsupported majorVersion=" + iZzm);
                    }
                    if (iZzm < 4) {
                        z = false;
                    } else {
                        z = false;
                    }
                    zzahbVar = new zzahb(iZzm, z, iZzl);
                } else if ((iZzm2 & 64) != 0) {
                    zzea.zzf("Id3Decoder", "Skipped ID3 tag with majorVersion=2 and undefined compression scheme");
                } else {
                    if (iZzm < 4 || (iZzm2 & 128) == 0) {
                        z = false;
                    } else {
                        z = true;
                    }
                    zzahbVar = new zzahb(iZzm, z, iZzl);
                }
                if (zzahbVar == null) {
                    return null;
                }
                int iZzc = zzenVar.zzc();
                i2 = zzahb.zzb(zzahbVar) == 2 ? 6 : 10;
                iZza = zzahb.zza(zzahbVar);
                if (zzahb.zzc(zzahbVar)) {
                    iZza = zze(zzenVar, zzahb.zza(zzahbVar));
                }
                zzenVar.zzK(iZzc + iZza);
                if (!zzj(zzenVar, zzahb.zzb(zzahbVar), i2, false)) {
                    if (zzahb.zzb(zzahbVar) == 4 || !zzj(zzenVar, 4, i2, true)) {
                        zzea.zzf("Id3Decoder", "Failed to validate ID3 tag with majorVersion=" + zzahb.zzb(zzahbVar));
                        return null;
                    }
                    z2 = true;
                }
                while (zzenVar.zza() >= i2) {
                    zzahdVarZzl = zzl(zzahb.zzb(zzahbVar), zzenVar, z2, i2, zzahaVar);
                    if (zzahdVarZzl != null) {
                        arrayList.add(zzahdVarZzl);
                    }
                }
                return new zzav(arrayList);
            }
            zzea.zzf("Id3Decoder", "Unexpected first three bytes of ID3 tag header: 0x".concat(String.valueOf(String.format("%06X", Integer.valueOf(iZzo)))));
        }
        zzahbVar = null;
        if (zzahbVar == null) {
            return null;
        }
        int iZzc2 = zzenVar.zzc();
        if (zzahb.zzb(zzahbVar) == 2) {
        }
        iZza = zzahb.zza(zzahbVar);
        if (zzahb.zzc(zzahbVar)) {
            iZza = zze(zzenVar, zzahb.zza(zzahbVar));
        }
        zzenVar.zzK(iZzc2 + iZza);
        if (!zzj(zzenVar, zzahb.zzb(zzahbVar), i2, false)) {
            if (zzahb.zzb(zzahbVar) == 4) {
            }
            zzea.zzf("Id3Decoder", "Failed to validate ID3 tag with majorVersion=" + zzahb.zzb(zzahbVar));
            return null;
        }
        while (zzenVar.zza() >= i2) {
            zzahdVarZzl = zzl(zzahb.zzb(zzahbVar), zzenVar, z2, i2, zzahaVar);
            if (zzahdVarZzl != null) {
                arrayList.add(zzahdVarZzl);
            }
        }
        return new zzav(arrayList);
    }

    /* JADX WARN: Code duplicated, block: B:23:0x006a */
    /* JADX WARN: Code duplicated, block: B:25:0x006e */
    /* JADX WARN: Code duplicated, block: B:26:0x006f */
    /* JADX WARN: Code duplicated, block: B:28:0x0078 */
    /* JADX WARN: Code duplicated, block: B:29:0x007a */
    /* JADX WARN: Code duplicated, block: B:31:0x007e */
    /* JADX WARN: Code duplicated, block: B:32:0x0080 */
    /* JADX WARN: Code duplicated, block: B:35:0x0085 */
    /* JADX WARN: Code duplicated, block: B:36:0x0086 */
    /* JADX WARN: Code duplicated, block: B:37:0x0088 */
    /* JADX WARN: Code duplicated, block: B:39:0x008c */
    private static boolean zzj(zzen zzenVar, int i, int i2, boolean z) {
        boolean z2;
        int iZzo;
        long jZzo;
        int iZzq;
        int i3;
        int iZzc = zzenVar.zzc();
        while (true) {
            try {
                z2 = true;
                z2 = true;
                int i4 = 1;
                int i5 = 1;
                if (zzenVar.zza() >= i2) {
                    if (i >= 3) {
                        iZzo = zzenVar.zzg();
                        jZzo = zzenVar.zzu();
                        iZzq = zzenVar.zzq();
                    } else {
                        iZzo = zzenVar.zzo();
                        jZzo = zzenVar.zzo();
                        iZzq = 0;
                    }
                    if (iZzo != 0 || jZzo != 0 || iZzq != 0) {
                        if (i != 4 || z) {
                            if (i == 4) {
                                if ((iZzq & 64) != 0) {
                                    i4 = 0;
                                }
                                int i6 = i4;
                                i5 = iZzq & 1;
                                i3 = i6;
                            } else if (i == 3) {
                                if ((iZzq & 32) != 0) {
                                    i3 = 1;
                                } else {
                                    i3 = 0;
                                }
                                if ((iZzq & 128) != 0) {
                                    i5 = 0;
                                }
                            } else {
                                i3 = 0;
                                i5 = 0;
                            }
                            if (i5 != 0) {
                                i3 += 4;
                            }
                            if (jZzo >= i3 && zzenVar.zza() >= jZzo) {
                                zzenVar.zzM((int) jZzo);
                            }
                        } else if ((8421504 & jZzo) == 0) {
                            long j = ((jZzo >> 16) & 255) << 14;
                            jZzo = ((jZzo >> 24) << 21) | j | (jZzo & 255) | (((jZzo >> 8) & 255) << 7);
                            if (i == 4) {
                                if ((iZzq & 64) != 0) {
                                    i4 = 0;
                                }
                                int i7 = i4;
                                i5 = iZzq & 1;
                                i3 = i7;
                            } else if (i == 3) {
                                if ((iZzq & 32) != 0) {
                                    i3 = 1;
                                } else {
                                    i3 = 0;
                                }
                                if ((iZzq & 128) != 0) {
                                    i5 = 0;
                                }
                            } else {
                                i3 = 0;
                                i5 = 0;
                            }
                            if (i5 != 0) {
                                i3 += 4;
                            }
                            if (jZzo >= i3) {
                                zzenVar.zzM((int) jZzo);
                            }
                        }
                        z2 = false;
                        break;
                    }
                    break;
                }
                break;
            } catch (Throwable th) {
                zzenVar.zzL(iZzc);
                throw th;
            }
        }
        zzenVar.zzL(iZzc);
        return z2;
    }

    private static byte[] zzk(byte[] bArr, int i, int i2) {
        return i2 <= i ? zzex.zzb : Arrays.copyOfRange(bArr, i, i2);
    }

    private static int zzc(byte[] bArr, int i, int i2) {
        int iZzd = zzd(bArr, i);
        if (i2 == 0 || i2 == 3) {
            return iZzd;
        }
        while (true) {
            int length = bArr.length;
            if (iZzd < length - 1) {
                int i3 = iZzd + 1;
                if ((iZzd - i) % 2 == 0 && bArr[i3] == 0) {
                    return iZzd;
                }
                iZzd = zzd(bArr, i3);
            } else {
                return length;
            }
        }
    }

    private static int zze(zzen zzenVar, int i) {
        byte[] bArrZzN = zzenVar.zzN();
        int iZzc = zzenVar.zzc();
        int i2 = iZzc;
        while (true) {
            int i3 = i2 + 1;
            if (i3 < iZzc + i) {
                if ((bArrZzN[i2] & 255) == 255 && bArrZzN[i3] == 0) {
                    System.arraycopy(bArrZzN, i2 + 2, bArrZzN, i3, (i - (i2 - iZzc)) - 2);
                    i--;
                }
                i2 = i3;
            } else {
                return i;
            }
        }
    }
}
