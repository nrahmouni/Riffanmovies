package com.google.android.gms.internal.ads;

import android.content.pm.PackageInfo;
import androidx.annotation.Nullable;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class zzeva implements zzetu {
    private final Executor zza;
    private final String zzb;

    public zzeva(zzbzh zzbzhVar, Executor executor, String str, @Nullable PackageInfo packageInfo, int i) {
        this.zza = executor;
        this.zzb = str;
    }

    @Override // com.google.android.gms.internal.ads.zzetu
    public final int zza() {
        return 41;
    }

    @Override // com.google.android.gms.internal.ads.zzetu
    public final o5.i zzb() {
        o5.i iVarZzh = zzgdb.zzh(this.zzb);
        zzfut zzfutVar = new zzfut() { // from class: com.google.android.gms.internal.ads.zzeuy
            public final Object apply(Object obj) {
                return new zzevb((String) obj);
            }
        };
        Executor executor = this.zza;
        return zzgdb.zzf(zzgdb.zzm(iVarZzh, zzfutVar, executor), Throwable.class, new zzgci() { // from class: com.google.android.gms.internal.ads.zzeuz
            public final o5.i zza(Object obj) {
                return zzgdb.zzh(new zzevb(this.zza.zzb));
            }
        }, executor);
    }
}
