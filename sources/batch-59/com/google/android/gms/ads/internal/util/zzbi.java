package com.google.android.gms.ads.internal.util;

import com.google.android.gms.internal.ads.zzaqf;
import com.google.android.gms.internal.ads.zzaqk;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
final class zzbi implements zzaqf {
    public final /* synthetic */ String zza;
    public final /* synthetic */ zzbk zzb;

    public zzbi(zzbo zzboVar, String str, zzbk zzbkVar) {
        this.zza = str;
        this.zzb = zzbkVar;
    }

    public final void zza(zzaqk zzaqkVar) {
        String str = "Failed to load URL: " + this.zza + "\n" + zzaqkVar.toString();
        int i = zze.zza;
        com.google.android.gms.ads.internal.util.client.zzo.zzj(str);
        this.zzb.zza((Object) null);
    }
}
