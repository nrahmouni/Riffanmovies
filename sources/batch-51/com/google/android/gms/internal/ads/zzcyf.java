package com.google.android.gms.internal.ads;

import androidx.annotation.VisibleForTesting;
import java.util.Set;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final class zzcyf extends zzdbm {
    private boolean zzb;

    public final synchronized void zza() {
        if (this.zzb) {
            return;
        }
        zzq(new zzdbl() { // from class: com.google.android.gms.internal.ads.zzcye
            public final void zza(Object obj) {
                ((zzcyh) obj).zzu();
            }
        });
        this.zzb = true;
    }

    @VisibleForTesting
    public zzcyf(Set set) {
        super(set);
        this.zzb = false;
    }
}
