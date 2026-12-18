package com.mgs.carparking.ui.homecontent.videodetail;

import ak.j;
import ak.r;
import android.content.Context;
import android.view.View;
import androidx.databinding.ViewDataBinding;
import androidx.recyclerview.widget.RecyclerView;
import com.esmoviecine.movie_es.R;
import i9.y0;
import j9.v;
import java.util.List;
import me.tatarka.bindingcollectionadapter2.BindingRecyclerViewAdapter;
import sa.i;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public class CommentListAdapter extends BindingRecyclerViewAdapter {
    public Context r;
    public i s;

    public class a implements View.OnClickListener {
        public final /* synthetic */ y0 a;

        /* JADX INFO: renamed from: com.mgs.carparking.ui.homecontent.videodetail.CommentListAdapter$a$a, reason: collision with other inner class name */
        public class C0013a implements i.b {
            public C0013a() {
            }

            @Override // sa.i.b
            public void a(y0 y0Var, int i) {
                CommentListAdapter.this.s.dismiss();
                nj.a.a().b(new v(y0Var, i));
            }
        }

        public a(y0 y0Var) {
            this.a = y0Var;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            CommentListAdapter.this.s = new i(CommentListAdapter.this.r, this.a);
            CommentListAdapter.this.s.showAsDropDown(view, j.a(-35.0f, r.a()), 0);
            CommentListAdapter.this.s.a(new C0013a());
        }
    }

    public CommentListAdapter(Context context) {
        this.r = context;
    }

    public void f(ViewDataBinding viewDataBinding, int i, int i2, int i3, Object obj) {
        super.f(viewDataBinding, i, i2, i3, obj);
        viewDataBinding.getRoot().findViewById(R.id.rl_filter).setOnClickListener(new a((y0) obj));
    }

    public void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i, List list) {
        super.onBindViewHolder(viewHolder, i, list);
    }
}
