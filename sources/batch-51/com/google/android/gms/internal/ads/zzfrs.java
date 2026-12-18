package com.google.android.gms.internal.ads;

import android.content.Context;
import java.io.IOException;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final class zzfrs {
    private static zzfrs zzb;
    public final zzfrt zza;

    public static final zzfrs zza(Context context) {
        zzfrs zzfrsVar;
        synchronized (zzfrs.class) {
            if (zzb == null) {
                zzb = new zzfrs(context);
            }
            zzfrsVar = zzb;
        }
        return zzfrsVar;
    }

    public final void zzb(boolean z) throws IOException {
        synchronized (zzfrs.class) {
            this.zza.zzd("paidv2_user_option", Boolean.valueOf(z));
        }
    }

    public final void zzc(boolean z) throws IOException {
        synchronized (zzfrs.class) {
            zzfrt zzfrtVar = this.zza;
            zzfrtVar.zzd("paidv2_publisher_option", Boolean.valueOf(z));
            if (!z) {
                zzfrtVar.zze("paidv2_creation_time");
                zzfrtVar.zze("paidv2_id");
                zzfrtVar.zze("vendor_scoped_gpid_v2_id");
                zzfrtVar.zze("vendor_scoped_gpid_v2_creation_time");
            }
        }
    }

    public final boolean zzd() {
        boolean zZzf;
        synchronized (zzfrs.class) {
            zZzf = this.zza.zzf("paidv2_publisher_option", true);
        }
        return zZzf;
    }

    public final boolean zze() {
        boolean zZzf;
        synchronized (zzfrs.class) {
            zZzf = this.zza.zzf("paidv2_user_option", true);
        }
        return zZzf;
    }

    private zzfrs(Context context) {
        this.zza = zzfrt.zzb(context);
    }
}
