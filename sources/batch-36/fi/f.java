package fi;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: compiled from: Strings.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public final class f implements Iterator<String>, xh.a {
    public static final a f = new a(null);
    public final CharSequence a;
    public int b;
    public int c;
    public int d;
    public int e;

    /* JADX INFO: compiled from: Strings.kt */
    public static final class a {
        public a() {
        }

        public /* synthetic */ a(wh.i iVar) {
            this();
        }
    }

    @Override // java.util.Iterator
    public void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    public f(CharSequence charSequence) {
        wh.p.g(charSequence, "string");
        this.a = charSequence;
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        int i;
        int i2 = this.b;
        if (i2 != 0) {
            return i2 == 1;
        }
        if (this.e < 0) {
            this.b = 2;
            return false;
        }
        int i3 = -1;
        int length = this.a.length();
        int length2 = this.a.length();
        for (int i5 = this.c; i5 < length2; i5++) {
            char cCharAt = this.a.charAt(i5);
            if (cCharAt == '\n' || cCharAt == '\r') {
                i3 = (cCharAt == '\r' && (i = i5 + 1) < this.a.length() && this.a.charAt(i) == '\n') ? 2 : 1;
                length = i5;
                break;
            }
        }
        this.b = 1;
        this.e = i3;
        this.d = length;
        return true;
    }

    @Override // java.util.Iterator
    /* JADX INFO: renamed from: a, reason: from bridge method before code generation */
    public String next() {
        if (hasNext()) {
            this.b = 0;
            int i = this.d;
            int i2 = this.c;
            this.c = this.e + i;
            return this.a.subSequence(i2, i).toString();
        }
        throw new NoSuchElementException();
    }
}
