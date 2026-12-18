package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import java.io.IOException;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class zzafa {
    private final byte[] zza = new byte[10];
    private boolean zzb;
    private int zzc;
    private long zzd;
    private int zze;
    private int zzf;
    private int zzg;

    public final void zzb() {
        this.zzb = false;
        this.zzc = 0;
    }

    public final void zza(zzaez zzaezVar, @Nullable zzaey zzaeyVar) {
        if (this.zzc > 0) {
            zzaezVar.zzt(this.zzd, this.zze, this.zzf, this.zzg, zzaeyVar);
            this.zzc = 0;
        }
    }

    public final void zzc(zzaez zzaezVar, long j, int i, int i2, int i3, @Nullable zzaey zzaeyVar) {
        zzdd.zzg(this.zzg <= i2 + i3, "TrueHD chunk samples must be contiguous in the sample queue.");
        if (this.zzb) {
            int i4 = this.zzc;
            int i5 = i4 + 1;
            this.zzc = i5;
            if (i4 == 0) {
                this.zzd = j;
                this.zze = i;
                this.zzf = 0;
            }
            this.zzf += i2;
            this.zzg = i3;
            if (i5 >= 16) {
                zza(zzaezVar, zzaeyVar);
            }
        }
    }

    public final void zzd(zzadu zzaduVar) throws IOException {
        if (this.zzb) {
            return;
        }
        byte[] bArr = this.zza;
        zzaduVar.zzh(bArr, 0, 10);
        zzaduVar.zzj();
        int i = zzact.zza;
        if (bArr[4] == -8 && bArr[5] == 114 && bArr[6] == 111 && (bArr[7] & 254) == 186) {
            this.zzb = true;
        }
    }
}
