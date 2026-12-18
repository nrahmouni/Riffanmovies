package com.google.android.gms.internal.ads;

import android.media.AudioFormat;
import android.os.Build;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import java.util.Objects;
import java.util.Set;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
final class zzpi {
    public static final zzpi zza;
    public final int zzb;
    public final int zzc;

    @Nullable
    private final zzfyk zzd;

    public zzpi(int i, int i2) {
        this.zzb = i;
        this.zzc = i2;
        this.zzd = null;
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zzpi)) {
            return false;
        }
        zzpi zzpiVar = (zzpi) obj;
        return this.zzb == zzpiVar.zzb && this.zzc == zzpiVar.zzc && Objects.equals(this.zzd, zzpiVar.zzd);
    }

    static {
        zzpi zzpiVar;
        if (Build.VERSION.SDK_INT >= 33) {
            zzfyj zzfyjVar = new zzfyj();
            for (int i = 1; i <= 10; i++) {
                zzfyjVar.zzf(Integer.valueOf(zzex.zzi(i)));
            }
            zzpiVar = new zzpi(2, zzfyjVar.zzi());
        } else {
            zzpiVar = new zzpi(2, 10);
        }
        zza = zzpiVar;
    }

    public final int hashCode() {
        zzfyk zzfykVar = this.zzd;
        return (((this.zzb * 31) + this.zzc) * 31) + (zzfykVar == null ? 0 : zzfykVar.hashCode());
    }

    public final String toString() {
        return "AudioProfile[format=" + this.zzb + ", maxChannelCount=" + this.zzc + ", channelMasks=" + String.valueOf(this.zzd) + "]";
    }

    public final int zza(int i, zze zzeVar) {
        if (this.zzd != null) {
            return this.zzc;
        }
        if (Build.VERSION.SDK_INT < 29) {
            Integer num = (Integer) zzpj.zzb.getOrDefault(Integer.valueOf(this.zzb), 0);
            num.getClass();
            return num.intValue();
        }
        int i2 = this.zzb;
        for (int i3 = 10; i3 > 0; i3--) {
            int iZzi = zzex.zzi(i3);
            if (iZzi != 0 && h.a(new AudioFormat.Builder().setEncoding(i2).setSampleRate(i).setChannelMask(iZzi).build(), zzeVar.zza().zza)) {
                return i3;
            }
        }
        return 0;
    }

    public final boolean zzb(int i) {
        zzfyk zzfykVar = this.zzd;
        if (zzfykVar == null) {
            return i <= this.zzc;
        }
        int iZzi = zzex.zzi(i);
        if (iZzi == 0) {
            return false;
        }
        return zzfykVar.contains(Integer.valueOf(iZzi));
    }

    @RequiresApi(33)
    public zzpi(int i, Set set) {
        this.zzb = i;
        zzfyk zzfykVarZzl = zzfyk.zzl(set);
        this.zzd = zzfykVarZzl;
        zzgal zzgalVarZze = zzfykVarZzl.zze();
        int iMax = 0;
        while (zzgalVarZze.hasNext()) {
            iMax = Math.max(iMax, Integer.bitCount(((Integer) zzgalVarZze.next()).intValue()));
        }
        this.zzc = iMax;
    }
}
