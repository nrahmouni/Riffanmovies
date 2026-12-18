package sg.bigo.ads.common;

import android.graphics.Point;
import okhttp3.HttpUrl;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class i {
    public Point a;
    public Point b;

    public final String a() {
        if (this.a == null) {
            return HttpUrl.FRAGMENT_ENCODE_SET;
        }
        return this.a.x + "," + this.a.y;
    }

    public final String b() {
        if (this.b == null) {
            return HttpUrl.FRAGMENT_ENCODE_SET;
        }
        return this.b.x + "," + this.b.y;
    }
}
