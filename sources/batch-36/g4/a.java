package g4;

import android.util.Log;
import android.view.View;

/* JADX INFO: compiled from: RenderMeasure.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public final class a {
    public int b;
    public int c;
    public int d;
    public int e;
    public int f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f15g;
    public int i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public float f17j;
    public final String a = "RenderMeasure";

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f16h = 4;

    /* JADX WARN: Code duplicated, block: B:32:0x0073 */
    /* JADX WARN: Code duplicated, block: B:49:0x00a6 */
    /* JADX WARN: Code duplicated, block: B:50:0x00a8 */
    /* JADX WARN: Code duplicated, block: B:51:0x00ac */
    public void a(int i, int i2) {
        int i3;
        float f;
        float f2;
        int i5;
        int i6 = this.i;
        if (i6 == 90 || i6 == 270) {
            i2 = i;
            i = i2;
        }
        int defaultSize = View.getDefaultSize(this.b, i);
        int defaultSize2 = View.getDefaultSize(this.c, i2);
        if (this.f16h != 2) {
            if (this.b <= 0 || this.c <= 0) {
                i = defaultSize;
                i2 = defaultSize2;
            } else {
                int mode = View.MeasureSpec.getMode(i);
                i = View.MeasureSpec.getSize(i);
                int mode2 = View.MeasureSpec.getMode(i2);
                i2 = View.MeasureSpec.getSize(i2);
                if (mode == Integer.MIN_VALUE && mode2 == Integer.MIN_VALUE) {
                    float f3 = i;
                    float f5 = i2;
                    float f7 = f3 / f5;
                    int i7 = this.f16h;
                    if (i7 == 0) {
                        f = 1.7777778f;
                        int i10 = this.i;
                        if (i10 == 90 || i10 == 270) {
                            f2 = 0.5625f;
                        } else {
                            f2 = f;
                        }
                    } else if (i7 != 1) {
                        f2 = this.b / this.c;
                        int i11 = this.d;
                        if (i11 > 0 && (i5 = this.e) > 0) {
                            f2 = (f2 * i11) / i5;
                        }
                    } else {
                        f = 1.3333334f;
                        int i12 = this.i;
                        if (i12 == 90 || i12 == 270) {
                            f2 = 0.75f;
                        } else {
                            f2 = f;
                        }
                    }
                    boolean z = f2 > f7;
                    if (i7 == 0 || i7 == 1) {
                        if (z) {
                            i2 = (int) (f3 / f2);
                        } else {
                            i = (int) (f5 * f2);
                        }
                    } else if (i7 != 3) {
                        if (i7 != 4) {
                            if (z) {
                                i = Math.min(this.b, i);
                                i2 = (int) (i / f2);
                            } else {
                                int iMin = Math.min(this.c, i2);
                                i2 = iMin;
                                i = (int) (iMin * f2);
                            }
                        } else if (z) {
                            i2 = (int) (f3 / f2);
                        } else {
                            i = (int) (f5 * f2);
                        }
                    } else if (z) {
                        i = (int) (f5 * f2);
                    } else {
                        i2 = (int) (f3 / f2);
                    }
                } else if (mode == 1073741824 && mode2 == 1073741824) {
                    int i13 = this.b;
                    int i14 = i13 * i2;
                    int i15 = this.c;
                    if (i14 < i * i15) {
                        i = (i13 * i2) / i15;
                    } else if (i13 * i2 > i * i15) {
                        i2 = (i15 * i) / i13;
                    }
                } else if (mode == 1073741824) {
                    int i16 = (this.c * i) / this.b;
                    if (mode2 != Integer.MIN_VALUE || i16 <= i2) {
                        i2 = i16;
                    }
                } else if (mode2 == 1073741824) {
                    int i17 = (this.b * i2) / this.c;
                    if (mode != Integer.MIN_VALUE || i17 <= i) {
                        i = i17;
                    }
                } else {
                    int i18 = this.b;
                    int i19 = this.c;
                    if (mode2 != Integer.MIN_VALUE || i19 <= i2) {
                        i3 = i18;
                        i2 = i19;
                    } else {
                        i3 = (i2 * i18) / i19;
                    }
                    if (mode != Integer.MIN_VALUE || i3 <= i) {
                        i = i3;
                    } else {
                        i2 = (i19 * i) / i18;
                    }
                }
            }
        }
        this.f = i;
        this.f15g = i2;
    }

    public void b(int i, View view) {
        int i2;
        int i3;
        int i5 = this.c;
        float f = (i5 == 0 || (i3 = this.b) == 0) ? 1.0f : (i3 * this.f17j) / i5;
        if (i != 0 && ((i2 = this.i) == 90 || i2 == 270)) {
            f = 1.0f / f;
        }
        if (f < 1.0f) {
            h(i);
            view.setRotation(i);
        }
    }

    public int c() {
        return this.f15g;
    }

    public int d() {
        return this.f;
    }

    public int e() {
        return this.f16h;
    }

    public void f(int i) {
        this.f16h = i;
    }

    public void g(float f) {
        this.f17j = f;
    }

    public void h(int i) {
        this.i = i;
    }

    public void i(int i, int i2) {
        this.d = i;
        this.e = i2;
    }

    public void j(int i, int i2) {
        Log.d("RenderMeasure", "videoWidth = " + i + " videoHeight = " + i2);
        this.b = i;
        this.c = i2;
    }
}
