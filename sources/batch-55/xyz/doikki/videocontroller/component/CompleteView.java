package xyz.doikki.videocontroller.component;

import an.c;
import android.app.Activity;
import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import xyz.doikki.videocontroller.R;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public class CompleteView extends FrameLayout implements xm.b {
    public xm.a a;
    public final ImageView b;

    public class a implements View.OnClickListener {
        public a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            CompleteView.this.a.replay(true);
        }
    }

    public class b implements View.OnClickListener {
        public b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            Activity activityL;
            if (!CompleteView.this.a.isFullScreen() || (activityL = c.l(CompleteView.this.getContext())) == null || activityL.isFinishing()) {
                return;
            }
            activityL.setRequestedOrientation(1);
            CompleteView.this.a.stopFullScreen();
        }
    }

    public CompleteView(@NonNull Context context) {
        super(context);
        setVisibility(8);
        LayoutInflater.from(getContext()).inflate(R.layout.dkplayer_layout_complete_view, (ViewGroup) this, true);
        findViewById(R.id.iv_replay).setOnClickListener(new a());
        ImageView imageView = (ImageView) findViewById(R.id.stop_fullscreen);
        this.b = imageView;
        imageView.setOnClickListener(new b());
        setClickable(true);
    }

    @Override // xm.b
    public void a(boolean z2) {
    }

    @Override // xm.b
    public void d(boolean z2, Animation animation) {
    }

    @Override // xm.b
    public void f(int i, int i2) {
    }

    @Override // xm.b
    public View getView() {
        return this;
    }

    @Override // xm.b
    public void e(@NonNull xm.a aVar) {
        this.a = aVar;
    }

    @Override // xm.b
    public void onPlayStateChanged(int i) {
        if (i != 5) {
            setVisibility(8);
            return;
        }
        setVisibility(0);
        this.b.setVisibility(this.a.isFullScreen() ? 0 : 8);
        bringToFront();
    }

    @Override // xm.b
    public void onPlayerStateChanged(int i) {
        if (i == 11) {
            this.b.setVisibility(0);
        } else if (i == 10) {
            this.b.setVisibility(8);
        }
        Activity activityL = c.l(getContext());
        if (activityL == null || !this.a.hasCutout()) {
            return;
        }
        int requestedOrientation = activityL.getRequestedOrientation();
        int cutoutHeight = this.a.getCutoutHeight();
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.b.getLayoutParams();
        if (requestedOrientation == 1) {
            layoutParams.setMargins(0, 0, 0, 0);
        } else if (requestedOrientation == 0) {
            layoutParams.setMargins(cutoutHeight, 0, 0, 0);
        } else if (requestedOrientation == 8) {
            layoutParams.setMargins(0, 0, 0, 0);
        }
    }

    public CompleteView(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        setVisibility(8);
        LayoutInflater.from(getContext()).inflate(R.layout.dkplayer_layout_complete_view, (ViewGroup) this, true);
        findViewById(R.id.iv_replay).setOnClickListener(new a());
        ImageView imageView = (ImageView) findViewById(R.id.stop_fullscreen);
        this.b = imageView;
        imageView.setOnClickListener(new b());
        setClickable(true);
    }

    public CompleteView(@NonNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        setVisibility(8);
        LayoutInflater.from(getContext()).inflate(R.layout.dkplayer_layout_complete_view, (ViewGroup) this, true);
        findViewById(R.id.iv_replay).setOnClickListener(new a());
        ImageView imageView = (ImageView) findViewById(R.id.stop_fullscreen);
        this.b = imageView;
        imageView.setOnClickListener(new b());
        setClickable(true);
    }
}
