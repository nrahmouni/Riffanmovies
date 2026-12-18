package uc;

import android.content.Context;
import android.graphics.Point;
import android.graphics.Rect;
import android.hardware.Camera;
import android.os.Handler;
import android.os.Message;
import android.util.Log;
import android.view.SurfaceHolder;
import com.yzq.zxinglibrary.R;
import com.yzq.zxinglibrary.android.CaptureActivityHandler;
import com.yzq.zxinglibrary.bean.ZxingConfig;
import java.io.IOException;
import w5.g;

/* JADX INFO: compiled from: CameraManager.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public final class c {
    public static final String n = "c";
    public final Context a;
    public final b b;
    public ZxingConfig c;
    public Camera d;
    public a e;
    public Rect f;
    public Rect g;
    public boolean h;
    public boolean i;
    public int j = -1;
    public int k;
    public int l;
    public final e m;

    public synchronized void b() {
        Camera camera = this.d;
        if (camera != null) {
            camera.release();
            this.d = null;
            this.f = null;
            this.g = null;
        }
    }

    public synchronized Rect c() {
        if (this.f == null) {
            if (this.d == null) {
                return null;
            }
            Point pointE = this.b.e();
            if (pointE == null) {
                return null;
            }
            int i = pointE.x;
            int i2 = (int) (((double) i) * 0.6d);
            int i3 = (i - i2) / 2;
            int i4 = (pointE.y - i2) / 5;
            this.f = new Rect(i3, i4, i3 + i2, i2 + i4);
            Log.d(n, "Calculated framing rect: " + this.f);
        }
        return this.f;
    }

    public synchronized Rect d() {
        if (this.g == null) {
            Rect rectC = c();
            if (rectC == null) {
                return null;
            }
            Rect rect = new Rect(rectC);
            Point pointC = this.b.c();
            Point pointE = this.b.e();
            if (pointC != null && pointE != null) {
                int i = rect.left;
                int i2 = pointC.y;
                int i3 = pointE.x;
                rect.left = (i * i2) / i3;
                rect.right = (rect.right * i2) / i3;
                int i4 = rect.top;
                int i5 = pointC.x;
                int i6 = pointE.y;
                rect.top = (i4 * i5) / i6;
                rect.bottom = (rect.bottom * i5) / i6;
                this.g = rect;
            }
            return null;
        }
        return this.g;
    }

    public synchronized boolean e() {
        return this.d != null;
    }

    public synchronized void f(SurfaceHolder surfaceHolder) throws IOException {
        int i;
        Camera cameraB = this.d;
        if (cameraB == null) {
            int i2 = this.j;
            cameraB = i2 >= 0 ? d.b(i2) : d.a();
            if (cameraB == null) {
                throw new IOException();
            }
            this.d = cameraB;
        }
        cameraB.setPreviewDisplay(surfaceHolder);
        if (!this.h) {
            this.h = true;
            this.b.f(cameraB);
            int i3 = this.k;
            if (i3 > 0 && (i = this.l) > 0) {
                h(i3, i);
                this.k = 0;
                this.l = 0;
            }
        }
        Camera.Parameters parameters = cameraB.getParameters();
        String strFlatten = parameters == null ? null : parameters.flatten();
        try {
            this.b.g(cameraB);
        } catch (RuntimeException unused) {
            String str = n;
            Log.w(str, "Camera rejected parameters. Setting only minimal safe-mode parameters");
            Log.i(str, "Resetting to saved camera params: " + strFlatten);
            if (strFlatten != null) {
                Camera.Parameters parameters2 = cameraB.getParameters();
                parameters2.unflatten(strFlatten);
                try {
                    cameraB.setParameters(parameters2);
                    this.b.g(cameraB);
                } catch (RuntimeException unused2) {
                    Log.w(n, "Camera rejected even safe-mode parameters! No configuration");
                }
            }
        }
    }

    public synchronized void g(Handler handler, int i) {
        Camera camera = this.d;
        if (camera != null && this.i) {
            this.m.a(handler, i);
            camera.setOneShotPreviewCallback(this.m);
        }
    }

    public synchronized void h(int i, int i2) {
        if (this.h) {
            Point pointE = this.b.e();
            int i3 = pointE.x;
            if (i > i3) {
                i = i3;
            }
            int i4 = pointE.y;
            if (i2 > i4) {
                i2 = i4;
            }
            int i5 = (i3 - i) / 2;
            int i6 = (i4 - i2) / 5;
            this.f = new Rect(i5, i6, i + i5, i2 + i6);
            Log.d(n, "Calculated manual framing rect: " + this.f);
            this.g = null;
        } else {
            this.k = i;
            this.l = i2;
        }
    }

    public synchronized void i() {
        Camera camera = this.d;
        if (camera != null && !this.i) {
            camera.startPreview();
            this.i = true;
            this.e = new a(this.d);
        }
    }

    public synchronized void j() {
        a aVar = this.e;
        if (aVar != null) {
            aVar.d();
            this.e = null;
        }
        Camera camera = this.d;
        if (camera != null && this.i) {
            camera.stopPreview();
            this.m.a(null, 0);
            this.i = false;
        }
    }

    public void k(CaptureActivityHandler captureActivityHandler) {
        Camera.Parameters parameters = this.d.getParameters();
        Message message = new Message();
        if (parameters.getFlashMode().equals("torch")) {
            parameters.setFlashMode("off");
            message.what = 9;
        } else {
            parameters.setFlashMode("torch");
            message.what = 8;
        }
        this.d.setParameters(parameters);
        captureActivityHandler.sendMessage(message);
    }

    public c(Context context, ZxingConfig zxingConfig) {
        this.a = context;
        b bVar = new b(context);
        this.b = bVar;
        this.m = new e(bVar);
        this.c = zxingConfig;
    }

    public g a(byte[] bArr, int i, int i2) {
        Rect rectD = d();
        if (rectD == null) {
            return null;
        }
        if (this.c == null) {
            this.c = new ZxingConfig();
        }
        if (this.c.isFullScreenScan()) {
            return new g(bArr, i, i2, 0, 0, i, i2, false);
        }
        return new g(bArr, i, i2, rectD.left, rectD.top + this.a.getResources().getDimensionPixelSize(R.dimen.toolBarHeight), rectD.width(), rectD.height(), false);
    }
}
