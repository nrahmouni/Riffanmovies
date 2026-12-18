package com.mgs.carparking.widgets.dialog;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.mgs.carparking.netbean.VodFeedbackEntry;
import com.vungle.mediation.R;
import java.util.List;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public class FeedbackTagVertalAdapter extends RecyclerView.Adapter<b> {
    public Context i;
    public List<VodFeedbackEntry> j;
    public final LayoutInflater k;
    public c l;

    public class a implements View.OnClickListener {
        public final /* synthetic */ int a;

        public a(int i) {
            this.a = i;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (FeedbackTagVertalAdapter.this.l != null) {
                FeedbackTagVertalAdapter.this.l.a(this.a);
            }
        }
    }

    public class b extends RecyclerView.ViewHolder {
        public LinearLayout b;
        public TextView c;
        public ImageView d;

        public b(View view) {
            super(view);
            this.b = (LinearLayout) view.findViewById(R.id.ll_click);
            this.c = (TextView) view.findViewById(R.id.tv_title);
            this.d = (ImageView) view.findViewById(R.id.iv_select);
        }
    }

    public interface c {
        void a(int i);
    }

    /* JADX INFO: renamed from: d, reason: from bridge method before code generation */
    public void onBindViewHolder(b bVar, int i) {
        if (this.j.get(i).isCheck()) {
            bVar.d.setImageResource(R.drawable.ic_mine_history_selector);
        } else {
            bVar.d.setImageResource(R.drawable.ic_mine_history_unselector);
        }
        bVar.c.setText(this.j.get(i).getTitle());
        bVar.b.setOnClickListener(new a(i));
    }

    /* JADX INFO: renamed from: e, reason: from bridge method before code generation */
    public b onCreateViewHolder(ViewGroup viewGroup, int i) {
        return new b(this.k.inflate(R.layout.item_video_vertal_feedback_tag, viewGroup, false));
    }

    public void f(c cVar) {
        this.l = cVar;
    }

    public void g(List<VodFeedbackEntry> list, int i) {
        this.j = list;
        for (int i2 = 0; i2 < list.size(); i2++) {
            if (i == i2) {
                list.get(i2).setCheck(true);
            } else {
                list.get(i2).setCheck(false);
            }
        }
        notifyDataSetChanged();
    }

    public int getItemCount() {
        return this.j.size();
    }

    public FeedbackTagVertalAdapter(Context context, List<VodFeedbackEntry> list) {
        this.i = context;
        this.j = list;
        this.k = LayoutInflater.from(context);
    }
}
