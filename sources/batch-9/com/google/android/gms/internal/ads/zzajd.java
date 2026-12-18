package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
final class zzajd {
    /* JADX WARN: Code duplicated, block: B:129:0x0261 */
    /* JADX WARN: Instruction removed from duplicated block: B:129:0x0261, please report this as an issue */
    @Nullable
    public static zzau zza(zzen zzenVar) {
        String str;
        int iZzc = zzenVar.zzc() + zzenVar.zzg();
        int iZzg = zzenVar.zzg();
        int i = (iZzg >> 24) & 255;
        zzau zzauVarZze = null;
        try {
            if (i != 169 && i != 253) {
                if (iZzg == 1735291493) {
                    String strZza = zzahe.zza(zzb(zzenVar) - 1);
                    if (strZza != null) {
                        zzauVarZze = new zzahi("TCON", null, zzfyf.zzo(strZza));
                    } else {
                        zzea.zzf("MetadataUtil", "Failed to parse standard genre code");
                    }
                } else if (iZzg == 1684632427) {
                    zzauVarZze = zzd(1684632427, "TPOS", zzenVar);
                } else if (iZzg == 1953655662) {
                    zzauVarZze = zzd(1953655662, "TRCK", zzenVar);
                } else if (iZzg == 1953329263) {
                    zzauVarZze = zzc(1953329263, "TBPM", zzenVar, true, false);
                } else if (iZzg == 1668311404) {
                    zzauVarZze = zzc(1668311404, "TCMP", zzenVar, true, true);
                } else if (iZzg == 1668249202) {
                    int iZzg2 = zzenVar.zzg();
                    if (zzenVar.zzg() == 1684108385) {
                        int iZzg3 = zzenVar.zzg();
                        int i2 = zzaiv.zza;
                        int i3 = iZzg3 & 16777215;
                        if (i3 == 13) {
                            str = "image/jpeg";
                        } else if (i3 == 14) {
                            str = "image/png";
                            i3 = 14;
                        } else {
                            str = null;
                        }
                        if (str == null) {
                            zzea.zzf("MetadataUtil", "Unrecognized cover art flags: " + i3);
                        } else {
                            zzenVar.zzM(4);
                            int i4 = iZzg2 - 16;
                            byte[] bArr = new byte[i4];
                            zzenVar.zzH(bArr, 0, i4);
                            zzauVarZze = new zzagu(str, null, 3, bArr);
                        }
                    } else {
                        zzea.zzf("MetadataUtil", "Failed to parse cover art attribute");
                    }
                } else if (iZzg == 1631670868) {
                    zzauVarZze = zze(1631670868, "TPE2", zzenVar);
                } else if (iZzg == 1936682605) {
                    zzauVarZze = zze(1936682605, "TSOT", zzenVar);
                } else if (iZzg == 1936679276) {
                    zzauVarZze = zze(1936679276, "TSOA", zzenVar);
                } else if (iZzg == 1936679282) {
                    zzauVarZze = zze(1936679282, "TSOP", zzenVar);
                } else if (iZzg == 1936679265) {
                    zzauVarZze = zze(1936679265, "TSO2", zzenVar);
                } else if (iZzg == 1936679791) {
                    zzauVarZze = zze(1936679791, "TSOC", zzenVar);
                } else if (iZzg == 1920233063) {
                    zzauVarZze = zzc(1920233063, "ITUNESADVISORY", zzenVar, false, false);
                } else if (iZzg == 1885823344) {
                    zzauVarZze = zzc(1885823344, "ITUNESGAPLESS", zzenVar, false, true);
                } else if (iZzg == 1936683886) {
                    zzauVarZze = zze(1936683886, "TVSHOWSORT", zzenVar);
                } else if (iZzg == 1953919848) {
                    zzauVarZze = zze(1953919848, "TVSHOW", zzenVar);
                } else if (iZzg == 757935405) {
                    String strZzA = null;
                    String strZzA2 = null;
                    int i5 = -1;
                    int i6 = -1;
                    while (zzenVar.zzc() < iZzc) {
                        int iZzc2 = zzenVar.zzc();
                        int iZzg4 = zzenVar.zzg();
                        int iZzg5 = zzenVar.zzg();
                        zzenVar.zzM(4);
                        if (iZzg5 == 1835360622) {
                            strZzA = zzenVar.zzA(iZzg4 - 12);
                        } else {
                            int i7 = iZzg4 - 12;
                            if (iZzg5 == 1851878757) {
                                strZzA2 = zzenVar.zzA(i7);
                            } else {
                                if (iZzg5 == 1684108385) {
                                    i6 = iZzg4;
                                }
                                if (iZzg5 == 1684108385) {
                                    i5 = iZzc2;
                                }
                                zzenVar.zzM(i7);
                            }
                        }
                    }
                    if (strZzA != null && strZzA2 != null && i5 != -1) {
                        zzenVar.zzL(i5);
                        zzenVar.zzM(16);
                        zzauVarZze = new zzahf(strZzA, strZzA2, zzenVar.zzA(i6 - 16));
                    }
                } else {
                    zzea.zzb("MetadataUtil", "Skipped unknown metadata entry: " + zzff.zze(iZzg));
                }
            } else {
                int i8 = iZzg & 16777215;
                if (i8 == 6516084) {
                    int iZzg6 = zzenVar.zzg();
                    if (zzenVar.zzg() == 1684108385) {
                        zzenVar.zzM(8);
                        String strZzA3 = zzenVar.zzA(iZzg6 - 16);
                        zzauVarZze = new zzagy("und", strZzA3, strZzA3);
                    } else {
                        zzea.zzf("MetadataUtil", "Failed to parse comment attribute: ".concat(zzff.zze(iZzg)));
                    }
                } else if (i8 != 7233901 && i8 != 7631467) {
                    if (i8 != 6516589 && i8 != 7828084) {
                        if (i8 == 6578553) {
                            zzauVarZze = zze(iZzg, "TDRC", zzenVar);
                        } else if (i8 == 4280916) {
                            zzauVarZze = zze(iZzg, "TPE1", zzenVar);
                        } else if (i8 == 7630703) {
                            zzauVarZze = zze(iZzg, "TSSE", zzenVar);
                        } else if (i8 == 6384738) {
                            zzauVarZze = zze(iZzg, "TALB", zzenVar);
                        } else if (i8 == 7108978) {
                            zzauVarZze = zze(iZzg, "USLT", zzenVar);
                        } else if (i8 == 6776174) {
                            zzauVarZze = zze(iZzg, "TCON", zzenVar);
                        } else if (i8 == 6779504) {
                            zzauVarZze = zze(iZzg, "TIT1", zzenVar);
                        } else {
                            zzea.zzb("MetadataUtil", "Skipped unknown metadata entry: " + zzff.zze(iZzg));
                        }
                    } else {
                        zzauVarZze = zze(iZzg, "TCOM", zzenVar);
                    }
                } else {
                    zzauVarZze = zze(iZzg, "TIT2", zzenVar);
                }
            }
            zzenVar.zzL(iZzc);
            return zzauVarZze;
        } catch (Throwable th) {
            zzenVar.zzL(iZzc);
            throw th;
        }
    }

