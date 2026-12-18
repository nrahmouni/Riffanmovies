package com.inmobi.ads.viewsv2;

import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.inmobi.media.H7;
import com.inmobi.media.P7;
import com.inmobi.media.d8;
import com.inmobi.media.i8;
import com.inmobi.media.l8;
import java.lang.ref.WeakReference;
import wh.p;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final class NativeRecyclerViewAdapter extends RecyclerView.Adapter<i8> implements l8 {
    public P7 a;
    public d8 b;
    public final SparseArray c;

    public NativeRecyclerViewAdapter(P7 p7, d8 d8Var) {
        p.g(p7, "nativeDataModel");
        p.g(d8Var, "nativeLayoutInflater");
        this.a = p7;
        this.b = d8Var;
        this.c = new SparseArray();
    }

    public ViewGroup buildScrollableView(int i, ViewGroup viewGroup, H7 h7) {
        d8 d8Var;
        p.g(viewGroup, "parent");
        p.g(h7, "pageContainerAsset");
        d8 d8Var2 = this.b;
        ViewGroup viewGroupA = d8Var2 != null ? d8Var2.a(viewGroup, h7) : null;
        if (viewGroupA != null && (d8Var = this.b) != null) {
            p.g(viewGroupA, "container");
            p.g(viewGroup, "parent");
            p.g(h7, "root");
            d8Var.b(viewGroupA, h7);
        }
        return viewGroupA;
    }

    public void destroy() {
        P7 p7 = this.a;
        if (p7 != null) {
            p7.l = null;
            p7.g = null;
        }
        this.a = null;
        this.b = null;
    }

    public int getItemCount() {
        P7 p7 = this.a;
        if (p7 != null) {
            return p7.d();
        }
        return 0;
    }

    public void onBindViewHolder(i8 i8Var, int i) {
        View viewBuildScrollableView;
        p.g(i8Var, "holder");
        P7 p7 = this.a;
        H7 h7B = p7 != null ? p7.b(i) : null;
        WeakReference weakReference = (WeakReference) this.c.get(i);
        if (h7B != null) {
            if (weakReference == null || (viewBuildScrollableView = (View) weakReference.get()) == null) {
                viewBuildScrollableView = buildScrollableView(i, i8Var.a, h7B);
            }
            if (viewBuildScrollableView != null) {
                if (i != getItemCount() - 1) {
                    i8Var.a.setPadding(0, 0, 16, 0);
                }
                i8Var.a.addView(viewBuildScrollableView);
                this.c.put(i, new WeakReference(viewBuildScrollableView));
            }
        }
    }

    public i8 onCreateViewHolder(ViewGroup viewGroup, int i) {
        p.g(viewGroup, "parent");
        return new i8(new FrameLayout(viewGroup.getContext()));
    }

    public void onViewRecycled(i8 i8Var) {
        p.g(i8Var, "holder");
        i8Var.a.removeAllViews();
        super.onViewRecycled((RecyclerView.ViewHolder) i8Var);
    }
}
