package fi;

import java.util.Iterator;
import java.util.List;
import java.util.regex.MatchResult;
import java.util.regex.Matcher;
import kotlin.sequences.SequencesKt___SequencesKt;

/* JADX INFO: compiled from: Regex.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public final class j implements i {
    public final Matcher a;
    public final CharSequence b;
    public final h c;
    public List<String> d;

    /* JADX INFO: compiled from: Regex.kt */
    public static final class a extends jh.d<String> {
        public a() {
        }

        @Override // jh.b, java.util.Collection, java.util.List
        public final /* bridge */ boolean contains(Object obj) {
            if (obj instanceof String) {
                return f((String) obj);
            }
            return false;
        }

        @Override // java.util.List
        /* JADX INFO: renamed from: g, reason: from bridge method before code generation */
        public String get(int i) {
            String strGroup = j.this.e().group(i);
            return strGroup == null ? "" : strGroup;
        }

        @Override // jh.b
        public int getSize() {
            return j.this.e().groupCount() + 1;
        }

        @Override // java.util.List
        public final /* bridge */ int indexOf(Object obj) {
            if (obj instanceof String) {
                return h((String) obj);
            }
            return -1;
        }

        @Override // java.util.List
        public final /* bridge */ int lastIndexOf(Object obj) {
            if (obj instanceof String) {
                return i((String) obj);
            }
            return -1;
        }

        public /* bridge */ boolean f(String str) {
            return super.contains(str);
        }

        public /* bridge */ int h(String str) {
            return super.indexOf(str);
        }

        public /* bridge */ int i(String str) {
            return super.lastIndexOf(str);
        }
    }

    /* JADX INFO: compiled from: Regex.kt */
    public static final class b extends jh.b<g> implements h {
        @Override // jh.b, java.util.Collection
        public boolean isEmpty() {
            return false;
        }

        public b() {
        }

        @Override // jh.b, java.util.Collection, java.util.List
        public final /* bridge */ boolean contains(Object obj) {
            if (obj == null ? true : obj instanceof g) {
                return g((g) obj);
            }
            return false;
        }

        @Override // jh.b
        public int getSize() {
            return j.this.e().groupCount() + 1;
        }

        public g h(int i) {
            ci.g gVarI = m.i(j.this.e(), i);
            if (gVarI.m().intValue() < 0) {
                return null;
            }
            String strGroup = j.this.e().group(i);
            wh.p.f(strGroup, "group(...)");
            return new g(strGroup, gVarI);
        }

        public static final g i(b bVar, int i) {
            return bVar.h(i);
        }

        public /* bridge */ boolean g(g gVar) {
            return super.contains(gVar);
        }

        @Override // jh.b, java.util.Collection, java.lang.Iterable
        public Iterator<g> iterator() {
            return SequencesKt___SequencesKt.y(jh.b0.J(jh.s.i(this)), new vh.l() { // from class: fi.k
                public final Object invoke(Object obj) {
                    return j.b.i(this.a, ((Integer) obj).intValue());
                }
            }).iterator();
        }
    }

    public j(Matcher matcher, CharSequence charSequence) {
        wh.p.g(matcher, "matcher");
        wh.p.g(charSequence, "input");
        this.a = matcher;
        this.b = charSequence;
        this.c = new b();
    }

    @Override // fi.i
    public List<String> b() {
        if (this.d == null) {
            this.d = new a();
        }
        List<String> list = this.d;
        wh.p.d(list);
        return list;
    }

    public final MatchResult e() {
        return this.a;
    }

    @Override // fi.i
    public i.b a() {
        return i.a.a(this);
    }

    @Override // fi.i
    public ci.g c() {
        return m.h(e());
    }

    @Override // fi.i
    public i next() {
        int i;
        int iEnd = e().end();
        if (e().end() == e().start()) {
            i = 1;
        } else {
            i = 0;
        }
        int i2 = iEnd + i;
        if (i2 <= this.b.length()) {
            Matcher matcher = this.a.pattern().matcher(this.b);
            wh.p.f(matcher, "matcher(...)");
            return m.f(matcher, i2, this.b);
        }
        return null;
    }
}
