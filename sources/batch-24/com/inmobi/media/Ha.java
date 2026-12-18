package com.inmobi.media;

import android.content.Context;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public final class Ha extends Lambda implements vh.a {
    public static final Ha a = new Ha();

    public Ha() {
        super(0);
    }

    public final Object invoke() {
        ConcurrentHashMap concurrentHashMap = e6.b;
        Context contextD = Kb.d();
        wh.p.d(contextD);
        e6 e6VarA = d6.a(contextD, "default");
        wh.p.g("enableImraidLogs", "key");
        return Boolean.valueOf(e6VarA.a.getBoolean("enableImraidLogs", false));
    }
}
