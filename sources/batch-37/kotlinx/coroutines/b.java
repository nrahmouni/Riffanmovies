package kotlinx.coroutines;

import wh.p;

/* JADX INFO: compiled from: CoroutineName.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public final class b extends kotlin.coroutines.a {
    public static final a b = new a(null);
    public final String a;

    /* JADX INFO: compiled from: CoroutineName.kt */
    public static final class a implements kotlin.coroutines.d.c<b> {
        public a() {
        }

        public /* synthetic */ a(wh.i iVar) {
            this();
        }
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof b) && p.b(this.a, ((b) obj).a);
    }

    public int hashCode() {
        return this.a.hashCode();
    }

    public b(String str) {
        super(b);
        this.a = str;
    }

    public final String r() {
        return this.a;
    }

    public String toString() {
        return "CoroutineName(" + this.a + ')';
    }
}
