package kotlin.sequences;

import ei.c;
import ei.e;
import ei.g;
import ei.j;
import ei.n;
import ei.o;
import ei.r;
import ei.s;
import ei.t;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import jh.w;
import vh.l;
import vh.p;

/* JADX INFO: compiled from: _Sequences.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class SequencesKt___SequencesKt extends o {

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: compiled from: Iterables.kt */
    public static final class a<T> implements Iterable<T>, xh.a {
        public final /* synthetic */ g a;

        public a(g gVar) {
            this.a = gVar;
        }

        @Override // java.lang.Iterable
        public Iterator<T> iterator() {
            return this.a.iterator();
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: compiled from: _Sequences.kt */
    public static final class b<T> implements g<T> {
        public final /* synthetic */ g<T> a;
        public final /* synthetic */ Comparator<? super T> b;

        /* JADX WARN: Multi-variable type inference failed */
        public b(g<? extends T> gVar, Comparator<? super T> comparator) {
            this.a = gVar;
            this.b = comparator;
        }

        public Iterator<T> iterator() {
            List listG = SequencesKt___SequencesKt.G(this.a);
            w.v(listG, this.b);
            return listG.iterator();
        }
    }

    public static final boolean s(Object obj) {
        return obj == null;
    }

    public static final <T, R> g<R> A(g<? extends T> gVar, R r, p<? super R, ? super T, ? extends R> pVar) {
        wh.p.g(gVar, "<this>");
        wh.p.g(pVar, "operation");
        return j.b(new SequencesKt___SequencesKt$runningFold$1(r, gVar, pVar, null));
    }

    public static final <T> g<T> B(g<? extends T> gVar, Comparator<? super T> comparator) {
        wh.p.g(gVar, "<this>");
        wh.p.g(comparator, "comparator");
        return new b(gVar, comparator);
    }

    public static final <T> g<T> C(g<? extends T> gVar, int i) {
        wh.p.g(gVar, "<this>");
        if (i >= 0) {
            if (i == 0) {
                return n.g();
            }
            return gVar instanceof c ? ((c) gVar).b(i) : new r(gVar, i);
        }
        throw new IllegalArgumentException(("Requested element count " + i + " is less than zero.").toString());
    }

    public static final <T> g<T> D(g<? extends T> gVar, l<? super T, Boolean> lVar) {
        wh.p.g(gVar, "<this>");
        wh.p.g(lVar, "predicate");
        return new s(gVar, lVar);
    }

    public static final <T, C extends Collection<? super T>> C E(g<? extends T> gVar, C c) {
        wh.p.g(gVar, "<this>");
        wh.p.g(c, "destination");
        Iterator it = gVar.iterator();
        while (it.hasNext()) {
            c.add(it.next());
        }
        return c;
    }

    public static final <T> List<T> F(g<? extends T> gVar) {
        wh.p.g(gVar, "<this>");
        Iterator it = gVar.iterator();
        if (!it.hasNext()) {
            return jh.s.h();
        }
        Object next = it.next();
        if (!it.hasNext()) {
            return jh.r.b(next);
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(next);
        while (it.hasNext()) {
            arrayList.add(it.next());
        }
        return arrayList;
    }

    public static final <T> List<T> G(g<? extends T> gVar) {
        wh.p.g(gVar, "<this>");
        return (List) E(gVar, new ArrayList());
    }

    public static final <T> Iterable<T> n(g<? extends T> gVar) {
        wh.p.g(gVar, "<this>");
        return new a(gVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final <T> g<T> o(g<? extends T> gVar, int i) {
        wh.p.g(gVar, "<this>");
        if (i >= 0) {
            if (i == 0) {
                return gVar;
            }
            return gVar instanceof c ? ((c) gVar).a(i) : new ei.b(gVar, i);
        }
        throw new IllegalArgumentException(("Requested element count " + i + " is less than zero.").toString());
    }

    public static final <T> g<T> p(g<? extends T> gVar, l<? super T, Boolean> lVar) {
        wh.p.g(gVar, "<this>");
        wh.p.g(lVar, "predicate");
        return new e(gVar, true, lVar);
    }

    public static final <T> g<T> q(g<? extends T> gVar, l<? super T, Boolean> lVar) {
        wh.p.g(gVar, "<this>");
        wh.p.g(lVar, "predicate");
        return new e(gVar, false, lVar);
    }

    public static final <T> g<T> r(g<? extends T> gVar) {
        wh.p.g(gVar, "<this>");
        g<T> gVarQ = q(gVar, new ei.p());
        wh.p.e(gVarQ, "null cannot be cast to non-null type kotlin.sequences.Sequence<T of kotlin.sequences.SequencesKt___SequencesKt.filterNotNull>");
        return gVarQ;
    }

    public static final <T> T t(g<? extends T> gVar) {
        wh.p.g(gVar, "<this>");
        Iterator it = gVar.iterator();
        if (it.hasNext()) {
            return (T) it.next();
        }
        return null;
    }

    public static final <T, A extends Appendable> A u(g<? extends T> gVar, A a2, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, int i, CharSequence charSequence4, l<? super T, ? extends CharSequence> lVar) throws IOException {
        wh.p.g(gVar, "<this>");
        wh.p.g(a2, "buffer");
        wh.p.g(charSequence, "separator");
        wh.p.g(charSequence2, "prefix");
        wh.p.g(charSequence3, "postfix");
        wh.p.g(charSequence4, "truncated");
        a2.append(charSequence2);
        int i2 = 0;
        for (Object obj : gVar) {
            i2++;
            if (i2 > 1) {
                a2.append(charSequence);
            }
            if (i >= 0 && i2 > i) {
                break;
            }
            fi.o.a(a2, obj, lVar);
        }
        if (i >= 0 && i2 > i) {
            a2.append(charSequence4);
        }
        a2.append(charSequence3);
        return a2;
    }

    public static final <T> String v(g<? extends T> gVar, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, int i, CharSequence charSequence4, l<? super T, ? extends CharSequence> lVar) {
        wh.p.g(gVar, "<this>");
        wh.p.g(charSequence, "separator");
        wh.p.g(charSequence2, "prefix");
        wh.p.g(charSequence3, "postfix");
        wh.p.g(charSequence4, "truncated");
        return ((StringBuilder) u(gVar, new StringBuilder(), charSequence, charSequence2, charSequence3, i, charSequence4, lVar)).toString();
    }

    public static /* synthetic */ String w(g gVar, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, int i, CharSequence charSequence4, l lVar, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            charSequence = ", ";
        }
        CharSequence charSequence5 = (i2 & 2) != 0 ? "" : charSequence2;
        CharSequence charSequence6 = (i2 & 4) == 0 ? charSequence3 : "";
        if ((i2 & 8) != 0) {
            i = -1;
        }
        int i3 = i;
        if ((i2 & 16) != 0) {
            charSequence4 = "...";
        }
        CharSequence charSequence7 = charSequence4;
        if ((i2 & 32) != 0) {
            lVar = null;
        }
        return v(gVar, charSequence, charSequence5, charSequence6, i3, charSequence7, lVar);
    }

    public static final <T> T x(g<? extends T> gVar) {
        wh.p.g(gVar, "<this>");
        Iterator it = gVar.iterator();
        if (!it.hasNext()) {
            throw new NoSuchElementException("Sequence is empty.");
        }
        T t = (T) it.next();
        while (it.hasNext()) {
            t = (T) it.next();
        }
        return t;
    }

    public static final <T, R> g<R> y(g<? extends T> gVar, l<? super T, ? extends R> lVar) {
        wh.p.g(gVar, "<this>");
        wh.p.g(lVar, "transform");
        return new t(gVar, lVar);
    }

    public static final <T, R> g<R> z(g<? extends T> gVar, l<? super T, ? extends R> lVar) {
        wh.p.g(gVar, "<this>");
        wh.p.g(lVar, "transform");
        return r(new t(gVar, lVar));
    }
}
