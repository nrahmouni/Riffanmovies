package chuangyuan.ycj.videolibrary.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.AppCompatCheckBox;
import chuangyuan.ycj.videolibrary.R;

/* JADX INFO: compiled from: LockControlView.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public class c extends FrameLayout implements View.OnClickListener, s.a.a, s.a.b {
    public ExoDefaultTimeBar a;
    public AppCompatCheckBox b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public View f43c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final BaseView f44d;
    public boolean e;
    public View f;
    public View g;
    public final Runnable h;

    /* JADX INFO: compiled from: LockControlView.java */
    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (c.this.f44d.i()) {
                if (c.this.b.getVisibility() == 0) {
                    s.a.f(c.this.b, false).start();
                } else {
                    s.a.c(c.this.b).start();
                }
            }
        }
    }

    public void a(boolean z) {
        if (this.f44d.i()) {
            if (!z) {
                h(false);
                View view = this.g;
                if (view != null) {
                    s.a.f(view, true).start();
                }
                View view2 = this.f;
                if (view2 != null) {
                    s.a.d(view2, false);
                    return;
                }
                return;
            }
            g(0);
            h(true);
            View view3 = this.f;
            if (view3 != null) {
                s.a.c(view3).start();
            }
            View view4 = this.g;
            if (view4 != null) {
                s.a.c(view4).start();
            }
        }
    }

    public void b(long j, long j2, long j3) {
        if (this.a != null) {
            if ((this.f44d.i() && this.b.isChecked()) || this.e) {
                this.a.setPosition(j);
                this.a.setBufferedPosition(j2);
                this.a.setDuration(j3);
            }
        }
    }

    public boolean d() {
        AppCompatCheckBox appCompatCheckBox = this.b;
        return appCompatCheckBox != null && appCompatCheckBox.isChecked();
    }

    public void f() {
        removeCallbacks(this.h);
        this.f44d.getPlaybackControlView().L(this);
    }

    public void g(int i) {
        if (this.f43c != null) {
            if (this.f44d.i()) {
                if (this.b.isChecked() && i == 0) {
                    this.f44d.getPlaybackControlView().G();
                    this.f44d.t(8, true);
                }
                this.b.setVisibility(i);
                if (this.f44d.getAdRewardVisibilty()) {
                    this.b.setVisibility(8);
                }
            } else {
                this.b.setVisibility(8);
            }
            if (this.e) {
                this.a.setVisibility(i == 8 ? 0 : 8);
            } else {
                this.a.setVisibility(8);
            }
        }
    }

    public void h(boolean z) {
        if (this.f44d.i()) {
            if (this.b.isChecked()) {
                if (this.b.getTranslationX() == 0.0f) {
                    s.a.f(this.b, false).start();
                    return;
                } else {
                    s.a.c(this.b).start();
                    return;
                }
            }
            if (z) {
                s.a.c(this.b).start();
            } else if (this.b.getTag() == null) {
                s.a.f(this.b, false).start();
            } else {
                this.b.setTag(null);
            }
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        removeCallbacks(this.h);
        this.b.setTag(Boolean.TRUE);
        if (!this.b.isChecked()) {
            this.f44d.G();
            this.b.setTag(null);
            this.f44d.b.q();
            this.f44d.getPlaybackControlView().S();
            return;
        }
        this.f44d.K();
        this.f44d.a.setRequestedOrientation(14);
        this.f44d.getPlaybackControlView().T();
        if (this.f44d.b.p()) {
            return;
        }
        postDelayed(this.h, this.f44d.b.getControllerShowTimeoutMs());
    }

    public void setLockCheck(boolean z) {
        this.b.setChecked(z);
    }

    public void setOpenLock(boolean z) {
        this.b.setVisibility(z ? 0 : 8);
    }

    public void setProgress(boolean z) {
        this.e = z;
    }

    public c(@NonNull Context context, @Nullable AttributeSet attributeSet, int i, @NonNull BaseView baseView) {
        super(context, attributeSet, i);
        this.e = false;
        this.h = new a();
        this.f44d = baseView;
        View viewInflate = View.inflate(context, R.layout.simple_exo_play_lock, null);
        this.f43c = viewInflate;
        viewInflate.setBackgroundColor(0);
        this.a = (ExoDefaultTimeBar) this.f43c.findViewById(R.id.exo_player_lock_progress);
        this.b = (AppCompatCheckBox) this.f43c.findViewById(R.id.exo_player_lock_btn_id);
        this.f = baseView.getPlaybackControlView().findViewById(R.id.exo_controller_right);
        this.g = baseView.getPlaybackControlView().findViewById(R.id.exo_controller_left);
        this.b.setVisibility(8);
        this.b.setOnClickListener(this);
        baseView.getPlaybackControlView().setAnimatorListener(this);
        baseView.getPlaybackControlView().y(this);
        addView(this.f43c, getChildCount());
    }

    public void e() {
        f();
        AppCompatCheckBox appCompatCheckBox = this.b;
        if (appCompatCheckBox != null) {
            appCompatCheckBox.setOnCheckedChangeListener(null);
        }
        AppCompatCheckBox appCompatCheckBox2 = this.b;
        if (appCompatCheckBox2 != null && appCompatCheckBox2.animate() != null) {
            this.b.animate().cancel();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        f();
    }
}
