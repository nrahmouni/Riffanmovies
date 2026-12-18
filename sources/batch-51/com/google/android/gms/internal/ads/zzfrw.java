package com.google.android.gms.internal.ads;

import android.content.Context;
import java.io.IOException;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final class zzfrw extends zzfru {
    private static zzfrw zzd;

    private zzfrw(Context context) {
        super(context, "paidv2_id", "paidv2_creation_time", "PaidV2LifecycleImpl");
    }

    public static final zzfrw zzi(Context context) {
        zzfrw zzfrwVar;
        synchronized (zzfrw.class) {
            if (zzd == null) {
                zzd = new zzfrw(context);
            }
            zzfrwVar = zzd;
        }
        return zzfrwVar;
    }

    public final zzfrr zzh(long j, boolean z) throws IOException {
        synchronized (zzfrw.class) {
            if (this.zzc.zzd()) {
                return zzb(null, null, j, z);
            }
            return new zzfrr();
        }
    }

    public final void zzj() throws IOException {
        synchronized (zzfrw.class) {
            if (zzg(false)) {
                zzf(false);
            }
        }
    }
}
