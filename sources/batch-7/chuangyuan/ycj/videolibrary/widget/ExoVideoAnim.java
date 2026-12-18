package chuangyuan.ycj.videolibrary.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.View;
import androidx.annotation.ColorRes;
import androidx.annotation.NonNull;
import chuangyuan.ycj.videolibrary.R;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public class ExoVideoAnim extends View {
    public List<b> a;
    public int[] b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Paint f14c;
    public RectF d;
    public int e;
    public int f;
    public int g;

    public class b {
        public int a;
        public int b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f15c;
        public int d;

        public b() {
        }
    }

    private int getDefaultHeight() {
        return this.e * 2;
    }

    private int getDefaultWidth() {
        return (this.e * 2 * this.a.size()) + ((this.a.size() - 1) * this.f);
    }

    public final void a() {
        this.a = new ArrayList();
        int i = this.e * 2;
        b bVar = new b();
        bVar.a = i;
        bVar.b = i;
        bVar.f15c = bVar.b;
        bVar.d = -1;
        this.a.add(bVar);
        b bVar2 = new b();
        bVar2.a = i;
        double d = i;
        bVar2.b = (int) (0.75d * d);
        bVar2.f15c = bVar2.b;
        bVar2.d = 1;
        this.a.add(bVar2);
        b bVar3 = new b();
        bVar3.a = i;
        bVar3.b = (int) (d * 0.5d);
        bVar3.f15c = bVar3.b;
        bVar3.d = 1;
        this.a.add(bVar3);
    }

    public final void b(Canvas canvas) {
        this.f14c.setColor(this.b[0]);
        b bVar = this.a.get(0);
        bVar.f15c += bVar.d * this.g;
        if (bVar.f15c >= bVar.a) {
            bVar.d = -1;
            bVar.f15c = bVar.a;
        }
        if (bVar.f15c <= 0) {
            bVar.d = 1;
            bVar.f15c = 0;
        }
        int width = ((getWidth() / 2) - ((((this.e * 2) * this.a.size()) + ((this.a.size() - 1) * this.f)) / 2)) + this.e;
        int height = getHeight() / 2;
        this.d.left = width - (bVar.f15c / 2);
        this.d.top = height - (bVar.f15c / 2);
        RectF rectF = this.d;
        rectF.right = rectF.left + bVar.f15c;
        RectF rectF2 = this.d;
        rectF2.bottom = rectF2.top + bVar.f15c;
        canvas.drawArc(this.d, 0.0f, 360.0f, false, this.f14c);
    }

    public final void c(Canvas canvas) {
        this.f14c.setColor(this.b[1]);
        b bVar = this.a.get(1);
        b bVar2 = this.a.get(0);
        if (bVar2.f15c == bVar2.b) {
            bVar.f15c = bVar.b;
        } else {
            bVar.f15c += bVar.d * this.g;
            if (bVar.f15c >= bVar.a) {
                bVar.d = -1;
                bVar.f15c = bVar.a;
            }
            if (bVar.f15c <= 0) {
                bVar.d = 1;
                bVar.f15c = 0;
            }
        }
        int width = ((getWidth() / 2) - ((((this.e * 2) * this.a.size()) + ((this.a.size() - 1) * this.f)) / 2)) + ((bVar.a + this.f) * 1) + this.e;
        int height = getHeight() / 2;
        this.d.left = width - (bVar.f15c / 2);
        this.d.top = height - (bVar.f15c / 2);
        RectF rectF = this.d;
        rectF.right = rectF.left + bVar.f15c;
        RectF rectF2 = this.d;
        rectF2.bottom = rectF2.top + bVar.f15c;
        canvas.drawArc(this.d, 0.0f, 360.0f, false, this.f14c);
    }

    public final void d(Canvas canvas) {
        this.f14c.setColor(this.b[2]);
        b bVar = this.a.get(2);
        b bVar2 = this.a.get(0);
        if (bVar2.f15c == bVar2.b) {
            bVar.f15c = bVar.b;
        } else {
            bVar.f15c += bVar.d * this.g;
            if (bVar.f15c >= bVar.a) {
                bVar.d = -1;
                bVar.f15c = bVar.a;
            }
            if (bVar.f15c <= 0) {
                bVar.d = 1;
                bVar.f15c = 0;
            }
        }
        int width = ((getWidth() / 2) - ((((this.e * 2) * this.a.size()) + ((this.a.size() - 1) * this.f)) / 2)) + ((bVar.a + this.f) * 2) + this.e;
        int height = getHeight() / 2;
        this.d.left = width - (bVar.f15c / 2);
        this.d.top = height - (bVar.f15c / 2);
        RectF rectF = this.d;
        rectF.right = rectF.left + bVar.f15c;
        RectF rectF2 = this.d;
        rectF2.bottom = rectF2.top + bVar.f15c;
        canvas.drawArc(this.d, 0.0f, 360.0f, false, this.f14c);
    }

    public void setColors(@ColorRes int[] iArr) {
        if (iArr == null || iArr.length == 0) {
            return;
        }
        for (int i = 0; i < iArr.length; i++) {
            int[] iArr2 = this.b;
            if (i >= iArr2.length) {
                return;
            }
            iArr2[i] = iArr[i];
        }
    }

    public ExoVideoAnim(@NonNull Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.b = new int[]{-14848, -15415176, -16590337};
        this.f14c = new Paint();
        this.d = new RectF();
        this.g = 2;
        s.b bVar = new s.b(getContext());
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.exoVideoAnim);
        this.e = (int) typedArrayObtainStyledAttributes.getDimension(R.styleable.exoVideoAnim_circleRadius, bVar.a());
        this.f = (int) typedArrayObtainStyledAttributes.getDimension(R.styleable.exoVideoAnim_circleSpacing, bVar.b());
        int i = (int) ((((double) this.e) * 2.0d) / ((double) ((int) (((((double) (typedArrayObtainStyledAttributes.getInt(R.styleable.exoVideoAnim_cycle, 2000) / 2)) * 1.0d) / 1000.0d) * 83.0d))));
        this.g = i;
        this.g = i <= 0 ? 1 : i;
        a();
    }

    public final int e(int i) {
        int mode = View.MeasureSpec.getMode(i);
        int size = View.MeasureSpec.getSize(i);
        if (mode != 1073741824) {
            int defaultHeight = getDefaultHeight();
            if (mode == Integer.MIN_VALUE) {
                return Math.min(defaultHeight, size);
            }
            return defaultHeight;
        }
        return size;
    }

    public final int f(int i) {
        int mode = View.MeasureSpec.getMode(i);
        int size = View.MeasureSpec.getSize(i);
        if (mode != 1073741824) {
            int defaultWidth = getDefaultWidth();
            if (mode == Integer.MIN_VALUE) {
                return Math.min(defaultWidth, size);
            }
            return defaultWidth;
        }
        return size;
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        this.f14c.setAntiAlias(true);
        this.f14c.setStyle(Paint.Style.FILL);
        b(canvas);
        c(canvas);
        d(canvas);
        invalidate();
    }

    @Override // android.view.View
    public void onMeasure(int i, int i2) {
        setMeasuredDimension(f(i), e(i2));
    }
}
