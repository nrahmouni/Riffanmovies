package yg;

import java.util.concurrent.CountDownLatch;

/* JADX INFO: compiled from: BlockingIgnoringReceiver.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public final class d extends CountDownLatch implements lg.g<Throwable>, lg.a {
    public Throwable a;

    public d() {
        super(1);
    }

    /* JADX INFO: renamed from: a, reason: from bridge method before code generation */
    public void accept(Throwable th2) {
        this.a = th2;
        countDown();
    }

    public void run() {
        countDown();
    }
}
