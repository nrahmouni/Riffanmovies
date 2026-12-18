package com.unity3d.ads.core.extensions;

import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.Timestamp;
import wh.p;

/* JADX INFO: compiled from: TimestampExtensions.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final class TimestampExtensionsKt {
    public static final long duration(long j) {
        return System.nanoTime() - j;
    }

    public static final Timestamp fromMillis(long j) {
        long j2 = 1000;
        GeneratedMessageLite generatedMessageLiteBuild = Timestamp.newBuilder().setSeconds(j / j2).setNanos((int) ((j % j2) * ((long) 1000000))).build();
        p.f(generatedMessageLiteBuild, "newBuilder().setSeconds(…000000).toInt())).build()");
        return (Timestamp) generatedMessageLiteBuild;
    }
}
