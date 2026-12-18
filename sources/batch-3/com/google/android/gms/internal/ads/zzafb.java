package com.google.android.gms.internal.ads;

import com.google.android.material.progressindicator.BaseProgressIndicator;
import com.inmobi.commons.core.configs.AdConfig;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class zzafb {
    private final byte[] zza;
    private final int zzb;
    private int zzc;
    private int zzd;

    public final int zza() {
        return (this.zzc * 8) + this.zzd;
    }

    public final int zzb(int i) {
        int i2 = this.zzc;
        int i3 = 8 - this.zzd;
        int i4 = i2 + 1;
        byte[] bArr = this.zza;
        int iMin = Math.min(i, i3);
        int i5 = ((bArr[i2] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) >> this.zzd) & (BaseProgressIndicator.MAX_ALPHA >> (8 - iMin));
        while (iMin < i) {
            i5 |= (bArr[i4] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << iMin;
            iMin += 8;
            i4++;
        }
        int i6 = i5 & ((-1) >>> (32 - i));
        zzc(i);
        return i6;
    }

    public final void zzc(int i) {
        int i2;
        int i3 = i / 8;
        int i4 = this.zzc + i3;
        this.zzc = i4;
        int i5 = this.zzd + (i - (i3 * 8));
        this.zzd = i5;
        if (i5 > 7) {
            i4++;
            this.zzc = i4;
            i5 -= 8;
            this.zzd = i5;
        }
        boolean z = false;
        if (i4 >= 0 && (i4 < (i2 = this.zzb) || (i4 == i2 && i5 == 0))) {
            z = true;
        }
        zzdd.zzf(z);
    }

    public final boolean zzd() {
        int i = (this.zza[this.zzc] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) >> this.zzd;
        zzc(1);
        return 1 == (i & 1);
    }

    public zzafb(byte[] bArr) {
        this.zza = bArr;
        this.zzb = bArr.length;
    }
}
