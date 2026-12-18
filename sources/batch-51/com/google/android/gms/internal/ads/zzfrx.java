package com.google.android.gms.internal.ads;

import android.content.Context;
import androidx.annotation.Nullable;
import java.io.IOException;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final class zzfrx {
    private static zzfrx zzb;
    public final zzfrt zza;

    public static final zzfrx zza(Context context) {
        zzfrx zzfrxVar;
        synchronized (zzfrx.class) {
            if (zzb == null) {
                zzb = new zzfrx(context);
            }
            zzfrxVar = zzb;
        }
        return zzfrxVar;
    }

    public final void zzb(@Nullable zzfrr zzfrrVar) throws IOException {
        synchronized (zzfrx.class) {
            zzfrt zzfrtVar = this.zza;
            zzfrtVar.zze("vendor_scoped_gpid_v2_id");
            zzfrtVar.zze("vendor_scoped_gpid_v2_creation_time");
        }
    }

    private zzfrx(Context context) {
        this.zza = zzfrt.zzb(context);
        zzfrs.zza(context);
    }
}
