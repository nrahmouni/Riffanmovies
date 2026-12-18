package com.mgs.carparking.ui.mine.languageswitching;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.mgs.carparking.netbean.SetLanguageEntry;
import com.vungle.mediation.R;
import java.util.List;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public class SetLanguageAdapter extends RecyclerView.Adapter<b> {
    public Context i;
    public c j;
    public final LayoutInflater k;
    public List<SetLanguageEntry> l;

    public class a implements View.OnClickListener {
        public final /* synthetic */ int a;

        public a(int i) {
            this.a = i;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (SetLanguageAdapter.this.j != null) {
                SetLanguageAdapter.this.j.a(this.a);
            }
        }
    }

    public class b extends RecyclerView.ViewHolder {
        public RelativeLayout b;
        public TextView c;
        public ImageView d;

        public b(View view) {
            super(view);
            this.b = (RelativeLayout) view.findViewById(R.id.rl_click);
            this.c = (TextView) view.findViewById(R.id.tv_name);
            this.d = (ImageView) view.findViewById(R.id.iv_select);
        }
    }

    public interface c {
        void a(int i);
    }

    /* JADX INFO: renamed from: e, reason: from bridge method before code generation */
    public b onCreateViewHolder(ViewGroup viewGroup, int i) {
        return new b(this.k.inflate(R.layout.item_dialog_set_language, viewGroup, false));
    }

    public void f(c cVar) {
        this.j = cVar;
    }

    public void g(List<SetLanguageEntry> list, int i) {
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

    public SetLanguageAdapter(Context context, List<SetLanguageEntry> list) {
        this.i = context;
        this.l = list;
        this.k = LayoutInflater.from(context);
    }

    /* JADX INFO: renamed from: d, reason: from bridge method before code generation */
    public void onBindViewHolder(b bVar, int i) {
        bVar.c.setText(this.l.get(i).getDetailname());
        if (this.l.get(i).isSelector()) {
            bVar.c.setTextColor(this.i.getResources().getColor(R.color.color_42BD56));
            bVar.d.setImageResource(R.drawable.ic_set_language_selected);
        } else {
            bVar.c.setTextColor(this.i.getResources().getColor(R.color.color_item_text_mormal));
            bVar.d.setImageResource(R.drawable.ic_set_language_selected_normal);
        }
        bVar.b.setOnClickListener(new a(i));
    }
}
