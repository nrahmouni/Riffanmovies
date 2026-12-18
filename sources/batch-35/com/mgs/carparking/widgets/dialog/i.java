package com.mgs.carparking.widgets.dialog;

import ak.o;
import ak.r;
import android.content.Context;
import android.graphics.Rect;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.PopupWindow;
import android.widget.TextView;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.mgs.carparking.netbean.VideoBean;
import com.vungle.mediation.R;
import j9.e0;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: VideoDetailTvAndComicSetNumPop.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public class i extends PopupWindow {
    public RecyclerView a;
    public TextView b;
    public TvAndComicAdapter c;
    public List<VideoBean> d;
    public List<VideoBean> e;

    /* JADX INFO: compiled from: VideoDetailTvAndComicSetNumPop.java */
    public class a implements TvAndComicAdapter.c {
        public final /* synthetic */ List a;

        public a(List list) {
            this.a = list;
        }

        public void a(int i) {
            i.this.dismiss();
            if (o.b(((VideoBean) i.this.e.get(i)).getVod_url())) {
                return;
            }
            int i2 = 0;
            for (int i3 = 0; i3 < this.a.size(); i3++) {
                if (((VideoBean) i.this.e.get(i)).getCollection() == ((VideoBean) this.a.get(i3)).getCollection()) {
                    i2 = i3;
                }
            }
            i iVar = i.this;
            iVar.c.g(iVar.e, i);
            nj.a.a().b(new e0(i2));
        }
    }

    /* JADX INFO: compiled from: VideoDetailTvAndComicSetNumPop.java */
    public class b implements View.OnClickListener {
        public b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            i.this.dismiss();
        }
    }

    /* JADX INFO: compiled from: VideoDetailTvAndComicSetNumPop.java */
    public class c implements View.OnClickListener {
        public c() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (i.this.b.isEnabled()) {
                i.this.b.setEnabled(false);
                i.this.b.setText(r.a().getResources().getString(R.string.str_order));
            } else {
                i.this.b.setEnabled(true);
                i.this.b.setText(r.a().getResources().getString(R.string.str_reverse_order));
            }
            Collections.reverse(i.this.e);
            i.this.c.notifyDataSetChanged();
            i.this.a.scrollToPosition(0);
        }
    }

    @Override // android.widget.PopupWindow
    public void showAsDropDown(View view) {
        Rect rect = new Rect();
        view.getGlobalVisibleRect(rect);
        setHeight((view.getResources().getDisplayMetrics().heightPixels - rect.bottom) + 100);
        super.showAsDropDown(view);
    }

    public i(Context context, List<VideoBean> list, int i) {
        super(context);
        this.d = new ArrayList();
        this.e = new ArrayList();
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.pop_layout_video_detail_tv_set_num, (ViewGroup) null);
        this.a = (RecyclerView) viewInflate.findViewById(R.id.rv_list);
        this.b = (TextView) viewInflate.findViewById(R.id.tv_sort);
        this.a.setLayoutManager(new GridLayoutManager(context, 6));
        for (int i2 = 0; i2 < list.size(); i2++) {
            if (i == i2) {
                list.get(i2).setCheck(true);
            } else {
                list.get(i2).setCheck(false);
            }
        }
        this.e.addAll(list);
        TvAndComicAdapter tvAndComicAdapter = new TvAndComicAdapter(context, this.d);
        this.c = tvAndComicAdapter;
        this.a.setAdapter(tvAndComicAdapter);
        this.c.f(new a(list));
        viewInflate.findViewById(R.id.rl_top).setOnClickListener(new b());
        viewInflate.findViewById(R.id.ll_sort).setOnClickListener(new c());
        setContentView(viewInflate);
        setWidth(-1);
        setHeight(-1);
        setTouchable(true);
        setOutsideTouchable(true);
        setFocusable(true);
        setAnimationStyle(R.style.pop_shop_anim);
        setBackgroundDrawable(context.getResources().getDrawable(R.color.popupwindow_background));
        this.c.g(this.e, i);
        this.a.scrollToPosition(i);
    }
}
