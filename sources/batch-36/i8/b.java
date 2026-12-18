package i8;

import l8.l;
import x7.e;

/* JADX INFO: compiled from: PermissionConfig.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public class b {
    public static String[] a = new String[0];
    public static final String[] b = {"android.permission.CAMERA"};

    public static String[] a(int i) {
        if (l.g()) {
            if (i == e.c()) {
                return new String[]{"android.permission.READ_MEDIA_IMAGES"};
            }
            if (i == e.d()) {
                return new String[]{"android.permission.READ_MEDIA_VIDEO"};
            }
            if (i == e.b()) {
                return new String[]{"android.permission.READ_MEDIA_AUDIO"};
            }
            return new String[]{"android.permission.READ_MEDIA_IMAGES", "android.permission.READ_MEDIA_VIDEO"};
        }
        return new String[]{"android.permission.READ_EXTERNAL_STORAGE", "android.permission.WRITE_EXTERNAL_STORAGE"};
    }

    public static String[] b(int i) {
        if (l.g()) {
            if (i == e.c()) {
                return new String[]{"android.permission.READ_MEDIA_IMAGES"};
            }
            if (i == e.d()) {
                return new String[]{"android.permission.READ_MEDIA_VIDEO"};
            }
            if (i == e.b()) {
                return new String[]{"android.permission.READ_MEDIA_AUDIO"};
            }
            return new String[]{"android.permission.READ_MEDIA_IMAGES", "android.permission.READ_MEDIA_VIDEO"};
        }
        return new String[]{"android.permission.WRITE_EXTERNAL_STORAGE"};
    }
}
