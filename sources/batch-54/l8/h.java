package l8;

import android.content.Context;
import android.os.Environment;
import java.util.HashMap;

/* JADX INFO: compiled from: FileDirMap.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final class h {
    public static final HashMap<Integer, String> a = new HashMap<>();

    public static void a() {
        a.clear();
    }

    public static String b(Context context, int i) {
        HashMap<Integer, String> map = a;
        String str = map.get(Integer.valueOf(i));
        if (str != null) {
            return str;
        }
        c(context);
        return map.get(Integer.valueOf(i));
    }

    public static void c(Context context) {
        HashMap<Integer, String> map = a;
        if (map.get(1) == null) {
            map.put(1, context.getExternalFilesDir(Environment.DIRECTORY_PICTURES).getPath());
        }
        if (map.get(2) == null) {
            map.put(2, context.getExternalFilesDir(Environment.DIRECTORY_MOVIES).getPath());
        }
        if (map.get(3) == null) {
            map.put(3, context.getExternalFilesDir(Environment.DIRECTORY_MUSIC).getPath());
        }
    }
}
