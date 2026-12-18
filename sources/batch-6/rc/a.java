package rc;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.graphics.RectF;
import android.net.Uri;
import android.os.AsyncTask;
import android.os.Build;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.exifinterface.media.ExifInterface;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.lang.ref.WeakReference;
import pc.c;
import sc.f;
import sc.j;

/* JADX INFO: compiled from: BitmapCropTask.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class a extends AsyncTask<Void, Void, Throwable> {
    public final WeakReference<Context> a;
    public Bitmap b;
    public final RectF c;
    public final RectF d;
    public float e;
    public float f;
    public final int g;
    public final int h;
    public final Bitmap.CompressFormat i;
    public final int j;
    public final String k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final String f6l;
    public final Uri m;
    public final Uri n;
    public final pc.b o;
    public final oc.a p;
    public int q;
    public int r;
    public int s;
    public int t;

    public final void a() {
        if (this.s < 0) {
            this.s = 0;
            this.q = this.b.getWidth();
        }
        if (this.t < 0) {
            this.t = 0;
            this.r = this.b.getHeight();
        }
    }

    public final void b(Context context) throws IOException {
        boolean zK = sc.a.k(this.m);
        boolean zK2 = sc.a.k(this.n);
        if (zK && zK2) {
            f.b(context, this.q, this.r, this.m, this.n);
            return;
        }
        if (zK) {
            f.c(context, this.q, this.r, this.m, this.f6l);
        } else if (zK2) {
            f.d(context, new ExifInterface(this.k), this.q, this.r, this.n);
        } else {
            f.e(new ExifInterface(this.k), this.q, this.r, this.f6l);
        }
    }

    public final boolean c() throws Throwable {
        Context context = this.a.get();
        if (context == null) {
            return false;
        }
        if (this.g > 0 && this.h > 0) {
            float fWidth = this.c.width() / this.e;
            float fHeight = this.c.height() / this.e;
            int i = this.g;
            if (fWidth > i || fHeight > this.h) {
                float fMin = Math.min(i / fWidth, this.h / fHeight);
                Bitmap bitmap = this.b;
                Bitmap bitmapCreateScaledBitmap = Bitmap.createScaledBitmap(bitmap, Math.round(bitmap.getWidth() * fMin), Math.round(this.b.getHeight() * fMin), false);
                Bitmap bitmap2 = this.b;
                if (bitmap2 != bitmapCreateScaledBitmap) {
                    bitmap2.recycle();
                }
                this.b = bitmapCreateScaledBitmap;
                this.e /= fMin;
            }
        }
        if (this.f != 0.0f) {
            Matrix matrix = new Matrix();
            matrix.setRotate(this.f, this.b.getWidth() / 2, this.b.getHeight() / 2);
            Bitmap bitmap3 = this.b;
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(bitmap3, 0, 0, bitmap3.getWidth(), this.b.getHeight(), matrix, true);
            Bitmap bitmap4 = this.b;
            if (bitmap4 != bitmapCreateBitmap) {
                bitmap4.recycle();
            }
            this.b = bitmapCreateBitmap;
        }
        this.s = Math.round((this.c.left - this.d.left) / this.e);
        this.t = Math.round((this.c.top - this.d.top) / this.e);
        this.q = Math.round(this.c.width() / this.e);
        int iRound = Math.round(this.c.height() / this.e);
        this.r = iRound;
        boolean zG = g(this.q, iRound);
        Log.i("BitmapCropTask", "Should crop: " + zG);
        if (!zG) {
            if (Build.VERSION.SDK_INT < 29 || !j.j(this.k)) {
                j.a(this.k, this.f6l);
            } else {
                j.v(context.getContentResolver().openInputStream(Uri.parse(this.k)), new FileOutputStream(this.f6l));
            }
            return false;
        }
        a();
        f(Bitmap.createBitmap(this.b, this.s, this.t, this.q, this.r));
        if (!this.i.equals(Bitmap.CompressFormat.JPEG)) {
            return true;
        }
        b(context);
        return true;
    }

    @Override // android.os.AsyncTask
    @Nullable
    /* JADX INFO: renamed from: d, reason: from bridge method before code generation */
    public Throwable doInBackground(Void... voidArr) {
        Bitmap bitmap = this.b;
        if (bitmap == null) {
            return new NullPointerException("ViewBitmap is null");
        }
        if (bitmap.isRecycled()) {
            return new NullPointerException("ViewBitmap is recycled");
        }
        if (this.d.isEmpty()) {
            return new NullPointerException("CurrentImageRect is empty");
        }
        if (this.n == null) {
            return new NullPointerException("ImageOutputUri is null");
        }
        try {
            c();
            this.b = null;
            return null;
        } catch (Throwable th2) {
            return th2;
        }
    }

    @Override // android.os.AsyncTask
    /* JADX INFO: renamed from: e, reason: from bridge method before code generation */
    public void onPostExecute(@Nullable Throwable th2) {
        oc.a aVar = this.p;
        if (aVar != null) {
            if (th2 != null) {
                aVar.b(th2);
            } else {
                this.p.a(sc.a.k(this.n) ? this.n : Uri.fromFile(new File(this.f6l)), this.s, this.t, this.q, this.r);
            }
        }
    }

    public final void f(@NonNull Bitmap bitmap) throws Throwable {
        Throwable th2;
        ByteArrayOutputStream byteArrayOutputStream;
        IOException e;
        Context context = this.a.get();
        if (context == null) {
            return;
        }
        OutputStream outputStream = null;
        try {
            OutputStream outputStreamOpenOutputStream = context.getContentResolver().openOutputStream(this.n);
            try {
                byteArrayOutputStream = new ByteArrayOutputStream();
                try {
                    bitmap.compress(this.i, this.j, byteArrayOutputStream);
                    outputStreamOpenOutputStream.write(byteArrayOutputStream.toByteArray());
                    bitmap.recycle();
                    sc.a.c(outputStreamOpenOutputStream);
                } catch (IOException e2) {
                    e = e2;
                    outputStream = outputStreamOpenOutputStream;
                    try {
                        Log.e("BitmapCropTask", e.getLocalizedMessage());
                        sc.a.c(outputStream);
                    } catch (Throwable th3) {
                        th2 = th3;
                        sc.a.c(outputStream);
                        sc.a.c(byteArrayOutputStream);
                        throw th2;
                    }
                } catch (Throwable th4) {
                    th2 = th4;
                    outputStream = outputStreamOpenOutputStream;
                    sc.a.c(outputStream);
                    sc.a.c(byteArrayOutputStream);
                    throw th2;
                }
            } catch (IOException e3) {
                e = e3;
                byteArrayOutputStream = null;
            } catch (Throwable th5) {
                th2 = th5;
                byteArrayOutputStream = null;
            }
        } catch (IOException e4) {
            e = e4;
            byteArrayOutputStream = null;
        } catch (Throwable th6) {
            th2 = th6;
            byteArrayOutputStream = null;
        }
        sc.a.c(byteArrayOutputStream);
    }

    public a(@NonNull Context context, @Nullable Bitmap bitmap, @NonNull c cVar, @NonNull pc.a aVar, @Nullable oc.a aVar2) {
        this.a = new WeakReference<>(context);
        this.b = bitmap;
        this.c = cVar.a();
        this.d = cVar.c();
        this.e = cVar.d();
        this.f = cVar.b();
        this.g = aVar.h();
        this.h = aVar.i();
        this.i = aVar.a();
        this.j = aVar.b();
        this.k = aVar.f();
        this.f6l = aVar.g();
        this.m = aVar.c();
        this.n = aVar.d();
        this.o = aVar.e();
        this.p = aVar2;
    }

    public final boolean g(int i, int i2) {
        int iRound = Math.round(Math.max(i, i2) / 1000.0f) + 1;
        if (this.g > 0 && this.h > 0) {
            return true;
        }
        float f = iRound;
        if (Math.abs(this.c.left - this.d.left) > f || Math.abs(this.c.top - this.d.top) > f || Math.abs(this.c.bottom - this.d.bottom) > f || Math.abs(this.c.right - this.d.right) > f || this.f != 0.0f) {
            return true;
        }
        return false;
    }
}
