package com.inmobi.media;

import kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: com.inmobi.media.d, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public final class C0019d extends Lambda implements vh.a {
    public final /* synthetic */ Lambda a;
    public final /* synthetic */ o0 b;
    public final /* synthetic */ X9 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public C0019d(vh.a aVar, o0 o0Var, X9 x9) {
        super(0);
        this.a = (Lambda) aVar;
        this.b = o0Var;
        this.c = x9;
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [kotlin.jvm.internal.Lambda, vh.a] */
    public final Object invoke() {
        try {
            if (((Boolean) this.a.invoke()).booleanValue()) {
                this.c.a(this.b.a());
            } else {
                this.c.onError(new Exception("Capture Aborted: Should Capture not satisfied"));
            }
        } catch (Exception e) {
            this.c.onError(e);
        }
        return ih.s.a;
    }
}
