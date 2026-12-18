package com.fyber.inneractive.sdk.util;

import java.util.concurrent.ConcurrentLinkedQueue;

/* JADX INFO: renamed from: com.fyber.inneractive.sdk.util.j, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes9.dex */
public final class C0017j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ConcurrentLinkedQueue f234a = new ConcurrentLinkedQueue();
    public final InterfaceC0016i b;

    public C0017j(int i, InterfaceC0016i interfaceC0016i) {
        for (int i2 = 0; i2 < i; i2++) {
            this.f234a.offer(interfaceC0016i.a());
        }
        this.b = interfaceC0016i;
    }
}
