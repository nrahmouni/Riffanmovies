package ti;

import java.util.Iterator;
import wh.p;

/* JADX INFO: compiled from: SerialDescriptor.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public final class g {

    /* JADX INFO: compiled from: SerialDescriptor.kt */
    public static final class a implements Iterator<f>, xh.a {
        public int a;
        public final /* synthetic */ f b;

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        public a(f fVar) {
            this.b = fVar;
            this.a = fVar.e();
        }

        @Override // java.util.Iterator
        /* JADX INFO: renamed from: a, reason: from bridge method before code generation */
        public f next() {
            f fVar = this.b;
            int iE = fVar.e();
            int i = this.a;
            this.a = i - 1;
            return fVar.d(iE - i);
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.a > 0;
        }
    }

    /* JADX INFO: compiled from: SerialDescriptor.kt */
    public static final class b implements Iterator<String>, xh.a {
        public int a;
        public final /* synthetic */ f b;

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        public b(f fVar) {
            this.b = fVar;
            this.a = fVar.e();
        }

        @Override // java.util.Iterator
        /* JADX INFO: renamed from: a, reason: from bridge method before code generation */
        public String next() {
            f fVar = this.b;
            int iE = fVar.e();
            int i = this.a;
            this.a = i - 1;
            return fVar.f(iE - i);
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.a > 0;
        }
    }

    /* JADX INFO: compiled from: Iterables.kt */
    public static final class c implements Iterable<f>, xh.a {
        public final /* synthetic */ f a;

        public c(f fVar) {
            this.a = fVar;
        }

        @Override // java.lang.Iterable
        public Iterator<f> iterator() {
            return new a(this.a);
        }
    }

    /* JADX INFO: compiled from: Iterables.kt */
    public static final class d implements Iterable<String>, xh.a {
        public final /* synthetic */ f a;

        public d(f fVar) {
            this.a = fVar;
        }

        @Override // java.lang.Iterable
        public Iterator<String> iterator() {
            return new b(this.a);
        }
    }

    public static final Iterable<f> a(f fVar) {
        p.g(fVar, "<this>");
        return new c(fVar);
    }

    public static final Iterable<String> b(f fVar) {
        p.g(fVar, "<this>");
        return new d(fVar);
    }
}
