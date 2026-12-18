package k6;

import w5.j;

/* JADX INFO: compiled from: FinderPattern.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes9.dex */
public final class c {
    public final int a;
    public final int[] b;
    public final j[] c;

    public j[] a() {
        return this.c;
    }

    public int[] b() {
        return this.b;
    }

    public int c() {
        return this.a;
    }

    public boolean equals(Object obj) {
        return (obj instanceof c) && this.a == ((c) obj).a;
    }

    public int hashCode() {
        return this.a;
    }

    public c(int i, int[] iArr, int i3, int i4, int i5) {
        this.a = i;
        this.b = iArr;
        float f = i5;
        this.c = new j[]{new j(i3, f), new j(i4, f)};
    }
}
