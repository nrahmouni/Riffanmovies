package sg.bigo.ads.common.u.c;

import androidx.annotation.Nullable;
import sg.bigo.ads.common.utils.q;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public final class b {
    public long a;
    public long b = -1L;
    private long c;

    private b() {
    }

    @Nullable
    public static b a(String str) {
        b bVar = null;
        if (q.a(str)) {
            return null;
        }
        int iIndexOf = str.indexOf(" ");
        int iIndexOf2 = str.indexOf("-");
        int iIndexOf3 = str.indexOf("/");
        if (iIndexOf >= 0 && iIndexOf3 >= 0 && iIndexOf < iIndexOf3) {
            bVar = new b();
            try {
                if (iIndexOf2 > iIndexOf && iIndexOf2 < iIndexOf3) {
                    bVar.a = Long.parseLong(str.substring(iIndexOf + 1, iIndexOf2));
                    bVar.c = Long.parseLong(str.substring(iIndexOf2 + 1, iIndexOf3));
                }
                String strSubstring = str.substring(iIndexOf3 + 1);
                if (!"*".equals(strSubstring)) {
                    bVar.b = Long.parseLong(strSubstring);
                }
            } catch (Exception unused) {
            }
        }
        return bVar;
    }
}
