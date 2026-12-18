package uc;

import android.content.Context;
import android.graphics.Point;
import android.hardware.Camera;
import android.util.Log;
import android.view.Display;
import android.view.WindowManager;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: CameraConfigurationManager.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public final class b {
    public static final String d = "b";
    public static final Pattern e = Pattern.compile(",");
    public final Context a;
    public Point b;
    public Point c;

    public static int a(CharSequence charSequence, int i) {
        Log.i("CameraManager", "findBestMotZoomValue");
        int i2 = 0;
        for (String str : e.split(charSequence)) {
            try {
                double d2 = Double.parseDouble(str.trim());
                int i3 = (int) (10.0d * d2);
                if (Math.abs(((double) i) - d2) < Math.abs(i - i2)) {
                    i2 = i3;
                }
            } catch (NumberFormatException unused) {
                return i;
            }
        }
        Log.i("findBestMotZoomValue", i2 + "");
        return i2;
    }

    public static Point b(CharSequence charSequence, Point point) {
        int i = Integer.MAX_VALUE;
        int i2 = 0;
        int i3 = 0;
        for (String str : e.split(charSequence)) {
            String strTrim = str.trim();
            int iIndexOf = strTrim.indexOf(120);
            if (iIndexOf < 0) {
                Log.w(d, "Bad preview-size: " + strTrim);
            } else {
                try {
                    int i4 = Integer.parseInt(strTrim.substring(0, iIndexOf));
                    int i5 = Integer.parseInt(strTrim.substring(iIndexOf + 1));
                    int iAbs = Math.abs(i4 - point.x) + Math.abs(i5 - point.y);
                    if (iAbs == 0) {
                        i3 = i5;
                        i2 = i4;
                        break;
                    }
                    if (iAbs < i) {
                        i3 = i5;
                        i = iAbs;
                        i2 = i4;
                    }
                } catch (NumberFormatException unused) {
                    Log.w(d, "Bad preview-size: " + strTrim);
                }
            }
        }
        if (i2 <= 0 || i3 <= 0) {
            return null;
        }
        return new Point(i2, i3);
    }

    public static Point d(Camera.Parameters parameters, Point point) {
        String str = parameters.get("preview-size-values");
        if (str == null) {
            str = parameters.get("preview-size-value");
        }
        Point pointB = null;
        if (str != null) {
            Log.d(d, "preview-size-values parameter: " + str);
            pointB = b(str, point);
        }
        return pointB == null ? new Point((point.x >> 3) << 3, (point.y >> 3) << 3) : pointB;
    }

    public Point c() {
        return this.c;
    }

    public Point e() {
        return this.b;
    }

    public final void h(Camera.Parameters parameters) {
        Log.i("CameraManager", "setZoom");
        String str = parameters.get("zoom-supported");
        if (str == null || Boolean.parseBoolean(str)) {
            int iA = 5;
            String str2 = parameters.get("max-zoom");
            if (str2 != null) {
                try {
                    int i = (int) (Double.parseDouble(str2) * 10.0d);
                    if (5 > i) {
                        iA = i;
                    }
                } catch (NumberFormatException unused) {
                    Log.w(d, "Bad max-zoom: " + str2);
                }
            }
            String str3 = parameters.get("taking-picture-zoom-max");
            if (str3 != null) {
                try {
                    int i2 = Integer.parseInt(str3);
                    if (iA > i2) {
                        iA = i2;
                    }
                } catch (NumberFormatException unused2) {
                    Log.w(d, "Bad taking-picture-zoom-max: " + str3);
                }
            }
            String str4 = parameters.get("mot-zoom-values");
            if (str4 != null) {
                iA = a(str4, iA);
            }
            String str5 = parameters.get("mot-zoom-step");
            if (str5 != null) {
                try {
                    int i3 = (int) (Double.parseDouble(str5.trim()) * 10.0d);
                    if (i3 > 1) {
                        iA -= iA % i3;
                    }
                } catch (NumberFormatException unused3) {
                }
            }
            if (str2 != null || str4 != null) {
                parameters.set("zoom", String.valueOf(((double) iA) / 10.0d));
            }
            if (str3 != null) {
                parameters.set("taking-picture-zoom", iA);
            }
        }
    }

    public b(Context context) {
        this.a = context;
    }

    public void f(Camera camera) {
        Camera.Parameters parameters = camera.getParameters();
        Display defaultDisplay = ((WindowManager) this.a.getSystemService("window")).getDefaultDisplay();
        this.b = new Point(defaultDisplay.getWidth(), defaultDisplay.getHeight());
        Log.d(d, "Screen resolution: " + this.b);
        Point point = new Point();
        Point point2 = this.b;
        point.x = point2.x;
        point.y = point2.y;
        int i = point2.x;
        int i2 = point2.y;
        if (i < i2) {
            point.x = i2;
            point.y = point2.x;
        }
        this.c = d(parameters, point);
    }

    public void g(Camera camera) {
        Camera.Parameters parameters = camera.getParameters();
        Log.d(d, "Setting preview size: " + this.c);
        Point point = this.c;
        parameters.setPreviewSize(point.x, point.y);
        h(parameters);
        camera.setDisplayOrientation(90);
        camera.setParameters(parameters);
    }
}
