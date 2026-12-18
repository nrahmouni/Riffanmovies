package com.inmobi.media;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import androidx.browser.customtabs.CustomTabsClient;
import androidx.browser.customtabs.CustomTabsIntent;
import androidx.core.content.ContextCompat;
import com.inmobi.ads.R;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class h2 implements Application.ActivityLifecycleCallbacks {
    public final String a;
    public final g2 b;
    public final c2 c;
    public final Aa d;
    public final t6 e;
    public final String f;
    public final q3 g;
    public final Context h;
    public final r3 i;

    public final void a() {
        String strA;
        q3 q3Var = this.g;
        Context context = this.h;
        if (q3Var.a != null || context == null || (strA = s3.a(context)) == null) {
            return;
        }
        o3 o3Var = new o3(q3Var);
        q3Var.b = o3Var;
        CustomTabsClient.bindCustomTabsService(context, strA, o3Var);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityCreated(Activity activity, Bundle bundle) {
        wh.p.g(activity, "activity");
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityPaused(Activity activity) {
        wh.p.g(activity, "activity");
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityResumed(Activity activity) {
        wh.p.g(activity, "activity");
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
        wh.p.g(activity, "activity");
        wh.p.g(bundle, "outState");
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStarted(Activity activity) {
        wh.p.g(activity, "activity");
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStopped(Activity activity) {
        wh.p.g(activity, "activity");
    }

    public h2(String str, g2 g2Var, Context context, c2 c2Var, Aa aa, t6 t6Var, String str2) {
        wh.p.g(str, "urlToLoad");
        wh.p.g(context, "context");
        wh.p.g(aa, "redirectionValidator");
        wh.p.g(str2, "api");
        this.a = str;
        this.b = g2Var;
        this.c = c2Var;
        this.d = aa;
        this.e = t6Var;
        this.f = str2;
        q3 q3Var = new q3();
        this.g = q3Var;
        this.i = new r3(c2Var, t6Var);
        wh.p.g(this, "connectionCallback");
        q3Var.c = this;
        Context applicationContext = context.getApplicationContext();
        wh.p.f(applicationContext, "getApplicationContext(...)");
        this.h = applicationContext;
        Kb.a(context, this);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityDestroyed(Activity activity) {
        wh.p.g(activity, "activity");
        q3 q3Var = this.g;
        Context context = this.h;
        q3Var.getClass();
        wh.p.g(context, "context");
        o3 o3Var = q3Var.b;
        if (o3Var != null) {
            context.unbindService(o3Var);
            q3Var.a = null;
        }
        q3Var.b = null;
        activity.getApplication().unregisterActivityLifecycleCallbacks(this);
    }

    public final CustomTabsIntent.Builder a(g2 g2Var) {
        Bitmap bitmap;
        q3 q3Var = this.g;
        CustomTabsClient customTabsClient = q3Var.a;
        CustomTabsIntent.Builder closeButtonPosition = new CustomTabsIntent.Builder(customTabsClient != null ? customTabsClient.newSession(new p3(q3Var)) : null).setCloseButtonPosition(2);
        wh.p.f(closeButtonPosition, "setCloseButtonPosition(...)");
        try {
            closeButtonPosition.setShareState(2);
            closeButtonPosition.setShowTitle(false);
            closeButtonPosition.setDownloadButtonEnabled(false);
            closeButtonPosition.setBookmarksButtonEnabled(false);
        } catch (Error unused) {
        }
        if (g2Var.b) {
            Context context = this.h;
            int i = R.drawable.im_close_transparent;
            wh.p.g(context, "<this>");
            Drawable drawable = ContextCompat.getDrawable(context, i);
            if (drawable instanceof BitmapDrawable) {
                bitmap = ((BitmapDrawable) drawable).getBitmap();
                wh.p.f(bitmap, "getBitmap(...)");
            } else {
                Bitmap bitmapCreateBitmap = Bitmap.createBitmap(drawable != null ? drawable.getIntrinsicWidth() : 24, drawable != null ? drawable.getIntrinsicHeight() : 24, Bitmap.Config.ARGB_8888);
                wh.p.f(bitmapCreateBitmap, "createBitmap(...)");
                Canvas canvas = new Canvas(bitmapCreateBitmap);
                if (drawable != null) {
                    drawable.setBounds(0, 0, canvas.getWidth(), canvas.getHeight());
                }
                if (drawable != null) {
                    drawable.draw(canvas);
                }
                bitmap = bitmapCreateBitmap;
            }
            closeButtonPosition.setCloseButtonIcon(bitmap);
        }
        O3 o3H = N3.h();
        I9 i9A = J9.a(N3.g());
        if (i9A != I9.b && i9A != I9.d) {
            closeButtonPosition.setInitialActivityHeightPx((int) (((int) (o3H.b * g2Var.a)) * o3H.c), 2);
        } else {
            int i2 = (int) (o3H.a * g2Var.a);
            closeButtonPosition.setInitialActivityWidthPx((int) (i2 * o3H.c));
            closeButtonPosition.setActivitySideSheetBreakpointDp(i2);
        }
        closeButtonPosition.setUrlBarHidingEnabled(true);
        return closeButtonPosition;
    }
}
