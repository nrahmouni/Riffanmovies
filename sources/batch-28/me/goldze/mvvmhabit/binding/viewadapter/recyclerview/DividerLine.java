package me.goldze.mvvmhabit.binding.viewadapter.recyclerview;

import android.R;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public class DividerLine extends RecyclerView.ItemDecoration {
    public static final int[] e = {R.attr.listDivider};
    public Drawable a;
    public Context b;
    public int c;
    public LineDrawMode d;

    public enum LineDrawMode {
        HORIZONTAL,
        VERTICAL,
        BOTH
    }

    public static /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[LineDrawMode.values().length];
            a = iArr;
            try {
                iArr[LineDrawMode.VERTICAL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[LineDrawMode.HORIZONTAL.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[LineDrawMode.BOTH.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public int d() {
        return this.c;
    }

    public LineDrawMode e() {
        return this.d;
    }

    public static int a(Context context, float f) {
        return (int) ((f * context.getResources().getDisplayMetrics().density) + 0.5f);
    }

    public final void b(Canvas canvas, RecyclerView recyclerView, RecyclerView.State state) {
        int iD;
        int childCount = recyclerView.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = recyclerView.getChildAt(i);
            RecyclerView.LayoutParams layoutParams = (RecyclerView.LayoutParams) childAt.getLayoutParams();
            int left = childAt.getLeft() - ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin;
            int bottom = childAt.getBottom() + ((ViewGroup.MarginLayoutParams) layoutParams).topMargin;
            int right = childAt.getRight() - ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin;
            if (d() == 0) {
                iD = a(this.b, 1.0f);
            } else {
                iD = d();
            }
            this.a.setBounds(left, bottom, right, iD + bottom);
            this.a.draw(canvas);
        }
    }

    public final void c(Canvas canvas, RecyclerView recyclerView, RecyclerView.State state) {
        int iD;
        int childCount = recyclerView.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = recyclerView.getChildAt(i);
            RecyclerView.LayoutParams layoutParams = (RecyclerView.LayoutParams) childAt.getLayoutParams();
            int top = childAt.getTop() - ((ViewGroup.MarginLayoutParams) layoutParams).topMargin;
            int bottom = childAt.getBottom() + ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin;
            int right = childAt.getRight() + ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin;
            if (d() == 0) {
                iD = a(this.b, 1.0f);
            } else {
                iD = d();
            }
            this.a.setBounds(right, top, iD + right, bottom);
            this.a.draw(canvas);
        }
    }

    public void getItemOffsets(Rect rect, View view, RecyclerView recyclerView, RecyclerView.State state) {
        super.getItemOffsets(rect, view, recyclerView, state);
    }

    public void onDrawOver(Canvas canvas, RecyclerView recyclerView, RecyclerView.State state) {
        super.onDrawOver(canvas, recyclerView, state);
        if (e() != null) {
            int i = a.a[e().ordinal()];
            if (i != 1) {
                if (i != 2) {
                    if (i == 3) {
                        b(canvas, recyclerView, state);
                        c(canvas, recyclerView, state);
                        return;
                    }
                    return;
                }
                b(canvas, recyclerView, state);
                return;
            }
            c(canvas, recyclerView, state);
            return;
        }
        throw new IllegalStateException("assign LineDrawMode,please!");
    }
}
