package io.bidmachine.iab.utils;

import android.R;
import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Context;
import android.graphics.Insets;
import android.graphics.Point;
import android.graphics.Rect;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowInsets;
import android.view.WindowInsetsController;
import android.view.WindowManager;
import android.view.inputmethod.InputMethodManager;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.core.view.x0;
import androidx.core.view.x1;
import ef.b;
import io.bidmachine.media3.exoplayer.DefaultLoadControl;
import io.bidmachine.rendering.Rendering;
import io.bidmachine.util.network.NetworkUtils;
import java.io.Closeable;
import java.io.Flushable;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.Random;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public class Utils {
    private static final Handler a = new Handler(Looper.getMainLooper());

    public class a implements View.OnApplyWindowInsetsListener {
        public final /* synthetic */ int a;

        public a(int i) {
            this.a = i;
        }

        @Override // android.view.View.OnApplyWindowInsetsListener
        public WindowInsets onApplyWindowInsets(View view, WindowInsets windowInsets) {
            Insets insetsA = x1.a(windowInsets, this.a);
            view.setPadding(insetsA.left, insetsA.top, insetsA.right, insetsA.bottom);
            return windowInsets;
        }
    }

    private static float a(float f, float f2) {
        return f / f2;
    }

    private static float a(int i) {
        if (i == 1) {
            return 0.5f;
        }
        if (i != 3) {
            return i != 17 ? 1.0f : 0.5f;
        }
        return 0.0f;
    }

    private static void a(Window window, boolean z) {
        if (Build.VERSION.SDK_INT >= 30) {
            WindowInsetsController windowInsetsControllerA = x0.a(window.getDecorView());
            if (windowInsetsControllerA == null) {
                return;
            }
            windowInsetsControllerA.setSystemBarsBehavior(2);
            if (z) {
                windowInsetsControllerA.hide(WindowInsets.Type.statusBars());
                return;
            }
            return;
        }
        int i = 0;
        if (z) {
            window.setFlags(1024, 1024);
            i = 4;
        }
        if (i > 0) {
            window.getDecorView().setSystemUiVisibility(i);
        }
    }

    public static void applyFullscreenActivityFlags(@NonNull Activity activity) {
        applyFullscreenActivityFlags(activity, true);
    }

    public static void applyWindowInsets(@NonNull Activity activity) {
        if (Build.VERSION.SDK_INT >= 34) {
            Window window = activity.getWindow();
            applyWindowInsets(window != null ? window.getDecorView() : activity.findViewById(R.id.content));
        }
    }

    private static float b(int i) {
        if (i == 16 || i == 17) {
            return 0.5f;
        }
        return i != 80 ? 0.0f : 1.0f;
    }

    public static void cancelOnUiThread(@NonNull Runnable runnable) {
        a.removeCallbacks(runnable);
    }

    public static void close(@Nullable Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (Throwable th) {
                CommonLog.e("Utils", th);
            }
        }
    }

    public static Float convertCssSizeToPx(@NonNull String str) {
        return Float.valueOf(str.replace("px", ""));
    }

    public static int dpToPx(@NonNull Context context, float f) {
        return (int) TypedValue.applyDimension(1, f, context.getResources().getDisplayMetrics());
    }

    public static void flush(@Nullable Flushable flushable) {
        if (flushable != null) {
            try {
                flushable.flush();
            } catch (Throwable th) {
                CommonLog.e("Utils", th);
            }
        }
    }

    @SuppressLint({"NewApi"})
    public static int generateViewId() {
        return View.generateViewId();
    }

    @NonNull
    public static Point getClickPoint(int i, int i2, int i3, int i6) {
        Random random = new Random();
        return new Point((int) (((double) i) * a(random, 0.1f, a(i3))), (int) (((double) i2) * a(random, 0.1f, b(i6))));
    }

    @NonNull
    public static Point getDefaultClickPoint(int i, int i2) {
        return new Point(Math.round(i * 0.5f), Math.round(i2 * 0.7f));
    }

    public static int getScreenOrientation(@NonNull Context context) {
        int rotation = ((WindowManager) context.getSystemService("window")).getDefaultDisplay().getRotation();
        int i = context.getResources().getConfiguration().orientation;
        if (i == 1) {
            return (rotation == 2 || rotation == 3) ? 9 : 1;
        }
        if (i == 2) {
            return (rotation == 2 || rotation == 3) ? 8 : 0;
        }
        return 9;
    }

    public static boolean isLandscapeOrientation(@NonNull Context context) {
        int screenOrientation = getScreenOrientation(context);
        return screenOrientation == 0 || screenOrientation == 8 || screenOrientation == 6 || screenOrientation == 11;
    }

    @SuppressLint({"MissingPermission"})
    public static boolean isNetworkAvailable(@NonNull Context context) {
        NetworkInfo activeNetworkInfo;
        CommonLog.d("Utils", "Testing connectivity:", new Object[0]);
        ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
        if (connectivityManager == null || (activeNetworkInfo = connectivityManager.getActiveNetworkInfo()) == null || !activeNetworkInfo.isConnected()) {
            CommonLog.d("Utils", "No Internet connection", new Object[0]);
            return false;
        }
        CommonLog.d("Utils", "Connected to Internet", new Object[0]);
        return true;
    }

    public static boolean isTablet(@NonNull Context context) {
        DisplayMetrics displayMetrics = context.getResources().getDisplayMetrics();
        double d = displayMetrics.widthPixels / displayMetrics.xdpi;
        double d2 = displayMetrics.heightPixels / displayMetrics.ydpi;
        return Math.sqrt((d * d) + (d2 * d2)) >= 6.6d;
    }

    public static boolean isViewTransparent(View view) {
        return view.getAlpha() == 0.0f;
    }

    @Nullable
    public static Float max(@Nullable Float f, @Nullable Float f2) {
        if (f == null) {
            return f2;
        }
        return f2 == null ? f : Float.valueOf(Math.max(f.floatValue(), f2.floatValue()));
    }

    @Nullable
    public static Float min(@Nullable Float f, @Nullable Float f2) {
        if (f == null) {
            return f2;
        }
        return f2 == null ? f : Float.valueOf(Math.min(f.floatValue(), f2.floatValue()));
    }

    @NonNull
    public static MotionEvent obtainMotionEvent(int i, int i2, int i3) {
        return MotionEvent.obtain(SystemClock.uptimeMillis(), SystemClock.uptimeMillis(), i, i2, i3, 0);
    }

    public static void onUiThread(@NonNull Runnable runnable) {
        if (Looper.getMainLooper().getThread() == Thread.currentThread()) {
            runnable.run();
        } else {
            a.post(runnable);
        }
    }

    public static int orientationBySize(int i, int i2) {
        return i > i2 ? 2 : 1;
    }

    public static String orientationToString(int i) {
        if (i == 0) {
            return "UNDEFINED";
        }
        if (i != 1) {
            return i != 2 ? "UNKNOWN" : "LANDSCAPE";
        }
        return "PORTRAIT";
    }

    public static int pixelsToIntDips(float f, float f2) {
        return (int) (a(f, f2) + 0.5f);
    }

    public static void postOnUiThread(@NonNull Runnable runnable) {
        a.post(runnable);
    }

    public static void removeFromParent(@Nullable View view) {
        if (view == null || view.getParent() == null || !(view.getParent() instanceof ViewGroup)) {
            return;
        }
        ((ViewGroup) view.getParent()).removeView(view);
    }

    public static void simpleTrackUrl(@Nullable String str) {
        simpleTrackUrl(str, Executors.newSingleThreadExecutor());
    }

    @NonNull
    public static String stringifyRect(@NonNull Rect rect) {
        return rect.left + "," + rect.top + "," + rect.width() + "," + rect.height();
    }

    @NonNull
    public static String stringifySize(@NonNull Rect rect) {
        return rect.width() + "," + rect.height();
    }

    private static double a(Random random, float f, float f2) {
        double d;
        double dSqrt = Math.sqrt(Math.log(Math.abs(((random.nextLong() % b.MIN_TIME_BETWEEN_POINTS_US) + 1) / 100000.0d)) * (-2.0d)) * Math.sin(Math.abs(((random.nextLong() % b.MIN_TIME_BETWEEN_POINTS_US) + 1) / 100000.0d) * 6.283185307179586d);
        double d2 = f2;
        if (d2 < 0.4d || d2 > 0.6d) {
            d = d2 < 0.4d ? d2 + (((double) f) / (dSqrt * dSqrt)) : d2 - (((double) f) / (dSqrt * dSqrt));
        } else {
            d = (dSqrt * ((double) f)) + d2;
        }
        return Math.min(1.0d, Math.max(0.0d, d));
    }

    public static void applyFullscreenActivityFlags(@NonNull Activity activity, boolean z) {
        activity.requestWindowFeature(1);
        Window window = activity.getWindow();
        if (window != null) {
            window.addFlags(128);
            a(window, z);
        }
        a(activity);
    }

    @RequiresApi(api = 30)
    public static void applyWindowInsets(@NonNull View view) {
        applyWindowInsets(view, WindowInsets.Type.systemBars() | WindowInsets.Type.displayCutout());
    }

    @NonNull
    public static Point getClickPoint(@NonNull Rect rect, int i, int i2) {
        return getClickPoint(rect.width(), rect.height(), i, i2);
    }

    @NonNull
    public static Point getDefaultClickPoint(@NonNull Rect rect) {
        return getDefaultClickPoint(rect.width(), rect.height());
    }

    public static void onUiThread(@NonNull Runnable runnable, long j) {
        a.postDelayed(runnable, j);
    }

    public static void simpleTrackUrl(@Nullable String str, @NonNull Executor executor) {
        if (TextUtils.isEmpty(str)) {
            CommonLog.d("Utils", "url is null or empty", new Object[0]);
            return;
        }
        try {
            executor.execute(new qd.a(str));
        } catch (Exception e2) {
            CommonLog.e("Utils", e2);
        }
    }

    private static void a(Activity activity) {
        InputMethodManager inputMethodManager = (InputMethodManager) activity.getSystemService("input_method");
        View currentFocus = activity.getCurrentFocus();
        if (currentFocus == null) {
            currentFocus = new View(activity);
        }
        if (inputMethodManager != null) {
            inputMethodManager.hideSoftInputFromWindow(currentFocus.getWindowToken(), 0);
        }
    }

    @RequiresApi(api = 30)
    public static void applyWindowInsets(@NonNull View view, int i) {
        view.setOnApplyWindowInsetsListener(new a(i));
        view.requestApplyInsets();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Not initialized variable reg: 5, insn: 0x0074: MOVE (r4 I:??[OBJECT, ARRAY]) = (r5 I:??[OBJECT, ARRAY]), block:B:19:0x0074 */
    public static /* synthetic */ void a(String str) throws Throwable {
        Throwable th;
        HttpURLConnection httpURLConnection;
        Exception e2;
        HttpURLConnection httpURLConnection2;
        HttpURLConnection httpURLConnection3 = null;
        try {
            try {
                CommonLog.d("Utils", "Connection to URL: %s", new Object[]{str});
                httpURLConnection = (HttpURLConnection) new URL(str).openConnection();
                try {
                    httpURLConnection.setInstanceFollowRedirects(true);
                    httpURLConnection.setConnectTimeout(DefaultLoadControl.DEFAULT_BUFFER_FOR_PLAYBACK_AFTER_REBUFFER_MS);
                    httpURLConnection.setRequestProperty("Connection", "close");
                    httpURLConnection.setRequestMethod("GET");
                    String userAgent = Rendering.getUserAgent();
                    if (!TextUtils.isEmpty(userAgent)) {
                        httpURLConnection.setRequestProperty("User-Agent", userAgent);
                    }
                    CommonLog.d("Utils", "Response code: %d, for URL: %s", new Object[]{Integer.valueOf(httpURLConnection.getResponseCode()), str});
                } catch (Exception e3) {
                    e2 = e3;
                    CommonLog.e("Utils", "%s: %s: %s", new Object[]{str, e2.getMessage(), e2.toString()});
                }
            } catch (Throwable th2) {
                th = th2;
                httpURLConnection3 = httpURLConnection2;
                NetworkUtils.disconnectSafely(httpURLConnection3);
                throw th;
            }
        } catch (Exception e4) {
            httpURLConnection = null;
            e2 = e4;
        } catch (Throwable th3) {
            th = th3;
            NetworkUtils.disconnectSafely(httpURLConnection3);
            throw th;
        }
        NetworkUtils.disconnectSafely(httpURLConnection);
    }
}
