package fi;

/* JADX INFO: compiled from: Regex.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public final class g {
    public final String a;
    public final ci.g b;

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g)) {
            return false;
        }
        g gVar = (g) obj;
        return wh.p.b(this.a, gVar.a) && wh.p.b(this.b, gVar.b);
    }

    public int hashCode() {
        return (this.a.hashCode() * 31) + this.b.hashCode();
    }

    public String toString() {
        return "MatchGroup(value=" + this.a + ", range=" + this.b + ')';
    }

    public g(String str, ci.g gVar) {
        wh.p.g(str, "value");
        wh.p.g(gVar, "range");
        this.a = str;
        this.b = gVar;
    }
}
