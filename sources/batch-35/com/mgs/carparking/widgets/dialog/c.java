package com.mgs.carparking.widgets.dialog;

import ak.o;
import ak.p;
import android.content.Context;
import android.graphics.Rect;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.PopupWindow;
import android.widget.TextView;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.mgs.carparking.netbean.RecommandVideosEntity;
import com.mgs.carparking.netbean.VodFeedbackEntry;
import com.vungle.mediation.R;
import da.l0;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: compiled from: VideoDetailLandFeedbackPop.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public class c extends PopupWindow {
    public EditText a;
    public TextView b;
    public TextView c;
    public RecyclerView d;
    public FeedbackTagAdapter e;
    public List<VodFeedbackEntry> f;
    public String g;
    public String h;
    public d i;
    public RecommandVideosEntity j;

    /* JADX INFO: compiled from: VideoDetailLandFeedbackPop.java */
    public class a implements View.OnClickListener {
        public a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            c.this.dismiss();
        }
    }

    /* JADX INFO: compiled from: VideoDetailLandFeedbackPop.java */
    public class b implements FeedbackTagAdapter.c {
        public final /* synthetic */ Context a;

        public b(Context context) {
            this.a = context;
        }

        public void a(int i) {
            c.this.e.g(c.this.f, i);
            c.this.b.setTextColor(this.a.getResources().getColor(R.color.white));
            c.this.b.setBackground(this.a.getResources().getDrawable(R.drawable.bg_video_detail_land_feedback_submit_selector));
        }
    }

    /* JADX INFO: renamed from: com.mgs.carparking.widgets.dialog.c$c, reason: collision with other inner class name */
    /* JADX INFO: compiled from: VideoDetailLandFeedbackPop.java */
    public class ViewOnClickListenerC0010c implements View.OnClickListener {
        public ViewOnClickListenerC0010c() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (c.this.f.size() > 0) {
                for (VodFeedbackEntry vodFeedbackEntry : c.this.f) {
                    if (vodFeedbackEntry.isCheck()) {
                        c.this.g = vodFeedbackEntry.getTitle();
                    }
                }
            }
            if (o.b(c.this.g)) {
                p.b("请选择标签");
                return;
            }
            c cVar = c.this;
            cVar.h = cVar.a.getText().toString().trim();
            if (c.this.i != null) {
                c.this.i.a(c.this.g, c.this.h);
            }
        }
    }

    /* JADX INFO: compiled from: VideoDetailLandFeedbackPop.java */
    public interface d {
        void a(String str, String str2);
    }

    public void j(d dVar) {
        this.i = dVar;
    }

    @Override // android.widget.PopupWindow
    public void showAsDropDown(View view) {
        Rect rect = new Rect();
        view.getGlobalVisibleRect(rect);
        setHeight((view.getResources().getDisplayMetrics().heightPixels - rect.bottom) + 100);
        super.showAsDropDown(view);
    }

    public c(Context context, RecommandVideosEntity recommandVideosEntity, String str) {
        super(context);
        this.f = new ArrayList();
        this.g = "";
        this.h = "";
        this.j = recommandVideosEntity;
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.pop_layout_video_detail_land_feedback, (ViewGroup) null);
        this.a = (EditText) viewInflate.findViewById(R.id.et_input);
        this.b = (TextView) viewInflate.findViewById(R.id.tv_feedback_submit);
        this.c = (TextView) viewInflate.findViewById(R.id.tv_title);
        RecyclerView recyclerView = (RecyclerView) viewInflate.findViewById(R.id.rv_list);
        this.d = recyclerView;
        recyclerView.setLayoutManager(new GridLayoutManager(context, 3));
        this.c.setOnClickListener(new a());
        if (!o.b(l0.V())) {
            for (String str2 : Arrays.asList(l0.V().split(","))) {
                VodFeedbackEntry vodFeedbackEntry = new VodFeedbackEntry();
                vodFeedbackEntry.setTitle(str2);
                this.f.add(vodFeedbackEntry);
            }
        }
        if (recommandVideosEntity != null) {
            if (recommandVideosEntity.getType_pid() == 1) {
                this.a.setText(recommandVideosEntity.getVod_name() + " ");
            } else {
                this.a.setText(recommandVideosEntity.getVod_name() + " " + str + " ");
            }
            EditText editText = this.a;
            editText.setSelection(editText.length());
        }
        FeedbackTagAdapter feedbackTagAdapter = new FeedbackTagAdapter(context, this.f);
        this.e = feedbackTagAdapter;
        this.d.setAdapter(feedbackTagAdapter);
        this.e.f(new b(context));
        this.b.setOnClickListener(new ViewOnClickListenerC0010c());
        setContentView(viewInflate);
        setWidth(-1);
        setHeight(-1);
        setTouchable(true);
        setOutsideTouchable(true);
        setFocusable(true);
        setBackgroundDrawable(context.getResources().getDrawable(R.color.translucent));
        getContentView().setSystemUiVisibility(5894);
        viewInflate.measure(0, 0);
        setSoftInputMode(3);
        update();
    }
}
