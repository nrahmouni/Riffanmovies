package io.bidmachine.rendering.internal.screenshot;

import android.graphics.Bitmap;
import android.graphics.Rect;
import android.os.Build;
import android.os.Handler;
import android.view.PixelCopy;
import android.view.View;
import android.view.Window;
import com.applovin.impl.c9;
import io.bidmachine.util.ViewUtilsKt;
import wh.p;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class a {
    public static final a a = new a();

    /* JADX INFO: renamed from: io.bidmachine.rendering.internal.screenshot.a$a, reason: collision with other inner class name */
    public static final class PixelCopyOnPixelCopyFinishedListenerC0002a implements PixelCopy.OnPixelCopyFinishedListener {
        public final /* synthetic */ b a;
        public final /* synthetic */ Bitmap b;

        public PixelCopyOnPixelCopyFinishedListenerC0002a(b bVar, Bitmap bitmap) {
            this.a = bVar;
            this.b = bitmap;
        }

        @Override // android.view.PixelCopy.OnPixelCopyFinishedListener
        public void onPixelCopyFinished(int i) {
            if (i == 0) {
                this.a.a(this.b);
            } else {
                this.a.a();
            }
        }
    }

    private a() {
    }

    public final void a(View view, Handler handler, b bVar) {
        p.g(view, "view");
        p.g(handler, "handler");
        p.g(bVar, "screenshotListener");
        if (Build.VERSION.SDK_INT < 26) {
            bVar.a();
            return;
        }
        Window windowFindWindow = ViewUtilsKt.findWindow(view);
        if (windowFindWindow == null) {
            bVar.a();
            return;
        }
        Rect locationInWindow = ViewUtilsKt.getLocationInWindow(view);
        try {
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(locationInWindow.width(), locationInWindow.height(), Bitmap.Config.ARGB_8888);
            p.f(bitmapCreateBitmap, "{\n            Bitmap.cre…nfig.ARGB_8888)\n        }");
            try {
                c9.a(windowFindWindow, locationInWindow, bitmapCreateBitmap, new PixelCopyOnPixelCopyFinishedListenerC0002a(bVar, bitmapCreateBitmap), handler);
            } catch (Throwable unused) {
                bVar.a();
            }
        } catch (Throwable unused2) {
            bVar.a();
        }
    }
}
