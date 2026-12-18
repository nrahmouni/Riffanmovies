package com.inmobi.media;

import android.os.SystemClock;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.Objects;
import java.util.concurrent.CountDownLatch;
import kotlin.Pair;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class o1 implements InvocationHandler {
    public final CountDownLatch a;
    public final String b;
    public final long c;
    public final String d;

    public o1(CountDownLatch countDownLatch, String str, long j, String str2) {
        wh.p.g(countDownLatch, "countDownLatch");
        wh.p.g(str, "remoteUrl");
        wh.p.g(str2, "assetAdType");
        this.a = countDownLatch;
        this.b = str;
        this.c = j;
        this.d = str2;
    }

    @Override // java.lang.reflect.InvocationHandler
    public final Object invoke(Object obj, Method method, Object[] objArr) {
        wh.p.g(obj, "proxy");
        wh.p.g(objArr, "args");
        r1 r1Var = r1.a;
        wh.p.f("r1", "access$getTAG$p(...)");
        Objects.toString(method);
        if (method == null) {
            return null;
        }
        if (!fi.y.B("onSuccess", method.getName(), true)) {
            if (!fi.y.B("onError", method.getName(), true)) {
                return null;
            }
            r1.a.c(this.b);
            this.a.countDown();
            return null;
        }
        HashMap mapJ = kotlin.collections.a.j(new Pair[]{ih.i.a("latency", Long.valueOf(SystemClock.elapsedRealtime() - this.c)), ih.i.a("size", 0), ih.i.a("assetType", "image"), ih.i.a("networkType", E3.q()), ih.i.a("adType", this.d)});
        ic icVar = ic.a;
        ic.b("AssetDownloaded", mapJ, mc.SDK);
        r1.a.d(this.b);
        this.a.countDown();
        return null;
    }
}
