package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import com.google.protobuf.k0;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
final class zzyn extends zzyp implements Comparable {
    private final int zze;
    private final boolean zzf;
    private final boolean zzg;
    private final boolean zzh;
    private final int zzi;
    private final int zzj;
    private final int zzk;
    private final int zzl;
    private final boolean zzm;

    @Override // com.google.android.gms.internal.ads.zzyp
    public final int zzb() {
        return this.zze;
    }

    @Override // com.google.android.gms.internal.ads.zzyp
    public final /* bridge */ /* synthetic */ boolean zzc(zzyp zzypVar) {
        return false;
    }

    public zzyn(int i, zzbm zzbmVar, int i2, zzyi zzyiVar, int i3, @Nullable String str, @Nullable String str2) {
        boolean z;
        boolean z2;
        zzfyf zzfyfVarZzo;
        int iZzc;
        int i4;
        boolean z3;
        boolean z4;
        boolean z5;
        super(i, zzbmVar, i2);
        int i5 = 0;
        this.zzf = zzmb.zza(i3, false);
        int i6 = this.zzd.zze;
        int i7 = ((zzbr) zzyiVar).zzy;
        if (1 != (i6 & 1)) {
            z = false;
        } else {
            z = true;
        }
        this.zzg = z;
        if ((i6 & 2) != 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.zzh = z2;
        if (str2 != null) {
            zzfyfVarZzo = zzfyf.zzo(str2);
        } else if (((zzbr) zzyiVar).zzv.isEmpty()) {
            zzfyfVarZzo = zzfyf.zzo("");
        } else {
            zzfyfVarZzo = ((zzbr) zzyiVar).zzv;
        }
        int i8 = 0;
        while (true) {
            if (i8 < zzfyfVarZzo.size()) {
                iZzc = zzyu.zzc(this.zzd, (String) zzfyfVarZzo.get(i8), false);
                if (iZzc > 0) {
                    break;
                } else {
                    i8++;
                }
            } else {
                i8 = k0.READ_DONE;
                iZzc = 0;
                break;
            }
        }
        this.zzi = i8;
        this.zzj = iZzc;
        if (str2 != null) {
            i4 = 1088;
        } else {
            i4 = 0;
        }
        int iZzb = zzyu.zzb(this.zzd.zzf, i4);
        this.zzk = iZzb;
        if ((1088 & this.zzd.zzf) != 0) {
            z3 = true;
        } else {
            z3 = false;
        }
        this.zzm = z3;
        if (zzyu.zzh(str) == null) {
            z4 = true;
        } else {
            z4 = false;
        }
        int iZzc2 = zzyu.zzc(this.zzd, str, z4);
        this.zzl = iZzc2;
        if (iZzc <= 0 && ((!((zzbr) zzyiVar).zzv.isEmpty() || iZzb <= 0) && !this.zzg && (!this.zzh || iZzc2 <= 0))) {
            z5 = false;
        } else {
            z5 = true;
        }
        if (zzmb.zza(i3, zzyiVar.zzR) && z5) {
            i5 = 1;
        }
        this.zze = i5;
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: zza, reason: from bridge method before code generation */
    public final int compareTo(zzyn zzynVar) {
        zzfzq zzfzqVarZza;
        zzfxu zzfxuVarZzc = zzfxu.zzj().zzd(this.zzf, zzynVar.zzf).zzc(Integer.valueOf(this.zzi), Integer.valueOf(zzynVar.zzi), zzfzq.zzc().zza());
        int i = this.zzj;
        zzfxu zzfxuVarZzb = zzfxuVarZzc.zzb(i, zzynVar.zzj);
        int i2 = this.zzk;
        zzfxu zzfxuVarZzd = zzfxuVarZzb.zzb(i2, zzynVar.zzk).zzd(this.zzg, zzynVar.zzg);
        Boolean boolValueOf = Boolean.valueOf(this.zzh);
        Boolean boolValueOf2 = Boolean.valueOf(zzynVar.zzh);
        if (i == 0) {
            zzfzqVarZza = zzfzq.zzc();
        } else {
            zzfzqVarZza = zzfzq.zzc().zza();
        }
        zzfxu zzfxuVarZzb2 = zzfxuVarZzd.zzc(boolValueOf, boolValueOf2, zzfzqVarZza).zzb(this.zzl, zzynVar.zzl);
        if (i2 == 0) {
            zzfxuVarZzb2 = zzfxuVarZzb2.zze(this.zzm, zzynVar.zzm);
        }
        return zzfxuVarZzb2.zza();
    }
}
