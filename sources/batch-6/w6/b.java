package w6;

import android.content.res.Resources;

/* JADX INFO: compiled from: EmojiUtil.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class b {
    public static int b() {
        return 20;
    }

    public static int a(float f) {
        return (int) ((f * Resources.getSystem().getDisplayMetrics().density) + 0.5f);
    }

    public static int c() {
        return (int) Math.ceil(((double) a.d()) / 20.0d);
    }
}
