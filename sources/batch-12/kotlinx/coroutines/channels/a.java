package kotlinx.coroutines.channels;

import wh.i;
import wh.p;

/* JADX INFO: compiled from: Channel.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class a<T> {
    public static final b b = new b(null);
    public static final c c = new c();
    public final Object a;

    /* JADX INFO: renamed from: kotlinx.coroutines.channels.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Channel.kt */
    public static final class C0006a extends c {
        public final Throwable a;

        public boolean equals(Object obj) {
            return (obj instanceof C0006a) && p.b(this.a, ((C0006a) obj).a);
        }

        public int hashCode() {
            Throwable th = this.a;
            if (th != null) {
                return th.hashCode();
            }
            return 0;
        }

        @Override // kotlinx.coroutines.channels.a.c
        public String toString() {
            return "Closed(" + this.a + ')';
        }

        public C0006a(Throwable th) {
            this.a = th;
        }
    }

    /* JADX INFO: compiled from: Channel.kt */
    public static final class b {
        public b() {
        }

        public /* synthetic */ b(i iVar) {
            this();
        }

        public final <E> Object a(Throwable th) {
            return a.c(new C0006a(th));
        }

        public final <E> Object b() {
            return a.c(a.c);
        }

        public final <E> Object c(E e) {
            return a.c(e);
        }
    }

    /* JADX INFO: compiled from: Channel.kt */
    public static class c {
        public String toString() {
            return "Failed";
        }
    }

    public static final /* synthetic */ a b(Object obj) {
        return new a(obj);
    }

    public static <T> Object c(Object obj) {
        return obj;
    }

    public static boolean d(Object obj, Object obj2) {
        return (obj2 instanceof a) && p.b(obj, ((a) obj2).k());
    }

    public static int g(Object obj) {
        if (obj == null) {
            return 0;
        }
        return obj.hashCode();
    }

    public boolean equals(Object obj) {
        return d(this.a, obj);
    }

    public int hashCode() {
        return g(this.a);
    }

    public final /* synthetic */ Object k() {
        return this.a;
    }

    public static final Throwable e(Object obj) {
        C0006a c0006a = obj instanceof C0006a ? (C0006a) obj : null;
        if (c0006a != null) {
            return c0006a.a;
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final T f(Object obj) {
        if (obj instanceof c) {
            return null;
        }
        return obj;
    }

    public static final boolean h(Object obj) {
        return obj instanceof C0006a;
    }

    public static final boolean i(Object obj) {
        return !(obj instanceof c);
    }

    public static String j(Object obj) {
        if (obj instanceof C0006a) {
            return ((C0006a) obj).toString();
        }
        return "Value(" + obj + ')';
    }

    public String toString() {
        return j(this.a);
    }

    public /* synthetic */ a(Object obj) {
        this.a = obj;
    }
}
