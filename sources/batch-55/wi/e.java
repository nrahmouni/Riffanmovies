package wi;

/* JADX INFO: compiled from: JsonConfiguration.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final class e {
    public final boolean a;
    public final boolean b;
    public final boolean c;
    public final boolean d;
    public final boolean e;
    public final boolean f;
    public final String g;
    public final boolean h;
    public final boolean i;
    public final String j;
    public final boolean k;
    public final boolean l;

    public e(boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7, String str, boolean z9, boolean z10, String str2, boolean z11, boolean z12) {
        wh.p.g(str, "prettyPrintIndent");
        wh.p.g(str2, "classDiscriminator");
        this.a = z2;
        this.b = z3;
        this.c = z4;
        this.d = z5;
        this.e = z6;
        this.f = z7;
        this.g = str;
        this.h = z9;
        this.i = z10;
        this.j = str2;
        this.k = z11;
        this.l = z12;
    }

    public final boolean a() {
        return this.k;
    }

    public final boolean b() {
        return this.d;
    }

    public final String c() {
        return this.j;
    }

    public final boolean d() {
        return this.h;
    }

    public final boolean e() {
        return this.a;
    }

    public final boolean f() {
        return this.f;
    }

    public final boolean g() {
        return this.b;
    }

    public final boolean h() {
        return this.e;
    }

    public final String i() {
        return this.g;
    }

    public final boolean j() {
        return this.l;
    }

    public final boolean k() {
        return this.i;
    }

    public final boolean l() {
        return this.c;
    }

    public String toString() {
        return "JsonConfiguration(encodeDefaults=" + this.a + ", ignoreUnknownKeys=" + this.b + ", isLenient=" + this.c + ", allowStructuredMapKeys=" + this.d + ", prettyPrint=" + this.e + ", explicitNulls=" + this.f + ", prettyPrintIndent='" + this.g + "', coerceInputValues=" + this.h + ", useArrayPolymorphism=" + this.i + ", classDiscriminator='" + this.j + "', allowSpecialFloatingPointValues=" + this.k + ')';
    }

    public /* synthetic */ e(boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7, String str, boolean z9, boolean z10, String str2, boolean z11, boolean z12, int i, wh.i iVar) {
        this((i & 1) != 0 ? false : z2, (i & 2) != 0 ? false : z3, (i & 4) != 0 ? false : z4, (i & 8) != 0 ? false : z5, (i & 16) != 0 ? false : z6, (i & 32) != 0 ? true : z7, (i & 64) != 0 ? "    " : str, (i & 128) != 0 ? false : z9, (i & 256) != 0 ? false : z10, (i & 512) != 0 ? "type" : str2, (i & 1024) == 0 ? z11 : false, (i & 2048) == 0 ? z12 : true);
    }
}
