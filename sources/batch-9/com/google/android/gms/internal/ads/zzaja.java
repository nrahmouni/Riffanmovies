package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
final class zzaja {
    public final zzaez zza;
    public zzajq zzd;
    public zzaiw zze;
    public int zzf;
    public int zzg;
    public int zzh;
    public int zzi;
    private final String zzj;
    private boolean zzm;
    public final zzajp zzb = new zzajp();
    public final zzen zzc = new zzen();
    private final zzen zzk = new zzen(1);
    private final zzen zzl = new zzen();

    public final void zzi() {
        zzajp zzajpVar = this.zzb;
        zzajpVar.zzd = 0;
        zzajpVar.zzp = 0L;
        zzajpVar.zzq = false;
        zzajpVar.zzk = false;
        zzajpVar.zzo = false;
        zzajpVar.zzm = null;
        this.zzf = 0;
        this.zzh = 0;
        this.zzg = 0;
        this.zzi = 0;
        this.zzm = false;
    }

    public final int zza() {
        int i;
        if (this.zzm) {
            i = this.zzb.zzj[this.zzf] ? 1 : 0;
        } else {
            i = this.zzd.zzg[this.zzf];
        }
        return zzf() != null ? i | 1073741824 : i;
    }

    public final int zzb() {
        return !this.zzm ? this.zzd.zzd[this.zzf] : this.zzb.zzh[this.zzf];
    }

    public final long zzd() {
        return !this.zzm ? this.zzd.zzc[this.zzf] : this.zzb.zzf[this.zzh];
    }

    public final long zze() {
        if (!this.zzm) {
            return this.zzd.zzf[this.zzf];
        }
        zzajp zzajpVar = this.zzb;
        return zzajpVar.zzi[this.zzf];
    }

    @Nullable
    public final zzajo zzf() {
        if (!this.zzm) {
            return null;
        }
        zzajp zzajpVar = this.zzb;
        zzaiw zzaiwVar = zzajpVar.zza;
        String str = zzex.zza;
        int i = zzaiwVar.zza;
        zzajo zzajoVarZzb = zzajpVar.zzm;
        if (zzajoVarZzb == null) {
            zzajoVarZzb = this.zzd.zza.zzb(i);
        }
        if (zzajoVarZzb == null || !zzajoVarZzb.zza) {
            return null;
        }
        return zzajoVarZzb;
    }

    public final void zzh(zzajq zzajqVar, zzaiw zzaiwVar) {
        this.zzd = zzajqVar;
        this.zze = zzaiwVar;
        zzx zzxVarZzb = zzajqVar.zza.zzg.zzb();
        zzxVarZzb.zzG(this.zzj);
        this.zza.zzm(zzxVarZzb.zzan());
        zzi();
    }

    public final void zzj(zzs zzsVar) {
        zzajn zzajnVar = this.zzd.zza;
        zzaiw zzaiwVar = this.zzb.zza;
        String str = zzex.zza;
        zzajo zzajoVarZzb = zzajnVar.zzb(zzaiwVar.zza);
        zzs zzsVarZzb = zzsVar.zzb(zzajoVarZzb != null ? zzajoVarZzb.zzb : null);
        zzz zzzVar = this.zzd.zza.zzg;
        String str2 = this.zzj;
        zzx zzxVarZzb = zzzVar.zzb();
        zzxVarZzb.zzG(str2);
        zzxVarZzb.zzL(zzsVarZzb);
        this.zza.zzm(zzxVarZzb.zzan());
    }

    public final boolean zzl() {
        this.zzf++;
        if (!this.zzm) {
            return false;
        }
        int i = this.zzg + 1;
        this.zzg = i;
        int[] iArr = this.zzb.zzg;
        int i2 = this.zzh;
        if (i != iArr[i2]) {
            return true;
        }
        this.zzh = i2 + 1;
        this.zzg = 0;
        return false;
    }

    public zzaja(zzaez zzaezVar, zzajq zzajqVar, zzaiw zzaiwVar, String str) {
        this.zza = zzaezVar;
        this.zzd = zzajqVar;
        this.zze = zzaiwVar;
        this.zzj = str;
        zzh(zzajqVar, zzaiwVar);
    }

    public final int zzc(int i, int i2) {
        zzen zzenVar;
        boolean z;
        int i3;
        zzajo zzajoVarZzf = zzf();
        if (zzajoVarZzf == null) {
            return 0;
        }
        int i4 = zzajoVarZzf.zzd;
        if (i4 != 0) {
            zzenVar = this.zzb.zzn;
        } else {
            byte[] bArr = zzajoVarZzf.zze;
            String str = zzex.zza;
            zzen zzenVar2 = this.zzl;
            int length = bArr.length;
            zzenVar2.zzJ(bArr, length);
            zzenVar = zzenVar2;
            i4 = length;
        }
        zzajp zzajpVar = this.zzb;
        boolean zZzb = zzajpVar.zzb(this.zzf);
        if (!zZzb && i2 == 0) {
            z = false;
        } else {
            z = true;
        }
        zzen zzenVar3 = this.zzk;
        if (true != z) {
            i3 = 0;
        } else {
            i3 = 128;
        }
        zzenVar3.zzN()[0] = (byte) (i3 | i4);
        zzenVar3.zzL(0);
        zzaez zzaezVar = this.zza;
        zzaezVar.zzs(zzenVar3, 1, 1);
        zzaezVar.zzs(zzenVar, i4, 1);
        if (!z) {
            return i4 + 1;
        }
        if (!zZzb) {
            zzen zzenVar4 = this.zzc;
            zzenVar4.zzI(8);
            byte[] bArrZzN = zzenVar4.zzN();
            bArrZzN[0] = 0;
            bArrZzN[1] = 1;
            bArrZzN[2] = 0;
            bArrZzN[3] = (byte) i2;
            bArrZzN[4] = (byte) ((i >> 24) & 255);
            bArrZzN[5] = (byte) ((i >> 16) & 255);
            bArrZzN[6] = (byte) ((i >> 8) & 255);
            bArrZzN[7] = (byte) (i & 255);
            zzaezVar.zzs(zzenVar4, 8, 1);
            return i4 + 9;
        }
        int i5 = i4 + 1;
        zzen zzenVar5 = zzajpVar.zzn;
        int iZzq = zzenVar5.zzq();
        zzenVar5.zzM(-2);
        int i6 = (iZzq * 6) + 2;
        if (i2 != 0) {
            zzen zzenVar6 = this.zzc;
            zzenVar6.zzI(i6);
            byte[] bArrZzN2 = zzenVar6.zzN();
            zzenVar5.zzH(bArrZzN2, 0, i6);
            int i7 = (((bArrZzN2[2] & 255) << 8) | (bArrZzN2[3] & 255)) + i2;
            bArrZzN2[2] = (byte) ((i7 >> 8) & 255);
            bArrZzN2[3] = (byte) (i7 & 255);
            zzenVar5 = zzenVar6;
        }
        zzaezVar.zzs(zzenVar5, i6, 1);
        return i5 + i6;
    }
}
