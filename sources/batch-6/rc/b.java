package rc;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Matrix;
import android.net.Uri;
import android.os.AsyncTask;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.io.Closeable;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.lang.ref.WeakReference;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;
import okio.BufferedSource;
import okio.Okio;
import okio.Sink;

/* JADX INFO: compiled from: BitmapLoadTask.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class b extends AsyncTask<Void, Void, a> {
    public final WeakReference<Context> a;
    public Uri b;
    public Uri c;
    public final int d;
    public final int e;
    public final oc.b f;

    @Override // android.os.AsyncTask
    @NonNull
    /* JADX INFO: renamed from: a, reason: from bridge method before code generation */
    public a doInBackground(Void... voidArr) {
        Context context = this.a.get();
        if (context == null) {
            return new a(new NullPointerException("context is null"));
        }
        if (this.b == null) {
            return new a(new NullPointerException("Input Uri cannot be null"));
        }
        try {
            d();
            BitmapFactory.Options options = new BitmapFactory.Options();
            options.inJustDecodeBounds = true;
            try {
                BitmapFactory.decodeStream(context.getContentResolver().openInputStream(this.b), null, options);
                options.inSampleSize = sc.a.d(options.outWidth, options.outHeight);
            } catch (Exception e) {
                e.printStackTrace();
            }
            boolean z = false;
            options.inJustDecodeBounds = false;
            Bitmap bitmapDecodeStream = null;
            while (!z) {
                try {
                    InputStream inputStreamOpenInputStream = context.getContentResolver().openInputStream(this.b);
                    try {
                        bitmapDecodeStream = BitmapFactory.decodeStream(inputStreamOpenInputStream, null, options);
                        if (options.outWidth == -1 || options.outHeight == -1) {
                            a aVar = new a(new IllegalArgumentException("Bounds for bitmap could not be retrieved from the Uri: [" + this.b + "]"));
                            sc.a.c(inputStreamOpenInputStream);
                            return aVar;
                        }
                        sc.a.c(inputStreamOpenInputStream);
                        if (!sc.a.b(bitmapDecodeStream, options)) {
                            z = true;
                        }
                    } catch (Throwable th2) {
                        sc.a.c(inputStreamOpenInputStream);
                        throw th2;
                    }
                } catch (IOException e2) {
                    Log.e("BitmapWorkerTask", "doInBackground: ImageDecoder.createSource: ", e2);
                    return new a(new IllegalArgumentException("Bitmap could not be decoded from the Uri: [" + this.b + "]", e2));
                } catch (OutOfMemoryError e3) {
                    Log.e("BitmapWorkerTask", "doInBackground: BitmapFactory.decodeFileDescriptor: ", e3);
                    options.inSampleSize *= 2;
                }
            }
            if (bitmapDecodeStream == null) {
                return new a(new IllegalArgumentException("Bitmap could not be decoded from the Uri: [" + this.b + "]"));
            }
            int iH = sc.a.h(context, this.b);
            int iF = sc.a.f(iH);
            int iG = sc.a.g(iH);
            pc.b bVar = new pc.b(iH, iF, iG);
            Matrix matrix = new Matrix();
            if (iF != 0) {
                matrix.preRotate(iF);
            }
            if (iG != 1) {
                matrix.postScale(iG, 1.0f);
            }
            return !matrix.isIdentity() ? new a(sc.a.l(bitmapDecodeStream, matrix), bVar) : new a(bitmapDecodeStream, bVar);
        } catch (IOException | NullPointerException e4) {
            return new a(e4);
        }
    }

    public final void b(@NonNull Uri uri, @Nullable Uri uri2) throws Throwable {
        Throwable th2;
        Closeable closeable;
        Response response;
        Log.d("BitmapWorkerTask", "downloadFile");
        if (uri2 == null) {
            throw new NullPointerException("Output Uri is null - cannot download image");
        }
        Context context = this.a.get();
        if (context == null) {
            throw new NullPointerException("Context is null");
        }
        OkHttpClient okHttpClientA = nc.a.b.a();
        BufferedSource bufferedSource = null;
        try {
            Response responseExecute = okHttpClientA.newCall(new Request.Builder().url(uri.toString()).build()).execute();
            try {
                BufferedSource bufferedSourceSource = responseExecute.body().source();
                try {
                    OutputStream outputStreamOpenOutputStream = context.getContentResolver().openOutputStream(uri2);
                    if (outputStreamOpenOutputStream == null) {
                        throw new NullPointerException("OutputStream for given output Uri is null");
                    }
                    Sink sink = Okio.sink(outputStreamOpenOutputStream);
                    bufferedSourceSource.readAll(sink);
                    sc.a.c(bufferedSourceSource);
                    sc.a.c(sink);
                    sc.a.c(responseExecute.body());
                    okHttpClientA.dispatcher().cancelAll();
                    this.b = this.c;
                } catch (Throwable th3) {
                    th2 = th3;
                    response = responseExecute;
                    closeable = null;
                    bufferedSource = bufferedSourceSource;
                    sc.a.c(bufferedSource);
                    sc.a.c(closeable);
                    if (response != null) {
                        sc.a.c(response.body());
                    }
                    okHttpClientA.dispatcher().cancelAll();
                    this.b = this.c;
                    throw th2;
                }
            } catch (Throwable th4) {
                th2 = th4;
                response = responseExecute;
                closeable = null;
            }
        } catch (Throwable th5) {
            th2 = th5;
            closeable = null;
            response = null;
        }
    }

    @Override // android.os.AsyncTask
    /* JADX INFO: renamed from: c, reason: from bridge method before code generation */
    public void onPostExecute(@NonNull a aVar) {
        Exception exc = aVar.c;
        if (exc == null) {
            this.f.a(aVar.a, aVar.b, this.b, this.c);
        } else {
            this.f.onFailure(exc);
        }
    }

    public final void d() throws IOException, NullPointerException {
        String scheme = this.b.getScheme();
        Log.d("BitmapWorkerTask", "Uri scheme: " + scheme);
        if ("http".equals(scheme) || "https".equals(scheme)) {
            try {
                b(this.b, this.c);
                return;
            } catch (IOException | NullPointerException e) {
                Log.e("BitmapWorkerTask", "Downloading failed", e);
                throw e;
            }
        }
        if ("file".equals(scheme) || "content".equals(scheme)) {
            return;
        }
        Log.e("BitmapWorkerTask", "Invalid Uri scheme " + scheme);
        throw new IllegalArgumentException("Invalid Uri scheme" + scheme);
    }

    /* JADX INFO: compiled from: BitmapLoadTask.java */
    public static class a {
        public Bitmap a;
        public pc.b b;
        public Exception c;

        public a(@NonNull Bitmap bitmap, @NonNull pc.b bVar) {
            this.a = bitmap;
            this.b = bVar;
        }

        public a(@NonNull Exception exc) {
            this.c = exc;
        }
    }

    public b(@NonNull Context context, @NonNull Uri uri, @Nullable Uri uri2, int i, int i2, oc.b bVar) {
        this.a = new WeakReference<>(context);
        this.b = uri;
        this.c = uri2;
        this.d = i;
        this.e = i2;
        this.f = bVar;
    }
}
