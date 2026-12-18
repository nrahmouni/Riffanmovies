package uf;

import android.net.Uri;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public final /* synthetic */ class k implements Runnable {
    public final /* synthetic */ io.bidmachine.rendering.internal.adform.video.a a;
    public final /* synthetic */ Uri b;

    public /* synthetic */ k(io.bidmachine.rendering.internal.adform.video.a aVar, Uri uri) {
        this.a = aVar;
        this.b = uri;
    }

    @Override // java.lang.Runnable
    public final void run() {
        io.bidmachine.rendering.internal.adform.video.a.b.b(this.a, this.b);
    }
}
