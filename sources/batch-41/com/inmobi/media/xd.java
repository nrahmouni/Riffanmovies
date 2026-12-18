package com.inmobi.media;

import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class xd extends Lambda implements vh.a {
    public final /* synthetic */ yd a;

    public static final void a(yd ydVar) {
        wh.p.g(ydVar, "this$0");
        ydVar.c.post((td) ydVar.k.getValue());
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xd(yd ydVar) {
        super(0);
        this.a = ydVar;
    }

    /* JADX INFO: renamed from: a, reason: from bridge method before code generation */
    public final Runnable invoke() {
        return new z6.h7(this.a);
    }
}
