package io.bidmachine.media3.ui;

import android.graphics.Bitmap;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final /* synthetic */ class d0 implements Runnable {
    public final /* synthetic */ PlayerView a;
    public final /* synthetic */ Bitmap b;

    public /* synthetic */ d0(PlayerView playerView, Bitmap bitmap) {
        this.a = playerView;
        this.b = bitmap;
    }

    @Override // java.lang.Runnable
    public final void run() {
        PlayerView.a(this.a, this.b);
    }
}
