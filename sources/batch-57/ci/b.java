package ci;

import java.util.NoSuchElementException;
import jh.q;
import wh.p;

/* JADX INFO: compiled from: ProgressionIterators.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final class b extends q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f106a;
    public final int b;
    public boolean c;
    public int d;

    public char a() {
        int i = this.d;
        if (i != this.b) {
            this.d = this.f106a + i;
        } else {
            if (!this.c) {
                throw new NoSuchElementException();
            }
            this.c = false;
        }
        return (char) i;
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.c;
    }

    public b(char c, char c2, int i) {
        this.f106a = i;
        this.b = c2;
        boolean z = true;
        if (i <= 0 ? p.i(c, c2) < 0 : p.i(c, c2) > 0) {
            z = false;
        }
        this.c = z;
        this.d = z ? c : c2;
    }
}
