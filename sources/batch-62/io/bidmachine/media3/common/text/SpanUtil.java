package io.bidmachine.media3.common.text;

import android.text.Spannable;
import android.text.style.RelativeSizeSpan;
import io.bidmachine.media3.common.util.UnstableApi;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
@UnstableApi
public final class SpanUtil {
    private SpanUtil() {
    }

    public static void addInheritedRelativeSizeSpan(Spannable spannable, float f, int i2, int i4, int i5) {
        for (RelativeSizeSpan relativeSizeSpan : (RelativeSizeSpan[]) spannable.getSpans(i2, i4, RelativeSizeSpan.class)) {
            if (spannable.getSpanStart(relativeSizeSpan) <= i2 && spannable.getSpanEnd(relativeSizeSpan) >= i4) {
                f *= relativeSizeSpan.getSizeChange();
            }
            removeIfStartEndAndFlagsMatch(spannable, relativeSizeSpan, i2, i4, i5);
        }
        spannable.setSpan(new RelativeSizeSpan(f), i2, i4, i5);
    }

    public static void addOrReplaceSpan(Spannable spannable, Object obj, int i2, int i4, int i5) {
        for (Object obj2 : spannable.getSpans(i2, i4, obj.getClass())) {
            removeIfStartEndAndFlagsMatch(spannable, obj2, i2, i4, i5);
        }
        spannable.setSpan(obj, i2, i4, i5);
    }

    private static void removeIfStartEndAndFlagsMatch(Spannable spannable, Object obj, int i2, int i4, int i5) {
        if (spannable.getSpanStart(obj) == i2 && spannable.getSpanEnd(obj) == i4 && spannable.getSpanFlags(obj) == i5) {
            spannable.removeSpan(obj);
        }
    }
}
