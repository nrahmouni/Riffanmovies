package com.google.android.gms.internal.ads;

import java.util.Set;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final class zzcwj extends zzdbm {
    private boolean zzb;

    public final synchronized void zza() {
        if (this.zzb) {
            return;
        }
        zzq(new zzdbl() { // from class: com.google.android.gms.internal.ads.zzcwi
            public final void zza(Object obj) {
                ((zzcwl) obj).zzs();
            }
        });
        this.zzb = true;
    }

    public zzcwj(Set set) {
        super(set);
        this.zzb = false;
    }
}
