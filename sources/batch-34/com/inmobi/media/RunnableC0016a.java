package com.inmobi.media;

import android.os.Debug;
import com.ironsource.mediationsdk.utils.IronSourceConstants;

/* JADX INFO: renamed from: com.inmobi.media.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public final class RunnableC0016a implements Runnable {
    public final /* synthetic */ C0017b a;

    public RunnableC0016a(C0017b c0017b) {
        this.a = c0017b;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.a.d.get()) {
            if (this.a.f.hasMessages(IronSourceConstants.IS_INSTANCE_COLLECT_TOKEN_TIMED_OUT)) {
                this.a.f.removeMessages(IronSourceConstants.IS_INSTANCE_COLLECT_TOKEN_TIMED_OUT);
                this.a.getClass();
                if (!Debug.isDebuggerConnected() && !Debug.waitingForDebugger() && this.a.e.get()) {
                    StackTraceElement[] stackTraceElementArrA = C0017b.a(this.a);
                    A3 a3 = ((z3) this.a).a;
                    wh.p.d(stackTraceElementArrA);
                    a3.a(new zd(stackTraceElementArrA));
                }
            }
            this.a.e.getAndSet(true);
            this.a.f.sendEmptyMessage(IronSourceConstants.IS_INSTANCE_COLLECT_TOKEN_TIMED_OUT);
        }
    }
}
