package com.inmobi.media;

import android.os.Handler;
import android.os.Looper;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class ec extends Lambda implements vh.a {
    public static final ec a = new ec();

    public ec() {
        super(0);
    }

    public final Object invoke() {
        return new Handler(Looper.getMainLooper());
    }
}
