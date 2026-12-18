package x;

import android.os.Handler;
import android.os.Looper;
import org.fourthline.cling.model.message.UpnpResponse;
import org.fourthline.cling.support.lastchange.LastChangeParser;

/* JADX INFO: compiled from: ServiceExecutor.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public abstract class e {
    public final hl.b a;
    public final ql.l<?, ?> b;
    public final Handler c;

    /* JADX INFO: compiled from: ServiceExecutor.kt */
    public static final class a extends e implements x.b {
        public final v.b d;

        /* JADX INFO: renamed from: x.e$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: ServiceExecutor.kt */
        public static final class C0032a extends am.a {
            public final /* synthetic */ a d;
            public final /* synthetic */ p<ih.s> e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C0032a(String str, a aVar, p<ih.s> pVar, ql.l<?, ?> lVar) {
                super(lVar, str);
                this.d = aVar;
                this.e = pVar;
            }

            public void d(jl.d<?> dVar, UpnpResponse upnpResponse, String str) {
                a aVar = this.d;
                p<ih.s> pVar = this.e;
                if (str == null) {
                    str = "Error";
                }
                aVar.l(pVar, str);
            }

            public void h(jl.d<?> dVar) {
                this.d.o(this.e, ih.s.a);
            }
        }

        /* JADX INFO: compiled from: ServiceExecutor.kt */
        public static final class b extends am.b {
            public final /* synthetic */ a d;
            public final /* synthetic */ p<ih.s> e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(String str, String str2, a aVar, p<ih.s> pVar, ql.l<?, ?> lVar) {
                super(lVar, str, str2);
                this.d = aVar;
                this.e = pVar;
            }

            public void d(jl.d<?> dVar, UpnpResponse upnpResponse, String str) {
                a aVar = this.d;
                p<ih.s> pVar = this.e;
                if (str == null) {
                    str = "Error";
                }
                aVar.l(pVar, str);
            }

            public void h(jl.d<?> dVar) {
                this.d.o(this.e, ih.s.a);
            }
        }

        /* JADX INFO: compiled from: ServiceExecutor.kt */
        public static final class c extends am.c {
            public final /* synthetic */ p<ih.s> e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public c(p<ih.s> pVar, ql.l<?, ?> lVar) {
                super(lVar);
                this.e = pVar;
            }

            public void d(jl.d<?> dVar, UpnpResponse upnpResponse, String str) {
                a aVar = a.this;
                p<ih.s> pVar = this.e;
                if (str == null) {
                    str = "Error";
                }
                aVar.l(pVar, str);
            }

            public void h(jl.d<?> dVar) {
                a.this.o(this.e, ih.s.a);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(hl.b bVar, ql.l<?, ?> lVar) {
            super(bVar, lVar);
            wh.p.g(bVar, "controlPoint");
            this.d = v.b.b.a("AvTransportService");
        }

        @Override // x.b
        public void a(String str, p<ih.s> pVar) {
            wh.p.g(str, "speed");
            v.b.f(h(), "Play", null, 2, null);
            if (j("Play")) {
                e.m(this, pVar, null, 2, null);
            } else {
                e.g(this, new C0032a(str, this, pVar, i()), false, 2, null);
            }
        }

        @Override // x.b
        public void b(String str, String str2, p<ih.s> pVar) {
            wh.p.g(str, "uri");
            wh.p.g(str2, "title");
            v.b.f(h(), "SetAVTransportURI: " + str2 + ", " + str, null, 2, null);
            if (j("SetAVTransportURI")) {
                e.m(this, pVar, null, 2, null);
                return;
            }
            String strB = n.a.b(str, str2);
            v.b.f(h(), "SetAVTransportURI: " + strB, null, 2, null);
            e.g(this, new b(str, strB, this, pVar, i()), false, 2, null);
        }

        @Override // x.e
        public v.b h() {
            return this.d;
        }

        @Override // x.b
        public void c(p<ih.s> pVar) {
            v.b.f(h(), "Stop", null, 2, null);
            if (j("Stop")) {
                e.m(this, pVar, null, 2, null);
            } else {
                e.g(this, new c(pVar, i()), false, 2, null);
            }
        }
    }

    /* JADX INFO: compiled from: ServiceExecutor.kt */
    public static final class b extends e {
        public final v.b d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(hl.b bVar, ql.l<?, ?> lVar) {
            super(bVar, lVar);
            wh.p.g(bVar, "controlPoint");
            this.d = v.b.b.a("ContentService");
        }

        @Override // x.e
        public v.b h() {
            return this.d;
        }
    }

    /* JADX INFO: compiled from: ServiceExecutor.kt */
    public static final class c extends e {
        public final v.b d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(hl.b bVar, ql.l<?, ?> lVar) {
            super(bVar, lVar);
            wh.p.g(bVar, "controlPoint");
            this.d = v.b.b.a("RendererService");
        }

        @Override // x.e
        public v.b h() {
            return this.d;
        }
    }

    public abstract v.b h();

    public e(hl.b bVar, ql.l<?, ?> lVar) {
        wh.p.g(bVar, "controlPoint");
        this.a = bVar;
        this.b = lVar;
        this.c = new Handler(Looper.getMainLooper());
    }

    public static /* synthetic */ void g(e eVar, hl.a aVar, boolean z, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: executeAction");
        }
        if ((i & 2) != 0) {
            z = true;
        }
        eVar.f(aVar, z);
    }

    public static /* synthetic */ void m(e eVar, p pVar, String str, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: notifyFailure");
        }
        if ((i & 2) != 0) {
            str = "Service not support this action.";
        }
        eVar.l(pVar, str);
    }

    public final void f(hl.a aVar, boolean z) {
        wh.p.g(aVar, "actionCallback");
        this.a.d(new x.a(aVar, z));
    }

    public final ql.l<?, ?> i() {
        return this.b;
    }

    public final boolean j(String str) {
        wh.p.g(str, "actionName");
        ql.l<?, ?> lVar = this.b;
        boolean z = (lVar != null ? lVar.a(str) : null) == null;
        if (z) {
            v.b.i(h(), "[Unsupported]" + str, null, 2, null);
        }
        return z;
    }

    public final <T> void l(final p<T> pVar, final String str) {
        wh.p.g(str, "exception");
        if (pVar != null) {
            k(new Runnable() { // from class: x.d
                @Override // java.lang.Runnable
                public final void run() {
                    e.n(pVar, str);
                }
            });
        }
    }

    public final <T> void o(final p<T> pVar, final T t) {
        if (pVar != null) {
            k(new Runnable() { // from class: x.c
                @Override // java.lang.Runnable
                public final void run() {
                    e.p(pVar, t);
                }
            });
        }
    }

    public final void q(r rVar, LastChangeParser lastChangeParser) {
        wh.p.g(rVar, "subscriptionCallback");
        wh.p.g(lastChangeParser, "lastChangeParser");
        this.a.c(new k(this.b, 0, lastChangeParser, rVar, 2, null));
    }

    public static final void n(p pVar, String str) {
        pVar.onFailure(str);
    }

    public static final void p(p pVar, Object obj) {
        pVar.onSuccess(obj);
    }

    public final void k(Runnable runnable) {
        if (!wh.p.b(Looper.myLooper(), Looper.getMainLooper())) {
            this.c.post(runnable);
        } else {
            runnable.run();
        }
    }
}
