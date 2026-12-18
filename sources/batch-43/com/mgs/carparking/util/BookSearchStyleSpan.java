package com.mgs.carparking.util;

import android.text.TextPaint;
import android.text.style.StyleSpan;
import androidx.core.content.ContextCompat;
import com.esmoviecine.movie_es.R;
import me.goldze.mvvmhabit.base.BaseApplication;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public class BookSearchStyleSpan extends StyleSpan {
    @Override // android.text.style.StyleSpan, android.text.style.CharacterStyle
    public void updateDrawState(TextPaint textPaint) {
        textPaint.setFakeBoldText(true);
        textPaint.setColor(ContextCompat.getColor(BaseApplication.getInstance(), R.color.color_commen));
        super.updateDrawState(textPaint);
    }

    @Override // android.text.style.StyleSpan, android.text.style.MetricAffectingSpan
    public void updateMeasureState(TextPaint textPaint) {
        textPaint.setFakeBoldText(true);
        super.updateMeasureState(textPaint);
    }

    public BookSearchStyleSpan(int i) {
        super(i);
    }
}
