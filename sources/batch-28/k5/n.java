package k5;

import com.google.common.base.AbstractIterator;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: Splitter.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public final class n {
    public final k5.b a;
    public final boolean b;
    public final c c;
    public final int d;

    /* JADX INFO: compiled from: Splitter.java */
    public class a implements c {
        public final /* synthetic */ k5.b a;

        /* JADX INFO: renamed from: k5.n$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Splitter.java */
        public class C0006a extends b {
            @Override // k5.n.b
            public int e(int i) {
                return i + 1;
            }

            public C0006a(n nVar, CharSequence charSequence) {
                super(nVar, charSequence);
            }

            @Override // k5.n.b
            public int f(int i) {
                return a.this.a.c(this.c, i);
            }
        }

        public a(k5.b bVar) {
            this.a = bVar;
        }

        @Override // k5.n.c
        /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
        public b a(n nVar, CharSequence charSequence) {
            return new C0006a(nVar, charSequence);
        }
    }

    /* JADX INFO: compiled from: Splitter.java */
    public static abstract class b extends AbstractIterator<String> {
        public final CharSequence c;
        public final k5.b d;
        public final boolean e;
        public int f = 0;
        public int g;

        public abstract int e(int i);

        public abstract int f(int i);

        /* JADX INFO: renamed from: d, reason: from bridge method before code generation */
        public String a() {
            int i = this.f;
            while (true) {
                int i2 = this.f;
                if (i2 == -1) {
                    return (String) b();
                }
                int iF = f(i2);
                if (iF == -1) {
                    iF = this.c.length();
                    this.f = -1;
                } else {
                    this.f = e(iF);
                }
                int i3 = this.f;
                if (i3 == i) {
                    int i4 = i3 + 1;
                    this.f = i4;
                    if (i4 > this.c.length()) {
                        this.f = -1;
                    }
                } else {
                    while (i < iF && this.d.e(this.c.charAt(i))) {
                        i++;
                    }
                    while (iF > i && this.d.e(this.c.charAt(iF - 1))) {
                        iF--;
                    }
                    if (!this.e || i != iF) {
                        int i5 = this.g;
                        if (i5 == 1) {
                            iF = this.c.length();
                            this.f = -1;
                            while (iF > i && this.d.e(this.c.charAt(iF - 1))) {
                                iF--;
                            }
                        } else {
                            this.g = i5 - 1;
                        }
                        return this.c.subSequence(i, iF).toString();
                    }
                    i = this.f;
                }
            }
        }

        public b(n nVar, CharSequence charSequence) {
            this.d = nVar.a;
            this.e = nVar.b;
            this.g = nVar.d;
            this.c = charSequence;
        }
    }

    /* JADX INFO: compiled from: Splitter.java */
    public interface c {
        Iterator<String> a(n nVar, CharSequence charSequence);
    }

    public n(c cVar) {
        this(cVar, false, k5.b.f(), Integer.MAX_VALUE);
    }

    public n(c cVar, boolean z, k5.b bVar, int i) {
        this.c = cVar;
        this.b = z;
        this.a = bVar;
        this.d = i;
    }

    public final Iterator<String> g(CharSequence charSequence) {
        return this.c.a(this, charSequence);
    }

    public static n d(char c2) {
        return e(k5.b.d(c2));
    }

    public static n e(k5.b bVar) {
        l.m(bVar);
        return new n(new a(bVar));
    }

    public List<String> f(CharSequence charSequence) {
        l.m(charSequence);
        Iterator<String> itG = g(charSequence);
        ArrayList arrayList = new ArrayList();
        while (itG.hasNext()) {
            arrayList.add(itG.next());
        }
        return Collections.unmodifiableList(arrayList);
    }
}
