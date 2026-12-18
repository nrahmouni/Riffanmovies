package xyz.doikki.videocontroller.component;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import xm.c;
import xyz.doikki.videocontroller.R;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public class GestureView extends FrameLayout implements c {
    public xm.a a;
    public final ImageView b;
    public final ProgressBar c;
    public final TextView d;
    public final LinearLayout e;

    public class a extends AnimatorListenerAdapter {
        public a() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            super.onAnimationEnd(animator);
            GestureView.this.e.setVisibility(8);
        }
    }

    public GestureView(@NonNull Context context) {
        super(context);
        setVisibility(8);
        LayoutInflater.from(getContext()).inflate(R.layout.dkplayer_layout_gesture_control_view, (ViewGroup) this, true);
        this.b = (ImageView) findViewById(R.id.iv_icon);
        this.c = (ProgressBar) findViewById(R.id.pro_percent);
        this.d = (TextView) findViewById(R.id.tv_percent);
        this.e = (LinearLayout) findViewById(R.id.center_container);
    }

    public void a(boolean z) {
    }

    public void d(boolean z, Animation animation) {
    }

    public void f(int i, int i2) {
    }

    public View getView() {
        return this;
    }

    public void onPlayerStateChanged(int i) {
    }

    public void b(int i) {
        this.c.setVisibility(0);
        if (i <= 0) {
            this.b.setImageResource(R.drawable.dkplayer_ic_action_volume_off);
        } else {
            this.b.setImageResource(R.drawable.dkplayer_ic_action_volume_up);
        }
        this.d.setText(i + "%");
        this.c.setProgress(i);
    }

    public void c(int i, int i2, int i3) {
        this.c.setVisibility(8);
        if (i > i2) {
            this.b.setImageResource(R.drawable.dkplayer_ic_action_fast_forward);
        } else {
            this.b.setImageResource(R.drawable.dkplayer_ic_action_fast_rewind);
        }
        this.d.setText(String.format("%s/%s", an.c.m(i), an.c.m(i3)));
    }

    public void e(@NonNull xm.a aVar) {
        this.a = aVar;
    }

    public void g() {
        this.a.hide();
        this.e.setVisibility(0);
        this.e.setAlpha(1.0f);
    }

    public void h() {
        this.e.animate().alpha(0.0f).setDuration(300L).setListener(new a()).start();
    }

    public void i(int i) {
        this.c.setVisibility(0);
        this.b.setImageResource(R.drawable.dkplayer_ic_action_brightness);
        this.d.setText(i + "%");
        this.c.setProgress(i);
    }

    public void onPlayStateChanged(int i) {
        if (i == 0 || i == 8 || i == 1 || i == 2 || i == -1 || i == 5) {
            setVisibility(8);
        } else {
            setVisibility(0);
        }
    }

    public GestureView(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        setVisibility(8);
        LayoutInflater.from(getContext()).inflate(R.layout.dkplayer_layout_gesture_control_view, (ViewGroup) this, true);
        this.b = (ImageView) findViewById(R.id.iv_icon);
        this.c = (ProgressBar) findViewById(R.id.pro_percent);
        this.d = (TextView) findViewById(R.id.tv_percent);
        this.e = (LinearLayout) findViewById(R.id.center_container);
    }

    public GestureView(@NonNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        setVisibility(8);
        LayoutInflater.from(getContext()).inflate(R.layout.dkplayer_layout_gesture_control_view, (ViewGroup) this, true);
        this.b = (ImageView) findViewById(R.id.iv_icon);
        this.c = (ProgressBar) findViewById(R.id.pro_percent);
        this.d = (TextView) findViewById(R.id.tv_percent);
        this.e = (LinearLayout) findViewById(R.id.center_container);
    }
}
