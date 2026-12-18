package com.google.android.gms.internal.ads;

import android.content.res.Resources;
import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.google.protobuf.k0;
import java.util.Objects;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
final class zzye extends zzyp implements Comparable {
    private final int zze;
    private final boolean zzf;

    @Nullable
    private final String zzg;
    private final zzyi zzh;
    private final boolean zzi;
    private final int zzj;
    private final int zzk;
    private final int zzl;
    private final boolean zzm;
    private final int zzn;
    private final int zzo;
    private final boolean zzp;
    private final int zzq;
    private final int zzr;
    private final int zzs;
    private final int zzt;
    private final boolean zzu;
    private final boolean zzv;
    private final boolean zzw;

    @Override // com.google.android.gms.internal.ads.zzyp
    public final int zzb() {
        return this.zze;
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: zza, reason: from bridge method before code generation */
    public final int compareTo(zzye zzyeVar) {
        boolean z = this.zzf;
        zzfzq zzfzqVarZza = (z && this.zzi) ? zzyu.zzc : zzyu.zzc.zza();
        zzfxu zzfxuVarZzc = zzfxu.zzj().zzd(this.zzi, zzyeVar.zzi).zzc(Integer.valueOf(this.zzk), Integer.valueOf(zzyeVar.zzk), zzfzq.zzc().zza()).zzb(this.zzj, zzyeVar.zzj).zzb(this.zzl, zzyeVar.zzl).zzd(this.zzp, zzyeVar.zzp).zzd(this.zzm, zzyeVar.zzm).zzc(Integer.valueOf(this.zzn), Integer.valueOf(zzyeVar.zzn), zzfzq.zzc().zza()).zzb(this.zzo, zzyeVar.zzo).zzd(z, zzyeVar.zzf).zzc(Integer.valueOf(this.zzt), Integer.valueOf(zzyeVar.zzt), zzfzq.zzc().zza());
        boolean z2 = ((zzbr) this.zzh).zzB;
        zzfxu zzfxuVarZzc2 = zzfxuVarZzc.zzd(this.zzu, zzyeVar.zzu).zzd(this.zzv, zzyeVar.zzv).zzd(this.zzw, zzyeVar.zzw).zzc(Integer.valueOf(this.zzq), Integer.valueOf(zzyeVar.zzq), zzfzqVarZza).zzc(Integer.valueOf(this.zzr), Integer.valueOf(zzyeVar.zzr), zzfzqVarZza);
        if (Objects.equals(this.zzg, zzyeVar.zzg)) {
            zzfxuVarZzc2 = zzfxuVarZzc2.zzc(Integer.valueOf(this.zzs), Integer.valueOf(zzyeVar.zzs), zzfzqVarZza);
        }
        return zzfxuVarZzc2.zza();
    }

    @Override // com.google.android.gms.internal.ads.zzyp
    public final /* bridge */ /* synthetic */ boolean zzc(zzyp zzypVar) {
        String str;
        int i;
        zzye zzyeVar = (zzye) zzypVar;
        boolean z = this.zzh.zzN;
        zzz zzzVar = this.zzd;
        int i2 = zzzVar.zzG;
        if (i2 == -1) {
            return false;
        }
        zzz zzzVar2 = zzyeVar.zzd;
        return i2 == zzzVar2.zzG && (str = zzzVar.zzo) != null && TextUtils.equals(str, zzzVar2.zzo) && (i = zzzVar.zzH) != -1 && i == zzzVar2.zzH && this.zzu == zzyeVar.zzu && this.zzv == zzyeVar.zzv;
    }

    /* JADX WARN: Code duplicated, block: B:27:0x006f */
    /* JADX WARN: Code duplicated, block: B:44:0x00a3 */
    public zzye(int i, zzbm zzbmVar, int i2, zzyi zzyiVar, int i3, boolean z, zzfvf zzfvfVar, int i4) {
        int i5;
        int i6;
        int iZzc;
        boolean z2;
        boolean z3;
        byte b;
        boolean z4;
        boolean z5;
        int iZzc2;
        boolean z6;
        boolean z7;
        boolean z8;
        super(i, zzbmVar, i2);
        this.zzh = zzyiVar;
        int i7 = 1;
        if (true != zzyiVar.zzP) {
            i5 = 16;
        } else {
            i5 = 24;
        }
        this.zzg = zzyu.zzh(this.zzd.zzd);
        this.zzi = zzmb.zza(i3, false);
        int i8 = 0;
        while (true) {
            int size = ((zzbr) zzyiVar).zzp.size();
            i6 = k0.READ_DONE;
            if (i8 < size) {
                iZzc = zzyu.zzc(this.zzd, (String) ((zzbr) zzyiVar).zzp.get(i8), false);
                if (iZzc > 0) {
                    break;
                } else {
                    i8++;
                }
            } else {
                iZzc = 0;
                i8 = Integer.MAX_VALUE;
                break;
            }
        }
        this.zzk = i8;
        this.zzj = iZzc;
        this.zzl = zzyu.zzb(this.zzd.zzf, 0);
        zzz zzzVar = this.zzd;
        int i9 = zzzVar.zzf;
        if (i9 != 0 && (i9 & 1) == 0) {
            z2 = false;
        } else {
            z2 = true;
        }
        this.zzm = z2;
        if (1 != (zzzVar.zze & 1)) {
            z3 = false;
        } else {
            z3 = true;
        }
        this.zzp = z3;
        String str = zzzVar.zzo;
        if (str == null) {
            z4 = false;
        } else {
            int iHashCode = str.hashCode();
            if (iHashCode != -2123537834) {
                if (iHashCode != 187078297) {
                    if (iHashCode == 1504698186 && str.equals("audio/iamf")) {
                        b = 2;
                    } else {
                        b = -1;
                    }
                } else if (str.equals("audio/ac4")) {
                    b = 1;
                } else {
                    b = -1;
                }
            } else if (str.equals("audio/eac3-joc")) {
                b = 0;
            } else {
                b = -1;
            }
            if (b != 0 && b != 1 && b != 2) {
                z4 = false;
            } else {
                z4 = true;
            }
        }
        this.zzw = z4;
        int i10 = zzzVar.zzG;
        this.zzq = i10;
        this.zzr = zzzVar.zzH;
        int i11 = zzzVar.zzj;
        this.zzs = i11;
        if ((i11 != -1 && i11 > ((zzbr) zzyiVar).zzs) || ((i10 != -1 && i10 > ((zzbr) zzyiVar).zzr) || !zzfvfVar.zza(zzzVar))) {
            z5 = false;
        } else {
            z5 = true;
        }
        this.zzf = z5;
        String str2 = zzex.zza;
        String[] strArrSplit = Resources.getSystem().getConfiguration().getLocales().toLanguageTags().split(",", -1);
        for (int i12 = 0; i12 < strArrSplit.length; i12++) {
            strArrSplit[i12] = zzex.zzE(strArrSplit[i12]);
        }
        int i13 = 0;
        while (true) {
            if (i13 < strArrSplit.length) {
                iZzc2 = zzyu.zzc(this.zzd, strArrSplit[i13], false);
                if (iZzc2 > 0) {
                    break;
                } else {
                    i13++;
                }
            } else {
                iZzc2 = 0;
                i13 = Integer.MAX_VALUE;
                break;
            }
        }
        this.zzn = i13;
        this.zzo = iZzc2;
        for (int i14 = 0; i14 < ((zzbr) zzyiVar).zzt.size(); i14++) {
            String str3 = this.zzd.zzo;
            if (str3 != null && str3.equals(((zzbr) zzyiVar).zzt.get(i14))) {
                i6 = i14;
                break;
            }
        }
        this.zzt = i6;
        if ((i3 & 384) == 128) {
            z6 = true;
        } else {
            z6 = false;
        }
        this.zzu = z6;
        if ((i3 & 64) == 64) {
            z7 = true;
        } else {
            z7 = false;
        }
        this.zzv = z7;
        zzyi zzyiVar2 = this.zzh;
        if (!zzmb.zza(i3, zzyiVar2.zzR) || (!(z8 = this.zzf) && !zzyiVar2.zzK)) {
            i7 = 0;
        } else {
            int i15 = ((zzbr) zzyiVar2).zzu.zzb;
            if (zzmb.zza(i3, false) && z8 && this.zzd.zzj != -1 && ((zzyiVar2.zzT || !z) && (i5 & i3) != 0)) {
                i7 = 2;
            }
        }
        this.zze = i7;
    }
}
