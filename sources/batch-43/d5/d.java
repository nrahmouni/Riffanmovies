package d5;

import android.net.Uri;
import androidx.annotation.Nullable;

/* JADX INFO: compiled from: ContentMetadata.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public interface d {
    long get(String str, long j);

    @Nullable
    String get(String str, @Nullable String str2);

    @Nullable
    static Uri a(d dVar) {
        String str = dVar.get("exo_redir", (String) null);
        if (str == null) {
            return null;
        }
        return Uri.parse(str);
    }

    static long b(d dVar) {
        return dVar.get("exo_len", -1L);
    }
}
