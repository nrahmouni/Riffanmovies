package sg.bigo.ads.common;

import android.content.Context;
import android.text.TextUtils;
import androidx.annotation.Nullable;
import java.io.File;
import okhttp3.HttpUrl;
import sg.bigo.ads.common.utils.q;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class o {
    public static String a = "";

    public static String a(Context context) {
        String str;
        if (sg.bigo.ads.common.n.d.b() && !q.a(a)) {
            return a;
        }
        if (q.a(a)) {
            if (context == null) {
                str = HttpUrl.FRAGMENT_ENCODE_SET;
            } else {
                str = context.getFilesDir() + File.separator + "sg_bigo_ad";
            }
            a = str;
        }
        File file = new File(a);
        if (!file.exists()) {
            file.mkdirs();
        }
        return a;
    }

    public static boolean a(Context context, String str) {
        return str != null && str.equals(b(context));
    }

    public static String b(Context context) {
        return i(context) + File.separator + "files";
    }

    @Nullable
    public static String b(Context context, String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        return "file://" + d(context) + File.separator + str;
    }

    public static String c(Context context) {
        return i(context) + File.separator + "vpaid";
    }

    public static String d(Context context) {
        return i(context) + File.separator + "thumb";
    }

    public static String e(Context context) {
        return a(context) + File.separator + "image";
    }

    public static String f(Context context) {
        return a(context) + File.separator + "icon";
    }

    public static String g(Context context) {
        return a(context) + File.separator + "omsdk";
    }

    public static String h(Context context) {
        return a(context) + File.separator + "bannerjs";
    }

    private static String i(Context context) {
        return a(context) + File.separator + "video";
    }
}
