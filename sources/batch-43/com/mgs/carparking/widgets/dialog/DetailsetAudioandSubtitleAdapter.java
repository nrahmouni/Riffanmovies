package com.mgs.carparking.widgets.dialog;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.esmoviecine.movie_es.R;
import com.mgs.carparking.netbean.DetailsetAudioandSubtitleEntry;
import java.util.List;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public class DetailsetAudioandSubtitleAdapter extends RecyclerView.Adapter<b> {
    public Context i;
    public c j;
    public final LayoutInflater k;
    public List<DetailsetAudioandSubtitleEntry> l;

    public class a implements View.OnClickListener {
        public final /* synthetic */ int a;

        public a(int i) {
            this.a = i;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (DetailsetAudioandSubtitleAdapter.this.j != null) {
                DetailsetAudioandSubtitleAdapter.this.j.a(this.a);
            }
        }
    }

    public class b extends RecyclerView.ViewHolder {
        public RelativeLayout b;
        public TextView c;

        public b(View view) {
            super(view);
            this.b = (RelativeLayout) view.findViewById(R.id.rl_click);
            this.c = (TextView) view.findViewById(R.id.tv_name);
        }
    }

    public interface c {
        void a(int i);
    }

    /* JADX INFO: renamed from: e, reason: from bridge method before code generation */
    public b onCreateViewHolder(ViewGroup viewGroup, int i) {
        return new b(this.k.inflate(R.layout.item_pop_set_speed, viewGroup, false));
    }

    public void f(c cVar) {
        this.j = cVar;
    }

    public void g(List<DetailsetAudioandSubtitleEntry> list, int i) {
        this.l = list;
        for (int i2 = 0; i2 < list.size(); i2++) {
            if (i == i2) {
                list.get(i2).setSelector(true);
            } else {
                list.get(i2).setSelector(false);
            }
        }
        notifyDataSetChanged();
    }

    public int getItemCount() {
        return this.l.size();
    }

    public DetailsetAudioandSubtitleAdapter(Context context, List<DetailsetAudioandSubtitleEntry> list) {
        this.i = context;
        this.l = list;
        this.k = LayoutInflater.from(context);
    }

    /* JADX INFO: renamed from: d, reason: from bridge method before code generation */
    public void onBindViewHolder(b bVar, int i) {
        bVar.c.setText(this.l.get(i).getDetailname());
        if (this.l.get(i).isSelector()) {
            bVar.c.setTextColor(this.i.getResources().getColor(R.color.color_42BD56));
        } else {
            bVar.c.setTextColor(this.i.getResources().getColor(R.color.white));
        }
        bVar.b.setOnClickListener(new a(i));
    }
}
