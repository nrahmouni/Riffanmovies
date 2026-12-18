package com.mgs.carparking.widgets.dialog;

import ak.p;
import ak.r;
import android.app.Activity;
import android.content.Context;
import android.graphics.Rect;
import android.media.AudioManager;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.PopupWindow;
import android.widget.SeekBar;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import chuangyuan.ycj.videolibrary.widget.VideoPlayerView;
import com.esmoviecine.movie_es.R;
import com.mgs.carparking.dbtable.VideoCollectionEntry;
import com.mgs.carparking.model.VIDEOPLAYDETAILVIEWMODEL;
import com.mgs.carparking.netbean.RecommandVideosEntity;
import com.mgs.carparking.ui.homecontent.videodetail.VideoPlayDetailActivity;
import com.opensource.svgaplayer.proto.ShapeEntity;
import me.goldze.mvvmhabit.base.BaseApplication;

/* JADX INFO: compiled from: VideoDetailSetMorePop.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public class f extends PopupWindow implements View.OnClickListener {
    public Context a;
    public VideoPlayDetailActivity b;
    public RecommandVideosEntity c;
    public int d;
    public LinearLayout e;
    public LinearLayout f;
    public LinearLayout g;
    public ImageView h;
    public TextView i;
    public TextView j;
    public TextView k;
    public TextView l;
    public VIDEOPLAYDETAILVIEWMODEL m;
    public VideoPlayerView n;
    public SeekBar o;
    public SeekBar p;
    public AudioManager q;
    public int r;
    public int s;
    public float t;
    public com.mgs.carparking.widgets.dialog.c u;
    public sa.k v;
    public String w;

    /* JADX INFO: compiled from: VideoDetailSetMorePop.java */
    public class a implements SeekBar.OnSeekBarChangeListener {
        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onStartTrackingTouch(SeekBar seekBar) {
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onStopTrackingTouch(SeekBar seekBar) {
        }

        public a() {
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onProgressChanged(SeekBar seekBar, int i, boolean z) {
            f.this.q.setStreamVolume(3, (i * f.this.r) / 100, 4);
        }
    }

    /* JADX INFO: compiled from: VideoDetailSetMorePop.java */
    public class b implements SeekBar.OnSeekBarChangeListener {
        public final /* synthetic */ Context a;

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onStartTrackingTouch(SeekBar seekBar) {
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onStopTrackingTouch(SeekBar seekBar) {
        }

        public b(Context context) {
            this.a = context;
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onProgressChanged(SeekBar seekBar, int i, boolean z) {
            f.this.g(this.a, i);
        }
    }

    /* JADX INFO: compiled from: VideoDetailSetMorePop.java */
    public class c implements com.mgs.carparking.widgets.dialog.c.d {
        public c() {
        }

        public void a(String str, String str2) {
            f.this.u.dismiss();
            f.this.m.P(1, str, str2, f.this.c.getId(), f.this.d, ShapeEntity.ShapeArgs.DEFAULT_D);
        }
    }

    public void g(Context context, int i) {
        Window window = ((Activity) context).getWindow();
        WindowManager.LayoutParams attributes = window.getAttributes();
        if (i == -1) {
            attributes.screenBrightness = -1.0f;
        } else {
            if (i <= 0) {
                i = 1;
            }
            attributes.screenBrightness = i / 255.0f;
        }
        window.setAttributes(attributes);
    }

    @Override // android.widget.PopupWindow
    public void showAsDropDown(View view) {
        Rect rect = new Rect();
        view.getGlobalVisibleRect(rect);
        setHeight((view.getResources().getDisplayMetrics().heightPixels - rect.bottom) + 100);
        super.showAsDropDown(view);
    }

    public f(VideoPlayDetailActivity videoPlayDetailActivity, Context context, RecommandVideosEntity recommandVideosEntity, VIDEOPLAYDETAILVIEWMODEL videoplaydetailviewmodel, VideoPlayerView videoPlayerView, com.mgs.carparking.widgets.dialog.c cVar, int i, String str) {
        super(context);
        this.s = -1;
        this.t = -1.0f;
        this.b = videoPlayDetailActivity;
        this.a = context;
        this.c = recommandVideosEntity;
        this.m = videoplaydetailviewmodel;
        this.n = videoPlayerView;
        this.u = cVar;
        this.d = i;
        this.w = str;
        AudioManager audioManager = (AudioManager) context.getSystemService("audio");
        this.q = audioManager;
        this.r = audioManager.getStreamMaxVolume(3);
        this.s = this.q.getStreamVolume(3);
        float f = videoPlayDetailActivity.getWindow().getAttributes().screenBrightness;
        this.t = f;
        if (f <= 0.0f) {
            this.t = 0.5f;
        } else if (f < 0.01f) {
            this.t = 0.01f;
        }
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.pop_layout_video_detail_set_more, (ViewGroup) null);
        this.e = (LinearLayout) viewInflate.findViewById(R.id.ll_collection);
        this.f = (LinearLayout) viewInflate.findViewById(R.id.ll_feedback);
        this.g = (LinearLayout) viewInflate.findViewById(R.id.ll_skip);
        this.h = (ImageView) viewInflate.findViewById(R.id.iv_collection);
        this.i = (TextView) viewInflate.findViewById(R.id.tv_normal);
        this.j = (TextView) viewInflate.findViewById(R.id.tv_fill);
        this.k = (TextView) viewInflate.findViewById(R.id.tv_size_16);
        this.l = (TextView) viewInflate.findViewById(R.id.tv_size_4);
        this.o = (SeekBar) viewInflate.findViewById(R.id.seekBarVolume);
        this.p = (SeekBar) viewInflate.findViewById(R.id.seekBarBright);
        this.e.setOnClickListener(this);
        this.f.setOnClickListener(this);
        this.g.setOnClickListener(this);
        this.i.setOnClickListener(this);
        this.j.setOnClickListener(this);
        this.k.setOnClickListener(this);
        this.l.setOnClickListener(this);
        if (((Boolean) videoplaydetailviewmodel.B.get()).booleanValue()) {
            this.h.setImageResource(R.drawable.ic_video_land_collection_select);
        } else {
            this.h.setImageResource(R.drawable.ic_video_land_collection);
        }
        if (videoPlayerView.getResizeMode() == 4) {
            this.i.setTextColor(context.getResources().getColor(R.color.color_42BD56));
        } else if (videoPlayerView.getResizeMode() == 3) {
            this.j.setTextColor(context.getResources().getColor(R.color.color_42BD56));
        } else if (videoPlayerView.getResizeMode() == 0) {
            this.k.setTextColor(context.getResources().getColor(R.color.color_42BD56));
        } else if (videoPlayerView.getResizeMode() == 1) {
            this.l.setTextColor(context.getResources().getColor(R.color.color_42BD56));
        }
        this.o.setProgress((this.s * 100) / this.r);
        this.p.setProgress((int) (this.t * 255.0f));
        this.o.setOnSeekBarChangeListener(new a());
        this.p.setOnSeekBarChangeListener(new b(context));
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

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        switch (view.getId()) {
            case R.id.ll_collection /* 2131362745 */:
                if (!((Boolean) this.m.B.get()).booleanValue()) {
                    this.m.B.set(Boolean.TRUE);
                    this.m.A.set(ContextCompat.getDrawable(BaseApplication.getInstance(), R.drawable.ic_video_land_collection_select));
                    this.h.setImageResource(R.drawable.ic_video_land_collection_select);
                    VideoCollectionEntry videoCollectionEntry = new VideoCollectionEntry();
                    videoCollectionEntry.setId(this.c.getId());
                    videoCollectionEntry.setType_pid(this.c.getType_pid());
                    videoCollectionEntry.setVod_pic(this.c.getVod_pic());
                    this.m.b1(videoCollectionEntry, this.c.getType_id());
                } else {
                    p.b(r.a().getResources().getString(R.string.str_collection_can_cancel));
                }
                break;
            case R.id.ll_feedback /* 2131362748 */:
                dismiss();
                com.mgs.carparking.widgets.dialog.c cVar = new com.mgs.carparking.widgets.dialog.c(this.b, this.c, this.w);
                this.u = cVar;
                cVar.showAtLocation(this.j, 0, 0, 0);
                this.u.j(new c());
                break;
            case R.id.ll_skip /* 2131362761 */:
                dismiss();
                sa.k kVar = new sa.k(this.b, this.a, this.c.getId());
                this.v = kVar;
                kVar.showAtLocation(this.j, 5, 0, 0);
                break;
            case R.id.tv_fill /* 2131363576 */:
                if (this.n.getResizeMode() == 3) {
                    this.i.setTextColor(this.a.getResources().getColor(R.color.white));
                    this.j.setTextColor(this.a.getResources().getColor(R.color.white));
                    this.k.setTextColor(this.a.getResources().getColor(R.color.white));
                    this.l.setTextColor(this.a.getResources().getColor(R.color.white));
                    this.n.setResizeMode(4);
                } else {
                    this.i.setTextColor(this.a.getResources().getColor(R.color.white));
                    this.j.setTextColor(this.a.getResources().getColor(R.color.color_42BD56));
                    this.k.setTextColor(this.a.getResources().getColor(R.color.white));
                    this.l.setTextColor(this.a.getResources().getColor(R.color.white));
                    this.n.setResizeMode(3);
                }
                break;
            case R.id.tv_normal /* 2131363598 */:
                if (this.n.getResizeMode() == 4) {
                    this.i.setTextColor(this.a.getResources().getColor(R.color.white));
                    this.j.setTextColor(this.a.getResources().getColor(R.color.white));
                    this.k.setTextColor(this.a.getResources().getColor(R.color.white));
                    this.l.setTextColor(this.a.getResources().getColor(R.color.white));
                    this.n.setResizeMode(4);
                } else {
                    this.i.setTextColor(this.a.getResources().getColor(R.color.color_42BD56));
                    this.j.setTextColor(this.a.getResources().getColor(R.color.white));
                    this.k.setTextColor(this.a.getResources().getColor(R.color.white));
                    this.l.setTextColor(this.a.getResources().getColor(R.color.white));
                    this.n.setResizeMode(4);
                }
                break;
            case R.id.tv_size_16 /* 2131363616 */:
                if (this.n.getResizeMode() == 0) {
                    this.i.setTextColor(this.a.getResources().getColor(R.color.white));
                    this.j.setTextColor(this.a.getResources().getColor(R.color.white));
                    this.k.setTextColor(this.a.getResources().getColor(R.color.white));
                    this.l.setTextColor(this.a.getResources().getColor(R.color.white));
                    this.n.setResizeMode(4);
                } else {
                    this.i.setTextColor(this.a.getResources().getColor(R.color.white));
                    this.j.setTextColor(this.a.getResources().getColor(R.color.white));
                    this.k.setTextColor(this.a.getResources().getColor(R.color.color_42BD56));
                    this.l.setTextColor(this.a.getResources().getColor(R.color.white));
                    this.n.setResizeMode(0);
                }
                break;
            case R.id.tv_size_4 /* 2131363617 */:
                if (this.n.getResizeMode() == 1) {
                    this.i.setTextColor(this.a.getResources().getColor(R.color.white));
                    this.j.setTextColor(this.a.getResources().getColor(R.color.white));
                    this.k.setTextColor(this.a.getResources().getColor(R.color.white));
                    this.l.setTextColor(this.a.getResources().getColor(R.color.white));
                    this.n.setResizeMode(4);
                } else {
                    this.i.setTextColor(this.a.getResources().getColor(R.color.white));
                    this.j.setTextColor(this.a.getResources().getColor(R.color.white));
                    this.k.setTextColor(this.a.getResources().getColor(R.color.white));
                    this.l.setTextColor(this.a.getResources().getColor(R.color.color_42BD56));
                    this.n.setResizeMode(1);
                }
                break;
        }
    }
}
