package sa;

import ak.p;
import ak.r;
import android.content.Context;
import android.graphics.Rect;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.PopupWindow;
import android.widget.SeekBar;
import android.widget.TextView;
import com.mgs.carparking.db.VideoSkipDao;
import com.mgs.carparking.dbtable.VideoSkipEntry;
import com.mgs.carparking.ui.homecontent.videodetail.VideoPlayDetailActivity;
import j9.f0;
import java.util.ArrayList;
import org.chromium.net.R;

/* JADX INFO: compiled from: VideoDetailSkipHeadAndEndPop.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public class k extends PopupWindow implements View.OnClickListener {
    public Context a;
    public TextView b;
    public TextView c;
    public SeekBar d;
    public SeekBar e;
    public Button f;
    public Button g;
    public int h;

    /* JADX INFO: compiled from: VideoDetailSkipHeadAndEndPop.java */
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
            k.this.b.setText(i + "");
        }
    }

    /* JADX INFO: compiled from: VideoDetailSkipHeadAndEndPop.java */
    public class b implements SeekBar.OnSeekBarChangeListener {
        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onStartTrackingTouch(SeekBar seekBar) {
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onStopTrackingTouch(SeekBar seekBar) {
        }

        public b() {
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onProgressChanged(SeekBar seekBar, int i, boolean z) {
            k.this.c.setText(i + "");
        }
    }

    /* JADX INFO: compiled from: VideoDetailSkipHeadAndEndPop.java */
    public class c implements View.OnClickListener {
        public c() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            k.this.dismiss();
        }
    }

    /* JADX INFO: compiled from: VideoDetailSkipHeadAndEndPop.java */
    public class d implements View.OnClickListener {
        public final /* synthetic */ int a;

        public d(int i) {
            this.a = i;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (Integer.parseInt(k.this.b.getText().toString()) > 0 || Integer.parseInt(k.this.c.getText().toString()) > 0) {
                VideoSkipEntry videoSkipEntry = new VideoSkipEntry();
                videoSkipEntry.setId(this.a);
                videoSkipEntry.setProgress_head(Integer.parseInt(k.this.b.getText().toString()));
                videoSkipEntry.setProgress_end(Integer.parseInt(k.this.c.getText().toString()));
                VideoSkipDao.getInstance().insertSkipVideo(videoSkipEntry);
                nj.a.a().b(new f0(videoSkipEntry));
                p.b(r.a().getResources().getString(R.string.str_setting_sucess));
            } else {
                if (VideoSkipDao.getInstance().isExist(this.a)) {
                    VideoSkipDao.getInstance().deleteSkipVideoById(this.a);
                }
                nj.a.a().b(new f0(null));
            }
            k.this.dismiss();
        }
    }

    @Override // android.widget.PopupWindow
    public void showAsDropDown(View view) {
        Rect rect = new Rect();
        view.getGlobalVisibleRect(rect);
        setHeight((view.getResources().getDisplayMetrics().heightPixels - rect.bottom) + 100);
        super.showAsDropDown(view);
    }

    public k(VideoPlayDetailActivity videoPlayDetailActivity, Context context, int i) {
        super(context);
        this.a = context;
        this.h = i;
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.pop_layout_video_detail_skip_head_end, (ViewGroup) null);
        this.b = (TextView) viewInflate.findViewById(R.id.tv_head);
        this.c = (TextView) viewInflate.findViewById(R.id.tv_end);
        this.d = (SeekBar) viewInflate.findViewById(R.id.seekBarHead);
        this.e = (SeekBar) viewInflate.findViewById(R.id.seekBarEnd);
        this.f = (Button) viewInflate.findViewById(R.id.btn_cancel);
        this.g = (Button) viewInflate.findViewById(R.id.bt_sure);
        ArrayList arrayListQueryItemSkipVideo = VideoSkipDao.getInstance().queryItemSkipVideo(i);
        if (arrayListQueryItemSkipVideo.size() > 0) {
            this.d.setProgress(((VideoSkipEntry) arrayListQueryItemSkipVideo.get(0)).getProgress_head());
            this.e.setProgress(((VideoSkipEntry) arrayListQueryItemSkipVideo.get(0)).getProgress_end());
            this.b.setText(((VideoSkipEntry) arrayListQueryItemSkipVideo.get(0)).getProgress_head() + "");
            this.c.setText(((VideoSkipEntry) arrayListQueryItemSkipVideo.get(0)).getProgress_end() + "");
        }
        this.d.setOnSeekBarChangeListener(new a());
        this.e.setOnSeekBarChangeListener(new b());
        this.f.setOnClickListener(new c());
        this.g.setOnClickListener(new d(i));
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
        view.getId();
    }
}
