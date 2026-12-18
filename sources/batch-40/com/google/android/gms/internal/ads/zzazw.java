package com.google.android.gms.internal.ads;

import android.view.View;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
final class zzazw implements Runnable {
    public final /* synthetic */ View zza;
    public final /* synthetic */ zzbaa zzb;

    public zzazw(zzbaa zzbaaVar, View view) {
        this.zza = view;
        this.zzb = zzbaaVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.zzb.zzb(this.zza);
    }
}
