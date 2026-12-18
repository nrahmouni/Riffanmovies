package ci;

import jh.q;

/* JADX INFO: compiled from: Progressions.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public class a implements Iterable<Character>, xh.a {
    public static final C0002a d = new C0002a(null);
    public final char a;
    public final char b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f16c;

    /* JADX INFO: renamed from: ci.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Progressions.kt */
    public static final class C0002a {
        public C0002a() {
        }

        public /* synthetic */ C0002a(wh.i iVar) {
            this();
        }
    }

    public final char e() {
        return this.a;
    }

    public final char f() {
        return this.b;
    }

    @Override // java.lang.Iterable
    /* JADX INFO: renamed from: g, reason: from bridge method before code generation */
    public q iterator() {
        return new b(this.a, this.b, this.f16c);
    }

    public a(char c2, char c3, int i) {
        if (i != 0) {
            if (i != Integer.MIN_VALUE) {
                this.a = c2;
                this.b = (char) qh.c.b(c2, c3, i);
                this.f16c = i;
                return;
            }
            throw new IllegalArgumentException("Step must be greater than Int.MIN_VALUE to avoid overflow on negation.");
        }
        throw new IllegalArgumentException("Step must be non-zero.");
    }
}
