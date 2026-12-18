package io.bidmachine.rendering.internal;

import android.content.Context;
import android.content.Intent;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public abstract class b {
    public static final Intent a(Context context, Class cls) {
        wh.p.g(context, "<this>");
        wh.p.g(cls, "clazz");
        Intent intent = new Intent(context, (Class<?>) cls);
        intent.addFlags(268435456);
        intent.addFlags(8388608);
        return intent;
    }
}
