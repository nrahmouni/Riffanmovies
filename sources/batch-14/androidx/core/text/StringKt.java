package androidx.core.text;

import android.text.TextUtils;
import wh.p;

/* JADX INFO: compiled from: String.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public final class StringKt {
    public static final String htmlEncode(String str) {
        p.g(str, "<this>");
        String strHtmlEncode = TextUtils.htmlEncode(str);
        p.f(strHtmlEncode, "htmlEncode(this)");
        return strHtmlEncode;
    }
}
