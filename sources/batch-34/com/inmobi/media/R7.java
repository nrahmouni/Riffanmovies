package com.inmobi.media;

import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public final class R7 extends Lambda implements vh.a {
    public final /* synthetic */ String a;
    public final /* synthetic */ S7 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public R7(S7 s7, String str) {
        super(0);
        this.a = str;
        this.b = s7;
    }

    public final Object invoke() {
        C0025j c0025jB = Db.a().b(this.a);
        v4 v4VarA = null;
        if (c0025jB == null) {
            return null;
        }
        S7 s7 = this.b;
        try {
            String str = c0025jB.c;
            if (str == null) {
                return null;
            }
            v4VarA = S7.a(s7, str);
            ih.s sVar = ih.s.a;
            return v4VarA;
        } catch (Exception e) {
            wh.p.f(s7.x, "access$getTAG$p(...)");
            w5 w5Var = w5.a;
            w5.d.a(c5.a(e, "event"));
            ih.s sVar2 = ih.s.a;
            return v4VarA;
        }
    }
}
