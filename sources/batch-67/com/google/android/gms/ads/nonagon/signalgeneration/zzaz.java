package com.google.android.gms.ads.nonagon.signalgeneration;

import androidx.annotation.Nullable;
import com.google.android.gms.internal.ads.zzbch;
import com.google.android.gms.internal.ads.zzbzc;
import java.util.HashSet;
import java.util.Locale;
import java.util.Set;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes9.dex */
public final class zzaz {
    private final String zza;

    @Nullable
    private final String zzb;

    @Nullable
    private final zzbzc zzc;

    public /* synthetic */ zzaz(zzax zzaxVar, zzay zzayVar) {
        this.zza = zzaxVar.zza;
        this.zzb = zzaxVar.zzb;
        this.zzc = zzaxVar.zzc;
    }

    @Nullable
    public final zzbzc zzb() {
        return this.zzc;
    }

    @Nullable
    public final String zzd() {
        return this.zzb;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:17:0x0035 */
    public final zzbch.zza.zza zza() {
        byte b;
        switch (this.zza) {
            case "NATIVE":
                b = 2;
                break;
            case "INTERSTITIAL":
                b = 1;
                break;
            case "REWARDED":
                b = 3;
                break;
            case "BANNER":
                b = 0;
                break;
            default:
                b = -1;
                break;
        }
        if (b == 0) {
            return zzbch.zza.zza.zzb;
        }
        if (b == 1) {
            return zzbch.zza.zza.zzd;
        }
        if (b != 2) {
            return b != 3 ? zzbch.zza.zza.zza : zzbch.zza.zza.zzh;
        }
        return zzbch.zza.zza.zzg;
    }

    public final String zzc() {
        return this.zza.toLowerCase(Locale.ROOT);
    }

    public final Set zze() {
        HashSet hashSet = new HashSet();
        hashSet.add(this.zza.toLowerCase(Locale.ROOT));
        return hashSet;
    }
}
