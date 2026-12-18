package s2;

import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.util.Log;
import androidx.annotation.VisibleForTesting;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: compiled from: InMobiMemoryCache.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public class l {
    public final Map<String, Drawable> a = Collections.synchronizedMap(new LinkedHashMap(10, 1.5f, true));

    @VisibleForTesting
    public long b = 0L;
    public long c = 1000000L;

    public Drawable b(String str) {
        try {
            if (this.a.containsKey(str)) {
                return this.a.get(str);
            }
            return null;
        } catch (NullPointerException e) {
            e.printStackTrace();
            return null;
        }
    }

    public final void a() {
        Log.i("MemoryCache", "cache size=" + this.b + " length=" + this.a.size());
        if (this.b > this.c) {
            Iterator<Map.Entry<String, Drawable>> it = this.a.entrySet().iterator();
            while (it.hasNext()) {
                this.b -= c(((BitmapDrawable) it.next().getValue()).getBitmap());
                it.remove();
                if (this.b <= this.c) {
                    break;
                }
            }
            Log.i("MemoryCache", "Clean cache. New size " + this.a.size());
        }
    }

    public final long c(Bitmap bitmap) {
        if (bitmap == null) {
            return 0L;
        }
        return bitmap.getRowBytes() * bitmap.getHeight();
    }

    public void d(String str, Drawable drawable) {
        try {
            if (this.a.containsKey(str)) {
                this.b -= c(((BitmapDrawable) this.a.get(str)).getBitmap());
            }
            this.a.put(str, drawable);
            this.b += c(((BitmapDrawable) drawable).getBitmap());
            a();
            Log.d("MemoryCache", "Drawable used from cache");
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    public final void e(long j2) {
        this.c = j2;
        Log.i("MemoryCache", "MemoryCache will use up to " + ((this.c / 1024.0d) / 1024.0d) + "MB");
    }

    public l() {
        e(Runtime.getRuntime().maxMemory() / 4);
    }
}
