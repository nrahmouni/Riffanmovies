package com.inmobi.media;

import android.content.Context;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class m5 extends Lambda implements vh.a {
    public static final m5 a = new m5();

    public m5() {
        super(0);
    }

    public final Object invoke() {
        Context contextD = Kb.d();
        if (contextD != null) {
            ConcurrentHashMap concurrentHashMap = e6.b;
            return d6.a(contextD, "inmobi_store");
        }
        return null;
    }
}
