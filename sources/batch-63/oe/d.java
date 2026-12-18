package oe;

import io.bidmachine.media3.exoplayer.source.preload.DefaultPreloadManager;
import k5.m;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final /* synthetic */ class d implements m {
    public final /* synthetic */ long a;

    public /* synthetic */ d(long j2) {
        this.a = j2;
    }

    public final boolean apply(Object obj) {
        return DefaultPreloadManager.c.a(this.a, (DefaultPreloadManager.Status) obj);
    }
}
