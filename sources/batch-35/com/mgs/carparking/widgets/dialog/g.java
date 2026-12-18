package com.mgs.carparking.widgets.dialog;

import ak.p;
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
import com.mgs.carparking.netbean.VideoSetSpeedEntry;
import com.vungle.mediation.R;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: VideoDetailSetSpeedPop.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public class g extends PopupWindow {
    public RecyclerView a;
    public VideoSetSpeedAdapter b;

    /* JADX INFO: compiled from: VideoDetailSetSpeedPop.java */
    public class a implements VideoSetSpeedAdapter.c {
        public final /* synthetic */ List a;
        public final /* synthetic */ t.a b;
        public final /* synthetic */ TextView c;

        public a(List list, t.a aVar, TextView textView) {
            this.a = list;
            this.b = aVar;
            this.c = textView;
        }

        @Override // com.mgs.carparking.widgets.dialog.VideoSetSpeedAdapter.c
        public void a(int i) {
            g.this.b.g(this.a, i);
            t.a aVar = this.b;
            if (aVar != null) {
                if (i == 0) {
                    aVar.a0(0.5f, 1.0f);
                    this.c.setText("0.5x");
                    p.b("0.5x");
                } else if (i == 1) {
                    aVar.a0(1.0f, 1.0f);
                    this.c.setText(r.a().getResources().getString(R.string.str_speed));
                    p.b("1.0x");
                } else if (i == 2) {
                    aVar.a0(1.25f, 1.0f);
                    this.c.setText("1.25x");
                    p.b("1.25x");
                } else if (i == 3) {
                    aVar.a0(1.5f, 1.0f);
                    this.c.setText("1.5x");
                    p.b("1.5x");
                } else if (i == 4) {
                    aVar.a0(2.0f, 1.0f);
                    this.c.setText("2.0x");
                    p.b("2.0x");
                }
                g.this.dismiss();
            }
        }
    }

    public List<VideoSetSpeedEntry> a() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new VideoSetSpeedEntry(1, "0.5x", false));
        arrayList.add(new VideoSetSpeedEntry(2, "1.0x", true));
        arrayList.add(new VideoSetSpeedEntry(3, "1.25x", false));
        arrayList.add(new VideoSetSpeedEntry(4, "1.5x", false));
        arrayList.add(new VideoSetSpeedEntry(5, "2.0x", false));
        return arrayList;
    }

    @Override // android.widget.PopupWindow
    public void showAsDropDown(View view) {
        Rect rect = new Rect();
        view.getGlobalVisibleRect(rect);
        setHeight((view.getResources().getDisplayMetrics().heightPixels - rect.bottom) + 100);
        super.showAsDropDown(view);
    }

    public g(Context context, t.a aVar, TextView textView) {
        super(context);
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.pop_layout_video_detail_set_speed, (ViewGroup) null);
        RecyclerView recyclerView = (RecyclerView) viewInflate.findViewById(R.id.rv_list);
        this.a = recyclerView;
        recyclerView.setLayoutManager(new LinearLayoutManager(context));
        List<VideoSetSpeedEntry> listA = a();
        VideoSetSpeedAdapter videoSetSpeedAdapter = new VideoSetSpeedAdapter(context, listA);
        this.b = videoSetSpeedAdapter;
        this.a.setAdapter(videoSetSpeedAdapter);
        this.b.f(new a(listA, aVar, textView));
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
    }
}
