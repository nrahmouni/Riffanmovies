package com.inmobi.media;

import java.util.concurrent.ScheduledFuture;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: com.inmobi.media.q, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public final class C0032q extends Lambda implements vh.l {
    public final /* synthetic */ long a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0032q(long j) {
        super(1);
        this.a = j;
    }

    public final Object invoke(Object obj) {
        b2 b2Var = (b2) obj;
        wh.p.g(b2Var, "it");
        int i = b2Var.a;
        if (i != 101) {
            if (i == 102) {
                ScheduledFuture scheduledFuture = C0033s.f;
                if (scheduledFuture != null) {
                    scheduledFuture.cancel(true);
                }
                C0033s.f = null;
            }
        } else if (C0033s.f == null && C0033s.d.get()) {
            C0033s.a(this.a);
        }
        return ih.s.a;
    }
}
