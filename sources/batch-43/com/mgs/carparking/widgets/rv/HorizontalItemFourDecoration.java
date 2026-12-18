package com.mgs.carparking.widgets.rv;

import android.content.Context;
import android.graphics.Rect;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public class HorizontalItemFourDecoration extends RecyclerView.ItemDecoration {
    public int a;

    public HorizontalItemFourDecoration(int i, Context context) {
        this.a = a(i, context);
    }

    public int a(float f, Context context) {
        return (int) ((f * context.getResources().getDisplayMetrics().density) + 0.5f);
    }

    public void getItemOffsets(@NonNull Rect rect, @NonNull View view, @NonNull RecyclerView recyclerView, @NonNull RecyclerView.State state) {
        int childAdapterPosition = recyclerView.getChildAdapterPosition(view);
        recyclerView.getAdapter().getItemCount();
        int i = childAdapterPosition % 4;
        if (i == 0) {
            rect.left = 0;
            rect.right = this.a / 2;
        } else {
            if (i != 1 && i != 2) {
                if (i == 3) {
                    rect.left = this.a / 2;
                    rect.right = 0;
                    return;
                }
                return;
            }
            int i2 = this.a;
            rect.left = i2 / 2;
            rect.right = i2 / 2;
        }
    }
}
