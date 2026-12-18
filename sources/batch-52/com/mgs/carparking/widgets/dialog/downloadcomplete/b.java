package com.mgs.carparking.widgets.dialog.downloadcomplete;

import android.content.Context;
import android.graphics.Rect;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.PopupWindow;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.esmoviecine.movie_es.R;
import com.mgs.carparking.dbtable.VideoDownloadEntity;
import j9.e0;
import java.util.List;

/* JADX INFO: compiled from: VideoDetailLandDownloadVarietySetNumPop.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public class b extends PopupWindow {
    public RecyclerView a;
    public VarietyCompleteLandAdapter b;

    /* JADX INFO: compiled from: VideoDetailLandDownloadVarietySetNumPop.java */
    public class a implements VarietyCompleteLandAdapter.c {
        public final /* synthetic */ List a;

        public a(List list) {
            this.a = list;
        }

        public void a(int i) {
            b.this.b.g(this.a, i);
            nj.a.a().b(new e0(i));
            b.this.dismiss();
        }
    }

    @Override // android.widget.PopupWindow
    public void showAsDropDown(View view) {
        Rect rect = new Rect();
        view.getGlobalVisibleRect(rect);
        setHeight((view.getResources().getDisplayMetrics().heightPixels - rect.bottom) + 100);
        super.showAsDropDown(view);
    }

    public b(Context context, List<VideoDownloadEntity> list, int i) {
        super(context);
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.pop_layout_video_detail_variety_land_set_num, (ViewGroup) null);
        viewInflate.findViewById(R.id.ll_sort).setVisibility(8);
        RecyclerView recyclerView = (RecyclerView) viewInflate.findViewById(R.id.rv_list);
        this.a = recyclerView;
        recyclerView.setLayoutManager(new LinearLayoutManager(context));
        for (int i2 = 0; i2 < list.size(); i2++) {
            if (i == i2) {
                list.get(i2).setCheck(true);
            } else {
                list.get(i2).setCheck(false);
            }
        }
        VarietyCompleteLandAdapter varietyCompleteLandAdapter = new VarietyCompleteLandAdapter(context, list);
        this.b = varietyCompleteLandAdapter;
        this.a.setAdapter(varietyCompleteLandAdapter);
        this.a.scrollToPosition(i);
        this.b.f(new a(list));
        setContentView(viewInflate);
        setWidth(-2);
        setHeight(-1);
        setTouchable(true);
        setOutsideTouchable(true);
        setFocusable(true);
        setBackgroundDrawable(context.getResources().getDrawable(R.color.popupwindow_background));
    }
}
