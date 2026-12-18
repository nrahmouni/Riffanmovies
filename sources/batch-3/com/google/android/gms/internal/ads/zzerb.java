package com.google.android.gms.internal.ads;

import java.util.concurrent.Callable;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final /* synthetic */ class zzerb implements Callable {
    public final /* synthetic */ zzerc zza;

    public /* synthetic */ zzerb(zzerc zzercVar) {
        this.zza = zzercVar;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        return zzerc.zzc(this.zza);
    }
}
