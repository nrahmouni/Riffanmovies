package s2;

import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.os.AsyncTask;
import androidx.annotation.VisibleForTesting;
import java.net.URL;
import java.util.HashMap;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* JADX INFO: compiled from: ImageDownloaderAsyncTask.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public class b extends AsyncTask<Object, Void, HashMap<String, Drawable>> {
    public final InterfaceC0020b b;

    @VisibleForTesting
    public final l c = new l();
    public final long a = 10L;

    /* JADX INFO: compiled from: ImageDownloaderAsyncTask.java */
    public class a implements Callable<Drawable> {
        public final /* synthetic */ URL a;

        public a(URL url) {
            this.a = url;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // java.util.concurrent.Callable
        public Drawable call() throws Exception {
            Bitmap bitmapDecodeStream = BitmapFactory.decodeStream(this.a.openStream());
            bitmapDecodeStream.setDensity(160);
            return new BitmapDrawable(Resources.getSystem(), bitmapDecodeStream);
        }
    }

    /* JADX INFO: renamed from: s2.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: ImageDownloaderAsyncTask.java */
    public interface InterfaceC0020b {
        void a(HashMap<String, Drawable> map);

        void b();
    }

    @Override // android.os.AsyncTask
    /* JADX INFO: renamed from: a, reason: from bridge method before code generation */
    public HashMap<String, Drawable> doInBackground(Object... objArr) {
        Drawable drawableB;
        HashMap map = (HashMap) objArr[0];
        ExecutorService executorServiceNewCachedThreadPool = Executors.newCachedThreadPool();
        try {
            if (this.c.b(String.valueOf(map.get("icon_key"))) != null) {
                drawableB = this.c.b(String.valueOf(map.get("icon_key")));
            } else {
                Drawable drawable = b((URL) map.get("icon_key"), executorServiceNewCachedThreadPool).get(this.a, TimeUnit.SECONDS);
                this.c.d(String.valueOf(map.get("icon_key")), drawable);
                drawableB = drawable;
            }
            HashMap<String, Drawable> map2 = new HashMap<>();
            map2.put("icon_key", drawableB);
            return map2;
        } catch (InterruptedException | ExecutionException | TimeoutException e) {
            e.printStackTrace();
            return null;
        }
    }

    public final Future<Drawable> b(URL url, ExecutorService executorService) {
        return executorService.submit(new a(url));
    }

    public b(InterfaceC0020b interfaceC0020b) {
        this.b = interfaceC0020b;
    }

    @Override // android.os.AsyncTask
    /* JADX INFO: renamed from: c, reason: from bridge method before code generation */
    public void onPostExecute(HashMap<String, Drawable> map) {
        super.onPostExecute(map);
        if (map != null) {
            this.b.a(map);
        } else {
            this.b.b();
        }
    }
}
