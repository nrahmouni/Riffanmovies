package com.mgs.carparking.widgets.dialog.downloadcomplete;

import android.content.Context;
import android.graphics.Rect;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.PopupWindow;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.esmoviecine.movie_es.R;
import com.mgs.carparking.dbtable.VideoDownloadEntity;
import com.mgs.carparking.widgets.rv.HorizontalItemFourDecoration;
import j9.e0;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: VideoCompleteLandTvAndComicSetNumPop.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public class a extends PopupWindow {
    public RecyclerView a;
    public TvAndComicLandDownnloadAdapter b;
    public List<VideoDownloadEntity> c;

    /* JADX INFO: renamed from: com.mgs.carparking.widgets.dialog.downloadcomplete.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: VideoCompleteLandTvAndComicSetNumPop.java */
    public class C0006a implements TvAndComicLandDownnloadAdapter.c {
        public final /* synthetic */ List a;

        public C0006a(List list) {
            this.a = list;
        }

        public void a(int i) {
            a.this.b.g(this.a, i);
            nj.a.a().b(new e0(i));
            a.this.dismiss();
        }
    }

    @Override // android.widget.PopupWindow
    public void showAsDropDown(View view) {
        Rect rect = new Rect();
        view.getGlobalVisibleRect(rect);
        setHeight((view.getResources().getDisplayMetrics().heightPixels - rect.bottom) + 100);
        super.showAsDropDown(view);
    }

    public a(Context context, List<VideoDownloadEntity> list, int i) {
        super(context);
        this.c = new ArrayList();
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.pop_layout_video_detail_land_tv_set_num, (ViewGroup) null);
        viewInflate.findViewById(R.id.ll_sort).setVisibility(8);
        RecyclerView recyclerView = (RecyclerView) viewInflate.findViewById(R.id.rv_list);
        this.a = recyclerView;
        recyclerView.setLayoutManager(new GridLayoutManager(context, 4));
        this.a.addItemDecoration(new HorizontalItemFourDecoration((int) context.getResources().getDimension(R.dimen.dp_2), context));
        for (int i2 = 0; i2 < list.size(); i2++) {
            if (i == i2) {
                list.get(i2).setCheck(true);
            } else {
                list.get(i2).setCheck(false);
            }
        }
        TvAndComicLandDownnloadAdapter tvAndComicLandDownnloadAdapter = new TvAndComicLandDownnloadAdapter(context, this.c);
        this.b = tvAndComicLandDownnloadAdapter;
        this.a.setAdapter(tvAndComicLandDownnloadAdapter);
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
        this.b.g(list, i);
        this.a.scrollToPosition(i);
        this.b.f(new C0006a(list));
    }
}
