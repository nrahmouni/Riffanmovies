package d5;

import android.net.Uri;
import androidx.annotation.Nullable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: ContentMetadataMutations.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public class e {
    public final Map<String, Object> a = new HashMap();
    public final List<String> b = new ArrayList();

    public static e e(e eVar, long j) {
        return eVar.c("exo_len", j);
    }

    public static e f(e eVar, @Nullable Uri uri) {
        return uri == null ? eVar.b("exo_redir") : eVar.d("exo_redir", uri.toString());
    }

    public final e a(String str, Object obj) {
        this.a.put((String) e5.a.e(str), e5.a.e(obj));
        this.b.remove(str);
        return this;
    }

    public e b(String str) {
        this.b.add(str);
        this.a.remove(str);
        return this;
    }

    public e c(String str, long j) {
        return a(str, Long.valueOf(j));
    }

    public e d(String str, String str2) {
        return a(str, str2);
    }
}
