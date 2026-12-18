package com.inmobi.media;

import android.content.Context;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: com.inmobi.media.o, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public final class C0030o extends Lambda implements vh.a {
    public final /* synthetic */ Context a;
    public final /* synthetic */ C0029n b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0030o(Context context, C0029n c0029n) {
        super(0);
        this.a = context;
        this.b = c0029n;
    }

    public final Object invoke() {
        this.a.unregisterReceiver(this.b);
        return ih.s.a;
    }
}
