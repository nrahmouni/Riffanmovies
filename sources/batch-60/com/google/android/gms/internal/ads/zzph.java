package com.google.android.gms.internal.ads;

import android.media.metrics.LogSessionId;
import android.os.Build;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import java.util.Objects;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final class zzph {
    public final String zza;

    @Nullable
    private final zzpg zzb;

    @Nullable
    private final Object zzc;

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zzph)) {
            return false;
        }
        zzph zzphVar = (zzph) obj;
        return Objects.equals(this.zza, zzphVar.zza) && Objects.equals(this.zzb, zzphVar.zzb) && Objects.equals(this.zzc, zzphVar.zzc);
    }

    @RequiresApi(31)
    public final synchronized LogSessionId zza() {
        zzpg zzpgVar;
        zzpgVar = this.zzb;
        zzpgVar.getClass();
        return zzpgVar.zza;
    }

    @RequiresApi(31)
    public final synchronized void zzb(LogSessionId logSessionId) {
        zzpg zzpgVar = this.zzb;
        zzpgVar.getClass();
        zzdd.zzf(zzpgVar.zza.equals(LogSessionId.LOG_SESSION_ID_NONE));
        zzpgVar.zza = logSessionId;
    }

    static {
        new zzph("");
    }

    public final int hashCode() {
        return Objects.hash(this.zza, this.zzb, this.zzc);
    }

    public zzph(String str) {
        zzpg zzpgVar;
        this.zza = str;
        if (Build.VERSION.SDK_INT >= 31) {
            zzpgVar = new zzpg();
        } else {
            zzpgVar = null;
        }
        this.zzb = zzpgVar;
        this.zzc = new Object();
    }
}
