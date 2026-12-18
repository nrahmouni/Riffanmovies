package io.bidmachine.iab.mraid;

import android.content.Context;
import android.graphics.Rect;
import androidx.annotation.NonNull;
import io.bidmachine.iab.utils.Utils;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public class MraidScreenMetrics {
    private final float a;
    private final Rect b = new Rect();
    private final Rect c = new Rect();
    private final Rect d = new Rect();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Rect f67e = new Rect();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Rect f68f = new Rect();
    private final Rect g = new Rect();
    private final Rect h = new Rect();
    private final Rect i = new Rect();

    public MraidScreenMetrics(@NonNull Context context) {
        this.a = context.getResources().getDisplayMetrics().density;
    }

    public void a(Rect rect, Rect rect2) {
        rect2.set(Utils.pixelsToIntDips(rect.left, this.a), Utils.pixelsToIntDips(rect.top, this.a), Utils.pixelsToIntDips(rect.right, this.a), Utils.pixelsToIntDips(rect.bottom, this.a));
    }

    public Rect b() {
        return this.h;
    }

    public Rect c() {
        return this.i;
    }

    public Rect d() {
        return this.f67e;
    }

    public Rect e() {
        return this.c;
    }

    public float getDensity() {
        return this.a;
    }

    public Rect a() {
        return this.g;
    }

    public boolean b(int i, int i2, int i3, int i5) {
        return a(this.h, this.i, i, i2, i3, i5);
    }

    public boolean c(int i, int i2, int i3, int i5) {
        return a(this.d, this.f67e, i, i2, i3, i5);
    }

    public boolean a(int i, int i2, int i3, int i5) {
        return a(this.f68f, this.g, i, i2, i3, i5);
    }

    private boolean a(Rect rect, Rect rect2, int i, int i2, int i3, int i5) {
        if (rect.left == i && rect.top == i2 && i + i3 == rect.right && i2 + i5 == rect.bottom) {
            return false;
        }
        rect.set(i, i2, i3 + i, i5 + i2);
        a(rect, rect2);
        return true;
    }

    public boolean a(int i, int i2) {
        if (this.b.width() == i && this.b.height() == i2) {
            return false;
        }
        this.b.set(0, 0, i, i2);
        a(this.b, this.c);
        return true;
    }
}
