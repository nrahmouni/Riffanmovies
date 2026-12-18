package com.google.android.gms.ads.nonagon.signalgeneration;

import android.util.Pair;
import com.google.android.gms.internal.ads.zzdrw;
import com.google.android.gms.internal.ads.zzdsh;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final /* synthetic */ class zzz implements Runnable {
    public final /* synthetic */ zzdsh zza;
    public final /* synthetic */ String zzb;
    public final /* synthetic */ Pair[] zzc;

    public /* synthetic */ zzz(zzdsh zzdshVar, zzdrw zzdrwVar, String str, Pair[] pairArr) {
        this.zza = zzdshVar;
        this.zzb = str;
        this.zzc = pairArr;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zzaa.zze(this.zza, null, this.zzb, this.zzc);
    }
}
