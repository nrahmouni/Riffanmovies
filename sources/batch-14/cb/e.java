package cb;

import android.widget.ImageView;
import wh.p;

/* JADX INFO: compiled from: SVGAScaleInfo.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public final class e {
    public float a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public float f40b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public float f41c = 1.0f;
    public float d = 1.0f;
    public float e = 1.0f;
    public boolean f;

    public final void g() {
        this.a = 0.0f;
        this.f40b = 0.0f;
        this.f41c = 1.0f;
        this.d = 1.0f;
        this.e = 1.0f;
        this.f = false;
    }

    public final boolean a() {
        return this.f;
    }

    public final float b() {
        return this.f41c;
    }

    public final float c() {
        return this.d;
    }

    public final float d() {
        return this.a;
    }

    public final float e() {
        return this.f40b;
    }

    public final void f(float f, float f2, float f3, float f4, ImageView.ScaleType scaleType) {
        p.h(scaleType, "scaleType");
        if (f == 0.0f || f2 == 0.0f || f3 == 0.0f || f4 == 0.0f) {
            return;
        }
        g();
        float f5 = (f - f3) / 2.0f;
        float f6 = (f2 - f4) / 2.0f;
        float f7 = f3 / f4;
        float f8 = f / f2;
        float f9 = f2 / f4;
        float f10 = f / f3;
        switch (d.$EnumSwitchMapping$0[scaleType.ordinal()]) {
            case 1:
                this.a = f5;
                this.f40b = f6;
                break;
            case 2:
                if (f7 <= f8) {
                    this.e = f10;
                    this.f = true;
                    this.f41c = f10;
                    this.d = f10;
                    this.f40b = (f2 - (f4 * f10)) / 2.0f;
                } else {
                    this.e = f9;
                    this.f = false;
                    this.f41c = f9;
                    this.d = f9;
                    this.a = (f - (f3 * f9)) / 2.0f;
                }
                break;
            case 3:
                if (f3 < f && f4 < f2) {
                    this.a = f5;
                    this.f40b = f6;
                } else if (f7 <= f8) {
                    this.e = f9;
                    this.f = false;
                    this.f41c = f9;
                    this.d = f9;
                    this.a = (f - (f3 * f9)) / 2.0f;
                } else {
                    this.e = f10;
                    this.f = true;
                    this.f41c = f10;
                    this.d = f10;
                    this.f40b = (f2 - (f4 * f10)) / 2.0f;
                }
                break;
            case 4:
                if (f7 <= f8) {
                    this.e = f9;
                    this.f = false;
                    this.f41c = f9;
                    this.d = f9;
                    this.a = (f - (f3 * f9)) / 2.0f;
                } else {
                    this.e = f10;
                    this.f = true;
                    this.f41c = f10;
                    this.d = f10;
                    this.f40b = (f2 - (f4 * f10)) / 2.0f;
                }
                break;
            case 5:
                if (f7 <= f8) {
                    this.e = f9;
                    this.f = false;
                    this.f41c = f9;
                    this.d = f9;
                } else {
                    this.e = f10;
                    this.f = true;
                    this.f41c = f10;
                    this.d = f10;
                }
                break;
            case 6:
                if (f7 <= f8) {
                    this.e = f9;
                    this.f = false;
                    this.f41c = f9;
                    this.d = f9;
                    this.a = f - (f3 * f9);
                } else {
                    this.e = f10;
                    this.f = true;
                    this.f41c = f10;
                    this.d = f10;
                    this.f40b = f2 - (f4 * f10);
                }
                break;
            case 7:
                this.e = Math.max(f10, f9);
                this.f = f10 > f9;
                this.f41c = f10;
                this.d = f9;
                break;
            default:
                this.e = f10;
                this.f = true;
                this.f41c = f10;
                this.d = f10;
                break;
        }
    }
}
