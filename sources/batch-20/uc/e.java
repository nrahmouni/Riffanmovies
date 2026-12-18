package uc;

import android.graphics.Point;
import android.hardware.Camera;
import android.os.Handler;
import android.util.Log;

/* JADX INFO: compiled from: PreviewCallback.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public final class e implements Camera.PreviewCallback {
    public static final String d = e.class.getSimpleName();
    public final b a;
    public Handler b;
    public int c;

    public void a(Handler handler, int i) {
        this.b = handler;
        this.c = i;
    }

    @Override // android.hardware.Camera.PreviewCallback
    public void onPreviewFrame(byte[] bArr, Camera camera) {
        Point pointC = this.a.c();
        Handler handler = this.b;
        if (pointC == null || handler == null) {
            Log.d(d, "Got preview callback, but no handler or resolution available");
        } else {
            handler.obtainMessage(this.c, pointC.x, pointC.y, bArr).sendToTarget();
            this.b = null;
        }
    }

    public e(b bVar) {
        this.a = bVar;
    }
}
