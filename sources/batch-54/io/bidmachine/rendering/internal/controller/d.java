package io.bidmachine.rendering.internal.controller;

import io.bidmachine.rendering.internal.o;
import io.bidmachine.rendering.utils.taskmanager.CancelableTask;
import wh.p;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final class d extends CancelableTask {
    private final io.bidmachine.rendering.internal.c b;

    public d(io.bidmachine.rendering.internal.c cVar) {
        p.g(cVar, "adElement");
        this.b = cVar;
    }

    public void runTask() {
        try {
            this.b.c();
        } catch (Throwable th) {
            o.b(th);
        }
    }
}
