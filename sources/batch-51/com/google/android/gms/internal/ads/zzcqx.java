package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import java.util.Map;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final class zzcqx implements zzcqy {
    private final Map zza;

    public zzcqx(Map map) {
        this.zza = map;
    }

    @Override // com.google.android.gms.internal.ads.zzcqy
    @Nullable
    public final zzede zza(int i, String str) {
        return (zzede) this.zza.get(str);
    }
}
