package com.google.android.gms.internal.ads;

import android.view.View;
import java.lang.ref.WeakReference;
import java.util.Map;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes9.dex */
final class zzdhd implements zzbkd {
    private final WeakReference zza;
    private final WeakReference zzb;

    public final void zza(Object obj, Map map) {
        zzdhg zzdhgVar = (zzdhg) this.zza.get();
        if (zzdhgVar == null) {
            return;
        }
        zzdhgVar.zzg.zza();
        if (((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbdc.zznc)).booleanValue()) {
            zzdhgVar.zzE.zza((View) this.zzb.get(), zzdhgVar.zzj);
        }
    }

    public /* synthetic */ zzdhd(zzdhg zzdhgVar, View view, zzdhf zzdhfVar) {
        this.zza = new WeakReference(zzdhgVar);
        if (((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbdc.zznc)).booleanValue()) {
            this.zzb = new WeakReference(view);
        } else {
            this.zzb = new WeakReference(null);
        }
    }
}
