package com.google.android.gms.internal.ads;

import android.webkit.WebView;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
final class zzfms implements Runnable {
    public final /* synthetic */ zzfmt zza;
    private final WebView zzb;

    public zzfms(zzfmt zzfmtVar) {
        this.zza = zzfmtVar;
        this.zzb = zzfmtVar.zza;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.zzb.destroy();
    }
}
