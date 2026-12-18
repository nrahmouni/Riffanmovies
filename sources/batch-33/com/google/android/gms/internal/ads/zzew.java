package com.google.android.gms.internal.ads;

import java.util.concurrent.ThreadFactory;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public final /* synthetic */ class zzew implements ThreadFactory {
    public final /* synthetic */ String zza = "ExoPlayer:AudioTrackReleaseThread";

    public /* synthetic */ zzew(String str) {
    }

    @Override // java.util.concurrent.ThreadFactory
    public final Thread newThread(Runnable runnable) {
        String str = zzex.zza;
        return new Thread(runnable, this.zza);
    }
}
