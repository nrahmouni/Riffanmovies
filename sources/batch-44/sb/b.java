package sb;

import androidx.annotation.Nullable;
import com.tiktok.TikTokBusinessSdk;
import org.json.JSONObject;

/* JADX INFO: compiled from: TTUtil.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public class b {
    public static final a a = new a(b.class.getName(), TikTokBusinessSdk.a());

    public static JSONObject a(@Nullable Long l2) {
        if (l2 == null) {
            l2 = Long.valueOf(System.currentTimeMillis());
        }
        try {
            return new JSONObject().put("ts", l2);
        } catch (Exception unused) {
            return new JSONObject();
        }
    }
}
