package com.google.android.gms.internal.ads;

import androidx.annotation.VisibleForTesting;
import java.util.Set;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
@VisibleForTesting
public final class zzcwd extends zzdbm implements zzcvv {
    @Override // com.google.android.gms.internal.ads.zzcvv
    public final void zzc(final com.google.android.gms.ads.internal.client.zze zzeVar) {
        zzq(new zzdbl() { // from class: com.google.android.gms.internal.ads.zzcwc
            public final void zza(Object obj) {
                ((zzcwh) obj).zzr(zzeVar);
            }
        });
    }

    @Override // com.google.android.gms.internal.ads.zzcvv
    public final void zzd() {
        zzq(new zzdbl() { // from class: com.google.android.gms.internal.ads.zzcwb
            public final void zza(Object obj) {
                ((zzcwh) obj).zzr(zzfdp.zzd(11, null, null));
            }
        });
    }

    @Override // com.google.android.gms.internal.ads.zzcvv
    public final void zze(final zzdgf zzdgfVar) {
        zzq(new zzdbl() { // from class: com.google.android.gms.internal.ads.zzcwa
            public final void zza(Object obj) {
                zzcwh zzcwhVar = (zzcwh) obj;
                String message = zzdgfVar.getMessage();
                if (message == null) {
                    message = "Internal show error.";
                }
                zzcwhVar.zzr(zzfdp.zzd(12, message, null));
            }
        });
    }

    @VisibleForTesting
    public zzcwd(Set set) {
        super(set);
    }
}
