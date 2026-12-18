package ah;

import ah.a;
import io.reactivex.internal.util.VolatileSizeArrayList;
import java.util.List;
import java.util.concurrent.CountDownLatch;

/* JADX INFO: compiled from: BaseTestConsumer.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public abstract class a<T, U extends a<T, U>> implements jg.b {
    public long d;
    public Thread e;
    public boolean f;
    public int g;
    public int h;
    public final List<T> b = new VolatileSizeArrayList();
    public final List<Throwable> c = new VolatileSizeArrayList();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final CountDownLatch f19a = new CountDownLatch(1);
}
