package com.google.android.gms.internal.ads;

import java.io.IOException;
import java.util.Arrays;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
final class zzajy {
    private final zzajz zza = new zzajz();
    private final zzen zzb = new zzen(new byte[65025], 0);
    private int zzc = -1;
    private int zzd;
    private boolean zze;

    private final int zzf(int i) {
        int i2;
        int i3 = 0;
        this.zzd = 0;
        do {
            int i4 = this.zzd;
            int i5 = i + i4;
            zzajz zzajzVar = this.zza;
            if (i5 >= zzajzVar.zzc) {
                break;
            }
            this.zzd = i4 + 1;
            i2 = zzajzVar.zzf[i5];
            i3 += i2;
        } while (i2 == 255);
        return i3;
    }

    public final zzen zza() {
        return this.zzb;
    }

    public final zzajz zzb() {
        return this.zza;
    }

    public final void zzc() {
        this.zza.zza();
        this.zzb.zzI(0);
        this.zzc = -1;
        this.zze = false;
    }

    public final void zzd() {
        zzen zzenVar = this.zzb;
        if (zzenVar.zzN().length == 65025) {
            return;
        }
        zzenVar.zzJ(Arrays.copyOf(zzenVar.zzN(), Math.max(65025, zzenVar.zzd())), zzenVar.zzd());
    }

    public final boolean zze(zzadu zzaduVar) throws IOException {
        if (this.zze) {
            this.zze = false;
            this.zzb.zzI(0);
        }
        while (true) {
            if (this.zze) {
                return true;
            }
            int i = this.zzc;
            if (i < 0) {
                zzajz zzajzVar = this.zza;
                if (!zzajzVar.zzc(zzaduVar, -1L) || !zzajzVar.zzb(zzaduVar, true)) {
                    return false;
                }
                int iZzf = zzajzVar.zzd;
                if ((zzajzVar.zza & 1) == 1 && this.zzb.zzd() == 0) {
                    iZzf += zzf(0);
                    i = this.zzd;
                } else {
                    i = 0;
                }
                if (!zzadx.zze(zzaduVar, iZzf)) {
                    return false;
                }
                this.zzc = i;
            }
            int iZzf2 = zzf(i);
            int i2 = this.zzc + this.zzd;
            if (iZzf2 > 0) {
                zzen zzenVar = this.zzb;
                zzenVar.zzF(zzenVar.zzd() + iZzf2);
                if (!zzadx.zzd(zzaduVar, zzenVar.zzN(), zzenVar.zzd(), iZzf2)) {
                    return false;
                }
                zzenVar.zzK(zzenVar.zzd() + iZzf2);
                this.zze = this.zza.zzf[i2 + (-1)] != 255;
            }
            if (i2 == this.zza.zzc) {
                i2 = -1;
            }
            this.zzc = i2;
        }
    }
}
