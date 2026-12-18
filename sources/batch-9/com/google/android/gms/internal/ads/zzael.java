package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class zzael {
    public int zza;

    @Nullable
    public String zzb;
    public int zzc;
    public int zzd;
    public int zze;
    public int zzf;
    public int zzg;

    public zzael() {
    }

    public zzael(zzael zzaelVar) {
        this.zza = zzaelVar.zza;
        this.zzb = zzaelVar.zzb;
        this.zzc = zzaelVar.zzc;
        this.zzd = zzaelVar.zzd;
        this.zze = zzaelVar.zze;
        this.zzf = zzaelVar.zzf;
        this.zzg = zzaelVar.zzg;
    }

    public final boolean zza(int i) {
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        if (zzaem.zzd(i) && (i2 = (i >>> 19) & 3) != 1 && (i3 = (i >>> 17) & 3) != 0 && (i4 = (i >>> 12) & 15) != 0 && i4 != 15 && (i5 = (i >>> 10) & 3) != 3) {
            int i8 = i4 - 1;
            this.zza = i2;
            this.zzb = zzaem.zzk()[3 - i3];
            int i9 = zzaem.zzj()[i5];
            this.zzd = i9;
            int i10 = 2;
            if (i2 == 2) {
                i9 /= 2;
                this.zzd = i9;
            } else if (i2 == 0) {
                i9 /= 4;
                this.zzd = i9;
            }
            int i11 = (i >>> 9) & 1;
            this.zzg = zzaem.zza(i2, i3);
            if (i3 == 3) {
                if (i2 == 3) {
                    i7 = zzaem.zze()[i8];
                } else {
                    i7 = zzaem.zzi()[i8];
                }
                this.zzf = i7;
                this.zzc = (((i7 * 12) / i9) + i11) * 4;
            } else {
                int i12 = 144;
                if (i2 == 3) {
                    if (i3 == 2) {
                        i6 = zzaem.zzf()[i8];
                    } else {
                        i6 = zzaem.zzg()[i8];
                    }
                    this.zzf = i6;
                    this.zzc = ((i6 * 144) / i9) + i11;
                } else {
                    int i13 = zzaem.zzh()[i8];
                    this.zzf = i13;
                    if (i3 == 1) {
                        i12 = 72;
                    }
                    this.zzc = ((i12 * i13) / i9) + i11;
                }
            }
            if (((i >> 6) & 3) == 3) {
                i10 = 1;
            }
            this.zze = i10;
            return true;
        }
        return false;
    }
}
