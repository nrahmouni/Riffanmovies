package com.fyber.inneractive.sdk.player.exoplayer2.util;

import android.os.Trace;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes9.dex */
public abstract class w {
    public static void a(String str) {
        if (z.f188a >= 18) {
            Trace.beginSection(str);
        }
    }

    public static void a() {
        if (z.f188a >= 18) {
            Trace.endSection();
        }
    }
}
