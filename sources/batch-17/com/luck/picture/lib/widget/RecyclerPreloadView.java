package com.luck.picture.lib.widget;

import android.content.Context;
import android.util.AttributeSet;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import c8.x;
import c8.y;
import c8.z;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public class RecyclerPreloadView extends RecyclerView {
    public static final String i = RecyclerPreloadView.class.getSimpleName();
    public boolean a;
    public boolean b;
    public int c;
    public int d;
    public int e;
    public x f;
    public z g;
    public y h;

    public RecyclerPreloadView(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        this.a = false;
        this.b = false;
        this.e = 1;
    }

    public void setReachBottomRow(int i2) {
        if (i2 < 1) {
            i2 = 1;
        }
        this.e = i2;
    }

    private void setLayoutManagerPosition(RecyclerView.LayoutManager layoutManager) {
        if (layoutManager instanceof GridLayoutManager) {
            GridLayoutManager gridLayoutManager = (GridLayoutManager) layoutManager;
            this.c = gridLayoutManager.findFirstVisibleItemPosition();
            this.d = gridLayoutManager.findLastVisibleItemPosition();
        } else if (layoutManager instanceof LinearLayoutManager) {
            LinearLayoutManager linearLayoutManager = (LinearLayoutManager) layoutManager;
            this.c = linearLayoutManager.findFirstVisibleItemPosition();
            this.d = linearLayoutManager.findLastVisibleItemPosition();
        }
    }

    public boolean a() {
        return this.b;
    }

    public int getFirstVisiblePosition() {
        return this.c;
    }

    public int getLastVisiblePosition() {
        return this.d;
    }

    public void setEnabledLoadMore(boolean z) {
        this.b = z;
    }

    public void setLastVisiblePosition(int i2) {
        this.d = i2;
    }

    public void setOnRecyclerViewPreloadListener(x xVar) {
        this.f = xVar;
    }

    public void setOnRecyclerViewScrollListener(y yVar) {
        this.h = yVar;
    }

    public void setOnRecyclerViewScrollStateListener(z zVar) {
        this.g = zVar;
    }

    public void onScrollStateChanged(int i2) {
        z zVar;
        super.onScrollStateChanged(i2);
        if (i2 == 0 || i2 == 1) {
            setLayoutManagerPosition(getLayoutManager());
        }
        y yVar = this.h;
        if (yVar != null) {
            yVar.a(i2);
        }
        if (i2 == 0 && (zVar = this.g) != null) {
            zVar.a();
        }
    }

    /* JADX WARN: Code duplicated, block: B:15:0x003b */
    public void onScrolled(int i2, int i3) {
        boolean z;
        super.onScrolled(i2, i3);
        RecyclerView.LayoutManager layoutManager = getLayoutManager();
        if (layoutManager != null) {
            setLayoutManagerPosition(layoutManager);
            if (this.f != null && this.b) {
                RecyclerView.Adapter adapter = getAdapter();
                if (adapter != null) {
                    if (layoutManager instanceof GridLayoutManager) {
                        GridLayoutManager gridLayoutManager = (GridLayoutManager) layoutManager;
                        if (gridLayoutManager.findLastVisibleItemPosition() / gridLayoutManager.getSpanCount() >= (adapter.getItemCount() / gridLayoutManager.getSpanCount()) - this.e) {
                            z = true;
                        } else {
                            z = false;
                        }
                    } else {
                        z = false;
                    }
                    if (!z) {
                        this.a = false;
                    } else if (!this.a) {
                        this.f.a();
                        if (i3 > 0) {
                            this.a = true;
                        }
                    } else if (i3 == 0) {
                        this.a = false;
                    }
                } else {
                    throw new RuntimeException("Adapter is null,Please check it!");
                }
            }
            y yVar = this.h;
            if (yVar != null) {
                yVar.b(i2, i3);
            }
            if (this.g != null) {
                if (Math.abs(i3) < 150) {
                    this.g.a();
                    return;
                } else {
                    this.g.b();
                    return;
                }
            }
            return;
        }
        throw new RuntimeException("LayoutManager is null,Please check it!");
    }

    public RecyclerPreloadView(@NonNull Context context, @Nullable AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        this.a = false;
        this.b = false;
        this.e = 1;
    }
}
