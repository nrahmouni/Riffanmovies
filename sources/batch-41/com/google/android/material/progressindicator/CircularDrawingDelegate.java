package com.google.android.material.progressindicator;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import androidx.annotation.ColorInt;
import androidx.annotation.FloatRange;
import androidx.annotation.NonNull;
import com.google.android.material.color.MaterialColors;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
final class CircularDrawingDelegate extends DrawingDelegate<CircularProgressIndicatorSpec> {
    private float adjustedRadius;
    private int arcDirectionFactor;
    private float displayedCornerRadius;
    private float displayedTrackThickness;

    private void drawRoundedEnd(Canvas canvas, Paint paint, float f, float f2, float f3, boolean z, RectF rectF) {
        float f4 = z ? -1.0f : 1.0f;
        canvas.save();
        canvas.rotate(f3);
        float f5 = f / 2.0f;
        float f6 = f4 * f2;
        canvas.drawRect((this.adjustedRadius - f5) + f2, Math.min(0.0f, this.arcDirectionFactor * f6), (this.adjustedRadius + f5) - f2, Math.max(0.0f, f6 * this.arcDirectionFactor), paint);
        canvas.translate((this.adjustedRadius - f5) + f2, 0.0f);
        canvas.drawArc(rectF, 180.0f, (-f4) * 90.0f * this.arcDirectionFactor, true, paint);
        canvas.translate(f - (f2 * 2.0f), 0.0f);
        canvas.drawArc(rectF, 0.0f, f4 * 90.0f * this.arcDirectionFactor, true, paint);
        canvas.restore();
    }

    public void fillIndicator(@NonNull Canvas canvas, @NonNull Paint paint, @FloatRange(from = 0.0d, to = 1.0d) float f, @FloatRange(from = 0.0d, to = 1.0d) float f2, @ColorInt int i) {
        if (f == f2) {
            return;
        }
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeCap(Paint.Cap.BUTT);
        paint.setAntiAlias(true);
        paint.setColor(i);
        paint.setStrokeWidth(this.displayedTrackThickness);
        int i2 = this.arcDirectionFactor;
        float f3 = f * 360.0f * i2;
        float f4 = (f2 >= f ? f2 - f : (f2 + 1.0f) - f) * 360.0f * i2;
        float f5 = this.adjustedRadius;
        canvas.drawArc(new RectF(-f5, -f5, f5, f5), f3, f4, false, paint);
        if (this.displayedCornerRadius <= 0.0f || Math.abs(f4) >= 360.0f) {
            return;
        }
        paint.setStyle(Paint.Style.FILL);
        float f6 = this.displayedCornerRadius;
        RectF rectF = new RectF(-f6, -f6, f6, f6);
        drawRoundedEnd(canvas, paint, this.displayedTrackThickness, this.displayedCornerRadius, f3, true, rectF);
        drawRoundedEnd(canvas, paint, this.displayedTrackThickness, this.displayedCornerRadius, f3 + f4, false, rectF);
    }

    private int getSize() {
        BaseProgressIndicatorSpec baseProgressIndicatorSpec = ((DrawingDelegate) this).spec;
        return ((CircularProgressIndicatorSpec) baseProgressIndicatorSpec).indicatorSize + (((CircularProgressIndicatorSpec) baseProgressIndicatorSpec).indicatorInset * 2);
    }

    public void adjustCanvas(@NonNull Canvas canvas, @FloatRange(from = 0.0d, to = 1.0d) float f) {
        BaseProgressIndicatorSpec baseProgressIndicatorSpec = ((DrawingDelegate) this).spec;
        float f2 = (((CircularProgressIndicatorSpec) baseProgressIndicatorSpec).indicatorSize / 2.0f) + ((CircularProgressIndicatorSpec) baseProgressIndicatorSpec).indicatorInset;
        canvas.translate(f2, f2);
        canvas.rotate(-90.0f);
        float f3 = -f2;
        canvas.clipRect(f3, f3, f2, f2);
        BaseProgressIndicatorSpec baseProgressIndicatorSpec2 = ((DrawingDelegate) this).spec;
        this.arcDirectionFactor = ((CircularProgressIndicatorSpec) baseProgressIndicatorSpec2).indicatorDirection == 0 ? 1 : -1;
        this.displayedTrackThickness = ((BaseProgressIndicatorSpec) ((CircularProgressIndicatorSpec) baseProgressIndicatorSpec2)).trackThickness * f;
        this.displayedCornerRadius = ((BaseProgressIndicatorSpec) ((CircularProgressIndicatorSpec) baseProgressIndicatorSpec2)).trackCornerRadius * f;
        this.adjustedRadius = (((CircularProgressIndicatorSpec) baseProgressIndicatorSpec2).indicatorSize - ((BaseProgressIndicatorSpec) ((CircularProgressIndicatorSpec) baseProgressIndicatorSpec2)).trackThickness) / 2.0f;
        if ((((DrawingDelegate) this).drawable.isShowing() && ((BaseProgressIndicatorSpec) ((CircularProgressIndicatorSpec) ((DrawingDelegate) this).spec)).showAnimationBehavior == 2) || (((DrawingDelegate) this).drawable.isHiding() && ((BaseProgressIndicatorSpec) ((CircularProgressIndicatorSpec) ((DrawingDelegate) this).spec)).hideAnimationBehavior == 1)) {
            this.adjustedRadius += ((1.0f - f) * ((BaseProgressIndicatorSpec) ((CircularProgressIndicatorSpec) ((DrawingDelegate) this).spec)).trackThickness) / 2.0f;
        } else if ((((DrawingDelegate) this).drawable.isShowing() && ((BaseProgressIndicatorSpec) ((CircularProgressIndicatorSpec) ((DrawingDelegate) this).spec)).showAnimationBehavior == 1) || (((DrawingDelegate) this).drawable.isHiding() && ((BaseProgressIndicatorSpec) ((CircularProgressIndicatorSpec) ((DrawingDelegate) this).spec)).hideAnimationBehavior == 2)) {
            this.adjustedRadius -= ((1.0f - f) * ((BaseProgressIndicatorSpec) ((CircularProgressIndicatorSpec) ((DrawingDelegate) this).spec)).trackThickness) / 2.0f;
        }
    }

    public void fillTrack(@NonNull Canvas canvas, @NonNull Paint paint) {
        int iCompositeARGBWithAlpha = MaterialColors.compositeARGBWithAlpha(((BaseProgressIndicatorSpec) ((CircularProgressIndicatorSpec) ((DrawingDelegate) this).spec)).trackColor, ((DrawingDelegate) this).drawable.getAlpha());
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeCap(Paint.Cap.BUTT);
        paint.setAntiAlias(true);
        paint.setColor(iCompositeARGBWithAlpha);
        paint.setStrokeWidth(this.displayedTrackThickness);
        float f = this.adjustedRadius;
        canvas.drawArc(new RectF(-f, -f, f, f), 0.0f, 360.0f, false, paint);
    }

    public CircularDrawingDelegate(@NonNull CircularProgressIndicatorSpec circularProgressIndicatorSpec) {
        super(circularProgressIndicatorSpec);
        this.arcDirectionFactor = 1;
    }

    public int getPreferredHeight() {
        return getSize();
    }

    public int getPreferredWidth() {
        return getSize();
    }
}
