package androidx.core.text;

import android.text.TextUtils;
import wh.p;

/* JADX INFO: compiled from: CharSequence.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public final class CharSequenceKt {
    public static final boolean isDigitsOnly(CharSequence charSequence) {
        p.g(charSequence, "<this>");
        return TextUtils.isDigitsOnly(charSequence);
    }

    public static final int trimmedLength(CharSequence charSequence) {
        p.g(charSequence, "<this>");
        return TextUtils.getTrimmedLength(charSequence);
    }
}
