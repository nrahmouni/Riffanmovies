package com.mgs.carparking.basecommon.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.util.AttributeSet;
import android.view.MotionEvent;
import androidx.appcompat.widget.AppCompatTextView;
import com.ironsource.mediationsdk.l;
import com.mbridge.msdk.playercommon.exoplayer2.RendererCapabilities;
import com.mgs.carparking.R;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public class VariedTextView extends AppCompatTextView implements w8.b.a {
    public b a;
    public w8.a b;
    public Context c;

    public static class a {
        public static Typeface a;

        public static synchronized Typeface a(Context context) {
            if (a == null) {
                try {
                    a = Typeface.createFromAsset(context.getAssets(), "iconfont.ttf");
                } catch (Exception unused) {
                }
            }
            return a;
        }
    }

    public VariedTextView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        c(context, attributeSet);
    }

    public static class b extends w8.b {
        public VariedTextView o;

        public b(VariedTextView variedTextView) {
            this.o = variedTextView;
        }
    }

    public void a() {
        b bVar = this.a;
        if (bVar != null) {
            setShape(bVar);
        }
    }

    public final void c(Context context, AttributeSet attributeSet) {
        this.c = context;
        b bVar = new b(this);
        this.a = bVar;
        setTypeface(a.a(getContext()));
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = null;
            try {
                typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.VariedTextView);
                ((w8.b) bVar).b = typedArrayObtainStyledAttributes.getDimensionPixelOffset(12, 0);
                ((w8.b) bVar).c = typedArrayObtainStyledAttributes.getDimensionPixelSize(5, 0);
                ((w8.b) bVar).d = typedArrayObtainStyledAttributes.getDimensionPixelSize(6, 0);
                ((w8.b) bVar).e = typedArrayObtainStyledAttributes.getDimensionPixelSize(3, 0);
                ((w8.b) bVar).f = typedArrayObtainStyledAttributes.getDimensionPixelSize(4, 0);
                ((w8.b) bVar).k = d(typedArrayObtainStyledAttributes.getInt(2, 0));
                ((w8.b) bVar).g = typedArrayObtainStyledAttributes.getColor(10, -1);
                ((w8.b) bVar).h = typedArrayObtainStyledAttributes.getDimensionPixelOffset(11, 0);
                ((w8.b) bVar).i = typedArrayObtainStyledAttributes.getColor(8, -1);
                ((w8.b) bVar).j = typedArrayObtainStyledAttributes.getInteger(7, 0);
                a();
            } catch (Exception unused) {
            } finally {
                if (typedArrayObtainStyledAttributes != null) {
                    typedArrayObtainStyledAttributes.recycle();
                }
            }
        }
    }

    @Override // android.widget.TextView, android.view.View
    public void setEnabled(boolean z) {
        w8.a aVar = this.b;
        if (aVar != null && z) {
            if (aVar.b() != null) {
                setShape(this.b.b());
            } else if (this.b.c() != null) {
                setShape(this.b.c());
            }
        }
        super.setEnabled(z);
    }

    @Override // android.widget.TextView, android.view.View
    public void setSelected(boolean z) {
        w8.a aVar = this.b;
        if (aVar != null) {
            if (z) {
                if (aVar.a() != null) {
                    setShape(this.b.a());
                } else if (this.b.b() != null) {
                    setShape(this.b.b());
                }
            } else if (aVar.b() != null) {
                setShape(this.b.b());
            }
        }
        super.setSelected(z);
    }

    public VariedTextView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        c(context, attributeSet);
    }

    private void setShape(w8.b bVar) {
        x8.a aVarE;
        if (bVar.f() != 0.0f) {
            aVarE = x8.a.i().f(bVar.getType()).j(bVar.f()).e(bVar.j(), bVar.i());
        } else {
            aVarE = x8.a.i().f(bVar.getType()).d(bVar.k(), bVar.l(), bVar.a(), bVar.b()).e(bVar.j(), bVar.i());
        }
        if (bVar.e() != null && bVar.h() != null && bVar.d() != null) {
            if (bVar.c() != null) {
                aVarE.a(bVar.e(), b(bVar.h()), b(bVar.c()), b(bVar.d()));
            } else {
                aVarE.c(bVar.e(), new int[]{b(bVar.h()), b(bVar.d())});
            }
        } else {
            aVarE.k(bVar.g());
        }
        aVarE.h(this);
        setPadding(getPaddingLeft(), getPaddingTop(), getPaddingRight(), getPaddingBottom() + 1);
    }

    public final int b(ColorStateList colorStateList) {
        return colorStateList.getColorForState(getDrawableState(), 0);
    }

    public final GradientDrawable.Orientation d(int i) {
        switch (i) {
            case 0:
                return GradientDrawable.Orientation.TOP_BOTTOM;
            case 1:
                return GradientDrawable.Orientation.TR_BL;
            case 2:
                return GradientDrawable.Orientation.RIGHT_LEFT;
            case 3:
                return GradientDrawable.Orientation.BR_TL;
            case 4:
                return GradientDrawable.Orientation.BOTTOM_TOP;
            case 5:
                return GradientDrawable.Orientation.BL_TR;
            case l.o /* 6 */:
                return GradientDrawable.Orientation.LEFT_RIGHT;
            case RendererCapabilities.FORMAT_SUPPORT_MASK /* 7 */:
                return GradientDrawable.Orientation.TL_BR;
            default:
                return GradientDrawable.Orientation.LEFT_RIGHT;
        }
    }

    @Override // android.widget.TextView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        motionEvent.getAction();
        return super.onTouchEvent(motionEvent);
    }

    @Override // android.view.View
    public void onWindowVisibilityChanged(int i) {
        w8.a aVar;
        super.onWindowVisibilityChanged(i);
        if (i == 0) {
            w8.a aVar2 = this.b;
            if (aVar2 != null && aVar2.a() != null) {
                this.b.a().m(this);
                return;
            }
            return;
        }
        if ((i == 4 || i == 8) && (aVar = this.b) != null && aVar.a() != null) {
            this.b.a().m(null);
        }
    }
}
