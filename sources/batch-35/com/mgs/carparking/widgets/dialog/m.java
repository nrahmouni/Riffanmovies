package com.mgs.carparking.widgets.dialog;

import ak.o;
import ak.p;
import ak.r;
import android.content.Context;
import android.graphics.Rect;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.PopupWindow;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.mgs.carparking.netbean.RecommandVideosEntity;
import com.mgs.carparking.netbean.VodFeedbackEntry;
import com.vungle.mediation.R;
import da.l0;
import da.s;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: compiled from: VideoFeedbackPop.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public class m extends PopupWindow {
    public ImageView a;
    public TextView b;
    public EditText c;
    public Context d;
    public RecyclerView e;
    public List<VodFeedbackEntry> f;
    public FeedbackTagVertalAdapter g;
    public String h;
    public String i;
    public e j;
    public RecommandVideosEntity k;
    public String l;

    /* JADX INFO: compiled from: VideoFeedbackPop.java */
    public class a implements View.OnClickListener {
        public a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            s.c(m.this.c);
        }
    }

    /* JADX INFO: compiled from: VideoFeedbackPop.java */
    public class b implements View.OnClickListener {
        public b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            m.this.dismiss();
        }
    }

    /* JADX INFO: compiled from: VideoFeedbackPop.java */
    public class c implements FeedbackTagVertalAdapter.c {
        public final /* synthetic */ Context a;

        public c(Context context) {
            this.a = context;
        }

        @Override // com.mgs.carparking.widgets.dialog.FeedbackTagVertalAdapter.c
        public void a(int i) {
            m.this.g.g(m.this.f, i);
            m.this.b.setTextColor(this.a.getResources().getColor(R.color.white));
            m.this.b.setBackground(this.a.getResources().getDrawable(R.drawable.bg_video_detail_land_feedback_submit_selector));
        }
    }

    /* JADX INFO: compiled from: VideoFeedbackPop.java */
    public class d implements View.OnClickListener {
        public final /* synthetic */ RecommandVideosEntity a;
        public final /* synthetic */ String b;

        public d(RecommandVideosEntity recommandVideosEntity, String str) {
            this.a = recommandVideosEntity;
            this.b = str;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (m.this.f.size() > 0) {
                for (VodFeedbackEntry vodFeedbackEntry : m.this.f) {
                    if (vodFeedbackEntry.isCheck()) {
                        m.this.h = vodFeedbackEntry.getTitle();
                    }
                }
            }
            if (o.b(m.this.h)) {
                p.b(m.this.d.getResources().getString(R.string.str_tip_not_label));
                return;
            }
            m mVar = m.this;
            mVar.i = mVar.c.getText().toString().trim();
            if (o.b(m.this.i)) {
                p.b(r.a().getResources().getString(R.string.str_write_content));
                return;
            }
            RecommandVideosEntity recommandVideosEntity = this.a;
            if (recommandVideosEntity != null) {
                if (recommandVideosEntity.getType_pid() == 1) {
                    if (m.this.j != null) {
                        m.this.j.a(m.this.h, this.a.getVod_name() + " " + m.this.i);
                        return;
                    }
                    return;
                }
                if (m.this.j != null) {
                    m.this.j.a(m.this.h, this.a.getVod_name() + " " + this.b + " " + m.this.i);
                }
            }
        }
    }

    /* JADX INFO: compiled from: VideoFeedbackPop.java */
    public interface e {
        void a(String str, String str2);
    }

    public void k(e eVar) {
        this.j = eVar;
    }

    @Override // android.widget.PopupWindow
    public void showAsDropDown(View view) {
        Rect rect = new Rect();
        view.getGlobalVisibleRect(rect);
        setHeight((view.getResources().getDisplayMetrics().heightPixels - rect.bottom) + 100);
        super.showAsDropDown(view);
    }

    public m(Context context, RecommandVideosEntity recommandVideosEntity, String str) {
        super(context);
        this.f = new ArrayList();
        this.h = "";
        this.i = "";
        this.d = context;
        this.k = recommandVideosEntity;
        this.l = str;
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.pop_layout_feedback_video, (ViewGroup) null);
        this.a = (ImageView) viewInflate.findViewById(R.id.iv_feedback_close);
        this.b = (TextView) viewInflate.findViewById(R.id.tv_feedback_submit);
        this.c = (EditText) viewInflate.findViewById(R.id.et_input);
        this.e = (RecyclerView) viewInflate.findViewById(R.id.rv_list);
        RelativeLayout relativeLayout = (RelativeLayout) viewInflate.findViewById(R.id.rl_top);
        this.e.setLayoutManager(new GridLayoutManager(context, 1));
        relativeLayout.setOnClickListener(new a());
        this.a.setOnClickListener(new b());
        if (!o.b(l0.V())) {
            for (String str2 : Arrays.asList(l0.V().split(","))) {
                VodFeedbackEntry vodFeedbackEntry = new VodFeedbackEntry();
                vodFeedbackEntry.setTitle(str2);
                this.f.add(vodFeedbackEntry);
            }
        }
        FeedbackTagVertalAdapter feedbackTagVertalAdapter = new FeedbackTagVertalAdapter(context, this.f);
        this.g = feedbackTagVertalAdapter;
        this.e.setAdapter(feedbackTagVertalAdapter);
        this.g.f(new c(context));
        this.b.setOnClickListener(new d(recommandVideosEntity, str));
        setContentView(viewInflate);
        setWidth(-1);
        setHeight(-1);
        setTouchable(true);
        setOutsideTouchable(true);
        setFocusable(true);
        setBackgroundDrawable(context.getResources().getDrawable(R.color.popupwindow_background1));
    }
}
