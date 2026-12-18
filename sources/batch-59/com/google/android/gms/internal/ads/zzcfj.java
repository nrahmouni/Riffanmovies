package com.google.android.gms.internal.ads;

import android.view.View;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
final class zzcfj implements View.OnAttachStateChangeListener {
    public final /* synthetic */ zzbxy zza;
    public final /* synthetic */ zzcfm zzb;

    public zzcfj(zzcfm zzcfmVar, zzbxy zzbxyVar) {
        this.zza = zzbxyVar;
        this.zzb = zzcfmVar;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
        this.zzb.zzac(view, this.zza, 10);
    }
}
