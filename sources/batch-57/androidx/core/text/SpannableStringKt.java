package androidx.core.text;

import android.annotation.SuppressLint;
import android.text.Spannable;
import android.text.SpannableString;
import ci.g;
import wh.p;

/* JADX INFO: compiled from: SpannableString.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final class SpannableStringKt {
    public static final void set(Spannable spannable, int i, int i2, Object obj) {
        p.g(spannable, "<this>");
        p.g(obj, "span");
        spannable.setSpan(obj, i, i2, 17);
    }

    @SuppressLint({"SyntheticAccessor"})
    public static final void clearSpans(Spannable spannable) {
        p.g(spannable, "<this>");
        Object[] spans = spannable.getSpans(0, spannable.length(), Object.class);
        p.f(spans, "getSpans(start, end, T::class.java)");
        for (Object obj : spans) {
            spannable.removeSpan(obj);
        }
    }

    public static final void set(Spannable spannable, g gVar, Object obj) {
        p.g(spannable, "<this>");
        p.g(gVar, "range");
        p.g(obj, "span");
        spannable.setSpan(obj, gVar.m().intValue(), gVar.l().intValue(), 17);
    }

    public static final Spannable toSpannable(CharSequence charSequence) {
        p.g(charSequence, "<this>");
        SpannableString spannableStringValueOf = SpannableString.valueOf(charSequence);
        p.f(spannableStringValueOf, "valueOf(this)");
        return spannableStringValueOf;
    }
}
