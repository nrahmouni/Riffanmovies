package w6;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.text.style.DynamicDrawableSpan;
import java.lang.ref.WeakReference;

/* JADX INFO: compiled from: EmojiconSpan.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class d extends DynamicDrawableSpan {
    public final Context a;
    public final int b;
    public final int c;
    public final int d;
    public int e;
    public int f;
    public int g;
    public Drawable h;
    public WeakReference<Drawable> i;

    public final Drawable a() {
        WeakReference<Drawable> weakReference = this.i;
        if (weakReference == null || weakReference.get() == null) {
            this.i = new WeakReference<>(getDrawable());
        }
        return this.i.get();
    }

    @Override // android.text.style.DynamicDrawableSpan
    public Drawable getDrawable() {
        if (this.h == null) {
            try {
                Drawable drawable = this.a.getResources().getDrawable(this.b);
                this.h = drawable;
                int i = this.c;
                this.e = i;
                int intrinsicWidth = (i * drawable.getIntrinsicWidth()) / this.h.getIntrinsicHeight();
                this.f = intrinsicWidth;
                int i2 = this.d;
                int i3 = this.e;
                int i4 = (i2 - i3) / 2;
                this.g = i4;
                this.h.setBounds(0, i4, intrinsicWidth, i3 + i4);
            } catch (Exception unused) {
            }
        }
        return this.h;
    }

    public d(Context context, int i, int i2, int i3, int i4) {
        super(i3);
        this.a = context;
        this.b = i;
        this.c = i2;
        this.e = i2;
        this.f = i2;
        this.d = i4;
    }

    @Override // android.text.style.DynamicDrawableSpan, android.text.style.ReplacementSpan
    public void draw(Canvas canvas, CharSequence charSequence, int i, int i2, float f, int i3, int i4, int i5, Paint paint) {
        Drawable drawableA = a();
        canvas.save();
        int i6 = i5 - drawableA.getBounds().bottom;
        if (((DynamicDrawableSpan) this).mVerticalAlignment == 1) {
            i6 = ((i3 + ((i5 - i3) / 2)) - ((drawableA.getBounds().bottom - drawableA.getBounds().top) / 2)) - this.g;
        }
        canvas.translate(f, i6);
        drawableA.draw(canvas);
        canvas.restore();
    }
}
