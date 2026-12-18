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
import com.mgs.carparking.widgets.rv.HorizontalItemFourDecoration;
import com.vungle.mediation.R;
import j9.e0;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: VideoDetailLandTvAndComicSetNumPop.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public class d extends PopupWindow {
    public RecyclerView a;
    public TextView b;
    public TvAndComicLandAdapter c;
    public List<VideoBean> d;
    public List<VideoBean> e;

    /* JADX INFO: compiled from: VideoDetailLandTvAndComicSetNumPop.java */
    public class a implements TvAndComicLandAdapter.c {
        public final /* synthetic */ List a;

        public a(List list) {
            this.a = list;
        }

        public void a(int i) {
            d.this.dismiss();
            if (o.b(((VideoBean) d.this.e.get(i)).getVod_url())) {
                return;
            }
            int i2 = 0;
            for (int i3 = 0; i3 < this.a.size(); i3++) {
                if (((VideoBean) d.this.e.get(i)).getCollection() == ((VideoBean) this.a.get(i3)).getCollection()) {
                    i2 = i3;
                }
            }
            d dVar = d.this;
            dVar.c.h(dVar.e, i);
            nj.a.a().b(new e0(i2));
        }
    }

    /* JADX INFO: compiled from: VideoDetailLandTvAndComicSetNumPop.java */
    public class b implements View.OnClickListener {
        public b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (d.this.b.isEnabled()) {
                d.this.b.setEnabled(false);
                d.this.b.setText(r.a().getResources().getString(R.string.str_order));
            } else {
                d.this.b.setEnabled(true);
                d.this.b.setText(r.a().getResources().getString(R.string.str_reverse_order));
            }
            Collections.reverse(d.this.e);
            d.this.c.notifyDataSetChanged();
            d.this.a.scrollToPosition(0);
        }
    }

    @Override // android.widget.PopupWindow
    public void showAsDropDown(View view) {
        Rect rect = new Rect();
        view.getGlobalVisibleRect(rect);
        setHeight((view.getResources().getDisplayMetrics().heightPixels - rect.bottom) + 100);
        super.showAsDropDown(view);
    }

    public d(Context context, List<VideoBean> list, int i) {
        super(context);
        this.d = new ArrayList();
        this.e = new ArrayList();
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.pop_layout_video_detail_land_tv_set_num, (ViewGroup) null);
        this.a = (RecyclerView) viewInflate.findViewById(R.id.rv_list);
        this.b = (TextView) viewInflate.findViewById(R.id.tv_sort);
        this.a.setLayoutManager(new GridLayoutManager(context, 4));
        this.a.addItemDecoration(new HorizontalItemFourDecoration((int) context.getResources().getDimension(R.dimen.dp_2), context));
        for (int i2 = 0; i2 < list.size(); i2++) {
            if (i == i2) {
                list.get(i2).setCheck(true);
            } else {
                list.get(i2).setCheck(false);
            }
        }
        this.e.addAll(list);
        TvAndComicLandAdapter tvAndComicLandAdapter = new TvAndComicLandAdapter(context, this.d);
        this.c = tvAndComicLandAdapter;
        this.a.setAdapter(tvAndComicLandAdapter);
        setContentView(viewInflate);
        setWidth(-2);
        setHeight(-1);
        setTouchable(true);
        setOutsideTouchable(true);
        setFocusable(false);
        setBackgroundDrawable(context.getResources().getDrawable(R.color.translucent));
        getContentView().setSystemUiVisibility(5894);
        viewInflate.measure(0, 0);
        setSoftInputMode(3);
        update();
        this.c.h(this.e, i);
        this.a.scrollToPosition(i);
        this.c.g(new a(list));
        viewInflate.findViewById(R.id.ll_sort).setOnClickListener(new b());
    }
}
