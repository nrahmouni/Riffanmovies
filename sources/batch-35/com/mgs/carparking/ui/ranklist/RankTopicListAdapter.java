package com.mgs.carparking.ui.ranklist;

import android.annotation.SuppressLint;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.mgs.carparking.netbean.TopicPidList;
import com.vungle.mediation.R;
import java.util.List;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public class RankTopicListAdapter extends RecyclerView.Adapter<b> {
    public Context i;
    public c j;
    public final LayoutInflater k;
    public List<TopicPidList> l;

    public class a implements View.OnClickListener {
        public final /* synthetic */ int a;

        public a(int i) {
            this.a = i;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (RankTopicListAdapter.this.j != null) {
                RankTopicListAdapter.this.j.a(RankTopicListAdapter.this.l, this.a);
            }
        }
    }

    public class b extends RecyclerView.ViewHolder {
        public TextView b;

        public b(View view) {
            super(view);
            this.b = (TextView) view.findViewById(R.id.tv_name);
        }
    }

    public interface c {
        void a(List<TopicPidList> list, int i);
    }

    /* JADX INFO: renamed from: f, reason: from bridge method before code generation */
    public b onCreateViewHolder(ViewGroup viewGroup, int i) {
        return new b(this.k.inflate(R.layout.item_topic_filter_common, viewGroup, false));
    }

    public void g(c cVar) {
        this.j = cVar;
    }

    public int getItemCount() {
        return this.l.size();
    }

    public void h(List<TopicPidList> list) {
        this.l = list;
        notifyDataSetChanged();
    }

    public RankTopicListAdapter(Context context) {
        this.i = context;
        this.k = LayoutInflater.from(context);
    }

    /* JADX INFO: renamed from: e, reason: from bridge method before code generation */
    public void onBindViewHolder(b bVar, @SuppressLint({"RecyclerView"}) int i) {
        bVar.b.setText(this.l.get(i).getName());
        if (this.l.get(i).isSelector()) {
            bVar.b.setTextColor(this.i.getResources().getColor(R.color.color_text_light_5));
            bVar.b.setBackgroundResource(R.drawable.bg_channel_filter_type_selector);
        } else {
            bVar.b.setTextColor(this.i.getResources().getColor(R.color.color_999999));
            bVar.b.setBackgroundResource(R.drawable.bg_channel_filter_type_normal);
        }
        bVar.b.setOnClickListener(new a(i));
    }
}
