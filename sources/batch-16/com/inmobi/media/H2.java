package com.inmobi.media;

import android.os.HandlerThread;
import android.os.Looper;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public final class H2 extends Lambda implements vh.a {
    public static final H2 a = new H2();

    public H2() {
        super(0);
    }

    public final Object invoke() {
        LinkedHashMap linkedHashMap = K2.a;
        HandlerThread handlerThread = new HandlerThread(K2.b());
        q4.a(handlerThread, K2.b());
        Looper looper = handlerThread.getLooper();
        wh.p.f(looper, "getLooper(...)");
        return new E2(looper);
    }
}