    private static int zzb(zzen zzenVar) {
        int iZzg = zzenVar.zzg();
        if (zzenVar.zzg() == 1684108385) {
            zzenVar.zzM(8);
            int i = iZzg - 16;
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i == 4 && (zzenVar.zzf() & 128) == 0) {
                            return zzenVar.zzp();
                        }
                    } else {
                        return zzenVar.zzo();
                    }
                } else {
                    return zzenVar.zzq();
                }
            } else {
                return zzenVar.zzm();
            }
        }
        zzea.zzf("MetadataUtil", "Failed to parse data atom to int");
        return -1;
    }

    @Nullable
    private static zzahd zzc(int i, String str, zzen zzenVar, boolean z, boolean z2) {
        int iZzb = zzb(zzenVar);
        if (z2) {
            iZzb = Math.min(1, iZzb);
        }
        if (iZzb >= 0) {
            if (z) {
                return new zzahi(str, null, zzfyf.zzo(Integer.toString(iZzb)));
            }
            return new zzagy("und", str, Integer.toString(iZzb));
        }
        zzea.zzf("MetadataUtil", "Failed to parse uint8 attribute: ".concat(zzff.zze(i)));
        return null;
    }

    @Nullable
    private static zzahi zzd(int i, String str, zzen zzenVar) {
        int iZzg = zzenVar.zzg();
        if (zzenVar.zzg() == 1684108385 && iZzg >= 22) {
            zzenVar.zzM(10);
            int iZzq = zzenVar.zzq();
            if (iZzq > 0) {
                StringBuilder sb = new StringBuilder();
                sb.append(iZzq);
                String string = sb.toString();
                int iZzq2 = zzenVar.zzq();
                if (iZzq2 > 0) {
                    string = string + "/" + iZzq2;
                }
                return new zzahi(str, null, zzfyf.zzo(string));
            }
        }
        zzea.zzf("MetadataUtil", "Failed to parse index/count attribute: ".concat(zzff.zze(i)));
        return null;
    }

    @Nullable
    private static zzahi zze(int i, String str, zzen zzenVar) {
        int iZzg = zzenVar.zzg();
        if (zzenVar.zzg() == 1684108385) {
            zzenVar.zzM(8);
            return new zzahi(str, null, zzfyf.zzo(zzenVar.zzA(iZzg - 16)));
        }
        zzea.zzf("MetadataUtil", "Failed to parse text attribute: ".concat(zzff.zze(i)));
        return null;
    }
}
