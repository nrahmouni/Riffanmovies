package ma;

import android.content.Context;
import android.graphics.Bitmap;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: compiled from: ImageLoader.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public class b<D> extends a<Bitmap> {
    public Set<Object> d;

    public b(String str, Context context) {
        super(str, context);
        if (this.d == null) {
            this.d = new HashSet();
        }
    }
}
