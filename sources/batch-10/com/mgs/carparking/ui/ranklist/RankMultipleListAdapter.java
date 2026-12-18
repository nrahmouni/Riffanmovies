package com.mgs.carparking.ui.ranklist;

import aa.d;
import android.app.Activity;
import android.content.Context;
import android.widget.FrameLayout;
import androidx.databinding.ViewDataBinding;
import androidx.recyclerview.widget.RecyclerView;
import com.esmoviecine.movie_es.R;
import com.mgs.carparking.app.AppApplication;
import da.b;
import java.util.List;
import me.tatarka.bindingcollectionadapter2.BindingRecyclerViewAdapter;
import mj.e;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public class RankMultipleListAdapter<T extends e> extends BindingRecyclerViewAdapter<T> {
    public Context r;
    public Activity s;
    public boolean t = true;

    public void o() {
        this.t = true;
    }

    public RankMultipleListAdapter(Context context, Activity activity) {
        this.r = context;
        this.s = activity;
    }

    @Override // me.tatarka.bindingcollectionadapter2.BindingRecyclerViewAdapter
    /* JADX INFO: renamed from: n, reason: from bridge method before code generation */
    public void f(ViewDataBinding viewDataBinding, int i, int i2, int i3, T t) {
        super.f(viewDataBinding, i, i2, i3, t);
        Object objA = t.a();
        if (!"TYPE_RANK_VIDEO_NEXT".equals(objA)) {
            if ("TYPE_HOME_VIDEO_ADS".equals(objA)) {
                if (this.t) {
                    this.t = false;
                    if (t instanceof d) {
                        FrameLayout frameLayout = (FrameLayout) viewDataBinding.getRoot().findViewById(R.id.layout_adView);
                        if (AppApplication.adInfoEntry.getAd_position_19() != null && AppApplication.adInfoEntry.getAd_position_19().size() > 0) {
                            b.s(this.s, frameLayout, AppApplication.adInfoEntry.getAd_position_19());
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            }
            if ("TYPE_RANK_AD2".equals(objA) && this.t) {
                this.t = false;
                if (t instanceof d) {
                    FrameLayout frameLayout2 = (FrameLayout) viewDataBinding.getRoot().findViewById(R.id.layout_adView);
                    if (AppApplication.adInfoEntry.getAd_position_24() != null && AppApplication.adInfoEntry.getAd_position_24().size() > 0) {
                        b.s(this.s, frameLayout2, AppApplication.adInfoEntry.getAd_position_24());
                    }
                }
            }
        }
    }

    @Override // me.tatarka.bindingcollectionadapter2.BindingRecyclerViewAdapter
    public void onAttachedToRecyclerView(RecyclerView recyclerView) {
        super.onAttachedToRecyclerView(recyclerView);
    }

    @Override // me.tatarka.bindingcollectionadapter2.BindingRecyclerViewAdapter
    public void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i, List<Object> list) {
        super.onBindViewHolder(viewHolder, i, list);
    }
}
