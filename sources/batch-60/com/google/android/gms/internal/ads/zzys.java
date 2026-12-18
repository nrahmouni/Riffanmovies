package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import com.google.protobuf.k0;
import java.util.Objects;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
final class zzys extends zzyp {
    private final boolean zze;
    private final zzyi zzf;
    private final boolean zzg;
    private final boolean zzh;
    private final boolean zzi;
    private final int zzj;
    private final int zzk;
    private final int zzl;
    private final int zzm;
    private final int zzn;
    private final int zzo;
    private final boolean zzp;
    private final int zzq;
    private final int zzr;
    private final boolean zzs;
    private final boolean zzt;
    private final int zzu;

    @Override // com.google.android.gms.internal.ads.zzyp
    public final int zzb() {
        return this.zzr;
    }

    public static /* synthetic */ int zza(zzys zzysVar, zzys zzysVar2) {
        zzfzq zzfzqVarZza = (zzysVar.zze && zzysVar.zzh) ? zzyu.zzc : zzyu.zzc.zza();
        zzfxu zzfxuVarZzj = zzfxu.zzj();
        boolean z = ((zzbr) zzysVar.zzf).zzB;
        return zzfxuVarZzj.zzc(Integer.valueOf(zzysVar.zzk), Integer.valueOf(zzysVar2.zzk), zzfzqVarZza).zzc(Integer.valueOf(zzysVar.zzj), Integer.valueOf(zzysVar2.zzj), zzfzqVarZza).zza();
    }

    @Override // com.google.android.gms.internal.ads.zzyp
    public final /* bridge */ /* synthetic */ boolean zzc(zzyp zzypVar) {
        zzys zzysVar = (zzys) zzypVar;
        if (!Objects.equals(this.zzd.zzo, zzysVar.zzd.zzo)) {
            return false;
        }
        boolean z = this.zzf.zzJ;
        return this.zzs == zzysVar.zzs && this.zzt == zzysVar.zzt;
    }

