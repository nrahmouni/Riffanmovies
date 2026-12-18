package yg;

/* JADX INFO: compiled from: OpenHashSet.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public final class i<T> {
    public final float a;
    public int b;
    public int c;
    public int d;
    public T[] e;

    public i() {
        this(16, 0.75f);
    }

    public static int c(int i) {
        int i2 = i * (-1640531527);
        return i2 ^ (i2 >>> 16);
    }

    public i(int i, float f) {
        this.a = f;
        int iA = j.a(i);
        this.b = iA - 1;
        this.d = (int) (f * iA);
        this.e = (T[]) new Object[iA];
    }

    public boolean a(T t3) {
        T[] tArr = this.e;
        int i = this.b;
        int iC = c(t3.hashCode()) & i;
        T t4 = tArr[iC];
        if (t4 != null) {
            if (t4.equals(t3)) {
                return false;
            }
            while (true) {
                iC = (iC + 1) & i;
                T t5 = tArr[iC];
                if (t5 == null) {
                    break;
                }
                if (t5.equals(t3)) {
                    return false;
                }
            }
        }
        tArr[iC] = t3;
        int i2 = this.c + 1;
        this.c = i2;
        if (i2 >= this.d) {
            d();
        }
        return true;
    }

    public Object[] b() {
        return this.e;
    }

    public void d() {
        T t3;
        T[] tArr = this.e;
        int length = tArr.length;
        int i = length << 1;
        int i2 = i - 1;
        T[] tArr2 = (T[]) new Object[i];
        int i3 = this.c;
        while (true) {
            int i4 = i3 - 1;
            if (i3 == 0) {
                this.b = i2;
                this.d = (int) (i * this.a);
                this.e = tArr2;
                return;
            }
            do {
                length--;
                t3 = tArr[length];
            } while (t3 == null);
            int iC = c(t3.hashCode()) & i2;
            if (tArr2[iC] != null) {
                do {
                    iC = (iC + 1) & i2;
                } while (tArr2[iC] != null);
            }
            tArr2[iC] = tArr[length];
            i3 = i4;
        }
    }

    public boolean e(T t3) {
        T t4;
        T[] tArr = this.e;
        int i = this.b;
        int iC = c(t3.hashCode()) & i;
        T t5 = tArr[iC];
        if (t5 == null) {
            return false;
        }
        if (t5.equals(t3)) {
            return f(iC, tArr, i);
        }
        do {
            iC = (iC + 1) & i;
            t4 = tArr[iC];
            if (t4 == null) {
                return false;
            }
        } while (!t4.equals(t3));
        return f(iC, tArr, i);
    }

    public boolean f(int i, T[] tArr, int i2) {
        int i3;
        T t3;
        this.c--;
        while (true) {
            int i4 = i + 1;
            while (true) {
                i3 = i4 & i2;
                t3 = tArr[i3];
                if (t3 != null) {
                    int iC = c(t3.hashCode()) & i2;
                    if (i > i3) {
                        if (i >= iC && iC > i3) {
                            break;
                        }
                        i4 = i3 + 1;
                    } else {
                        if (i >= iC || iC > i3) {
                            break;
                        }
                        i4 = i3 + 1;
                    }
                } else {
                    tArr[i] = null;
                    return true;
                }
            }
            tArr[i] = t3;
            i = i3;
        }
    }

    public int g() {
        return this.c;
    }
}
