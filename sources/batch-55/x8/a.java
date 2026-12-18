package x8;

import android.graphics.drawable.GradientDrawable;
import android.view.View;

/* JADX INFO: compiled from: ShapeBuilder.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public class a {
    public GradientDrawable a = new GradientDrawable();

    public static a i() {
        return new a();
    }

    public final a b(GradientDrawable.Orientation orientation, int i, int i2, int i3) {
        this.a.setOrientation(orientation);
        this.a.setColors(new int[]{i, i2, i3});
        return this;
    }

    public a c(GradientDrawable.Orientation orientation, int... iArr) {
        this.a.setOrientation(orientation);
        this.a.setColors(iArr);
        return this;
    }

    public a d(float f, float f2, float f3, float f4) {
        this.a.setCornerRadii(new float[]{f, f, f2, f2, f4, f4, f3, f3});
        return this;
    }

    public a e(int i, int i2) {
        this.a.setStroke(i, i2);
        return this;
    }

    public a f(int i) {
        this.a.setShape(i);
        return this;
    }

    public GradientDrawable g() {
        return this.a;
    }

    public a j(float f) {
        this.a.setCornerRadius(f);
        return this;
    }

    public a k(int i) {
        this.a.setColor(i);
        return this;
    }

    public a a(GradientDrawable.Orientation orientation, int i, int i2, int i3) {
        return b(orientation, i, i2, i3);
    }

    public void h(View view) {
        g();
        view.setBackground(this.a);
    }
}
