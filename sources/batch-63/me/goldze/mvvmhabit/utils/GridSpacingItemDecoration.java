package me.goldze.mvvmhabit.utils;

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public class GridSpacingItemDecoration extends RecyclerView.ItemDecoration {
    public int a;
    public int b;
    public int c;
    public int d;
    public boolean e;

    public void getItemOffsets(Rect rect, View view, RecyclerView recyclerView, RecyclerView.State state) {
        int childAdapterPosition = recyclerView.getChildAdapterPosition(view);
        int i = this.c;
        int i2 = (childAdapterPosition - i) % this.a;
        if (this.e) {
            if (childAdapterPosition > i - 1 && childAdapterPosition < recyclerView.getAdapter().getItemCount() - this.d) {
                int i3 = this.b;
                int i4 = this.a;
                rect.left = i3 - ((i2 * i3) / i4);
                rect.right = ((i2 + 1) * i3) / i4;
                if (childAdapterPosition < i4) {
                    rect.top = i3;
                }
                rect.bottom = i3;
                return;
            }
            return;
        }
        if (childAdapterPosition > i - 1 && childAdapterPosition < recyclerView.getAdapter().getItemCount() - this.d) {
            int i5 = this.b;
            int i6 = this.a;
            rect.left = (i2 * i5) / i6;
            rect.right = i5 - (((i2 + 1) * i5) / i6);
            if (childAdapterPosition - this.c >= i6) {
                rect.top = i5;
            }
        }
        if (this.d > 0 && childAdapterPosition == recyclerView.getAdapter().getItemCount() - 1) {
            rect.bottom = this.b;
        }
    }
}
