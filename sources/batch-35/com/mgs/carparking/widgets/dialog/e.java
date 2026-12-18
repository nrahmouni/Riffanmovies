package com.mgs.carparking.widgets.dialog;

import ak.r;
import android.content.Context;
import android.graphics.Rect;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.PopupWindow;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.mgs.carparking.netbean.VideoBean;
import com.vungle.mediation.R;
import j9.e0;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: VideoDetailLandVarietySetNumPop.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public class e extends PopupWindow {
    public RecyclerView a;
    public TextView b;
    public VarietyLandAdapter c;
    public List<VideoBean> d;

    /* JADX INFO: compiled from: VideoDetailLandVarietySetNumPop.java */
    public class a implements VarietyLandAdapter.c {
        public final /* synthetic */ List a;

        public a(List list) {
            this.a = list;
        }

        public void a(int i) {
            e.this.dismiss();
            int i2 = 0;
            for (int i3 = 0; i3 < this.a.size(); i3++) {
                if (((VideoBean) e.this.d.get(i)).getCollection() == ((VideoBean) this.a.get(i3)).getCollection()) {
                    i2 = i3;
                }
            }
            e eVar = e.this;
            eVar.c.g(eVar.d, i);
            nj.a.a().b(new e0(i2));
        }
    }

    /* JADX INFO: compiled from: VideoDetailLandVarietySetNumPop.java */
    public class b implements View.OnClickListener {
        public b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (e.this.b.isEnabled()) {
                e.this.b.setEnabled(false);
                e.this.b.setText(r.a().getResources().getString(R.string.str_order));
            } else {
                e.this.b.setEnabled(true);
                e.this.b.setText(r.a().getResources().getString(R.string.str_reverse_order));
            }
            Collections.reverse(e.this.d);
            e.this.c.notifyDataSetChanged();
            e.this.a.scrollToPosition(0);
        }
    }

    @Override // android.widget.PopupWindow
    public void showAsDropDown(View view) {
        Rect rect = new Rect();
        view.getGlobalVisibleRect(rect);
        setHeight((view.getResources().getDisplayMetrics().heightPixels - rect.bottom) + 100);
        super.showAsDropDown(view);
    }

    public e(Context context, List<VideoBean> list, String str, String str2, int i) {
        super(context);
        this.d = new ArrayList();
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.pop_layout_video_detail_variety_land_set_num, (ViewGroup) null);
        this.a = (RecyclerView) viewInflate.findViewById(R.id.rv_list);
        this.b = (TextView) viewInflate.findViewById(R.id.tv_sort);
        this.a.setLayoutManager(new LinearLayoutManager(context));
        for (int i2 = 0; i2 < list.size(); i2++) {
            if (i == i2) {
                list.get(i2).setCheck(true);
            } else {
                list.get(i2).setCheck(false);
            }
        }
        this.d.addAll(list);
        VarietyLandAdapter varietyLandAdapter = new VarietyLandAdapter(context, this.d, str);
        this.c = varietyLandAdapter;
        this.a.setAdapter(varietyLandAdapter);
        this.a.scrollToPosition(i);
        this.c.f(new a(list));
        viewInflate.findViewById(R.id.ll_sort).setOnClickListener(new b());
        setContentView(viewInflate);
        setWidth(-2);
        setHeight(-1);
        setTouchable(true);
        setOutsideTouchable(true);
        setFocusable(true);
        setBackgroundDrawable(context.getResources().getDrawable(R.color.popupwindow_background));
    }
}
