package com.google.android.gms.internal.ads;

import java.util.concurrent.Callable;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final /* synthetic */ class zzeqx implements Callable {
    public final /* synthetic */ zzeqy zza;

    public /* synthetic */ zzeqx(zzeqy zzeqyVar) {
        this.zza = zzeqyVar;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        return zzeqy.zzc(this.zza);
    }
}
