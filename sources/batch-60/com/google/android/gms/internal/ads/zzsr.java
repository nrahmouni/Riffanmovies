package com.google.android.gms.internal.ads;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
final class zzsr extends Handler {
    public final /* synthetic */ zzst zza;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzsr(zzst zzstVar, Looper looper) {
        super(looper);
        this.zza = zzstVar;
    }

    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        zzst.zza(this.zza, message);
    }
}
