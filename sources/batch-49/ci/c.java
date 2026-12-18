package ci;

import wh.p;

/* JADX INFO: compiled from: PrimitiveRanges.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final class c extends ci.a implements d<Character> {
    public static final a e = new a(null);
    public static final c f = new c((char) 1, (char) 0);

    /* JADX INFO: compiled from: PrimitiveRanges.kt */
    public static final class a {
        public a() {
        }

        public /* synthetic */ a(wh.i iVar) {
            this();
        }
    }

    public c(char c, char c2) {
        super(c, c2, 1);
    }

    public boolean equals(Object obj) {
        if (obj instanceof c) {
            if (!isEmpty() || !((c) obj).isEmpty()) {
                c cVar = (c) obj;
                if (e() != cVar.e() || f() != cVar.f()) {
                }
            }
            return true;
        }
        return false;
    }

    public String toString() {
        return e() + ".." + f();
    }

    /* JADX INFO: renamed from: h, reason: from bridge method before code generation */
    public Character getEndInclusive() {
        return Character.valueOf(f());
    }

    public int hashCode() {
        if (isEmpty()) {
            return -1;
        }
        return (e() * 31) + f();
    }

    /* JADX INFO: renamed from: i, reason: from bridge method before code generation */
    public Character getStart() {
        return Character.valueOf(e());
    }

    public boolean isEmpty() {
        if (p.i(e(), f()) > 0) {
            return true;
        }
        return false;
    }
}
