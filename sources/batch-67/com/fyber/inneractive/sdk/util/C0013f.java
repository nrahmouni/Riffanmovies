package com.fyber.inneractive.sdk.util;

import java.nio.ByteBuffer;
import java.util.concurrent.ConcurrentLinkedQueue;

/* JADX INFO: renamed from: com.fyber.inneractive.sdk.util.f, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes9.dex */
public final class C0013f {
    public static final C0013f b = new C0013f();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ConcurrentLinkedQueue f232a = new ConcurrentLinkedQueue();

    public C0013f() {
        for (int i = 0; i < 2; i++) {
            this.f232a.offer(ByteBuffer.allocateDirect(16384));
        }
    }
}
