package ej;

import java.util.Comparator;

/* JADX INFO: compiled from: IDanmakus.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public interface k {

    /* JADX INFO: compiled from: IDanmakus.java */
    public static class a implements Comparator<ej.c> {
        public boolean a;

        /* JADX INFO: renamed from: a */
        public int compare(ej.c cVar, ej.c cVar2) {
            if (this.a && kj.a.g(cVar, cVar2)) {
                return 0;
            }
            return kj.a.d(cVar, cVar2);
        }

        public void b(boolean z) {
            this.a = z;
        }

        public a(boolean z) {
            b(z);
        }
    }

    /* JADX INFO: compiled from: IDanmakus.java */
    public static abstract class b<Progress, Result> {
        public abstract int a(Progress progress);

        public void b() {
        }

        public void c() {
        }

        public Result d() {
            return null;
        }
    }

    /* JADX INFO: compiled from: IDanmakus.java */
    public static abstract class c<Progress> extends b<Progress, Void> {
    }

    /* JADX INFO: compiled from: IDanmakus.java */
    public static class e extends a {
        @Override // java.util.Comparator
        /* JADX INFO: renamed from: a */
        public int compare(ej.c cVar, ej.c cVar2) {
            if (this.a && kj.a.g(cVar, cVar2)) {
                return 0;
            }
            return Float.compare(cVar.l(), cVar2.l());
        }

        public e(boolean z) {
            super(z);
        }
    }

    /* JADX INFO: compiled from: IDanmakus.java */
    public static class f extends a {
        @Override // java.util.Comparator
        /* JADX INFO: renamed from: a */
        public int compare(ej.c cVar, ej.c cVar2) {
            if (this.a && kj.a.g(cVar, cVar2)) {
                return 0;
            }
            return Float.compare(cVar2.l(), cVar.l());
        }

        public f(boolean z) {
            super(z);
        }
    }

    boolean a(ej.c cVar);

    k b(long j, long j2);

    void c(b<? super ej.c, ?> bVar);

    void clear();

    boolean d(ej.c cVar);

    k e(long j, long j2);

    boolean f(ej.c cVar);

    ej.c first();

    void g(b<? super ej.c, ?> bVar);

    boolean isEmpty();

    ej.c last();

    int size();

    /* JADX INFO: compiled from: IDanmakus.java */
    public static class d extends a {
        public d(boolean z) {
            super(z);
        }

        @Override // java.util.Comparator
        /* JADX INFO: renamed from: a, reason: from bridge method before code generation */
        public int compare(ej.c cVar, ej.c cVar2) {
            return super.compare(cVar, cVar2);
        }
    }
}
