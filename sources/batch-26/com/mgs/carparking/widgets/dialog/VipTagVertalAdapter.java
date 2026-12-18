package com.mgs.carparking.widgets.dialog;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.esmoviecine.movie_es.R;
import com.mgs.carparking.netbean.VipListItemEntry;
import java.util.List;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public class VipTagVertalAdapter extends RecyclerView.Adapter<b> {
    public List<VipListItemEntry> i;
    public final LayoutInflater j;
    public c k;

    public class a implements View.OnClickListener {
        public final /* synthetic */ int a;

        public a(int i) {
            this.a = i;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (VipTagVertalAdapter.this.k != null) {
                VipTagVertalAdapter.this.k.a(this.a);
            }
        }
    }

    public class b extends RecyclerView.ViewHolder {
        public LinearLayout b;
        public TextView c;
        public TextView d;
        public TextView e;
        public ImageView f;

        public b(View view) {
            super(view);
            this.b = (LinearLayout) view.findViewById(R.id.ll_click);
            this.c = (TextView) view.findViewById(R.id.tv_title);
            this.f = (ImageView) view.findViewById(R.id.iv_select);
            this.d = (TextView) view.findViewById(R.id.tv_price_normal);
            this.e = (TextView) view.findViewById(R.id.tv_price);
        }
    }

    public interface c {
        void a(int i);
    }

    /* JADX INFO: renamed from: d, reason: from bridge method before code generation */
    public void onBindViewHolder(b bVar, int i) {
        if (this.i.get(i).isCheck()) {
            bVar.f.setImageResource(R.drawable.ic_vip_selected);
            bVar.b.setBackgroundResource(R.drawable.bg_vip_item_selected);
        } else {
            bVar.f.setImageResource(R.drawable.ic_vip_normal);
            bVar.b.setBackgroundResource(R.drawable.bg_vip_item_normal);
        }
        bVar.c.setText(this.i.get(i).getTitle());
        bVar.d.setText(this.i.get(i).getPrice_original());
        bVar.d.getPaint().setFlags(16);
        bVar.e.setText(this.i.get(i).getPrice());
        bVar.b.setOnClickListener(new a(i));
    }

    /* JADX INFO: renamed from: e, reason: from bridge method before code generation */
    public b onCreateViewHolder(ViewGroup viewGroup, int i) {
        return new b(this.j.inflate(R.layout.item_vip_vertal_tag, viewGroup, false));
    }

    public int getItemCount() {
        return this.i.size();
    }
}
