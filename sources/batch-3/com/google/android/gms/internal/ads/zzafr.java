package com.google.android.gms.internal.ads;

import java.nio.charset.StandardCharsets;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
final class zzafr implements zzafh {
    public final String zza;

    private zzafr(String str) {
        this.zza = str;
    }

    @Override // com.google.android.gms.internal.ads.zzafh
    public final int zza() {
        return 1852994675;
    }

    public static zzafr zzb(zzen zzenVar) {
        return new zzafr(zzenVar.zzB(zzenVar.zza(), StandardCharsets.UTF_8));
    }
}
