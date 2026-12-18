package yg;

import java.util.ArrayList;

/* JADX INFO: compiled from: LinkedArrayList.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public class g {
    public final int a;
    public Object[] b;
    public Object[] c;
    public volatile int d;
    public int e;

    public void a(Object obj) {
        if (this.d == 0) {
            Object[] objArr = new Object[this.a + 1];
            this.b = objArr;
            this.c = objArr;
            objArr[0] = obj;
            this.e = 1;
            this.d = 1;
            return;
        }
        int i = this.e;
        int i2 = this.a;
        if (i != i2) {
            this.c[i] = obj;
            this.e = i + 1;
            this.d++;
        } else {
            Object[] objArr2 = new Object[i2 + 1];
            objArr2[0] = obj;
            this.c[i2] = objArr2;
            this.c = objArr2;
            this.e = 1;
            this.d++;
        }
    }

    public Object[] b() {
        return this.b;
    }

    public int c() {
        return this.d;
    }

    public String toString() {
        int i = this.a;
        int i2 = this.d;
        ArrayList arrayList = new ArrayList(i2 + 1);
        Object[] objArrB = b();
        int i3 = 0;
        int i4 = 0;
        while (i3 < i2) {
            arrayList.add(objArrB[i4]);
            i3++;
            i4++;
            if (i4 == i) {
                objArrB = (Object[]) objArrB[i];
                i4 = 0;
            }
        }
        return arrayList.toString();
    }

    public g(int i) {
        this.a = i;
    }
}
