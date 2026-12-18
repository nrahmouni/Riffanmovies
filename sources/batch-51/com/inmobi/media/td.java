package com.inmobi.media;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.view.View;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final class td implements Runnable {
    public final AtomicBoolean a;
    public final ArrayList b;
    public final ArrayList c;
    public final WeakReference d;

    public td(yd ydVar, AtomicBoolean atomicBoolean) {
        wh.p.g(ydVar, "visibilityTracker");
        wh.p.g(atomicBoolean, "isPaused");
        this.a = atomicBoolean;
        this.b = new ArrayList();
        this.c = new ArrayList();
        this.d = new WeakReference(ydVar);
    }

    /* JADX WARN: Code duplicated, block: B:76:0x0199 */
    @Override // java.lang.Runnable
    public final void run() {
        if (this.a.get()) {
            return;
        }
        yd ydVar = (yd) this.d.get();
        if (ydVar != null) {
            ydVar.m = false;
            for (Map.Entry entry : ydVar.a.entrySet()) {
                View view = (View) entry.getKey();
                vd vdVar = (vd) entry.getValue();
                int i = vdVar.a;
                View view2 = vdVar.c;
                Object obj = vdVar.d;
                byte b = ydVar.d;
                boolean z = true;
                if (b == 1) {
                    sd sdVar = ydVar.b;
                    if (sdVar.a(view2, view, i, obj) && sdVar.a(view, view, i)) {
                        this.b.add(view);
                    } else {
                        this.c.add(view);
                    }
                } else if (b == 2) {
                    sd sdVar2 = ydVar.b;
                    wh.p.e(sdVar2, "null cannot be cast to non-null type com.inmobi.ads.viewability.inmobi.HtmlPollingVisibilityTracker.HtmlVisibilityChecker");
                    z4 z4Var = (z4) ((E4) sdVar2);
                    boolean zA = z4Var.a(view2, view, i, obj);
                    boolean zA2 = z4Var.a(view, view, i);
                    wh.p.g(view, "view");
                    if (!(view instanceof Ya)) {
                        z = false;
                        break;
                    }
                    Rect rect = new Rect();
                    if (!view.getGlobalVisibleRect(rect)) {
                        z = false;
                        break;
                    }
                    Ya ya = (Ya) view;
                    int[] iArr = new int[2];
                    ya.getLocationInWindow(iArr);
                    int[] viewableFrameArray = ya.getViewableFrameArray();
                    int i2 = iArr[0] + (viewableFrameArray != null ? viewableFrameArray[0] : 0);
                    int i3 = iArr[1] + (viewableFrameArray != null ? viewableFrameArray[1] : 0);
                    if (!rect.intersect(new Rect(i2, i3, i2 + (viewableFrameArray != null ? viewableFrameArray[2] : 0), (viewableFrameArray != null ? viewableFrameArray[3] : 0) + i3))) {
                        z = false;
                        break;
                    }
                    Bitmap bitmapCreateBitmap = Bitmap.createBitmap(ya.getWidth(), ya.getHeight(), Bitmap.Config.ARGB_8888);
                    wh.p.f(bitmapCreateBitmap, "createBitmap(...)");
                    Canvas canvas = new Canvas(bitmapCreateBitmap);
                    canvas.drawBitmap(bitmapCreateBitmap, 0.0f, 0.0f, new Paint());
                    ya.draw(canvas);
                    Bitmap bitmapCreateScaledBitmap = Bitmap.createScaledBitmap(bitmapCreateBitmap, y2.b(ya.getWidth() / N3.b()), y2.b(ya.getHeight() / N3.b()), true);
                    wh.p.f(bitmapCreateScaledBitmap, "createScaledBitmap(...)");
                    int[] viewableFrameArray2 = ya.getViewableFrameArray();
                    int iMin = Math.min(bitmapCreateScaledBitmap.getWidth(), viewableFrameArray2 != null ? viewableFrameArray2[0] : 0);
                    int iMin2 = Math.min(bitmapCreateScaledBitmap.getHeight(), viewableFrameArray2 != null ? viewableFrameArray2[1] : 0);
                    int iMin3 = Math.min(viewableFrameArray2 != null ? viewableFrameArray2[2] : 0, bitmapCreateScaledBitmap.getWidth() - iMin);
                    int iMin4 = Math.min(viewableFrameArray2 != null ? viewableFrameArray2[3] : 0, bitmapCreateScaledBitmap.getHeight() - iMin2);
                    Bitmap bitmapCreateBitmap2 = (iMin3 <= 0 || iMin4 <= 0) ? null : Bitmap.createBitmap(bitmapCreateScaledBitmap, iMin, iMin2, iMin3, iMin4);
                    if (bitmapCreateBitmap2 == null) {
                        z = false;
                        break;
                    }
                    int height = bitmapCreateBitmap2.getHeight() * bitmapCreateBitmap2.getWidth();
                    int[] iArr2 = new int[height];
                    bitmapCreateBitmap2.getPixels(iArr2, 0, bitmapCreateBitmap2.getWidth(), 0, 0, bitmapCreateBitmap2.getWidth(), bitmapCreateBitmap2.getHeight());
                    int i4 = 0;
                    int i5 = 0;
                    while (true) {
                        if (i4 >= height) {
                            z = false;
                            break;
                        }
                        int i6 = iArr2[i4];
                        if (i6 > -16777216 && i6 < 0 && (i5 = i5 + 1) >= ya.getMinimumPixelsPainted()) {
                            break;
                        } else {
                            i4++;
                        }
                    }
                    if (zA && zA2 && z) {
                        this.b.add(view);
                    } else {
                        this.c.add(view);
                    }
                } else {
                    sd sdVar3 = ydVar.b;
                    if (sdVar3.a(view2, view, i, obj) && sdVar3.a(view, view, i)) {
                        this.b.add(view);
                    } else {
                        this.c.add(view);
                    }
                }
            }
        }
        ud udVar = ydVar != null ? ydVar.j : null;
        if (udVar != null) {
            udVar.a(this.b, this.c);
        }
        this.b.clear();
        this.c.clear();
        if (ydVar != null) {
            ydVar.d();
        }
    }
}
