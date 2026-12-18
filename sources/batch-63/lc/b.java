package lc;

import androidx.core.util.Consumer;
import com.vungle.ads.internal.platform.AndroidPlatform;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final /* synthetic */ class b implements Runnable {
    public final /* synthetic */ AndroidPlatform a;
    public final /* synthetic */ Consumer b;

    public /* synthetic */ b(AndroidPlatform androidPlatform, Consumer consumer) {
        this.a = androidPlatform;
        this.b = consumer;
    }

    @Override // java.lang.Runnable
    public final void run() {
        AndroidPlatform.b(this.a, this.b);
    }
}
