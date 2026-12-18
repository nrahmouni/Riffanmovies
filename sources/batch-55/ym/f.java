package ym;

import java.util.LinkedHashMap;
import xyz.doikki.videoplayer.player.VideoView;

/* JADX INFO: compiled from: VideoViewManager.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public class f {
    public static f c;
    public static e d;
    public final LinkedHashMap<String, VideoView> a = new LinkedHashMap<>();
    public boolean b = a().a;

    public static e a() {
        d(null);
        return d;
    }

    public static f b() {
        if (c == null) {
            synchronized (f.class) {
                if (c == null) {
                    c = new f();
                }
            }
        }
        return c;
    }

    public static void d(e eVar) {
        if (d == null) {
            synchronized (e.class) {
                if (d == null) {
                    if (eVar == null) {
                        eVar = e.a().j();
                    }
                    d = eVar;
                }
            }
        }
    }

    public boolean c() {
        return this.b;
    }

    public void e(boolean z2) {
        this.b = z2;
    }
}
