package com.mgs.carparking.widgets.dialog.cling;

import android.content.Context;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.esmoviecine.movie_es.R;
import java.util.ArrayList;
import java.util.List;
import w.e;
import wh.p;

/* JADX INFO: compiled from: DeviceAdapter.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public final class DeviceAdapter extends RecyclerView.Adapter<DeviceHolder> implements e {
    public final a i;
    public final LayoutInflater j;
    public final List<ql.a<?, ?, ?>> k;

    /* JADX INFO: compiled from: DeviceAdapter.kt */
    public final class DeviceHolder extends RecyclerView.ViewHolder implements View.OnClickListener {
        public final a b;
        public final TextView c;
        public final /* synthetic */ DeviceAdapter d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public DeviceHolder(DeviceAdapter deviceAdapter, View view, a aVar) {
            super(view);
            p.g(view, "itemView");
            p.g(aVar, "itemSelectedListener");
            this.d = deviceAdapter;
            this.b = aVar;
            View viewFindViewById = view.findViewById(R.id.device_name);
            p.f(viewFindViewById, "findViewById(...)");
            this.c = (TextView) viewFindViewById;
            view.setOnClickListener(this);
        }

        public final void b(ql.a<?, ?, ?> aVar) {
            ((RecyclerView.ViewHolder) this).itemView.setTag(aVar);
            if (aVar != null) {
                this.c.setText(aVar.m().d());
            }
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            p.g(view, "v");
            Object tag = view.getTag();
            ql.a<?, ?, ?> aVar = tag instanceof ql.a ? (ql.a) tag : null;
            if (aVar != null) {
                this.b.b(aVar);
            }
        }
    }

    /* JADX INFO: compiled from: DeviceAdapter.kt */
    public interface a {
        void a();

        void b(ql.a<?, ?, ?> aVar);
    }

    public DeviceAdapter(Context context, a aVar) {
        p.g(context, "context");
        p.g(aVar, "listener");
        this.i = aVar;
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(context);
        p.f(layoutInflaterFrom, "from(...)");
        this.j = layoutInflaterFrom;
        this.k = new ArrayList();
    }

    public void a(ql.a<?, ?, ?> aVar) {
        p.g(aVar, "device");
        if (this.k.contains(aVar)) {
            this.k.remove(aVar);
            notifyDataSetChanged();
        }
    }

    public void b(ql.a<?, ?, ?> aVar) {
        p.g(aVar, "device");
        Log.e("onDeviceAdded", aVar.m().d());
        if (this.k.contains(aVar)) {
            return;
        }
        this.i.a();
        this.k.add(aVar);
        notifyDataSetChanged();
    }

    public final ql.a<?, ?, ?> c(int i) {
        if (i < 0 || i >= getItemCount()) {
            return null;
        }
        return this.k.get(i);
    }

    /* JADX INFO: renamed from: d, reason: from bridge method before code generation */
    public void onBindViewHolder(DeviceHolder deviceHolder, int i) {
        p.g(deviceHolder, "holder");
        deviceHolder.b(c(i));
    }

    /* JADX INFO: renamed from: e, reason: from bridge method before code generation */
    public DeviceHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        p.g(viewGroup, "parent");
        View viewInflate = this.j.inflate(R.layout.item_device, viewGroup, false);
        p.f(viewInflate, "inflate(...)");
        return new DeviceHolder(this, viewInflate, this.i);
    }

    public int getItemCount() {
        return this.k.size();
    }
}
