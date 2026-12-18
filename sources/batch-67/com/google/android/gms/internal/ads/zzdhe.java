package com.google.android.gms.internal.ads;

import android.text.TextUtils;
import java.lang.ref.WeakReference;
import java.util.Map;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes9.dex */
final class zzdhe implements zzbkd {
    private final WeakReference zza;
    private final zzfjq zzb;
    private final com.google.android.gms.ads.internal.util.client.zzv zzc;
    private final zzfhm zzd;

    public final void zza(Object obj, Map map) {
        zzdhg zzdhgVar = (zzdhg) this.zza.get();
        String str = (String) map.get("u");
        if (zzdhgVar == null || TextUtils.isEmpty(str)) {
            return;
        }
        this.zzb.zzd(str, this.zzc, this.zzd, zzdhgVar.zzD);
    }

    public /* synthetic */ zzdhe(zzdhg zzdhgVar, zzfjq zzfjqVar, com.google.android.gms.ads.internal.util.client.zzv zzvVar, zzfhm zzfhmVar, zzdhf zzdhfVar) {
        this.zza = new WeakReference(zzdhgVar);
        this.zzb = zzfjqVar;
        this.zzc = zzvVar;
        this.zzd = zzfhmVar;
    }
}