    /* JADX WARN: Code duplicated, block: B:119:0x0173 */
    /* JADX WARN: Code duplicated, block: B:25:0x003e */
    /* JADX WARN: Code duplicated, block: B:42:0x0064 */
    /* JADX WARN: Code duplicated, block: B:87:0x011b */
    public zzys(int i, zzbm zzbmVar, int i2, zzyi zzyiVar, int i3, @Nullable String str, int i4, boolean z) {
        int i5;
        boolean z2;
        boolean z3;
        boolean z4;
        int i6;
        int iZzc;
        boolean z5;
        boolean z6;
        boolean z7;
        boolean z8;
        byte b;
        boolean z9;
        zzz zzzVar;
        int i7;
        int i8;
        int i9;
        zzz zzzVar2;
        int i10;
        int i11;
        int i12;
        super(i, zzbmVar, i2);
        this.zzf = zzyiVar;
        int i13 = 1;
        if (true != zzyiVar.zzI) {
            i5 = 16;
        } else {
            i5 = 24;
        }
        if (z && (((i10 = (zzzVar2 = this.zzd).zzv) == -1 || i10 <= ((zzbr) zzyiVar).zza) && ((i11 = zzzVar2.zzw) == -1 || i11 <= ((zzbr) zzyiVar).zzb))) {
            float f = zzzVar2.zzz;
            if ((f == -1.0f || f <= ((zzbr) zzyiVar).zzc) && ((i12 = zzzVar2.zzj) == -1 || i12 <= ((zzbr) zzyiVar).zzd)) {
                z2 = true;
            } else {
                z2 = false;
            }
        } else {
            z2 = false;
        }
        this.zze = z2;
        if (z && (((i7 = (zzzVar = this.zzd).zzv) == -1 || i7 >= 0) && ((i8 = zzzVar.zzw) == -1 || i8 >= 0))) {
            float f2 = zzzVar.zzz;
            if ((f2 == -1.0f || f2 >= 0.0f) && ((i9 = zzzVar.zzj) == -1 || i9 >= 0)) {
                z3 = true;
            } else {
                z3 = false;
            }
        } else {
            z3 = false;
        }
        this.zzg = z3;
        this.zzh = zzmb.zza(i3, false);
        zzz zzzVar3 = this.zzd;
        float f3 = zzzVar3.zzz;
        if (f3 != -1.0f && f3 >= 10.0f) {
            z4 = true;
        } else {
            z4 = false;
        }
        this.zzi = z4;
        this.zzj = zzzVar3.zzj;
        this.zzk = zzzVar3.zza();
        int i14 = 0;
        while (true) {
            int size = ((zzbr) zzyiVar).zzn.size();
            i6 = k0.READ_DONE;
            if (i14 < size) {
                iZzc = zzyu.zzc(this.zzd, (String) ((zzbr) zzyiVar).zzn.get(i14), false);
                if (iZzc > 0) {
                    break;
                } else {
                    i14++;
                }
            } else {
                iZzc = 0;
                i14 = Integer.MAX_VALUE;
                break;
            }
        }
        this.zzm = i14;
        this.zzn = iZzc;
        this.zzo = zzyu.zzb(this.zzd.zzf, 0);
        int i15 = this.zzd.zzf;
        if (i15 != 0 && (i15 & 1) == 0) {
            z5 = false;
        } else {
            z5 = true;
        }
        this.zzp = z5;
        if (zzyu.zzh(str) == null) {
            z6 = true;
        } else {
            z6 = false;
        }
        this.zzq = zzyu.zzc(this.zzd, str, z6);
        for (int i16 = 0; i16 < ((zzbr) zzyiVar).zzm.size(); i16++) {
            String str2 = this.zzd.zzo;
            if (str2 != null && str2.equals(((zzbr) zzyiVar).zzm.get(i16))) {
                i6 = i16;
                break;
            }
        }
        this.zzl = i6;
        if ((i3 & 384) == 128) {
            z7 = true;
        } else {
            z7 = false;
        }
        this.zzs = z7;
        if ((i3 & 64) == 64) {
            z8 = true;
        } else {
            z8 = false;
        }
        this.zzt = z8;
        zzz zzzVar4 = this.zzd;
        String str3 = zzzVar4.zzo;
        int i17 = 4;
        if (str3 == null) {
            i17 = 0;
        } else {
            switch (str3) {
                case "video/dolby-vision":
                    b = 0;
                    break;
                case "video/av01":
                    b = 1;
                    break;
                case "video/hevc":
                    b = 2;
                    break;
                case "video/avc":
                    b = 4;
                    break;
                case "video/x-vnd.on2.vp9":
                    b = 3;
                    break;
                default:
                    b = -1;
                    break;
            }
            if (b != 0) {
                if (b != 1) {
                    if (b != 2) {
                        if (b != 3) {
                            if (b != 4) {
                                i17 = 0;
                            } else {
                                i17 = 1;
                            }
                        } else {
                            i17 = 2;
                        }
                    } else {
                        i17 = 3;
                    }
                }
            } else {
                i17 = 5;
            }
        }
        this.zzu = i17;
        if ((zzzVar4.zzf & 16384) != 0) {
            i13 = 0;
        } else {
            zzyi zzyiVar2 = this.zzf;
            if (!zzmb.zza(i3, zzyiVar2.zzR) || (!(z9 = this.zze) && !zzyiVar2.zzG)) {
                i13 = 0;
            } else if (zzmb.zza(i3, false) && this.zzg && z9 && zzzVar4.zzj != -1 && (i5 & i3) != 0) {
                i13 = 2;
            }
        }
        this.zzr = i13;
    }

    public static /* synthetic */ int zzd(zzys zzysVar, zzys zzysVar2) {
        zzfxu zzfxuVarZzc = zzfxu.zzj().zzd(zzysVar.zzh, zzysVar2.zzh).zzc(Integer.valueOf(zzysVar.zzm), Integer.valueOf(zzysVar2.zzm), zzfzq.zzc().zza()).zzb(zzysVar.zzn, zzysVar2.zzn).zzb(zzysVar.zzo, zzysVar2.zzo).zzd(zzysVar.zzp, zzysVar2.zzp).zzb(zzysVar.zzq, zzysVar2.zzq).zzd(zzysVar.zzi, zzysVar2.zzi).zzd(zzysVar.zze, zzysVar2.zze).zzd(zzysVar.zzg, zzysVar2.zzg).zzc(Integer.valueOf(zzysVar.zzl), Integer.valueOf(zzysVar2.zzl), zzfzq.zzc().zza());
        boolean z = zzysVar.zzs;
        zzfxu zzfxuVarZzd = zzfxuVarZzc.zzd(z, zzysVar2.zzs);
        boolean z2 = zzysVar.zzt;
        zzfxu zzfxuVarZzd2 = zzfxuVarZzd.zzd(z2, zzysVar2.zzt);
        if (z && z2) {
            zzfxuVarZzd2 = zzfxuVarZzd2.zzb(zzysVar.zzu, zzysVar2.zzu);
        }
        return zzfxuVarZzd2.zza();
    }
}
