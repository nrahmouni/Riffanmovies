package sa;

import android.app.Activity;
import android.content.Context;
import android.graphics.Rect;
import android.media.AudioManager;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.PopupWindow;
import android.widget.SeekBar;
import android.widget.TextView;
import chuangyuan.ycj.videolibrary.widget.VideoPlayerView;
import com.esmoviecine.movie_es.R;
import com.mgs.carparking.ui.mine.DownloadVideoPlayActivity;

/* JADX INFO: compiled from: VideoDownloadSetMorePop.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public class l extends PopupWindow implements View.OnClickListener {
    public Context a;
    public DownloadVideoPlayActivity b;
    public TextView c;
    public TextView d;
    public TextView e;
    public TextView f;
    public VideoPlayerView g;
    public SeekBar h;
    public SeekBar i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public AudioManager f60j;
    public int k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f61l;
    public float m;

    /* JADX INFO: compiled from: VideoDownloadSetMorePop.java */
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
            l.this.f60j.setStreamVolume(3, (i * l.this.k) / 100, 4);
        }
    }

    /* JADX INFO: compiled from: VideoDownloadSetMorePop.java */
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
            l.this.c(this.a, i);
        }
    }

    public void c(Context context, int i) {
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

    public l(DownloadVideoPlayActivity downloadVideoPlayActivity, Context context, VideoPlayerView videoPlayerView) {
        super(context);
        this.f61l = -1;
        this.m = -1.0f;
        this.b = downloadVideoPlayActivity;
        this.a = context;
        this.g = videoPlayerView;
        AudioManager audioManager = (AudioManager) context.getSystemService("audio");
        this.f60j = audioManager;
        this.k = audioManager.getStreamMaxVolume(3);
        this.f61l = this.f60j.getStreamVolume(3);
        float f = downloadVideoPlayActivity.getWindow().getAttributes().screenBrightness;
        this.m = f;
        if (f <= 0.0f) {
            this.m = 0.5f;
        } else if (f < 0.01f) {
            this.m = 0.01f;
        }
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.pop_layout_video_download_set_more, (ViewGroup) null);
        this.c = (TextView) viewInflate.findViewById(R.id.tv_normal);
        this.d = (TextView) viewInflate.findViewById(R.id.tv_fill);
        this.e = (TextView) viewInflate.findViewById(R.id.tv_size_16);
        this.f = (TextView) viewInflate.findViewById(R.id.tv_size_4);
        this.h = (SeekBar) viewInflate.findViewById(R.id.seekBarVolume);
        this.i = (SeekBar) viewInflate.findViewById(R.id.seekBarBright);
        this.c.setOnClickListener(this);
        this.d.setOnClickListener(this);
        this.e.setOnClickListener(this);
        this.f.setOnClickListener(this);
        if (videoPlayerView.getResizeMode() == 4) {
            this.c.setTextColor(context.getResources().getColor(R.color.color_42BD56));
        } else if (videoPlayerView.getResizeMode() == 2) {
            this.d.setTextColor(context.getResources().getColor(R.color.color_42BD56));
        } else if (videoPlayerView.getResizeMode() == 0) {
            this.e.setTextColor(context.getResources().getColor(R.color.color_42BD56));
        } else if (videoPlayerView.getResizeMode() == 1) {
            this.f.setTextColor(context.getResources().getColor(R.color.color_42BD56));
        }
        this.h.setProgress((this.f61l * 100) / this.k);
        this.i.setProgress((int) (this.m * 255.0f));
        this.h.setOnSeekBarChangeListener(new a());
        this.i.setOnSeekBarChangeListener(new b(context));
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
            case R.id.tv_fill /* 2131363576 */:
                if (this.g.getResizeMode() == 3) {
                    this.c.setTextColor(this.a.getResources().getColor(R.color.white));
                    this.d.setTextColor(this.a.getResources().getColor(R.color.white));
                    this.e.setTextColor(this.a.getResources().getColor(R.color.white));
                    this.f.setTextColor(this.a.getResources().getColor(R.color.white));
                    this.g.setResizeMode(4);
                } else {
                    this.c.setTextColor(this.a.getResources().getColor(R.color.white));
                    this.d.setTextColor(this.a.getResources().getColor(R.color.color_42BD56));
                    this.e.setTextColor(this.a.getResources().getColor(R.color.white));
                    this.f.setTextColor(this.a.getResources().getColor(R.color.white));
                    this.g.setResizeMode(3);
                }
                break;
            case R.id.tv_normal /* 2131363598 */:
                if (this.g.getResizeMode() == 4) {
                    this.c.setTextColor(this.a.getResources().getColor(R.color.white));
                    this.d.setTextColor(this.a.getResources().getColor(R.color.white));
                    this.e.setTextColor(this.a.getResources().getColor(R.color.white));
                    this.f.setTextColor(this.a.getResources().getColor(R.color.white));
                    this.g.setResizeMode(4);
                } else {
                    this.c.setTextColor(this.a.getResources().getColor(R.color.color_42BD56));
                    this.d.setTextColor(this.a.getResources().getColor(R.color.white));
                    this.e.setTextColor(this.a.getResources().getColor(R.color.white));
                    this.f.setTextColor(this.a.getResources().getColor(R.color.white));
                    this.g.setResizeMode(4);
                }
                break;
            case R.id.tv_size_16 /* 2131363616 */:
                if (this.g.getResizeMode() == 0) {
                    this.c.setTextColor(this.a.getResources().getColor(R.color.white));
                    this.d.setTextColor(this.a.getResources().getColor(R.color.white));
                    this.e.setTextColor(this.a.getResources().getColor(R.color.white));
                    this.f.setTextColor(this.a.getResources().getColor(R.color.white));
                    this.g.setResizeMode(4);
                } else {
                    this.c.setTextColor(this.a.getResources().getColor(R.color.white));
                    this.d.setTextColor(this.a.getResources().getColor(R.color.white));
                    this.e.setTextColor(this.a.getResources().getColor(R.color.color_42BD56));
                    this.f.setTextColor(this.a.getResources().getColor(R.color.white));
                    this.g.setResizeMode(0);
                }
                break;
            case R.id.tv_size_4 /* 2131363617 */:
                if (this.g.getResizeMode() == 1) {
                    this.c.setTextColor(this.a.getResources().getColor(R.color.white));
                    this.d.setTextColor(this.a.getResources().getColor(R.color.white));
                    this.e.setTextColor(this.a.getResources().getColor(R.color.white));
                    this.f.setTextColor(this.a.getResources().getColor(R.color.white));
                    this.g.setResizeMode(4);
                } else {
                    this.c.setTextColor(this.a.getResources().getColor(R.color.white));
                    this.d.setTextColor(this.a.getResources().getColor(R.color.white));
                    this.e.setTextColor(this.a.getResources().getColor(R.color.white));
                    this.f.setTextColor(this.a.getResources().getColor(R.color.color_42BD56));
                    this.g.setResizeMode(1);
                }
                break;
        }
    }
}
