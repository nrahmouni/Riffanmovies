package fi;

import java.util.Iterator;
import java.util.NoSuchElementException;
import kotlin.Pair;

/* JADX INFO: compiled from: Strings.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public final class d implements ei.g<ci.g> {
    public final CharSequence a;
    public final int b;
    public final int c;
    public final vh.p<CharSequence, Integer, Pair<Integer, Integer>> d;

    /* JADX INFO: compiled from: Strings.kt */
    public static final class a implements Iterator<ci.g>, xh.a {
        public int a = -1;
        public int b;
        public int c;
        public ci.g d;
        public int e;

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        public a() {
            int iF = ci.i.f(d.this.b, 0, d.this.a.length());
            this.b = iF;
            this.c = iF;
        }

        /* JADX WARN: Code duplicated, block: B:11:0x0031 */
        /* JADX WARN: Code duplicated, block: B:17:0x0098 */
        /* JADX WARN: Code duplicated, block: B:9:0x0023 */
        public final void a() {
            Pair pair;
            if (this.c < 0) {
                this.a = 0;
                this.d = null;
                return;
            }
            if (d.this.c > 0) {
                int i = this.e + 1;
                this.e = i;
                if (i >= d.this.c) {
                    this.d = new ci.g(this.b, b0.c0(d.this.a));
                    this.c = -1;
                } else if (this.c > d.this.a.length() && (pair = (Pair) d.this.d.invoke(d.this.a, Integer.valueOf(this.c))) != null) {
                    int iIntValue = ((Number) pair.component1()).intValue();
                    int iIntValue2 = ((Number) pair.component2()).intValue();
                    this.d = ci.i.k(this.b, iIntValue);
                    int i2 = iIntValue + iIntValue2;
                    this.b = i2;
                    this.c = i2 + (iIntValue2 == 0 ? 1 : 0);
                } else {
                    this.d = new ci.g(this.b, b0.c0(d.this.a));
                    this.c = -1;
                }
            } else if (this.c > d.this.a.length()) {
                this.d = new ci.g(this.b, b0.c0(d.this.a));
                this.c = -1;
            } else {
                int iIntValue3 = ((Number) pair.component1()).intValue();
                int iIntValue4 = ((Number) pair.component2()).intValue();
                this.d = ci.i.k(this.b, iIntValue3);
                int i3 = iIntValue3 + iIntValue4;
                this.b = i3;
                this.c = i3 + (iIntValue4 == 0 ? 1 : 0);
            }
            this.a = 1;
        }

        @Override // java.util.Iterator
        /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
        public ci.g next() {
            if (this.a == -1) {
                a();
            }
            if (this.a == 0) {
                throw new NoSuchElementException();
            }
            ci.g gVar = this.d;
            wh.p.e(gVar, "null cannot be cast to non-null type kotlin.ranges.IntRange");
            this.d = null;
            this.a = -1;
            return gVar;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            if (this.a == -1) {
                a();
            }
            return this.a == 1;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public d(CharSequence charSequence, int i, int i2, vh.p<? super CharSequence, ? super Integer, Pair<Integer, Integer>> pVar) {
        wh.p.g(charSequence, "input");
        wh.p.g(pVar, "getNextMatch");
        this.a = charSequence;
        this.b = i;
        this.c = i2;
        this.d = pVar;
    }

    @Override // ei.g
    public Iterator<ci.g> iterator() {
        return new a();
    }
}
