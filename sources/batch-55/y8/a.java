package y8;

import com.mgs.carparking.download.DownloadEntity;
import java.util.ArrayDeque;
import java.util.Deque;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: DownloadHistoryCache.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public class a {
    public static volatile a e;
    public Deque<DownloadEntity> a = new ArrayDeque();
    public Map<String, List<DownloadEntity>> b = new HashMap();
    public String c = "^(.+)(\\(\\d+\\))$";
    public Pattern d = Pattern.compile("^(.+)(\\(\\d+\\))$");

    public static a a() {
        if (e == null) {
            synchronized (a.class) {
                if (e == null) {
                    e = new a();
                }
            }
        }
        return e;
    }
}
