package com.ironsource;

import com.ironsource.mediationsdk.logger.IronSourceError;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class r0 implements tv {
    private final String a;
    private final yi b;
    private final boolean c;

    public static final class a extends Lambda implements vh.a<IronSourceError> {
        public static final a a = new a();

        public a() {
            super(0);
        }

        /* JADX INFO: renamed from: a, reason: from bridge method before code generation */
        public final IronSourceError invoke() {
            return tb.a.r();
        }
    }

    public static final class b extends Lambda implements vh.a<IronSourceError> {
        public static final b a = new b();

        public b() {
            super(0);
        }

        /* JADX INFO: renamed from: a, reason: from bridge method before code generation */
        public final IronSourceError invoke() {
            return tb.a.o();
        }
    }

    public static final class c extends Lambda implements vh.a<IronSourceError> {
        public static final c a = new c();

        public c() {
            super(0);
        }

        /* JADX INFO: renamed from: a, reason: from bridge method before code generation */
        public final IronSourceError invoke() {
            return tb.a.n();
        }
    }

    public static final class d extends Lambda implements vh.a<IronSourceError> {
        public static final d a = new d();

        public d() {
            super(0);
        }

        /* JADX INFO: renamed from: a, reason: from bridge method before code generation */
        public final IronSourceError invoke() {
            return tb.a.q();
        }
    }

    public static final class e extends Lambda implements vh.a<IronSourceError> {
        public static final e a = new e();

        public e() {
            super(0);
        }

        /* JADX INFO: renamed from: a, reason: from bridge method before code generation */
        public final IronSourceError invoke() {
            return tb.a.o();
        }
    }

    public static final class f extends Lambda implements vh.a<IronSourceError> {
        public static final f a = new f();

        public f() {
            super(0);
        }

        /* JADX INFO: renamed from: a, reason: from bridge method before code generation */
        public final IronSourceError invoke() {
            return tb.a.g();
        }
    }

    public r0(String str, yi yiVar, boolean z) {
        wh.p.g(str, "adm");
        this.a = str;
        this.b = yiVar;
        this.c = z;
    }

    public void a() throws sr {
        a(this.c, a.a);
        a(this.b != null, b.a);
        yi yiVar = this.b;
        if (yiVar != null) {
            if (yiVar.c() == aj.c) {
                a(this.a.length() == 0, c.a);
            }
            if (yiVar.c() == aj.d) {
                a(this.a.length() > 0, d.a);
            }
            a(yiVar.c() != aj.e, e.a);
            a(yiVar.b().length() > 0, f.a);
        }
    }
}
