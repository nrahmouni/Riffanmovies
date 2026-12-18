package e5;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;

/* JADX INFO: compiled from: SlidingPercentile.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public class y {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final Comparator<b> f89h = new Comparator() { // from class: e5.w
        @Override // java.util.Comparator
        public final int compare(Object obj, Object obj2) {
            return y.g((y.b) obj, (y.b) obj2);
        }
    };
    public static final Comparator<b> i = new Comparator() { // from class: e5.x
        @Override // java.util.Comparator
        public final int compare(Object obj, Object obj2) {
            return y.h((y.b) obj, (y.b) obj2);
        }
    };
    public final int a;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f91e;
    public int f;
    public int g;
    public final b[] c = new b[5];
    public final ArrayList<b> b = new ArrayList<>();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f90d = -1;

    /* JADX INFO: compiled from: SlidingPercentile.java */
    public static class b {
        public int a;
        public int b;
        public float c;

        public b() {
        }
    }

    public static /* synthetic */ int g(b bVar, b bVar2) {
        return bVar.a - bVar2.a;
    }

    public static /* synthetic */ int h(b bVar, b bVar2) {
        return Float.compare(bVar.c, bVar2.c);
    }

    public final void d() {
        if (this.f90d != 1) {
            Collections.sort(this.b, f89h);
            this.f90d = 1;
        }
    }

    public final void e() {
        if (this.f90d != 0) {
            Collections.sort(this.b, i);
            this.f90d = 0;
        }
    }

    public void i() {
        this.b.clear();
        this.f90d = -1;
        this.f91e = 0;
        this.f = 0;
    }

    public y(int i2) {
        this.a = i2;
    }

    public void c(int i2, float f) {
        b bVar;
        d();
        int i3 = this.g;
        if (i3 > 0) {
            b[] bVarArr = this.c;
            int i4 = i3 - 1;
            this.g = i4;
            bVar = bVarArr[i4];
        } else {
            bVar = new b();
        }
        int i5 = this.f91e;
        this.f91e = i5 + 1;
        bVar.a = i5;
        bVar.b = i2;
        bVar.c = f;
        this.b.add(bVar);
        this.f += i2;
        while (true) {
            int i6 = this.f;
            int i8 = this.a;
            if (i6 > i8) {
                int i10 = i6 - i8;
                b bVar2 = this.b.get(0);
                int i11 = bVar2.b;
                if (i11 <= i10) {
                    this.f -= i11;
                    this.b.remove(0);
                    int i12 = this.g;
                    if (i12 < 5) {
                        b[] bVarArr2 = this.c;
                        this.g = i12 + 1;
                        bVarArr2[i12] = bVar2;
                    }
                } else {
                    bVar2.b = i11 - i10;
                    this.f -= i10;
                }
            } else {
                return;
            }
        }
    }

    public float f(float f) {
        e();
        float f2 = f * this.f;
        int i2 = 0;
        for (int i3 = 0; i3 < this.b.size(); i3++) {
            b bVar = this.b.get(i3);
            i2 += bVar.b;
            if (i2 >= f2) {
                return bVar.c;
            }
        }
        if (this.b.isEmpty()) {
            return Float.NaN;
        }
        ArrayList<b> arrayList = this.b;
        return arrayList.get(arrayList.size() - 1).c;
    }
}
