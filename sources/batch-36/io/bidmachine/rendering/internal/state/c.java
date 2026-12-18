package io.bidmachine.rendering.internal.state;

import io.bidmachine.rendering.internal.h;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.internal.Lambda;
import wh.p;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public final class c extends d {
    private final h n;
    private final ih.h o;

    public static final class a extends Lambda implements vh.a {
        public a() {
            super(0);
        }

        /* JADX INFO: renamed from: a, reason: from bridge method before code generation */
        public final b invoke() {
            c cVar = c.this;
            return new b(cVar, cVar.n());
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(String str, h hVar) {
        super(str);
        p.g(str, "parent");
        p.g(hVar, "coroutineDispatchers");
        this.n = hVar;
        this.o = kotlin.b.a(LazyThreadSafetyMode.PUBLICATION, new a());
    }

    public final h n() {
        return this.n;
    }

    public final b o() {
        return (b) this.o.getValue();
    }
}
