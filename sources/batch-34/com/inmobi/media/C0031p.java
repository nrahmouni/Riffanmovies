package com.inmobi.media;

import android.content.Context;
import java.util.concurrent.ScheduledFuture;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: com.inmobi.media.p, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public final class C0031p extends Lambda implements vh.a {
    public final /* synthetic */ Context a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0031p(Context context) {
        super(0);
        this.a = context;
    }

    public final Object invoke() {
        C0029n c0029n = C0033s.c;
        if (c0029n != null) {
            z2.a(new C0030o(this.a, c0029n));
            C0033s.c = null;
        }
        ScheduledFuture scheduledFuture = C0033s.f;
        if (scheduledFuture != null) {
            scheduledFuture.cancel(true);
        }
        C0032q c0032q = C0033s.h;
        if (c0032q != null) {
            Kb.f().a(c0032q);
        }
        C0033s.h = null;
        C0033s.f = null;
        return ih.s.a;
    }
}
