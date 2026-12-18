package ya;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.text.BoringLayout;
import android.text.StaticLayout;
import android.text.TextPaint;
import java.util.HashMap;
import vh.p;
import vh.r;

/* JADX INFO: compiled from: SVGADynamicEntity.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class e {
    public HashMap<String, Boolean> a = new HashMap<>();
    public HashMap<String, Bitmap> b = new HashMap<>();
    public HashMap<String, String> c = new HashMap<>();
    public HashMap<String, TextPaint> d = new HashMap<>();
    public HashMap<String, StaticLayout> e = new HashMap<>();
    public HashMap<String, BoringLayout> f = new HashMap<>();
    public HashMap<String, p<Canvas, Integer, Boolean>> g = new HashMap<>();
    public HashMap<String, int[]> h = new HashMap<>();
    public HashMap<String, a> i = new HashMap<>();
    public HashMap<String, r<Canvas, Integer, Integer, Integer, Boolean>> j = new HashMap<>();
    public boolean k;

    public final HashMap<String, BoringLayout> a() {
        return this.f;
    }

    public final HashMap<String, p<Canvas, Integer, Boolean>> b() {
        return this.g;
    }

    public final HashMap<String, r<Canvas, Integer, Integer, Integer, Boolean>> c() {
        return this.j;
    }

    public final HashMap<String, Boolean> d() {
        return this.a;
    }

    public final HashMap<String, a> e() {
        return this.i;
    }

    public final HashMap<String, Bitmap> f() {
        return this.b;
    }

    public final HashMap<String, StaticLayout> g() {
        return this.e;
    }

    public final HashMap<String, String> h() {
        return this.c;
    }

    public final HashMap<String, TextPaint> i() {
        return this.d;
    }

    public final HashMap<String, int[]> j() {
        return this.h;
    }

    public final boolean k() {
        return this.k;
    }

    public final void l(boolean z) {
        this.k = z;
    }
}
