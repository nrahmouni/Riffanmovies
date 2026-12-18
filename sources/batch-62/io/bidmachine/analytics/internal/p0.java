package io.bidmachine.analytics.internal;

import hi.u0;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.CoroutineDispatcher;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final class p0 {
    public static final d g = new d(null);
    private static final p0 h = new p0(a.a, b.a, c.a);
    private final vh.a<CoroutineDispatcher> a;
    private final vh.a<CoroutineDispatcher> b;
    private final vh.a<CoroutineDispatcher> c;
    private final ih.h d = kotlin.b.b(new g());

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final ih.h f85e = kotlin.b.b(new f());
    private final ih.h f = kotlin.b.b(new e());

    public static final class e extends Lambda implements vh.a<CoroutineDispatcher> {
        public e() {
            super(0);
        }

        /* JADX INFO: renamed from: a, reason: from bridge method before code generation */
        public final CoroutineDispatcher invoke() {
            return (CoroutineDispatcher) p0.this.c.invoke();
        }
    }

    public static final class f extends Lambda implements vh.a<CoroutineDispatcher> {
        public f() {
            super(0);
        }

        /* JADX INFO: renamed from: a, reason: from bridge method before code generation */
        public final CoroutineDispatcher invoke() {
            return (CoroutineDispatcher) p0.this.b.invoke();
        }
    }

    public static final class g extends Lambda implements vh.a<CoroutineDispatcher> {
        public g() {
            super(0);
        }

        /* JADX INFO: renamed from: a, reason: from bridge method before code generation */
        public final CoroutineDispatcher invoke() {
            return (CoroutineDispatcher) p0.this.a.invoke();
        }
    }

    public static final class a extends Lambda implements vh.a<CoroutineDispatcher> {
        public static final a a = new a();

        public a() {
            super(0);
        }

        /* JADX INFO: renamed from: a, reason: from bridge method before code generation */
        public final CoroutineDispatcher invoke() {
            return u0.c();
        }
    }

    public static final class b extends Lambda implements vh.a<CoroutineDispatcher> {
        public static final b a = new b();

        public b() {
            super(0);
        }

        /* JADX INFO: renamed from: a, reason: from bridge method before code generation */
        public final CoroutineDispatcher invoke() {
            return u0.b();
        }
    }

    public static final class c extends Lambda implements vh.a<CoroutineDispatcher> {
        public static final c a = new c();

        public c() {
            super(0);
        }

        /* JADX INFO: renamed from: a, reason: from bridge method before code generation */
        public final CoroutineDispatcher invoke() {
            return u0.a();
        }
    }

    public static final class d {
        private d() {
        }

        public /* synthetic */ d(wh.i iVar) {
            this();
        }

        public final p0 a() {
            return p0.h;
        }
    }

    public final CoroutineDispatcher b() {
        return (CoroutineDispatcher) this.f.getValue();
    }

    public final CoroutineDispatcher c() {
        return (CoroutineDispatcher) this.f85e.getValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public p0(vh.a<? extends CoroutineDispatcher> aVar, vh.a<? extends CoroutineDispatcher> aVar2, vh.a<? extends CoroutineDispatcher> aVar3) {
        this.a = aVar;
        this.b = aVar2;
        this.c = aVar3;
    }
}
