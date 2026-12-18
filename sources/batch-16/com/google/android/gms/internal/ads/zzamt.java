package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import java.util.Arrays;
import java.util.Collections;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public final class zzamt implements zzamx {
    private static final byte[] zza = {73, 68, 51};
    private final boolean zzb;

    @Nullable
    private final String zze;
    private final int zzf;
    private final String zzg;
    private String zzh;
    private zzaez zzi;
    private zzaez zzj;
    private int zzk;
    private int zzl;
    private int zzm;
    private boolean zzn;
    private boolean zzo;
    private int zzr;
    private boolean zzs;
    private int zzu;
    private zzaez zzw;
    private long zzx;
    private final zzem zzc = new zzem(new byte[7], 7);
    private final zzen zzd = new zzen(Arrays.copyOf(zza, 10));
    private int zzp = -1;
    private int zzq = -1;
    private long zzt = -9223372036854775807L;
    private long zzv = -9223372036854775807L;

    public static boolean zzf(int i) {
        return (i & 65526) == 65520;
    }

    private final void zzg() {
        this.zzo = false;
        zzh();
    }

    private final void zzh() {
        this.zzk = 0;
        this.zzl = 0;
        this.zzm = 256;
    }

    private final void zzi() {
        this.zzk = 3;
        this.zzl = 0;
    }

    private final void zzj(zzaez zzaezVar, long j, int i, int i2) {
        this.zzk = 4;
        this.zzl = i;
        this.zzw = zzaezVar;
        this.zzx = j;
        this.zzu = i2;
    }

    private static final boolean zzl(byte b, byte b2) {
        return zzf((b2 & 255) | 65280);
    }

    @Override // com.google.android.gms.internal.ads.zzamx
    public final void zzc(boolean z) {
    }

    @Override // com.google.android.gms.internal.ads.zzamx
    public final void zzd(long j, int i) {
        this.zzv = j;
    }

    /* JADX WARN: Code duplicated, block: B:105:0x0265 */
    /* JADX WARN: Code duplicated, block: B:107:0x0269 */
    /* JADX WARN: Code duplicated, block: B:109:0x026d */
    /* JADX WARN: Code duplicated, block: B:111:0x0271 */
    /* JADX WARN: Code duplicated, block: B:140:0x0282 */
    /* JADX WARN: Code duplicated, block: B:143:0x023b */
    /* JADX WARN: Code duplicated, block: B:144:0x023b */
    /* JADX WARN: Code duplicated, block: B:145:0x023b */
    /* JADX WARN: Code duplicated, block: B:163:0x02a1 */
    /* JADX WARN: Code duplicated, block: B:164:0x029b */
    /* JADX WARN: Code duplicated, block: B:165:0x0295 */
    /* JADX WARN: Code duplicated, block: B:166:0x027e */
    /* JADX WARN: Code duplicated, block: B:167:0x0275 */
    /* JADX WARN: Code duplicated, block: B:71:0x01f6 */
    /* JADX WARN: Code duplicated, block: B:73:0x0201 */
    /* JADX WARN: Code duplicated, block: B:75:0x020c */
    /* JADX WARN: Code duplicated, block: B:77:0x0210 */
    /* JADX WARN: Code duplicated, block: B:79:0x0214 */
    /* JADX WARN: Code duplicated, block: B:84:0x0223 */
    @Override // com.google.android.gms.internal.ads.zzamx
    public final void zza(zzen zzenVar) throws zzaz {
        int i;
        int i2;
        int i3;
        char c;
        boolean z;
        int i4;
        int iZzd;
        byte[] bArrZzN;
        int iZzd2;
        int i5;
        byte b;
        int i6;
        int i7;
        int i8;
        byte b2;
        this.zzi.getClass();
        String str = zzex.zza;
        while (zzenVar.zza() > 0) {
            int i9 = this.zzk;
            int i10 = 2;
            if (i9 == 0) {
                byte[] bArrZzN2 = zzenVar.zzN();
                int iZzc = zzenVar.zzc();
                int iZzd3 = zzenVar.zzd();
                while (true) {
                    if (iZzc < iZzd3) {
                        int i11 = iZzc + 1;
                        int i12 = bArrZzN2[iZzc] & 255;
                        if (this.zzm == 512 && zzl((byte) -1, (byte) i12)) {
                            if (!this.zzo) {
                                int i13 = i11 - 2;
                                zzenVar.zzL(i13 + 1);
                                zzem zzemVar = this.zzc;
                                if (zzm(zzenVar, zzemVar.zza, 1)) {
                                    zzemVar.zzl(4);
                                    int iZzd4 = zzemVar.zzd(1);
                                    int i14 = this.zzp;
                                    if (i14 == -1 || iZzd4 == i14) {
                                        if (this.zzq == -1) {
                                            if (zzm(zzenVar, zzemVar.zza, 4)) {
                                                zzemVar.zzl(14);
                                                iZzd = zzemVar.zzd(13);
                                                if (iZzd >= 7) {
                                                    bArrZzN = zzenVar.zzN();
                                                    iZzd2 = zzenVar.zzd();
                                                    i5 = i13 + iZzd;
                                                    if (i5 >= iZzd2) {
                                                        b = bArrZzN[i5];
                                                        if (b == -1) {
                                                            i8 = i5 + 1;
                                                            if (i8 != iZzd2) {
                                                                b2 = bArrZzN[i8];
                                                                if (zzl((byte) -1, b2) || ((b2 & 8) >> 3) != iZzd4) {
                                                                }
                                                            }
                                                        } else if (b == 73 || ((i6 = i5 + 1) != iZzd2 && (bArrZzN[i6] != 68 || ((i7 = i5 + 2) != iZzd2 && bArrZzN[i7] != 51)))) {
                                                        }
                                                    }
                                                }
                                            }
                                        } else if (zzm(zzenVar, zzemVar.zza, 1)) {
                                            zzemVar.zzl(i10);
                                            if (zzemVar.zzd(4) == this.zzq) {
                                                zzenVar.zzL(i13 + 2);
                                                if (zzm(zzenVar, zzemVar.zza, 4)) {
                                                    zzemVar.zzl(14);
                                                    iZzd = zzemVar.zzd(13);
                                                    if (iZzd >= 7) {
                                                        bArrZzN = zzenVar.zzN();
                                                        iZzd2 = zzenVar.zzd();
                                                        i5 = i13 + iZzd;
                                                        if (i5 >= iZzd2) {
                                                            b = bArrZzN[i5];
                                                            if (b == -1) {
                                                                i8 = i5 + 1;
                                                                if (i8 != iZzd2) {
                                                                    b2 = bArrZzN[i8];
                                                                    if (zzl((byte) -1, b2)) {
                                                                    }
                                                                }
                                                            } else if (b == 73) {
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                                i = this.zzm;
                                i2 = i | i12;
                                if (i2 != 329) {
                                    i3 = 2;
                                    c = 3;
                                    z = false;
                                    i4 = 768;
                                } else if (i2 != 511) {
                                    i3 = 2;
                                    c = 3;
                                    z = false;
                                    i4 = 512;
                                } else if (i2 != 836) {
                                    i3 = 2;
                                    c = 3;
                                    z = false;
                                    i4 = 1024;
                                } else if (i2 != 1075) {
                                    this.zzk = 2;
                                    this.zzl = 3;
                                    this.zzu = 0;
                                    this.zzd.zzL(0);
                                    zzenVar.zzL(i11);
                                } else if (i != 256) {
                                    this.zzm = 256;
                                    iZzc = i11 - 1;
                                    i10 = 2;
                                } else {
                                    i3 = 2;
                                    c = 3;
                                    z = false;
                                    iZzc = i11;
                                    i10 = i3;
                                }
                                this.zzm = i4;
                                iZzc = i11;
                                i10 = i3;
                            }
                            this.zzr = (i12 & 8) >> 3;
                            this.zzn = 1 == ((i12 & 1) ^ 1);
                            if (this.zzo) {
                                zzi();
                            } else {
                                this.zzk = 1;
                                this.zzl = 0;
                            }
                            zzenVar.zzL(i11);
                        } else {
                            i = this.zzm;
                            i2 = i | i12;
                            if (i2 != 329) {
                                i3 = 2;
                                c = 3;
                                z = false;
                                i4 = 768;
                            } else if (i2 != 511) {
                                i3 = 2;
                                c = 3;
                                z = false;
                                i4 = 512;
                            } else if (i2 != 836) {
                                i3 = 2;
                                c = 3;
                                z = false;
                                i4 = 1024;
                            } else if (i2 != 1075) {
                                this.zzk = 2;
                                this.zzl = 3;
                                this.zzu = 0;
                                this.zzd.zzL(0);
                                zzenVar.zzL(i11);
                            } else if (i != 256) {
                                this.zzm = 256;
                                iZzc = i11 - 1;
                                i10 = 2;
                            } else {
                                i3 = 2;
                                c = 3;
                                z = false;
                                iZzc = i11;
                                i10 = i3;
                            }
                            this.zzm = i4;
                            iZzc = i11;
                            i10 = i3;
                        }
                    } else {
                        zzenVar.zzL(iZzc);
                    }
                }
            } else if (i9 != 1) {
                if (i9 == 2) {
                    zzen zzenVar2 = this.zzd;
                    if (zzk(zzenVar, zzenVar2.zzN(), 10)) {
                        this.zzj.zzr(zzenVar2, 10);
                        zzenVar2.zzL(6);
                        zzj(this.zzj, 0L, 10, 10 + zzenVar2.zzl());
                    }
                } else if (i9 != 3) {
                    int iMin = Math.min(zzenVar.zza(), this.zzu - this.zzl);
                    this.zzw.zzr(zzenVar, iMin);
                    int i15 = this.zzl + iMin;
                    this.zzl = i15;
                    if (i15 == this.zzu) {
                        zzdd.zzf(this.zzv != -9223372036854775807L);
                        this.zzw.zzt(this.zzv, 1, this.zzu, 0, null);
                        this.zzv += this.zzx;
                        zzh();
                    }
                } else {
                    int i16 = true != this.zzn ? 5 : 7;
                    zzem zzemVar2 = this.zzc;
                    if (zzk(zzenVar, zzemVar2.zza, i16)) {
                        zzemVar2.zzl(0);
                        if (this.zzs) {
                            zzemVar2.zzn(10);
                        } else {
                            int iZzd5 = zzemVar2.zzd(2) + 1;
                            if (iZzd5 != 2) {
                                zzea.zzf("AdtsReader", "Detected audio object type: " + iZzd5 + ", but assuming AAC LC.");
                            }
                            zzemVar2.zzn(5);
                            int iZzd6 = zzemVar2.zzd(3);
                            int i17 = this.zzq;
                            byte[] bArr = {(byte) (((i17 >> 1) & 7) | 16), (byte) (((iZzd6 << 3) & 120) | ((i17 << 7) & 128))};
                            zzaco zzacoVarZza = zzacq.zza(bArr);
                            zzx zzxVar = new zzx();
                            zzxVar.zzS(this.zzh);
                            zzxVar.zzG(this.zzg);
                            zzxVar.zzah("audio/mp4a-latm");
                            zzxVar.zzE(zzacoVarZza.zzc);
                            zzxVar.zzD(zzacoVarZza.zzb);
                            zzxVar.zzai(zzacoVarZza.zza);
                            zzxVar.zzT(Collections.singletonList(bArr));
                            zzxVar.zzW(this.zze);
                            zzxVar.zzaf(this.zzf);
                            zzz zzzVarZzan = zzxVar.zzan();
                            this.zzt = 1024000000 / ((long) zzzVarZzan.zzH);
                            this.zzi.zzm(zzzVarZzan);
                            this.zzs = true;
                        }
                        zzemVar2.zzn(4);
                        int iZzd7 = zzemVar2.zzd(13) - 7;
                        if (this.zzn) {
                            iZzd7 -= 2;
                        }
                        zzj(this.zzi, this.zzt, 0, iZzd7);
                    }
                }
            } else if (zzenVar.zza() != 0) {
                zzem zzemVar3 = this.zzc;
                zzemVar3.zza[0] = zzenVar.zzN()[zzenVar.zzc()];
                zzemVar3.zzl(2);
                int iZzd8 = zzemVar3.zzd(4);
                int i18 = this.zzq;
                if (i18 == -1 || iZzd8 == i18) {
                    if (!this.zzo) {
                        this.zzo = true;
                        this.zzp = this.zzr;
                        this.zzq = iZzd8;
                    }
                    zzi();
                } else {
                    zzg();
                }
            }
        }
    }

    public zzamt(boolean z, @Nullable String str, int i, String str2) {
        this.zzb = z;
        this.zze = str;
        this.zzf = i;
        this.zzg = str2;
        zzh();
    }

    private final boolean zzk(zzen zzenVar, byte[] bArr, int i) {
        int iMin = Math.min(zzenVar.zza(), i - this.zzl);
        zzenVar.zzH(bArr, this.zzl, iMin);
        int i2 = this.zzl + iMin;
        this.zzl = i2;
        if (i2 == i) {
            return true;
        }
        return false;
    }

    private static final boolean zzm(zzen zzenVar, byte[] bArr, int i) {
        if (zzenVar.zza() < i) {
            return false;
        }
        zzenVar.zzH(bArr, 0, i);
        return true;
    }

    @Override // com.google.android.gms.internal.ads.zzamx
    public final void zzb(zzadw zzadwVar, zzaol zzaolVar) {
        zzaolVar.zzc();
        this.zzh = zzaolVar.zzb();
        zzaez zzaezVarZzw = zzadwVar.zzw(zzaolVar.zza(), 1);
        this.zzi = zzaezVarZzw;
        this.zzw = zzaezVarZzw;
        if (this.zzb) {
            zzaolVar.zzc();
            zzaez zzaezVarZzw2 = zzadwVar.zzw(zzaolVar.zza(), 5);
            this.zzj = zzaezVarZzw2;
            zzx zzxVar = new zzx();
            zzxVar.zzS(zzaolVar.zzb());
            zzxVar.zzG(this.zzg);
            zzxVar.zzah("application/id3");
            zzaezVarZzw2.zzm(zzxVar.zzan());
            return;
        }
        this.zzj = new zzadp();
    }

    @Override // com.google.android.gms.internal.ads.zzamx
    public final void zze() {
        this.zzv = -9223372036854775807L;
        zzg();
    }
}
