package e0;

import android.text.TextUtils;
import d0.m;

/* JADX INFO: compiled from: Md5FileNameGenerator.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public class f implements c {
    public final String b(String str) {
        int iLastIndexOf = str.lastIndexOf(46);
        return (iLastIndexOf == -1 || iLastIndexOf <= str.lastIndexOf(47) || (iLastIndexOf + 2) + 4 <= str.length()) ? "" : str.substring(iLastIndexOf + 1, str.length());
    }

    @Override // e0.c
    public String a(String str) {
        String strB = b(str);
        String strD = m.d(str);
        if (!TextUtils.isEmpty(strB)) {
            return strD + "." + strB;
        }
        return strD;
    }
}
