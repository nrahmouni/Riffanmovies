package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import java.io.EOFException;
import java.io.IOException;
import java.math.RoundingMode;
import java.util.List;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class zzaic implements zzadt {
    private final zzen zza;
    private final zzael zzb;
    private final zzaeh zzc;
    private final zzaej zzd;
    private final zzaez zze;
    private zzadw zzf;
    private zzaez zzg;
    private zzaez zzh;
    private int zzi;

    @Nullable
    private zzav zzj;
    private long zzk;
    private long zzl;
    private long zzm;
    private long zzn;
    private int zzo;
    private zzaie zzp;
    private boolean zzq;

    public zzaic() {
        throw null;
    }

    private static boolean zzk(int i, long j) {
        return ((long) (i & (-128000))) == (j & (-128000));
    }

    public final void zza() {
        this.zzq = true;
    }

    public final /* synthetic */ zzadt zzc() {
        return this;
    }

    public final void zzf(long j, long j2) {
        this.zzi = 0;
        this.zzk = -9223372036854775807L;
        this.zzl = 0L;
        this.zzo = 0;
        zzaie zzaieVar = this.zzp;
        if (zzaieVar instanceof zzaia) {
            throw null;
        }
    }

    public final boolean zzi(zzadu zzaduVar) throws IOException {
        return zzm(zzaduVar, true);
    }

    /* JADX WARN: Code duplicated, block: B:123:0x02cc */
    /* JADX WARN: Code duplicated, block: B:124:0x02ce */
    /* JADX WARN: Code duplicated, block: B:128:0x02d7 */
    /* JADX WARN: Code duplicated, block: B:24:0x005f */
    /* JADX WARN: Code duplicated, block: B:26:0x0067 */
    /* JADX WARN: Code duplicated, block: B:28:0x0070 */
    /* JADX WARN: Code duplicated, block: B:29:0x0072 */
    /* JADX WARN: Code duplicated, block: B:34:0x007c */
    /* JADX WARN: Code duplicated, block: B:36:0x0093 */
    /* JADX WARN: Code duplicated, block: B:45:0x00b9 */
    /* JADX WARN: Code duplicated, block: B:47:0x00bf */
    /* JADX WARN: Code duplicated, block: B:49:0x00c8 */
    /* JADX WARN: Code duplicated, block: B:52:0x00f6 */
    /* JADX WARN: Code duplicated, block: B:53:0x00fb */
    /* JADX WARN: Code duplicated, block: B:56:0x0109 */
    /* JADX WARN: Code duplicated, block: B:58:0x010f */
    /* JADX WARN: Code duplicated, block: B:60:0x011a */
    /* JADX WARN: Code duplicated, block: B:62:0x011e */
    /* JADX WARN: Instruction removed from duplicated block: B:49:0x00c8, please report this as an issue */
    private final int zzg(zzadu zzaduVar) throws IOException {
        int iZzf;
        int i;
        int iZzg;
        zzaig zzaigVarZzb;
        zzaeh zzaehVar;
        long jZzf;
        long jZzd;
        long jZza;
        long j;
        int i2;
        zzaie zzahzVar;
        long j2;
        long j3;
        int i3;
        int i4;
        zzaib zzaibVarZzb;
        zzaie zzahzVar2;
        long jZzs;
        if (this.zzi == 0) {
            try {
                zzm(zzaduVar, false);
            } catch (EOFException unused) {
                return -1;
            }
        }
        if (this.zzp == null) {
            zzael zzaelVar = this.zzb;
            zzen zzenVar = new zzen(zzaelVar.zzc);
            zzaduVar.zzh(zzenVar.zzN(), 0, zzaelVar.zzc);
            int i5 = 21;
            if ((zzaelVar.zza & 1) != 0) {
                if (zzaelVar.zze != 1) {
                    i5 = 36;
                }
            } else if (zzaelVar.zze == 1) {
                i5 = 13;
            }
            if (zzenVar.zzd() >= i5 + 4) {
                zzenVar.zzL(i5);
                iZzg = zzenVar.zzg();
                if (iZzg != 1483304551) {
                    if (iZzg == 1231971951) {
                        iZzg = 1231971951;
                    } else if (zzenVar.zzd() >= 40) {
                        zzenVar.zzL(36);
                        if (zzenVar.zzg() == 1447187017) {
                            iZzg = 1447187017;
                        } else {
                            iZzg = 0;
                        }
                    } else {
                        iZzg = 0;
                    }
                }
            } else if (zzenVar.zzd() >= 40) {
                zzenVar.zzL(36);
                if (zzenVar.zzg() == 1447187017) {
                    iZzg = 1447187017;
                } else {
                    iZzg = 0;
                }
            } else {
                iZzg = 0;
            }
            if (iZzg == 1231971951) {
                zzaigVarZzb = zzaig.zzb(zzaelVar, zzenVar);
                zzaehVar = this.zzc;
                if (!zzaehVar.zza() && (i3 = zzaigVarZzb.zzd) != -1 && (i4 = zzaigVarZzb.zze) != -1) {
                    zzaehVar.zza = i3;
                    zzaehVar.zzb = i4;
                }
                jZzf = zzaduVar.zzf();
                if (zzaduVar.zzd() != -1) {
                    j2 = zzaigVarZzb.zzc;
                    if (j2 != -1) {
                        j3 = j2 + jZzf;
                        if (zzaduVar.zzd() != j3) {
                            zzea.zze("Mp3Extractor", "Data size mismatch between stream (" + zzaduVar.zzd() + ") and Xing frame (" + j3 + "), using Xing value.");
                        }
                    }
                }
                zzaduVar.zzk(zzaelVar.zzc);
                if (iZzg == 1483304551) {
                    zzahzVar = zzaih.zzb(zzaigVarZzb, jZzf);
                } else {
                    jZzd = zzaduVar.zzd();
                    jZza = zzaigVarZzb.zza();
                    if (jZza == -9223372036854775807L) {
                        zzahzVar = null;
                    } else {
                        j = zzaigVarZzb.zzc;
                        if (j != -1) {
                            jZzd = jZzf + j;
                            i2 = zzaigVarZzb.zza.zzc;
                            long j4 = j - ((long) i2);
                            zzahzVar = new zzahz(jZzd, jZzf + ((long) zzaigVarZzb.zza.zzc), zzgbi.zzb(zzex.zzu(j4, 8000000L, jZza, RoundingMode.HALF_UP)), zzgbi.zzb(zzgbd.zzb(j4, zzaigVarZzb.zzb, RoundingMode.HALF_UP)), false);
                        } else if (jZzd != -1) {
                            j = jZzd - jZzf;
                            i2 = zzaigVarZzb.zza.zzc;
                            long j5 = j - ((long) i2);
                            zzahzVar = new zzahz(jZzd, jZzf + ((long) zzaigVarZzb.zza.zzc), zzgbi.zzb(zzex.zzu(j5, 8000000L, jZza, RoundingMode.HALF_UP)), zzgbi.zzb(zzgbd.zzb(j5, zzaigVarZzb.zzb, RoundingMode.HALF_UP)), false);
                        } else {
                            zzahzVar = null;
                        }
                    }
                }
            } else if (iZzg == 1447187017) {
                zzahzVar = zzaif.zzb(zzaduVar.zzd(), zzaduVar.zzf(), zzaelVar, zzenVar);
                zzaduVar.zzk(zzaelVar.zzc);
            } else if (iZzg != 1483304551) {
                zzaduVar.zzj();
                zzahzVar = null;
            } else {
                zzaigVarZzb = zzaig.zzb(zzaelVar, zzenVar);
                zzaehVar = this.zzc;
                if (!zzaehVar.zza()) {
                    zzaehVar.zza = i3;
                    zzaehVar.zzb = i4;
                }
                jZzf = zzaduVar.zzf();
                if (zzaduVar.zzd() != -1) {
                    j2 = zzaigVarZzb.zzc;
                    if (j2 != -1) {
                        j3 = j2 + jZzf;
                        if (zzaduVar.zzd() != j3) {
                            zzea.zze("Mp3Extractor", "Data size mismatch between stream (" + zzaduVar.zzd() + ") and Xing frame (" + j3 + "), using Xing value.");
                        }
                    }
                }
                zzaduVar.zzk(zzaelVar.zzc);
                if (iZzg == 1483304551) {
                    zzahzVar = zzaih.zzb(zzaigVarZzb, jZzf);
                } else {
                    jZzd = zzaduVar.zzd();
                    jZza = zzaigVarZzb.zza();
                    if (jZza == -9223372036854775807L) {
                        zzahzVar = null;
                    } else {
                        j = zzaigVarZzb.zzc;
                        if (j != -1) {
                            jZzd = jZzf + j;
                            i2 = zzaigVarZzb.zza.zzc;
                            long j6 = j - ((long) i2);
                            zzahzVar = new zzahz(jZzd, jZzf + ((long) zzaigVarZzb.zza.zzc), zzgbi.zzb(zzex.zzu(j6, 8000000L, jZza, RoundingMode.HALF_UP)), zzgbi.zzb(zzgbd.zzb(j6, zzaigVarZzb.zzb, RoundingMode.HALF_UP)), false);
                        } else if (jZzd != -1) {
                            j = jZzd - jZzf;
                            i2 = zzaigVarZzb.zza.zzc;
                            long j7 = j - ((long) i2);
                            zzahzVar = new zzahz(jZzd, jZzf + ((long) zzaigVarZzb.zza.zzc), zzgbi.zzb(zzex.zzu(j7, 8000000L, jZza, RoundingMode.HALF_UP)), zzgbi.zzb(zzgbd.zzb(j7, zzaigVarZzb.zzb, RoundingMode.HALF_UP)), false);
                        } else {
                            zzahzVar = null;
                        }
                    }
                }
            }
            zzav zzavVar = this.zzj;
            long jZzf2 = zzaduVar.zzf();
            if (zzavVar == null) {
                zzaibVarZzb = null;
                break;
            }
            int iZza = zzavVar.zza();
            int i6 = 0;
            while (true) {
                if (i6 >= iZza) {
                    zzaibVarZzb = null;
                    break;
                }
                zzau zzauVarZzb = zzavVar.zzb(i6);
                if (zzauVarZzb instanceof zzahg) {
                    zzahg zzahgVar = (zzahg) zzauVarZzb;
                    int iZza2 = zzavVar.zza();
                    int i7 = 0;
                    while (true) {
                        if (i7 >= iZza2) {
                            jZzs = -9223372036854775807L;
                            break;
                        }
                        zzau zzauVarZzb2 = zzavVar.zzb(i7);
                        if (zzauVarZzb2 instanceof zzahi) {
                            zzahi zzahiVar = (zzahi) zzauVarZzb2;
                            if (zzahiVar.zzf.equals("TLEN")) {
                                jZzs = zzex.zzs(Long.parseLong((String) zzahiVar.zzb.get(0)));
                                break;
                            }
                        }
                        i7++;
                    }
                    zzaibVarZzb = zzaib.zzb(jZzf2, zzahgVar, jZzs);
                    break;
                }
                i6++;
            }
            if (this.zzq) {
                zzahzVar2 = new zzaid();
            } else {
                if (zzaibVarZzb != null) {
                    zzahzVar = zzaibVarZzb;
                } else if (zzahzVar == null) {
                    zzahzVar = null;
                }
                if (zzahzVar == null) {
                    zzen zzenVar2 = this.zza;
                    zzaduVar.zzh(zzenVar2.zzN(), 0, 4);
                    zzenVar2.zzL(0);
                    zzaelVar.zza(zzenVar2.zzg());
                    zzahzVar2 = new zzahz(zzaduVar.zzd(), zzaduVar.zzf(), zzaelVar.zzf, zzaelVar.zzc, false);
                } else {
                    zzahzVar2 = zzahzVar;
                }
                this.zzg.zzl(zzahzVar2.zza());
            }
            this.zzp = zzahzVar2;
            this.zzf.zzP(zzahzVar2);
            zzx zzxVar = new zzx();
            zzxVar.zzG("audio/mpeg");
            zzxVar.zzah(zzaelVar.zzb);
            zzxVar.zzX(4096);
            zzxVar.zzD(zzaelVar.zze);
            zzxVar.zzai(zzaelVar.zzd);
            zzaeh zzaehVar2 = this.zzc;
            zzxVar.zzM(zzaehVar2.zza);
            zzxVar.zzN(zzaehVar2.zzb);
            zzxVar.zzaa(this.zzj);
            if (this.zzp.zzc() != -2147483647) {
                zzxVar.zzC(this.zzp.zzc());
            }
            this.zzh.zzm(zzxVar.zzan());
            this.zzm = zzaduVar.zzf();
        } else {
            long j8 = this.zzm;
            if (j8 != 0) {
                long jZzf3 = zzaduVar.zzf();
                if (jZzf3 < j8) {
                    zzaduVar.zzk((int) (j8 - jZzf3));
                }
            }
        }
        int i8 = this.zzo;
        if (i8 == 0) {
            zzaduVar.zzj();
            if (zzl(zzaduVar)) {
                return -1;
            }
            zzen zzenVar3 = this.zza;
            zzenVar3.zzL(0);
            int iZzg2 = zzenVar3.zzg();
            if (!zzk(iZzg2, this.zzi) || zzaem.zzb(iZzg2) == -1) {
                zzaduVar.zzk(1);
                this.zzi = 0;
            } else {
                zzael zzaelVar2 = this.zzb;
                zzaelVar2.zza(iZzg2);
                if (this.zzk == -9223372036854775807L) {
                    this.zzk = this.zzp.zze(zzaduVar.zzf());
                }
                i8 = zzaelVar2.zzc;
                this.zzo = i8;
                this.zzn = zzaduVar.zzf() + ((long) i8);
                zzaie zzaieVar = this.zzp;
                if (zzaieVar instanceof zzaia) {
                    zzh(this.zzl + ((long) zzaelVar2.zzg));
                    throw null;
                }
                iZzf = this.zzh.zzf(zzaduVar, i8, true);
                if (iZzf == -1) {
                    return -1;
                }
                i = this.zzo - iZzf;
                this.zzo = i;
                if (i <= 0) {
                    zzaez zzaezVar = this.zzh;
                    long jZzh = zzh(this.zzl);
                    zzael zzaelVar3 = this.zzb;
                    zzaezVar.zzt(jZzh, 1, zzaelVar3.zzc, 0, null);
                    this.zzl += (long) zzaelVar3.zzg;
                    this.zzo = 0;
                    return 0;
                }
            }
        } else {
            iZzf = this.zzh.zzf(zzaduVar, i8, true);
            if (iZzf == -1) {
                return -1;
            }
            i = this.zzo - iZzf;
            this.zzo = i;
            if (i <= 0) {
                zzaez zzaezVar2 = this.zzh;
                long jZzh2 = zzh(this.zzl);
                zzael zzaelVar4 = this.zzb;
                zzaezVar2.zzt(jZzh2, 1, zzaelVar4.zzc, 0, null);
                this.zzl += (long) zzaelVar4.zzg;
                this.zzo = 0;
                return 0;
            }
        }
        return 0;
    }

    private final long zzh(long j) {
        return this.zzk + ((j * 1000000) / ((long) this.zzb.zzd));
    }

    private final void zzj() {
        zzaie zzaieVar = this.zzp;
        if ((zzaieVar instanceof zzahz) && zzaieVar.zzh()) {
            long j = this.zzn;
            if (j == -1 || j == this.zzp.zzd()) {
                return;
            }
            zzahz zzahzVarZzf = ((zzahz) this.zzp).zzf(this.zzn);
            this.zzp = zzahzVarZzf;
            zzadw zzadwVar = this.zzf;
            zzadwVar.getClass();
            zzadwVar.zzP(zzahzVarZzf);
            this.zzg.getClass();
            this.zzp.zza();
        }
    }

    private final boolean zzl(zzadu zzaduVar) throws IOException {
        zzaie zzaieVar = this.zzp;
        if (zzaieVar != null) {
            long jZzd = zzaieVar.zzd();
            if (jZzd != -1 && zzaduVar.zze() > jZzd - 4) {
                return true;
            }
        }
        try {
            return !zzaduVar.zzm(this.zza.zzN(), 0, 4, true);
        } catch (EOFException unused) {
            return true;
        }
    }

    public final int zzb(zzadu zzaduVar, zzaep zzaepVar) throws IOException {
        zzdd.zzb(this.zzg);
        String str = zzex.zza;
        int iZzg = zzg(zzaduVar);
        if (iZzg == -1 && (this.zzp instanceof zzaia)) {
            if (this.zzp.zza() != zzh(this.zzl)) {
                throw null;
            }
        }
        return iZzg;
    }

    public final void zze(zzadw zzadwVar) {
        this.zzf = zzadwVar;
        zzaez zzaezVarZzw = zzadwVar.zzw(0, 1);
        this.zzg = zzaezVarZzw;
        this.zzh = zzaezVarZzw;
        this.zzf.zzG();
    }

    public zzaic(int i) {
        this.zza = new zzen(10);
        this.zzb = new zzael();
        this.zzc = new zzaeh();
        this.zzk = -9223372036854775807L;
        this.zzd = new zzaej();
        zzadp zzadpVar = new zzadp();
        this.zze = zzadpVar;
        this.zzh = zzadpVar;
        this.zzn = -1L;
    }

    private final boolean zzm(zzadu zzaduVar, boolean z) throws IOException {
        int iZze;
        int iZzb;
        int i;
        zzaduVar.zzj();
        int i2 = 0;
        if (zzaduVar.zzf() == 0) {
            zzav zzavVarZza = this.zzd.zza(zzaduVar, null);
            this.zzj = zzavVarZza;
            if (zzavVarZza != null) {
                this.zzc.zzb(zzavVarZza);
            }
            iZze = (int) zzaduVar.zze();
            if (!z) {
                zzaduVar.zzk(iZze);
            }
        } else {
            iZze = 0;
        }
        int i3 = 0;
        int i4 = 0;
        while (true) {
            if (zzl(zzaduVar)) {
                if (i3 > 0) {
                    break;
                }
                zzj();
                throw new EOFException();
            }
            zzen zzenVar = this.zza;
            zzenVar.zzL(0);
            int iZzg = zzenVar.zzg();
            if ((i2 != 0 && !zzk(iZzg, i2)) || (iZzb = zzaem.zzb(iZzg)) == -1) {
                if (true != z) {
                    i = 131072;
                } else {
                    i = 32768;
                }
                int i5 = i4 + 1;
                if (i4 == i) {
                    if (z) {
                        return false;
                    }
                    zzj();
                    throw new EOFException();
                }
                if (z) {
                    zzaduVar.zzj();
                    zzaduVar.zzg(iZze + i5);
                } else {
                    zzaduVar.zzk(1);
                }
                i2 = 0;
                i4 = i5;
                i3 = 0;
            } else {
                i3++;
                if (i3 == 1) {
                    this.zzb.zza(iZzg);
                    i2 = iZzg;
                } else if (i3 == 4) {
                    break;
                }
                zzaduVar.zzg(iZzb - 4);
            }
        }
        if (z) {
            zzaduVar.zzk(iZze + i4);
        } else {
            zzaduVar.zzj();
        }
        this.zzi = i2;
        return true;
    }

    public final /* synthetic */ List zzd() {
        return zzfyf.zzn();
    }
}
