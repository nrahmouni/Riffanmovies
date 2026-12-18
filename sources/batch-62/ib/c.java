package ib;

import android.graphics.Paint;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.Collections;

/* JADX INFO: compiled from: TextViewUtils.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public class c {
    public static c a;

    public static c a() {
        if (a == null) {
            synchronized (c.class) {
                if (a == null) {
                    a = new c();
                }
            }
        }
        return a;
    }

    public float b(TextView textView, int i2, int i4, int i5, int i7) {
        if (textView == null) {
            return 0.0f;
        }
        Paint.FontMetrics fontMetrics = textView.getPaint().getFontMetrics();
        float fAbs = Math.abs(fontMetrics.bottom - fontMetrics.top) * textView.getLineCount();
        float height = (((textView.getHeight() - i2) - i4) - i5) - i7;
        return fAbs > height ? height : fAbs;
    }

    public float c(TextView textView, int i2, int i4, int i5, int i7) {
        float fMeasureText;
        if (textView == null) {
            return 0.0f;
        }
        String string = textView.getText().toString();
        if (string.contains("\n")) {
            String[] strArrSplit = string.split("\n");
            ArrayList arrayList = new ArrayList(strArrSplit.length);
            for (String str : strArrSplit) {
                arrayList.add(Float.valueOf(textView.getPaint().measureText(str)));
            }
            fMeasureText = ((Float) Collections.max(arrayList)).floatValue();
        } else {
            fMeasureText = textView.getPaint().measureText(string);
        }
        float width = (((textView.getWidth() - i2) - i4) - i5) - i7;
        return fMeasureText > width ? width : fMeasureText;
    }
}
