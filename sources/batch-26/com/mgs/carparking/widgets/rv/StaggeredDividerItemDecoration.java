package com.mgs.carparking.widgets.rv;

import android.content.Context;
import android.graphics.Rect;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public class StaggeredDividerItemDecoration extends RecyclerView.ItemDecoration {
    public Context a;
    public int b;

    public StaggeredDividerItemDecoration(Context context, int i) {
        this.a = context;
        this.b = i;
    }

    public void getItemOffsets(@NonNull Rect rect, @NonNull View view, @NonNull RecyclerView recyclerView, @NonNull RecyclerView.State state) {
        StaggeredGridLayoutManager.LayoutParams layoutParams = (StaggeredGridLayoutManager.LayoutParams) view.getLayoutParams();
        int spanIndex = layoutParams.getSpanIndex();
        if (!layoutParams.isFullSpan()) {
            if (spanIndex % 2 == 0) {
                rect.left = this.b;
                rect.right = 0;
            } else {
                rect.left = 0;
                rect.right = this.b;
            }
            rect.bottom = 0;
        }
    }
}
