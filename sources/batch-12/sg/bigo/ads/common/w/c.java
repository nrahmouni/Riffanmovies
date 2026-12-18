package sg.bigo.ads.common.w;

import android.graphics.Bitmap;
import android.graphics.Color;
import android.util.ArrayMap;
import android.util.SparseBooleanArray;
import androidx.annotation.ColorInt;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
@RequiresApi(api = 19)
public final class c {
    public static final b b = new b() { // from class: sg.bigo.ads.common.w.c.1
        @Override // sg.bigo.ads.common.w.c.b
        public final boolean a(float[] fArr) {
            float f = fArr[2];
            if (!(f >= 0.95f)) {
                if (!(f <= 0.05f)) {
                    float f2 = fArr[1];
                    if (!((f2 <= 0.1f && f >= 0.55f) || (f2 <= 0.5f && f >= 0.75f) || (f2 <= 0.2f && f >= 0.7f))) {
                        float f3 = fArr[0];
                        if (!(f3 >= 10.0f && f3 <= 37.0f && f2 <= 0.82f)) {
                            return true;
                        }
                    }
                }
            }
            return false;
        }
    };
    private final List<C0028c> c;
    private final List<d> d;
    private final SparseBooleanArray f = new SparseBooleanArray();
    private final Map<d, C0028c> e = new ArrayMap();

    @Nullable
    public final C0028c a = b();

    public static final class a {

        @Nullable
        public final Bitmap a;
        public final List<d> b;
        public int c;
        public int d;
        public int e;
        public final List<b> f;

        public a(@NonNull Bitmap bitmap) {
            ArrayList arrayList = new ArrayList();
            this.b = arrayList;
            this.c = 16;
            this.d = 12544;
            this.e = -1;
            ArrayList arrayList2 = new ArrayList();
            this.f = arrayList2;
            if (bitmap == null || bitmap.isRecycled()) {
                throw new IllegalArgumentException("Bitmap is not valid");
            }
            arrayList2.add(c.b);
            this.a = bitmap;
            arrayList.add(d.a);
        }
    }

    public interface b {
        boolean a(@NonNull float[] fArr);
    }

    /* JADX INFO: renamed from: sg.bigo.ads.common.w.c$c, reason: collision with other inner class name */
    public static final class C0028c {
        public final int a;
        public final int b;
        private final int c;
        private final int d;
        private final int e;

        @Nullable
        private float[] f;

        public C0028c(@ColorInt int i, int i2) {
            this.c = Color.red(i);
            this.d = Color.green(i);
            this.e = Color.blue(i);
            this.a = i;
            this.b = i2;
        }

        @NonNull
        public final float[] a() {
            if (this.f == null) {
                this.f = new float[3];
            }
            sg.bigo.ads.common.w.b.a(this.c, this.d, this.e, this.f);
            return this.f;
        }
    }

    public c(List<C0028c> list, List<d> list2) {
        this.c = list;
        this.d = list2;
    }

    @NonNull
    public static a a(@NonNull Bitmap bitmap) {
        return new a(bitmap);
    }

    @Nullable
    private C0028c b() {
        int size = this.c.size();
        int i = Integer.MIN_VALUE;
        C0028c c0028c = null;
        for (int i2 = 0; i2 < size; i2++) {
            C0028c c0028c2 = this.c.get(i2);
            int i3 = c0028c2.b;
            if (i3 > i) {
                c0028c = c0028c2;
                i = i3;
            }
        }
        return c0028c;
    }

    /* JADX WARN: Code duplicated, block: B:32:0x0088 */
    public final void a() {
        int i;
        float f;
        int size = this.d.size();
        int i2 = 0;
        int i3 = 0;
        while (i3 < size) {
            d dVar = this.d.get(i3);
            int length = dVar.d.length;
            float f2 = 0.0f;
            float f3 = 0.0f;
            for (int i4 = i2; i4 < length; i4++) {
                float f4 = dVar.d[i4];
                if (f4 > 0.0f) {
                    f3 += f4;
                }
            }
            if (f3 != 0.0f) {
                int length2 = dVar.d.length;
                for (int i5 = i2; i5 < length2; i5++) {
                    float[] fArr = dVar.d;
                    float f5 = fArr[i5];
                    if (f5 > 0.0f) {
                        fArr[i5] = f5 / f3;
                    }
                }
            }
            Map<d, C0028c> map = this.e;
            C0028c c0028c = null;
            int size2 = this.c.size();
            int i6 = i2;
            float f6 = 0.0f;
            while (i6 < size2) {
                C0028c c0028c2 = this.c.get(i6);
                float[] fArrA = c0028c2.a();
                float f7 = fArrA[1];
                float[] fArr2 = dVar.b;
                if (f7 < fArr2[i2] || f7 > fArr2[2]) {
                    i = i2;
                } else {
                    float f8 = fArrA[2];
                    float[] fArr3 = dVar.c;
                    if (f8 < fArr3[i2] || f8 > fArr3[2] || this.f.get(c0028c2.a)) {
                        i = i2;
                    } else {
                        i = 1;
                    }
                }
                if (i != 0) {
                    float[] fArrA2 = c0028c2.a();
                    C0028c c0028c3 = this.a;
                    int i7 = c0028c3 != null ? c0028c3.b : 1;
                    float f9 = dVar.d[i2];
                    float fAbs = f9 > f2 ? f9 * (1.0f - Math.abs(fArrA2[1] - dVar.b[1])) : f2;
                    float f10 = dVar.d[1];
                    float fAbs2 = f10 > f2 ? f10 * (1.0f - Math.abs(fArrA2[2] - dVar.c[1])) : 0.0f;
                    float f11 = dVar.d[2];
                    f = 0.0f;
                    float f12 = fAbs + fAbs2 + (f11 > 0.0f ? f11 * (c0028c2.b / i7) : 0.0f);
                    if (c0028c == null || f12 > f6) {
                        c0028c = c0028c2;
                        f6 = f12;
                    }
                } else {
                    f = f2;
                }
                i6++;
                f2 = f;
                i2 = 0;
            }
            if (c0028c != null && dVar.e) {
                this.f.append(c0028c.a, true);
            }
            map.put(dVar, c0028c);
            i3++;
            i2 = 0;
        }
        this.f.clear();
    }
}
