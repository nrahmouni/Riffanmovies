package io.bidmachine.rendering.internal;

import hi.u0;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.CoroutineDispatcher;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final class h {
    public static final e i = new e(null);

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final h f4j = new h(a.a, b.a, c.a, d.a);
    private final vh.a a;
    private final vh.a b;
    private final vh.a c;
    private final vh.a d;
    private final ih.h e;
    private final ih.h f;
    private final ih.h g;
    private final ih.h h;

    public static final class a extends Lambda implements vh.a {
        public static final a a = new a();

        public a() {
            super(0);
        }

        /* JADX INFO: renamed from: a, reason: from bridge method before code generation */
        public final CoroutineDispatcher invoke() {
            return u0.c();
        }
    }

    public static final class b extends Lambda implements vh.a {
        public static final b a = new b();

        public b() {
            super(0);
        }

        /* JADX INFO: renamed from: a, reason: from bridge method before code generation */
        public final CoroutineDispatcher invoke() {
            return u0.c().r();
        }
    }

    public static final class c extends Lambda implements vh.a {
        public static final c a = new c();

        public c() {
            super(0);
        }

        /* JADX INFO: renamed from: a, reason: from bridge method before code generation */
        public final CoroutineDispatcher invoke() {
            return u0.b();
        }
    }

    public static final class d extends Lambda implements vh.a {
        public static final d a = new d();

        public d() {
            super(0);
        }

        /* JADX INFO: renamed from: a, reason: from bridge method before code generation */
        public final CoroutineDispatcher invoke() {
            return u0.a();
        }
    }

    public static final class f extends Lambda implements vh.a {
        public f() {
            super(0);
        }

        /* JADX INFO: renamed from: a, reason: from bridge method before code generation */
        public final CoroutineDispatcher invoke() {
            return (CoroutineDispatcher) h.this.d.invoke();
        }
    }

    public static final class g extends Lambda implements vh.a {
        public g() {
            super(0);
        }

        /* JADX INFO: renamed from: a, reason: from bridge method before code generation */
        public final CoroutineDispatcher invoke() {
            return (CoroutineDispatcher) h.this.c.invoke();
        }
    }

    /* JADX INFO: renamed from: io.bidmachine.rendering.internal.h$h, reason: collision with other inner class name */
    public static final class C0004h extends Lambda implements vh.a {
        public C0004h() {
            super(0);
        }

        /* JADX INFO: renamed from: a, reason: from bridge method before code generation */
        public final CoroutineDispatcher invoke() {
            return (CoroutineDispatcher) h.this.a.invoke();
        }
    }

    public static final class i extends Lambda implements vh.a {
        public i() {
            super(0);
        }

        /* JADX INFO: renamed from: a, reason: from bridge method before code generation */
        public final CoroutineDispatcher invoke() {
            return (CoroutineDispatcher) h.this.b.invoke();
        }
    }

    public h(vh.a aVar, vh.a aVar2, vh.a aVar3, vh.a aVar4) {
        wh.p.g(aVar, "mainProvider");
        wh.p.g(aVar2, "mainImmediateProvider");
        wh.p.g(aVar3, "ioProvider");
        wh.p.g(aVar4, "defaultProvider");
        this.a = aVar;
        this.b = aVar2;
        this.c = aVar3;
        this.d = aVar4;
        this.e = kotlin.b.b(new C0004h());
        this.f = kotlin.b.b(new i());
        this.g = kotlin.b.b(new g());
        this.h = kotlin.b.b(new f());
    }

    public static final h f() {
        return i.a();
    }

    public final CoroutineDispatcher e() {
        return (CoroutineDispatcher) this.f.getValue();
    }

    public static final class e {
        private e() {
        }

        public final h a() {
            return h.f4j;
        }

        public /* synthetic */ e(wh.i iVar) {
            this();
        }
    }

    public final CoroutineDispatcher b() {
        return (CoroutineDispatcher) this.h.getValue();
    }

    public final CoroutineDispatcher c() {
        return (CoroutineDispatcher) this.g.getValue();
    }

    public final CoroutineDispatcher d() {
        return (CoroutineDispatcher) this.e.getValue();
    }
}
