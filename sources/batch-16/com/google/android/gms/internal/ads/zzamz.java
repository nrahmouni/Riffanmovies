package com.google.android.gms.internal.ads;

import android.util.Pair;
import androidx.annotation.Nullable;
import java.util.Arrays;
import java.util.Collections;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public final class zzamz implements zzamx {
    private static final double[] zza = {23.976023976023978d, 24.0d, 25.0d, 29.97002997002997d, 30.0d, 50.0d, 59.94005994005994d, 60.0d};
    private String zzb;
    private zzaez zzc;

    @Nullable
    private final zzaop zzd;
    private final String zze;

    @Nullable
    private final zzen zzf;

    @Nullable
    private final zzanp zzg;
    private final boolean[] zzh = new boolean[4];
    private final zzamy zzi = new zzamy(128);
    private long zzj;
    private boolean zzk;
    private boolean zzl;
    private long zzm;
    private long zzn;
    private long zzo;
    private long zzp;
    private boolean zzq;
    private boolean zzr;

    @Override // com.google.android.gms.internal.ads.zzamx
    public final void zzd(long j, int i) {
        this.zzn = j;
    }

    /* JADX WARN: Code duplicated, block: B:37:0x00fa */
    /* JADX WARN: Code duplicated, block: B:40:0x0129 */
    @Override // com.google.android.gms.internal.ads.zzamx
    public final void zza(zzen zzenVar) {
        boolean z;
        boolean z2;
        int i;
        int i2;
        int i3;
        float f;
        int i4;
        long j;
        double d;
        int i5;
        int i6;
        zzdd.zzb(this.zzc);
        int iZzc = zzenVar.zzc();
        int iZzd = zzenVar.zzd();
        byte[] bArrZzN = zzenVar.zzN();
        this.zzj += (long) zzenVar.zza();
        this.zzc.zzr(zzenVar, zzenVar.zza());
        while (true) {
            int iZza = zzfv.zza(bArrZzN, iZzc, iZzd, this.zzh);
            if (iZza == iZzd) {
                break;
            }
            int i7 = iZza + 3;
            int i8 = zzenVar.zzN()[i7] & 255;
            int i9 = iZza - iZzc;
            if (!this.zzl) {
                if (i9 > 0) {
                    this.zzi.zza(bArrZzN, iZzc, iZza);
                }
                int i10 = i9 < 0 ? -i9 : 0;
                zzamy zzamyVar = this.zzi;
                if (zzamyVar.zzc(i8, i10)) {
                    String str = this.zzb;
                    str.getClass();
                    String str2 = this.zze;
                    byte[] bArrCopyOf = Arrays.copyOf(zzamyVar.zzc, zzamyVar.zza);
                    int i11 = bArrCopyOf[4] & 255;
                    int i12 = bArrCopyOf[5] & 255;
                    int i13 = (i11 << 4) | (i12 >> 4);
                    int i14 = (bArrCopyOf[7] & 240) >> 4;
                    int i15 = ((i12 & 15) << 8) | (bArrCopyOf[6] & 255);
                    if (i14 == 2) {
                        i2 = i15 * 4;
                        i3 = i13 * 3;
                    } else if (i14 != 3) {
                        if (i14 != 4) {
                            f = 1.0f;
                        } else {
                            i2 = i15 * 121;
                            i3 = i13 * 100;
                        }
                        zzx zzxVar = new zzx();
                        zzxVar.zzS(str);
                        zzxVar.zzG(str2);
                        zzxVar.zzah("video/mpeg2");
                        zzxVar.zzam(i13);
                        zzxVar.zzQ(i15);
                        zzxVar.zzad(f);
                        zzxVar.zzT(Collections.singletonList(bArrCopyOf));
                        zzz zzzVarZzan = zzxVar.zzan();
                        i4 = (bArrCopyOf[7] & 15) - 1;
                        j = 0;
                        if (i4 >= 0 && i4 < 8) {
                            d = zza[i4];
                            byte b = bArrCopyOf[zzamyVar.zzb + 9];
                            i5 = (b & 96) >> 5;
                            i6 = b & 31;
                            if (i5 != i6) {
                                d *= (((double) i5) + 1.0d) / ((double) (i6 + 1));
                            }
                            j = (long) (1000000.0d / d);
                        }
                        Pair pairCreate = Pair.create(zzzVarZzan, Long.valueOf(j));
                        this.zzc.zzm((zzz) pairCreate.first);
                        this.zzm = ((Long) pairCreate.second).longValue();
                        this.zzl = true;
                    } else {
                        i2 = i15 * 16;
                        i3 = i13 * 9;
                    }
                    f = i2 / i3;
                    zzx zzxVar2 = new zzx();
                    zzxVar2.zzS(str);
                    zzxVar2.zzG(str2);
                    zzxVar2.zzah("video/mpeg2");
                    zzxVar2.zzam(i13);
                    zzxVar2.zzQ(i15);
                    zzxVar2.zzad(f);
                    zzxVar2.zzT(Collections.singletonList(bArrCopyOf));
                    zzz zzzVarZzan2 = zzxVar2.zzan();
                    i4 = (bArrCopyOf[7] & 15) - 1;
                    j = 0;
                    if (i4 >= 0) {
                        d = zza[i4];
                        byte b2 = bArrCopyOf[zzamyVar.zzb + 9];
                        i5 = (b2 & 96) >> 5;
                        i6 = b2 & 31;
                        if (i5 != i6) {
                            d *= (((double) i5) + 1.0d) / ((double) (i6 + 1));
                        }
                        j = (long) (1000000.0d / d);
                    }
                    Pair pairCreate2 = Pair.create(zzzVarZzan2, Long.valueOf(j));
                    this.zzc.zzm((zzz) pairCreate2.first);
                    this.zzm = ((Long) pairCreate2.second).longValue();
                    this.zzl = true;
                }
            }
            zzanp zzanpVar = this.zzg;
            if (zzanpVar != null) {
                if (i9 > 0) {
                    zzanpVar.zza(bArrZzN, iZzc, iZza);
                    i = 0;
                } else {
                    i = -i9;
                }
                if (zzanpVar.zzd(i)) {
                    int iZzc2 = zzfv.zzc(zzanpVar.zza, zzanpVar.zzb);
                    zzen zzenVar2 = this.zzf;
                    String str3 = zzex.zza;
                    zzenVar2.zzJ(zzanpVar.zza, iZzc2);
                    this.zzd.zzb(this.zzp, zzenVar2);
                }
                if (i8 == 178) {
                    if (zzenVar.zzN()[iZza + 2] == 1) {
                        zzanpVar.zzc(178);
                    }
                    i8 = 178;
                }
            }
            if (i8 == 0 || i8 == 179) {
                int i16 = iZzd - iZza;
                if (this.zzr && this.zzl) {
                    long j2 = this.zzp;
                    if (j2 != -9223372036854775807L) {
                        this.zzc.zzt(j2, this.zzq ? 1 : 0, ((int) (this.zzj - this.zzo)) - i16, i16, null);
                    }
                }
                if (!this.zzk || this.zzr) {
                    this.zzo = this.zzj - ((long) i16);
                    long j3 = this.zzn;
                    if (j3 == -9223372036854775807L) {
                        long j4 = this.zzp;
                        j3 = j4 != -9223372036854775807L ? j4 + this.zzm : -9223372036854775807L;
                    }
                    this.zzp = j3;
                    z = false;
                    this.zzq = false;
                    this.zzn = -9223372036854775807L;
                    z2 = true;
                    this.zzk = true;
                } else {
                    z = false;
                    z2 = true;
                }
                this.zzr = i8 == 0 ? z2 : z;
            } else if (i8 == 184) {
                this.zzq = true;
            }
            iZzc = i7;
        }
        if (!this.zzl) {
            this.zzi.zza(bArrZzN, iZzc, iZzd);
        }
        zzanp zzanpVar2 = this.zzg;
        if (zzanpVar2 != null) {
            zzanpVar2.zza(bArrZzN, iZzc, iZzd);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzamx
    public final void zzc(boolean z) {
        zzdd.zzb(this.zzc);
        if (z) {
            boolean z2 = this.zzq;
            long j = this.zzj - this.zzo;
            this.zzc.zzt(this.zzp, z2 ? 1 : 0, (int) j, 0, null);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzamx
    public final void zze() {
        zzfv.zzi(this.zzh);
        this.zzi.zzb();
        zzanp zzanpVar = this.zzg;
        if (zzanpVar != null) {
            zzanpVar.zzb();
        }
        this.zzj = 0L;
        this.zzk = false;
        this.zzn = -9223372036854775807L;
        this.zzp = -9223372036854775807L;
    }

    public zzamz(@Nullable zzaop zzaopVar, String str) {
        zzen zzenVar;
        this.zzd = zzaopVar;
        this.zze = str;
        if (zzaopVar != null) {
            this.zzg = new zzanp(178, 128);
            zzenVar = new zzen();
        } else {
            zzenVar = null;
            this.zzg = null;
        }
        this.zzf = zzenVar;
        this.zzn = -9223372036854775807L;
        this.zzp = -9223372036854775807L;
    }

    @Override // com.google.android.gms.internal.ads.zzamx
    public final void zzb(zzadw zzadwVar, zzaol zzaolVar) {
        zzaolVar.zzc();
        this.zzb = zzaolVar.zzb();
        this.zzc = zzadwVar.zzw(zzaolVar.zza(), 2);
        zzaop zzaopVar = this.zzd;
        if (zzaopVar != null) {
            zzaopVar.zzc(zzadwVar, zzaolVar);
        }
    }
}
