package u3;

import androidx.annotation.Nullable;
import e5.r;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: compiled from: Atom.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public abstract class a {
    public final int a;

    /* JADX INFO: renamed from: u3.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Atom.java */
    public static final class C0038a extends a {
        public final long b;
        public final List<b> c;
        public final List<C0038a> d;

        public void d(C0038a c0038a) {
            this.d.add(c0038a);
        }

        public void e(b bVar) {
            this.c.add(bVar);
        }

        @Nullable
        public C0038a f(int i) {
            int size = this.d.size();
            for (int i2 = 0; i2 < size; i2++) {
                C0038a c0038a = this.d.get(i2);
                if (c0038a.a == i) {
                    return c0038a;
                }
            }
            return null;
        }

        @Nullable
        public b g(int i) {
            int size = this.c.size();
            for (int i2 = 0; i2 < size; i2++) {
                b bVar = this.c.get(i2);
                if (bVar.a == i) {
                    return bVar;
                }
            }
            return null;
        }

        @Override // u3.a
        public String toString() {
            return a.a(this.a) + " leaves: " + Arrays.toString(this.c.toArray()) + " containers: " + Arrays.toString(this.d.toArray());
        }

        public C0038a(int i, long j) {
            super(i);
            this.b = j;
            this.c = new ArrayList();
            this.d = new ArrayList();
        }
    }

    public static int b(int i) {
        return i & 16777215;
    }

    public static int c(int i) {
        return (i >> 24) & 255;
    }

    /* JADX INFO: compiled from: Atom.java */
    public static final class b extends a {
        public final r b;

        public b(int i, r rVar) {
            super(i);
            this.b = rVar;
        }
    }

    public static String a(int i) {
        return "" + ((char) ((i >> 24) & 255)) + ((char) ((i >> 16) & 255)) + ((char) ((i >> 8) & 255)) + ((char) (i & 255));
    }

    public String toString() {
        return a(this.a);
    }

    public a(int i) {
        this.a = i;
    }
}
