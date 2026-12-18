package com.mgs.carparking.ui.homecontent;

import android.view.View;
import androidx.databinding.ViewDataBinding;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;
import me.tatarka.bindingcollectionadapter2.BindingRecyclerViewAdapter;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public class HomeContentListAdapter extends BindingRecyclerViewAdapter<HomeContentListViewModel> {
    public View r;

    public int getItemViewType(int i) {
        return (this.r != null && i == 0) ? 0 : 1;
    }

    public RecyclerView.ViewHolder h(ViewDataBinding viewDataBinding) {
        return super.h(viewDataBinding);
    }

    public void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i, List<Object> list) {
        super.onBindViewHolder(viewHolder, i, list);
        getItemViewType(i);
    }
}
