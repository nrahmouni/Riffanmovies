package pl.droidsonroids.gif;

import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.ThreadPoolExecutor;

/* JADX INFO: compiled from: GifRenderingExecutor.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public final class d extends ScheduledThreadPoolExecutor {

    /* JADX INFO: compiled from: GifRenderingExecutor.java */
    public static final class b {
        public static final d a = new d();
    }

    public d() {
        super(1, new ThreadPoolExecutor.DiscardPolicy());
    }

    public static d a() {
        return b.a;
    }
}
