package io.bidmachine;

import io.bidmachine.core.Logger;
import io.bidmachine.media3.common.util.TimestampAdjuster;
import io.bidmachine.utils.Tag;

/* JADX INFO: compiled from: AdCridThreadHandler.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final class AdCridThreadHandler {
    private final String name;
    private final Runnable runnable;
    private final Tag tag;
    private Thread thread;

    public AdCridThreadHandler(String str) {
        wh.p.g(str, "crid");
        this.tag = new Tag("AdCridThreadManager");
        String str2 = "io.bidmachine.crid." + str;
        this.name = str2;
        a aVar = new a(this);
        this.runnable = aVar;
        Thread thread = new Thread(aVar, str2);
        thread.start();
        this.thread = thread;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void runnable$lambda$0(AdCridThreadHandler adCridThreadHandler) {
        wh.p.g(adCridThreadHandler, "this$0");
        Thread threadCurrentThread = Thread.currentThread();
        try {
            Logger.d(adCridThreadHandler.tag, adCridThreadHandler.name + " started");
            Thread.sleep(TimestampAdjuster.MODE_NO_OFFSET);
        } catch (InterruptedException unused) {
            threadCurrentThread.interrupt();
        }
    }

    public final void destroy() {
        Thread thread = this.thread;
        if (thread != null) {
            thread.interrupt();
        }
        this.thread = null;
        Logger.d(this.tag, this.name + " stopped");
    }
}
