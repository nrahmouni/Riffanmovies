package com.ironsource;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public interface h3 {

    public static final class a {
        public static final C0000a a = new C0000a(null);

        /* JADX INFO: renamed from: com.ironsource.h3$a$a, reason: collision with other inner class name */
        public static final class C0000a {
            private C0000a() {
            }

            public /* synthetic */ C0000a(wh.i iVar) {
                this();
            }

            public final h3 a() {
                return new b(b.f, new ArrayList());
            }

            public final h3 a(k3.j jVar, k3.k kVar) {
                wh.p.g(jVar, "errorCode");
                wh.p.g(kVar, "errorReason");
                return new b(b.c, jh.s.m(new l3[]{jVar, kVar}));
            }

            public final h3 a(boolean z) {
                return z ? new b(b.j, new ArrayList()) : new b(b.k, new ArrayList());
            }

            public final h3 a(l3... l3VarArr) {
                wh.p.g(l3VarArr, "entity");
                return new b(b.g, jh.s.m(Arrays.copyOf(l3VarArr, l3VarArr.length)));
            }

            public final h3 b(l3... l3VarArr) {
                wh.p.g(l3VarArr, "entity");
                return new b(b.d, jh.s.m(Arrays.copyOf(l3VarArr, l3VarArr.length)));
            }

            public final h3 c(l3... l3VarArr) {
                wh.p.g(l3VarArr, "entity");
                return new b(b.i, jh.s.m(Arrays.copyOf(l3VarArr, l3VarArr.length)));
            }

            public final h3 d(l3... l3VarArr) {
                wh.p.g(l3VarArr, "entity");
                return new b(b.b, jh.s.m(Arrays.copyOf(l3VarArr, l3VarArr.length)));
            }

            public final h3 e(l3... l3VarArr) {
                wh.p.g(l3VarArr, "entity");
                return new b(b.h, jh.s.m(Arrays.copyOf(l3VarArr, l3VarArr.length)));
            }

            public final h3 f(l3... l3VarArr) {
                wh.p.g(l3VarArr, "entity");
                return new b(b.e, jh.s.m(Arrays.copyOf(l3VarArr, l3VarArr.length)));
            }
        }

        public static final class b {
            public static final b a = new b();
            public static final int b = 401;
            public static final int c = 403;
            public static final int d = 404;
            public static final int e = 405;
            public static final int f = 406;
            public static final int g = 407;
            public static final int h = 408;
            public static final int i = 409;
            public static final int j = 410;
            public static final int k = 411;

            private b() {
            }
        }

        public static final h3 a() {
            return a.a();
        }

        public static final h3 a(k3.j jVar, k3.k kVar) {
            return a.a(jVar, kVar);
        }

        public static final h3 a(boolean z) {
            return a.a(z);
        }

        public static final h3 a(l3... l3VarArr) {
            return a.a(l3VarArr);
        }

        public static final h3 b(l3... l3VarArr) {
            return a.b(l3VarArr);
        }

        public static final h3 c(l3... l3VarArr) {
            return a.c(l3VarArr);
        }

        public static final h3 d(l3... l3VarArr) {
            return a.d(l3VarArr);
        }

        public static final h3 e(l3... l3VarArr) {
            return a.e(l3VarArr);
        }

        public static final h3 f(l3... l3VarArr) {
            return a.f(l3VarArr);
        }
    }

    public static final class b implements h3 {
        private final int a;
        private final List<l3> b;

        public b(int i, List<l3> list) {
            wh.p.g(list, "arrayList");
            this.a = i;
            this.b = list;
        }

        @Override // com.ironsource.h3
        public void a(o3 o3Var) {
            wh.p.g(o3Var, "analytics");
            o3Var.a(this.a, this.b);
        }
    }

    public static final class c {
        public static final a a = new a(null);

        public static final class a {
            private a() {
            }

            public /* synthetic */ a(wh.i iVar) {
                this();
            }

            public final h3 a() {
                return new b(b.b, new ArrayList());
            }

            public final h3 a(k3.j jVar, k3.k kVar, k3.f fVar) {
                wh.p.g(jVar, "errorCode");
                wh.p.g(kVar, "errorReason");
                wh.p.g(fVar, "duration");
                return new b(b.d, jh.s.m(new l3[]{jVar, kVar, fVar}));
            }

            public final h3 a(k3.l lVar) {
                wh.p.g(lVar, "ext1");
                return new b(b.h, jh.s.m(new l3[]{lVar}));
            }

            public final h3 a(l3 l3Var) {
                wh.p.g(l3Var, "duration");
                return new b(b.c, jh.s.m(new l3[]{l3Var}));
            }

            public final h3 a(l3... l3VarArr) {
                wh.p.g(l3VarArr, "entity");
                return new b(b.e, jh.s.m(Arrays.copyOf(l3VarArr, l3VarArr.length)));
            }

            public final h3 b() {
                return new b(b.g, new ArrayList());
            }
        }

        public static final class b {
            public static final b a = new b();
            public static final int b = 201;
            public static final int c = 202;
            public static final int d = 203;
            public static final int e = 204;
            public static final int f = 205;
            public static final int g = 206;
            public static final int h = 207;

            private b() {
            }
        }

        public static final h3 a() {
            return a.a();
        }

        public static final h3 a(k3.j jVar, k3.k kVar, k3.f fVar) {
            return a.a(jVar, kVar, fVar);
        }

        public static final h3 a(k3.l lVar) {
            return a.a(lVar);
        }

        public static final h3 a(l3 l3Var) {
            return a.a(l3Var);
        }

        public static final h3 a(l3... l3VarArr) {
            return a.a(l3VarArr);
        }

        public static final h3 b() {
            return a.b();
        }
    }

    public static final class d {
        public static final a a = new a(null);

        public static final class a {
            private a() {
            }

            public /* synthetic */ a(wh.i iVar) {
                this();
            }

            public final h3 a() {
                return new b(101, new ArrayList());
            }

            public final h3 a(k3.f fVar) {
                wh.p.g(fVar, "duration");
                return new b(103, jh.s.m(new l3[]{fVar}));
            }

            public final h3 a(k3.j jVar, k3.k kVar) {
                wh.p.g(jVar, "errorCode");
                wh.p.g(kVar, "errorReason");
                return new b(109, jh.s.m(new l3[]{jVar, kVar}));
            }

            public final h3 a(k3.j jVar, k3.k kVar, k3.f fVar, k3.l lVar) {
                wh.p.g(jVar, "errorCode");
                wh.p.g(kVar, "errorReason");
                wh.p.g(fVar, "duration");
                wh.p.g(lVar, "loaderState");
                return new b(104, jh.s.m(new l3[]{jVar, kVar, fVar, lVar}));
            }

            public final h3 a(l3 l3Var) {
                wh.p.g(l3Var, "ext1");
                return new b(111, jh.s.m(new l3[]{l3Var}));
            }

            public final h3 a(l3... l3VarArr) {
                wh.p.g(l3VarArr, "entity");
                return new b(102, jh.s.m(Arrays.copyOf(l3VarArr, l3VarArr.length)));
            }

            public final h3 b() {
                return new b(112, new ArrayList());
            }

            public final h3 b(l3... l3VarArr) {
                wh.p.g(l3VarArr, "entity");
                return new b(110, jh.s.m(Arrays.copyOf(l3VarArr, l3VarArr.length)));
            }

            public final b c() {
                return new b(105, new ArrayList());
            }
        }

        public static final class b {
            public static final b a = new b();
            public static final int b = 101;
            public static final int c = 102;
            public static final int d = 103;
            public static final int e = 104;
            public static final int f = 105;
            public static final int g = 109;
            public static final int h = 110;
            public static final int i = 111;
            public static final int j = 112;

            private b() {
            }
        }

        public static final h3 a() {
            return a.a();
        }

        public static final h3 a(k3.f fVar) {
            return a.a(fVar);
        }

        public static final h3 a(k3.j jVar, k3.k kVar) {
            return a.a(jVar, kVar);
        }

        public static final h3 a(k3.j jVar, k3.k kVar, k3.f fVar, k3.l lVar) {
            return a.a(jVar, kVar, fVar, lVar);
        }

        public static final h3 a(l3 l3Var) {
            return a.a(l3Var);
        }

        public static final h3 a(l3... l3VarArr) {
            return a.a(l3VarArr);
        }

        public static final h3 b() {
            return a.b();
        }

        public static final h3 b(l3... l3VarArr) {
            return a.b(l3VarArr);
        }

        public static final b c() {
            return a.c();
        }
    }

    void a(o3 o3Var);
}
