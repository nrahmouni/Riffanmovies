package com.pgl.ssdk;

import android.os.HandlerThread;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public class a1 extends d1 implements b1 {
    private final HandlerThread b;

    public void a(d1.a aVar) {
        ((d1) this).a = new WeakReference(aVar);
    }

    public void a(String str) {
        HandlerThread handlerThread = this.b;
        if (handlerThread != null) {
            handlerThread.setName(str);
        }
    }

    public a1(HandlerThread handlerThread, d1.a aVar) {
        super(handlerThread.getLooper(), aVar);
        this.b = handlerThread;
    }
}
