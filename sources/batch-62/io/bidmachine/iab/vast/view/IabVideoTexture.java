package io.bidmachine.iab.vast.view;

import android.content.Context;
import android.util.Log;
import android.view.MotionEvent;
import android.view.TextureView;
import android.view.View;
import androidx.annotation.NonNull;
import com.safedk.android.analytics.brandsafety.DetectTouchUtils;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public class IabVideoTexture extends TextureView {
    private int a;
    private int b;

    public IabVideoTexture(@NonNull Context context) {
        super(context);
    }

    @Override // android.view.View
    public boolean dispatchTouchEvent(MotionEvent me) {
        DetectTouchUtils.viewOnTouch("io.bidmachine", this, me);
        return super.dispatchTouchEvent(me);
    }

    @Override // android.view.View
    public void onMeasure(int i2, int i4) {
        int i5;
        int defaultSize = View.getDefaultSize(this.a, i2);
        int defaultSize2 = View.getDefaultSize(this.b, i4);
        if (this.a > 0 && this.b > 0) {
            int mode = View.MeasureSpec.getMode(i2);
            int size = View.MeasureSpec.getSize(i2);
            int mode2 = View.MeasureSpec.getMode(i4);
            int size2 = View.MeasureSpec.getSize(i4);
            if (mode == 1073741824 && mode2 == 1073741824) {
                int i7 = this.a;
                int i8 = i7 * size2;
                int i9 = this.b;
                int i10 = size * i9;
                if (i8 < i10) {
                    defaultSize = i8 / i9;
                } else {
                    if (i8 > i10) {
                        defaultSize2 = i10 / i7;
                        defaultSize = size;
                    }
                    defaultSize = size;
                }
                defaultSize2 = size2;
            } else if (mode == 1073741824) {
                int i11 = (this.b * size) / this.a;
                if (mode2 != Integer.MIN_VALUE || i11 <= size2) {
                    defaultSize2 = i11;
                    defaultSize = size;
                }
                defaultSize = size;
                defaultSize2 = size2;
            } else {
                if (mode2 == 1073741824) {
                    i5 = (this.a * size2) / this.b;
                    if (mode == Integer.MIN_VALUE && i5 > size) {
                        defaultSize = size;
                    }
                    defaultSize2 = size2;
                } else {
                    int i12 = this.a;
                    int i13 = this.b;
                    if (mode2 != Integer.MIN_VALUE || i13 <= size2) {
                        i5 = i12;
                        size2 = i13;
                    } else {
                        i5 = (size2 * i12) / i13;
                    }
                    if (mode == Integer.MIN_VALUE && i5 > size) {
                        defaultSize2 = (i13 * size) / i12;
                        defaultSize = size;
                    }
                }
                defaultSize = i5;
                defaultSize2 = size2;
            }
        }
        Log.e("Size", defaultSize + "/" + defaultSize2);
        setMeasuredDimension(defaultSize, defaultSize2);
    }

    public void setVideoSize(int i2, int i4) {
        this.a = i2;
        this.b = i4;
        requestLayout();
    }
}
