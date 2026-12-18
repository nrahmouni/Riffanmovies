package com.bytedance.sdk.openadsdk.core.widget;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.view.MotionEvent;
import android.view.View;
import com.bytedance.sdk.component.utils.pP;
import com.bytedance.sdk.openadsdk.utils.BS;
import com.safedk.android.analytics.brandsafety.DetectTouchUtils;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public class ea extends View {
    private Drawable Cc;
    private int EO;
    private final Path IlO;
    private final boolean MY;
    private Drawable tV;
    private float vCE;

    public ea(Context context) {
        this(context, false);
    }

    private void IlO() {
        Context context = getContext();
        this.tV = pP.EO(context, this.MY ? "tt_star_thick_dark" : "tt_star_thick");
        this.Cc = pP.EO(context, "tt_star");
    }

    @Override // android.view.View
    public boolean dispatchTouchEvent(MotionEvent me) {
        DetectTouchUtils.viewOnTouch("com.bytedance.sdk", this, me);
        return super.dispatchTouchEvent(me);
    }

    public ea(Context context, boolean z) {
        super(context);
        this.IlO = new Path();
        this.MY = z;
        IlO();
    }

    @Override // android.view.View
    public void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(this.EO * 5, 1073741824), View.MeasureSpec.makeMeasureSpec(this.EO, 1073741824));
    }

    private void MY() {
        int width = getWidth();
        int height = getHeight();
        if (this.vCE > 0.0f && width > 0 && height > 0) {
            this.IlO.reset();
            this.IlO.addRect(new RectF(0.0f, 0.0f, width * this.vCE, height), Path.Direction.CCW);
        }
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (this.EO <= 0) {
            return;
        }
        int iSave = canvas.save();
        for (int i = 0; i < 5; i++) {
            this.tV.draw(canvas);
            canvas.translate(this.EO, 0.0f);
        }
        canvas.restoreToCount(iSave);
        canvas.clipPath(this.IlO);
        for (int i2 = 0; i2 < 5; i2++) {
            this.Cc.draw(canvas);
            canvas.translate(this.EO, 0.0f);
        }
    }

    @Override // android.view.View
    public void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        MY();
    }

    public void IlO(double d, int i) {
        int iIlO = (int) BS.IlO(getContext(), i, false);
        this.EO = iIlO;
        this.tV.setBounds(0, 0, iIlO, iIlO);
        Drawable drawable = this.Cc;
        int i2 = this.EO;
        drawable.setBounds(0, 0, i2, i2);
        this.vCE = ((float) d) / 5.0f;
        MY();
        requestLayout();
    }
}
