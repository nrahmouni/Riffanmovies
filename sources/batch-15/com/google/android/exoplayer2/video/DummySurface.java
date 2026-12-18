package com.google.android.exoplayer2.video;

import android.annotation.TargetApi;
import android.content.Context;
import android.graphics.SurfaceTexture;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import android.view.Surface;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.util.EGLSurfaceTexture;
import e5.h0;
import e5.i;
import e5.k;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
@TargetApi(17)
public final class DummySurface extends Surface {
    public static int d;
    public static boolean e;
    public final boolean a;
    public final b b;
    public boolean c;

    public static class b extends HandlerThread implements Handler.Callback {
        public EGLSurfaceTexture a;
        public Handler b;

        @Nullable
        public Error c;

        @Nullable
        public RuntimeException d;

        @Nullable
        public DummySurface e;

        public b() {
            super("dummySurface");
        }

        public final void c(int i) {
            e5.a.e(this.a);
            this.a.i(i);
            this.e = new DummySurface(this, this.a.h(), i != 0);
        }

        public void d() {
            e5.a.e(this.b);
            this.b.sendEmptyMessage(2);
        }

        public final void e() {
            e5.a.e(this.a);
            this.a.l();
        }

        @Override // android.os.Handler.Callback
        public boolean handleMessage(Message message) {
            int i = message.what;
            try {
                if (i != 1) {
                    if (i != 2) {
                        return true;
                    }
                    try {
                        e();
                    } catch (Throwable th) {
                        try {
                            k.d("DummySurface", "Failed to release dummy surface", th);
                        } finally {
                            quit();
                        }
                    }
                    return true;
                }
                try {
                    c(message.arg1);
                    synchronized (this) {
                        notify();
                    }
                } catch (Error e) {
                    k.d("DummySurface", "Failed to initialize dummy surface", e);
                    this.c = e;
                    synchronized (this) {
                        notify();
                    }
                } catch (RuntimeException e2) {
                    k.d("DummySurface", "Failed to initialize dummy surface", e2);
                    this.d = e2;
                    synchronized (this) {
                        notify();
                    }
                }
                return true;
            } catch (Throwable th2) {
                synchronized (this) {
                    notify();
                    throw th2;
                }
            }
        }

        public DummySurface a(int i) {
            boolean z;
            start();
            this.b = new Handler(getLooper(), this);
            this.a = new EGLSurfaceTexture(this.b);
            synchronized (this) {
                z = false;
                this.b.obtainMessage(1, i, 0).sendToTarget();
                while (this.e == null && this.d == null && this.c == null) {
                    try {
                        wait();
                    } catch (InterruptedException unused) {
                        z = true;
                    }
                }
            }
            if (z) {
                Thread.currentThread().interrupt();
            }
            RuntimeException runtimeException = this.d;
            if (runtimeException == null) {
                Error error = this.c;
                if (error == null) {
                    return (DummySurface) e5.a.e(this.e);
                }
                throw error;
            }
            throw runtimeException;
        }
    }

    public DummySurface(b bVar, SurfaceTexture surfaceTexture, boolean z) {
        super(surfaceTexture);
        this.b = bVar;
        this.a = z;
    }

    public static void a() {
        if (h0.a < 17) {
            throw new UnsupportedOperationException("Unsupported prior to API level 17");
        }
    }

    public static synchronized boolean c(Context context) {
        if (!e) {
            d = b(context);
            e = true;
        }
        return d != 0;
    }

    public static int b(Context context) {
        if (i.f(context)) {
            if (i.g()) {
                return 1;
            }
            return 2;
        }
        return 0;
    }

    public static DummySurface d(Context context, boolean z) {
        boolean z2;
        a();
        int i = 0;
        if (z && !c(context)) {
            z2 = false;
        } else {
            z2 = true;
        }
        e5.a.f(z2);
        b bVar = new b();
        if (z) {
            i = d;
        }
        return bVar.a(i);
    }

    @Override // android.view.Surface
    public void release() {
        super.release();
        synchronized (this.b) {
            if (!this.c) {
                this.b.d();
                this.c = true;
            }
        }
    }
}
