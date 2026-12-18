package r1;

import android.app.Activity;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.util.Base64;
import android.util.Log;
import android.view.View;
import androidx.annotation.RestrictTo;
import com.facebook.AccessToken;
import com.facebook.GraphRequest;
import com.facebook.LoggingBehavior;
import com.facebook.internal.a0;
import com.facebook.internal.j0;
import com.facebook.internal.x;
import java.io.ByteArrayOutputStream;
import java.lang.ref.WeakReference;
import java.util.Arrays;
import java.util.Locale;
import java.util.Timer;
import java.util.TimerTask;
import java.util.concurrent.Callable;
import java.util.concurrent.FutureTask;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.TimeUnit;
import o1.t;
import o1.z;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import wh.p;
import wh.v;

/* JADX INFO: compiled from: ViewIndexer.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final class l {
    public static final a e = new a(null);
    public static final String f;
    public static l g;
    public final Handler a;
    public final WeakReference<Activity> b;
    public Timer c;
    public String d;

    /* JADX INFO: compiled from: ViewIndexer.kt */
    public static final class a {
        public a() {
        }

        public /* synthetic */ a(wh.i iVar) {
            this();
        }

        public static final void c(z zVar) {
            p.g(zVar, "it");
            a0.e.b(LoggingBehavior.APP_EVENTS, l.d(), "App index sent to FB!");
        }

        @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
        public final GraphRequest b(String str, AccessToken accessToken, String str2, String str3) {
            p.g(str3, "requestType");
            if (str == null) {
                return null;
            }
            GraphRequest.c cVar = GraphRequest.n;
            v vVar = v.a;
            String str4 = String.format(Locale.US, "%s/app_indexing", Arrays.copyOf(new Object[]{str2}, 1));
            p.f(str4, "java.lang.String.format(locale, format, *args)");
            GraphRequest graphRequestA = cVar.A(accessToken, str4, null, null);
            Bundle bundleU = graphRequestA.u();
            if (bundleU == null) {
                bundleU = new Bundle();
            }
            bundleU.putString("tree", str);
            bundleU.putString("app_version", w1.g.d());
            bundleU.putString("platform", "android");
            bundleU.putString("request_type", str3);
            if (p.b(str3, "app_indexing")) {
                bundleU.putString("device_session_id", e.g());
            }
            graphRequestA.G(bundleU);
            graphRequestA.C(new GraphRequest.b() { // from class: r1.k
                public final void a(z zVar) {
                    l.a.c(zVar);
                }
            });
            return graphRequestA;
        }
    }

    /* JADX INFO: compiled from: ViewIndexer.kt */
    public static final class b implements Callable<String> {
        public final WeakReference<View> a;

        public b(View view) {
            p.g(view, "rootView");
            this.a = new WeakReference<>(view);
        }

        @Override // java.util.concurrent.Callable
        public String call() {
            View view = this.a.get();
            if (view == null || view.getWidth() == 0 || view.getHeight() == 0) {
                return "";
            }
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(view.getWidth(), view.getHeight(), Bitmap.Config.RGB_565);
            view.draw(new Canvas(bitmapCreateBitmap));
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            bitmapCreateBitmap.compress(Bitmap.CompressFormat.JPEG, 10, byteArrayOutputStream);
            String strEncodeToString = Base64.encodeToString(byteArrayOutputStream.toByteArray(), 2);
            p.f(strEncodeToString, "encodeToString(outputStream.toByteArray(), Base64.NO_WRAP)");
            return strEncodeToString;
        }
    }

    /* JADX INFO: compiled from: ViewIndexer.kt */
    public static final class c extends TimerTask {
        public c() {
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            try {
                Activity activity = (Activity) l.c(l.this).get();
                View viewE = w1.g.e(activity);
                if (activity != null && viewE != null) {
                    String simpleName = activity.getClass().getSimpleName();
                    if (e.h()) {
                        if (x.b()) {
                            s1.c.a();
                            return;
                        }
                        FutureTask futureTask = new FutureTask(new b(viewE));
                        l.e(l.this).post(futureTask);
                        String str = "";
                        try {
                            str = (String) futureTask.get(1L, TimeUnit.SECONDS);
                        } catch (Exception e) {
                            Log.e(l.d(), "Failed to take screenshot.", e);
                        }
                        JSONObject jSONObject = new JSONObject();
                        try {
                            jSONObject.put("screenname", simpleName);
                            jSONObject.put("screenshot", str);
                            JSONArray jSONArray = new JSONArray();
                            jSONArray.put(s1.d.d(viewE));
                            jSONObject.put("view", jSONArray);
                        } catch (JSONException unused) {
                            Log.e(l.d(), "Failed to create JSONObject");
                        }
                        String string = jSONObject.toString();
                        p.f(string, "viewTree.toString()");
                        l.f(l.this, string);
                    }
                }
            } catch (Exception e2) {
                Log.e(l.d(), "UI Component tree indexing failure!", e2);
            }
        }
    }

    static {
        String canonicalName = l.class.getCanonicalName();
        if (canonicalName == null) {
            canonicalName = "";
        }
        f = canonicalName;
    }

    public l(Activity activity) {
        p.g(activity, "activity");
        this.b = new WeakReference<>(activity);
        this.d = null;
        this.a = new Handler(Looper.getMainLooper());
        g = this;
    }

    public static final /* synthetic */ WeakReference c(l lVar) {
        if (g2.a.d(l.class)) {
            return null;
        }
        try {
            return lVar.b;
        } catch (Throwable th) {
            g2.a.b(th, l.class);
            return null;
        }
    }

    public static final /* synthetic */ String d() {
        if (g2.a.d(l.class)) {
            return null;
        }
        try {
            return f;
        } catch (Throwable th) {
            g2.a.b(th, l.class);
            return null;
        }
    }

    public static final /* synthetic */ Handler e(l lVar) {
        if (g2.a.d(l.class)) {
            return null;
        }
        try {
            return lVar.a;
        } catch (Throwable th) {
            g2.a.b(th, l.class);
            return null;
        }
    }

    public static final /* synthetic */ void f(l lVar, String str) {
        if (g2.a.d(l.class)) {
            return;
        }
        try {
            lVar.j(str);
        } catch (Throwable th) {
            g2.a.b(th, l.class);
        }
    }

    public static final void i(l lVar, TimerTask timerTask) {
        if (g2.a.d(l.class)) {
            return;
        }
        try {
            p.g(lVar, "this$0");
            p.g(timerTask, "$indexingTask");
            try {
                Timer timer = lVar.c;
                if (timer != null) {
                    timer.cancel();
                }
                lVar.d = null;
                Timer timer2 = new Timer();
                timer2.scheduleAtFixedRate(timerTask, 0L, 1000L);
                lVar.c = timer2;
            } catch (Exception e2) {
                Log.e(f, "Error scheduling indexing job", e2);
            }
        } catch (Throwable th) {
            g2.a.b(th, l.class);
        }
    }

    public static final void k(String str, l lVar) {
        if (g2.a.d(l.class)) {
            return;
        }
        try {
            p.g(str, "$tree");
            p.g(lVar, "this$0");
            String strH0 = j0.h0(str);
            AccessToken accessTokenE = AccessToken.l.e();
            if (strH0 == null || !p.b(strH0, lVar.d)) {
                lVar.g(e.b(str, accessTokenE, t.m(), "app_indexing"), strH0);
            }
        } catch (Throwable th) {
            g2.a.b(th, l.class);
        }
    }

    public final void g(GraphRequest graphRequest, String str) {
        if (g2.a.d(this) || graphRequest == null) {
            return;
        }
        try {
            z zVarK = graphRequest.k();
            try {
                JSONObject jSONObjectC = zVarK.c();
                if (jSONObjectC == null) {
                    Log.e(f, p.p("Error sending UI component tree to Facebook: ", zVarK.b()));
                    return;
                }
                if (p.b("true", jSONObjectC.optString("success"))) {
                    a0.e.b(LoggingBehavior.APP_EVENTS, f, "Successfully send UI component tree to server");
                    this.d = str;
                }
                if (jSONObjectC.has("is_app_indexing_enabled")) {
                    e.n(jSONObjectC.getBoolean("is_app_indexing_enabled"));
                }
            } catch (JSONException e2) {
                Log.e(f, "Error decoding server response.", e2);
            }
        } catch (Throwable th) {
            g2.a.b(th, this);
        }
    }

    public final void h() {
        if (g2.a.d(this)) {
            return;
        }
        try {
            final c cVar = new c();
            try {
                t.t().execute(new Runnable() { // from class: r1.i
                    @Override // java.lang.Runnable
                    public final void run() {
                        l.i(this.a, cVar);
                    }
                });
            } catch (RejectedExecutionException e2) {
                Log.e(f, "Error scheduling indexing job", e2);
            }
        } catch (Throwable th) {
            g2.a.b(th, this);
        }
    }

    public final void j(final String str) {
        if (g2.a.d(this)) {
            return;
        }
        try {
            t.t().execute(new Runnable() { // from class: r1.j
                @Override // java.lang.Runnable
                public final void run() {
                    l.k(str, this);
                }
            });
        } catch (Throwable th) {
            g2.a.b(th, this);
        }
    }

    public final void l() {
        if (g2.a.d(this)) {
            return;
        }
        try {
            if (this.b.get() == null) {
                return;
            }
            try {
                Timer timer = this.c;
                if (timer != null) {
                    timer.cancel();
                }
                this.c = null;
            } catch (Exception e2) {
                Log.e(f, "Error unscheduling indexing job", e2);
            }
        } catch (Throwable th) {
            g2.a.b(th, this);
        }
    }
}
