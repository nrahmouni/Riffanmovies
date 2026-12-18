package ci;

import java.util.NoSuchElementException;
import jh.g0;

/* JADX INFO: compiled from: ProgressionIterators.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final class f extends g0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f108a;
    public final int b;
    public boolean c;
    public int d;

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.c;
    }

    public int nextInt() {
        int i = this.d;
        if (i != this.b) {
            this.d = this.f108a + i;
        } else {
            if (!this.c) {
                throw new NoSuchElementException();
            }
            this.c = false;
        }
        return i;
    }

    public f(int i, int i2, int i3) {
        this.f108a = i3;
        this.b = i2;
        boolean z = true;
        if (i3 <= 0 ? i < i2 : i > i2) {
            z = false;
        }
        this.c = z;
        this.d = z ? i : i2;
    }
}
