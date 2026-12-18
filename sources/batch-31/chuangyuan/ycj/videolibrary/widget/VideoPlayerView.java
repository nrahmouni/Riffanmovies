package chuangyuan.ycj.videolibrary.widget;

import android.annotation.SuppressLint;
import android.annotation.TargetApi;
import android.content.Context;
import android.graphics.Bitmap;
import android.os.Parcelable;
import android.text.SpannableString;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;
import androidx.annotation.DrawableRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.AppCompatCheckBox;
import chuangyuan.ycj.videolibrary.R;
import chuangyuan.ycj.videolibrary.video.ExoDataBean;
import com.google.android.exoplayer2.ui.ExoPlayerView;
import com.google.android.exoplayer2.ui.PlayerControlView;
import com.google.android.exoplayer2.ui.PlayerView;
import j3.t0;
import q.f;
import s.e;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
@TargetApi(16)
public final class VideoPlayerView extends BaseView {
    public PlayerControlView.f T;
    public s.a.a U;
    public View.OnClickListener V;
    public final q.d W;

    public class a implements PlayerControlView.f {
        public a() {
        }

        public void onVisibilityChange(int i) {
            VideoPlayerView.this.t(i, false);
            VideoPlayerView.this.C(i);
            VideoPlayerView.this.w(i);
            chuangyuan.ycj.videolibrary.widget.b bVar = ((BaseView) VideoPlayerView.this).s;
            if (bVar == null || i != 8) {
                return;
            }
            bVar.c();
        }
    }

    public class b implements s.a.a {
        public b() {
        }

        public void a(boolean z) {
            ((BaseView) VideoPlayerView.this).p.h(z);
            if (!z) {
                s.a.d(((BaseView) VideoPlayerView.this).l, false).start();
                return;
            }
            if (VideoPlayerView.this.i()) {
                VideoPlayerView.this.C(0);
            }
            s.a.a(((BaseView) VideoPlayerView.this).l).start();
        }
    }

    public class c implements View.OnClickListener {

        public class a implements chuangyuan.ycj.videolibrary.widget.b.b {
            public a() {
            }

            public void a(int i, String str) {
                q.c cVar = ((BaseView) VideoPlayerView.this).u;
                if (cVar != null) {
                    cVar.a(i);
                }
                VideoPlayerView.this.getSwitchText().setText(str);
                ((BaseView) VideoPlayerView.this).s.c();
            }
        }

        public c() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (view.getId() != R.id.exo_video_fullscreen && view.getId() != R.id.sexo_video_fullscreen) {
                if (view.getId() == R.id.exo_controls_back) {
                    if (VideoPlayerView.this.i()) {
                        VideoPlayerView.this.P();
                        return;
                    } else {
                        ((BaseView) VideoPlayerView.this).a.onBackPressed();
                        return;
                    }
                }
                if (view.getId() == R.id.but_vip) {
                    q.c cVar = ((BaseView) VideoPlayerView.this).u;
                    if (cVar != null) {
                        cVar.b();
                        return;
                    }
                    return;
                }
                if (view.getId() == R.id.but_vip_share) {
                    q.c cVar2 = ((BaseView) VideoPlayerView.this).u;
                    if (cVar2 != null) {
                        cVar2.d();
                        return;
                    }
                    return;
                }
                if (view.getId() == R.id.exo_player_error_btn_id) {
                    VideoPlayerView.this.R();
                    return;
                }
                if (view.getId() == R.id.exo_player_replay_btn_id) {
                    VideoPlayerView.this.R();
                    return;
                }
                if (view.getId() == R.id.exo_video_switch) {
                    VideoPlayerView videoPlayerView = VideoPlayerView.this;
                    if (((BaseView) videoPlayerView).s == null) {
                        ((BaseView) videoPlayerView).s = new chuangyuan.ycj.videolibrary.widget.b(videoPlayerView.getContext(), VideoPlayerView.this.getNameSwitch());
                        ((BaseView) VideoPlayerView.this).s.d(new a());
                    }
                    VideoPlayerView videoPlayerView2 = VideoPlayerView.this;
                    ((BaseView) videoPlayerView2).s.e(view, true, videoPlayerView2.getSwitchIndex());
                    return;
                }
                if (view.getId() == R.id.exo_player_btn_hint_btn_id) {
                    VideoPlayerView.this.v(8);
                    q.c cVar3 = ((BaseView) VideoPlayerView.this).u;
                    if (cVar3 != null) {
                        cVar3.e();
                        return;
                    }
                    return;
                }
                return;
            }
            if (VideoPlayerView.this.getAdRewardVisibilty()) {
                return;
            }
            if (VideoPlayerView.this.m()) {
                VideoPlayerView videoPlayerView3 = VideoPlayerView.this;
                videoPlayerView3.O(!videoPlayerView3.i());
                return;
            }
            if (e.k(VideoPlayerView.this.getContext())) {
                ((BaseView) VideoPlayerView.this).a.setRequestedOrientation(1);
            } else {
                ((BaseView) VideoPlayerView.this).a.setRequestedOrientation(0);
                ((BaseView) VideoPlayerView.this).a.getWindow().getDecorView().setSystemUiVisibility(0);
            }
            ((BaseView) VideoPlayerView.this).P.sendEmptyMessageDelayed(0, 2000L);
        }
    }

    public class d implements q.d {

        public class a implements Runnable {
            public final /* synthetic */ String a;

            public a(String str) {
                this.a = str;
            }

            @Override // java.lang.Runnable
            public void run() {
                TextView textView = ((BaseView) VideoPlayerView.this).c;
                if (textView != null) {
                    textView.setText(this.a);
                }
            }
        }

        public d() {
        }

        public void a(int i, int i2) {
            ((BaseView) VideoPlayerView.this).n.d(i, i2);
        }

        public void b(int i, int i2) {
            ((BaseView) VideoPlayerView.this).n.b(i, i2);
        }

        public void c(t.a aVar) {
            Object tag = VideoPlayerView.this.getTag();
            if (!VideoPlayerView.this.j() || tag == null || BaseView.R.get(tag.toString()) == null || BaseView.S.get(tag.toString()) == null) {
                return;
            }
            aVar.b0(((Integer) BaseView.S.get(tag.toString())).intValue(), ((Long) BaseView.R.get(tag.toString())).intValue());
            BaseView.R.remove(tag.toString());
            BaseView.S.remove(tag.toString());
        }

        public void d(boolean z) {
            if (!z) {
                VideoPlayerView.this.getPlaybackControlView().getPlayButton().setOnTouchListener(null);
                View view = ((BaseView) VideoPlayerView.this).f;
                if (view != null) {
                    view.setOnTouchListener(null);
                    return;
                }
                return;
            }
            VideoPlayerView.this.getPlaybackControlView().getPlayButton().setOnTouchListener(((BaseView) VideoPlayerView.this).K);
            VideoPlayerView videoPlayerView = VideoPlayerView.this;
            View view2 = ((BaseView) videoPlayerView).f;
            if (view2 != null) {
                view2.setOnTouchListener(((BaseView) videoPlayerView).K);
            }
        }

        public void e(boolean z, boolean z2) {
            VideoPlayerView.this.S(z ? 0 : 8);
            if (!z2) {
                VideoPlayerView.this.getPlaybackControlView().T();
                v(false);
            } else {
                ((BaseView) VideoPlayerView.this).b.q();
                VideoPlayerView.this.getPlaybackControlView().S();
                v(true);
            }
        }

        public void f(boolean z) {
            VideoPlayerView.this.setShowVideoSwitch(z);
        }

        public void g(int i) {
            VideoPlayerView.this.B(i);
        }

        public void h(int i) {
            VideoPlayerView.this.E(i);
        }

        public void i(int i) {
            ((BaseView) VideoPlayerView.this).n.setFastForwardPosition(i);
        }

        public void j(boolean z) {
            VideoPlayerView.this.getTimeBar().setOpenSeek(z);
        }

        public void k(int i) {
            ((BaseView) VideoPlayerView.this).n.e(i);
        }

        public void l(int i, boolean z) {
            if (!z) {
                VideoPlayerView.this.D(i);
                VideoPlayerView.this.u(8);
                VideoPlayerView.this.getPreviewImage().setVisibility(i);
            } else {
                View view = ((BaseView) VideoPlayerView.this).f;
                if (view != null) {
                    view.setVisibility(8);
                }
            }
        }

        public void m() {
            VideoPlayerView.this.P();
        }

        public void n(int i) {
            VideoPlayerView.this.A(i);
        }

        public void o(t0 t0Var) {
            ((BaseView) VideoPlayerView.this).b.setPlayer(t0Var);
        }

        public void onDestroy() {
            VideoPlayerView.this.o();
        }

        @SuppressLint({"ClickableViewAccessibility"})
        public void onPrepared() {
            VideoPlayerView videoPlayerView = VideoPlayerView.this;
            ((BaseView) videoPlayerView).b.setOnTouchListener(((BaseView) videoPlayerView).L);
        }

        public void p(boolean z, @NonNull SpannableString spannableString) {
            ((BaseView) VideoPlayerView.this).n.c(z, spannableString);
        }

        public void q(boolean z) {
            if (z) {
                s.d.a(VideoPlayerView.this.getContext().getResources().getString(R.string.str_playing_with_traffi));
            }
        }

        public void reset() {
            VideoPlayerView.this.q();
            VideoPlayerView.this.W.l(0, false);
        }

        public void s(boolean z) {
            VideoPlayerView.this.O(z);
        }

        public void t(int i) {
            VideoPlayerView.this.x(i);
        }

        public void u(String str) {
            if (VideoPlayerView.this.k()) {
                ((BaseView) VideoPlayerView.this).b.post(new a(str));
            }
        }

        public void v(boolean z) {
            VideoPlayerView.this.getPlayerView().setControllerHideOnTouch(z);
        }
    }

    public VideoPlayerView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public void O(boolean z) {
        if (z) {
            if (n()) {
                getPlayerView().getVideoSurfaceView().d(270);
            }
            e.g(getContext());
            ((BaseView) this).a.getWindow().getDecorView().setSystemUiVisibility(5638);
            if (l()) {
                TextView switchText = getSwitchText();
                switchText.setVisibility(0);
                if (switchText.getText().toString().isEmpty() && !getNameSwitch().isEmpty()) {
                    switchText.setText((CharSequence) getNameSwitch().get(((BaseView) this).w));
                }
            }
            ((BaseView) this).p.setLockCheck(false);
            y(0);
            C(0);
            w(0);
        } else {
            if (n()) {
                getPlayerView().getVideoSurfaceView().d(0);
            }
            ((BaseView) this).a.getWindow().getDecorView().setSystemUiVisibility(((BaseView) this).x);
            e.o(((BaseView) this).a);
            getSwitchText().setVisibility(8);
            y(8);
            C(8);
            w(8);
        }
        getExoFullscreen().setChecked(z);
        setLand(z);
        r();
        if (getPlaybackControlView().I()) {
            getPlaybackControlView().T();
        }
    }

    public VideoPlayerView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.T = new a();
        this.U = new b();
        this.V = new c();
        this.W = new d();
        Q();
    }

    public final void P() {
        ((BaseView) this).a.setRequestedOrientation(1);
        getExoFullscreen().setChecked(false);
        O(false);
    }

    public final void Q() {
        ExoPlayerView exoPlayerView = ((BaseView) this).b;
        int i = R.id.exo_player_replay_btn_id;
        if (exoPlayerView.findViewById(i) != null) {
            ((BaseView) this).b.findViewById(i).setOnClickListener(this.V);
        }
        ExoPlayerView exoPlayerView2 = ((BaseView) this).b;
        int i2 = R.id.but_vip;
        if (exoPlayerView2.findViewById(i2) != null) {
            ((BaseView) this).b.findViewById(i2).setOnClickListener(this.V);
        }
        ExoPlayerView exoPlayerView3 = ((BaseView) this).b;
        int i3 = R.id.but_vip_share;
        if (exoPlayerView3.findViewById(i3) != null) {
            ((BaseView) this).b.findViewById(i3).setOnClickListener(this.V);
        }
        ExoPlayerView exoPlayerView4 = ((BaseView) this).b;
        int i4 = R.id.exo_player_error_btn_id;
        if (exoPlayerView4.findViewById(i4) != null) {
            ((BaseView) this).b.findViewById(i4).setOnClickListener(this.V);
        }
        ExoPlayerView exoPlayerView5 = ((BaseView) this).b;
        int i5 = R.id.exo_player_btn_hint_btn_id;
        if (exoPlayerView5.findViewById(i5) != null) {
            ((BaseView) this).b.findViewById(i5).setOnClickListener(this.V);
        }
        getSwitchText().setOnClickListener(this.V);
        ((BaseView) this).l.setOnClickListener(this.V);
        ((BaseView) this).b.findViewById(R.id.exo_video_fullscreen).setOnClickListener(this.V);
        if (j() && !i()) {
            ((BaseView) this).l.setVisibility(8);
        }
        ((BaseView) this).b.setControllerVisibilityListener(this.T);
        ((BaseView) this).r.setAnimatorListener(this.U);
        A(0);
    }

    public q.d getComponentListener() {
        return this.W;
    }

    public /* bridge */ /* synthetic */ void A(int i) {
        super.A(i);
    }

    public /* bridge */ /* synthetic */ void F(int i) {
        super.F(i);
    }

    public /* bridge */ /* synthetic */ void G() {
        super.G();
    }

    public /* bridge */ /* synthetic */ void H() {
        super.H();
    }

    public /* bridge */ /* synthetic */ void I() {
        super.I();
    }

    public /* bridge */ /* synthetic */ void J() {
        super.J();
    }

    public /* bridge */ /* synthetic */ void K() {
        super.K();
    }

    public final void R() {
        if (e.l(getContext())) {
            x(8);
            E(8);
            q.c cVar = ((BaseView) this).u;
            if (cVar != null) {
                cVar.c();
                return;
            }
            return;
        }
        Toast.makeText(getContext(), R.string.net_network_no_hint, 0).show();
        x(8);
        E(8);
        q.c cVar2 = ((BaseView) this).u;
        if (cVar2 != null) {
            cVar2.c();
        }
    }

    public void S(int i) {
        if (e.m(getContext())) {
            return;
        }
        AppCompatCheckBox appCompatCheckBox = (AppCompatCheckBox) ((BaseView) this).b.findViewById(R.id.sexo_video_fullscreen);
        appCompatCheckBox.setVisibility(i);
        appCompatCheckBox.setButtonDrawable(((BaseView) this).r.getIcFullscreenSelector());
        appCompatCheckBox.setOnClickListener(this.V);
    }

    public /* bridge */ /* synthetic */ void e(int i) {
        super.e(i);
    }

    public /* bridge */ /* synthetic */ void f(int i) {
        super.f(i);
    }

    public /* bridge */ /* synthetic */ boolean getAdRewardVisibilty() {
        return super.getAdRewardVisibilty();
    }

    @NonNull
    public /* bridge */ /* synthetic */ chuangyuan.ycj.videolibrary.widget.a getAdTopControlView() {
        return super.getAdTopControlView();
    }

    @NonNull
    public /* bridge */ /* synthetic */ View getErrorLayout() {
        return super.getErrorLayout();
    }

    public /* bridge */ /* synthetic */ AppCompatCheckBox getExoFullscreen() {
        return super.getExoFullscreen();
    }

    @NonNull
    public /* bridge */ /* synthetic */ View getExoLoadFirst() {
        return super.getExoLoadFirst();
    }

    @NonNull
    public /* bridge */ /* synthetic */ View getGestureAudioLayout() {
        return super.getGestureAudioLayout();
    }

    @NonNull
    public /* bridge */ /* synthetic */ View getGestureBrightnessLayout() {
        return super.getGestureBrightnessLayout();
    }

    @NonNull
    public /* bridge */ /* synthetic */ View getGestureFastForwardLayout() {
        return super.getGestureFastForwardLayout();
    }

    @NonNull
    public /* bridge */ /* synthetic */ View getGestureProgressLayout() {
        return super.getGestureProgressLayout();
    }

    public /* bridge */ /* synthetic */ boolean getLeLinkVisibilty() {
        return super.getLeLinkVisibilty();
    }

    @NonNull
    public /* bridge */ /* synthetic */ View getLoadLayout() {
        return super.getLoadLayout();
    }

    @NonNull
    public /* bridge */ /* synthetic */ chuangyuan.ycj.videolibrary.widget.c getLockControlView() {
        return super.getLockControlView();
    }

    @NonNull
    public /* bridge */ /* synthetic */ View getPlayHintLayout() {
        return super.getPlayHintLayout();
    }

    @NonNull
    public /* bridge */ /* synthetic */ PlayerControlView getPlaybackControlView() {
        return super.getPlaybackControlView();
    }

    @NonNull
    public /* bridge */ /* synthetic */ PlayerView getPlayerView() {
        return super.getPlayerView();
    }

    @NonNull
    public /* bridge */ /* synthetic */ ImageView getPreviewImage() {
        return super.getPreviewImage();
    }

    @NonNull
    public /* bridge */ /* synthetic */ View getReplayLayout() {
        return super.getReplayLayout();
    }

    public int getResizeMode() {
        return getPlayerView().getResizeMode();
    }

    public /* bridge */ /* synthetic */ boolean getShareStateVisibilty() {
        return super.getShareStateVisibilty();
    }

    @NonNull
    public /* bridge */ /* synthetic */ TextView getSwitchText() {
        return super.getSwitchText();
    }

    @NonNull
    public /* bridge */ /* synthetic */ ExoDefaultTimeBar getTimeBar() {
        return super.getTimeBar();
    }

    public /* bridge */ /* synthetic */ boolean i() {
        return super.i();
    }

    public /* bridge */ /* synthetic */ boolean j() {
        return super.j();
    }

    public /* bridge */ /* synthetic */ boolean k() {
        return super.k();
    }

    public /* bridge */ /* synthetic */ boolean m() {
        return super.m();
    }

    public /* bridge */ /* synthetic */ void o() {
        super.o();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        q.c cVar = ((BaseView) this).u;
        if (cVar != null) {
            cVar.g(j());
        }
    }

    @Override // android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        super.onRestoreInstanceState(parcelable);
        if (parcelable instanceof ExoDataBean) {
            ExoDataBean exoDataBean = (ExoDataBean) parcelable;
            if (exoDataBean.a() != null) {
                setNameSwitch(exoDataBean.a());
            }
            setLand(exoDataBean.d());
            ((BaseView) this).x = exoDataBean.b();
            ((BaseView) this).w = exoDataBean.c();
        }
    }

    @Override // android.view.View
    @Nullable
    public Parcelable onSaveInstanceState() {
        Parcelable parcelableOnSaveInstanceState = super.onSaveInstanceState();
        ExoDataBean exoDataBean = new ExoDataBean(parcelableOnSaveInstanceState);
        exoDataBean.e(i());
        exoDataBean.g(((BaseView) this).x);
        exoDataBean.h(((BaseView) this).w);
        exoDataBean.f(getNameSwitch());
        return parcelableOnSaveInstanceState;
    }

    @Override // android.view.View
    public void onVisibilityChanged(@NonNull View view, int i) {
        super.onVisibilityChanged(view, i);
        if (i()) {
            ((BaseView) this).a.getWindow().getDecorView().setSystemUiVisibility(5638);
        }
    }

    public /* bridge */ /* synthetic */ void p(b5.b bVar) {
        super.p(bVar);
    }

    public /* bridge */ /* synthetic */ void q() {
        super.q();
    }

    public /* bridge */ /* synthetic */ void setExoPlayWatermarkImg(int i) {
        super.setExoPlayWatermarkImg(i);
    }

    public /* bridge */ /* synthetic */ void setExoPlayerListener(q.c cVar) {
        super.setExoPlayerListener(cVar);
    }

    public /* bridge */ /* synthetic */ void setFullscreenStyle(@DrawableRes int i) {
        super.setFullscreenStyle(i);
    }

    public /* bridge */ /* synthetic */ void setLeLinkState(int i) {
        super.setLeLinkState(i);
    }

    public /* bridge */ /* synthetic */ void setOnEndGestureListener(f fVar) {
        super.setOnEndGestureListener(fVar);
    }

    public /* bridge */ /* synthetic */ void setOnPlayClickListener(@Nullable View.OnClickListener onClickListener) {
        super.setOnPlayClickListener(onClickListener);
    }

    public /* bridge */ /* synthetic */ void setOpenLock(boolean z) {
        super.setOpenLock(z);
    }

    public /* bridge */ /* synthetic */ void setOpenProgress2(boolean z) {
        super.setOpenProgress2(z);
    }

    public /* bridge */ /* synthetic */ void setPlayerGestureOnTouch(boolean z) {
        super.setPlayerGestureOnTouch(z);
    }

    public /* bridge */ /* synthetic */ void setPreviewImage(Bitmap bitmap) {
        super.setPreviewImage(bitmap);
    }

    public void setResizeMode(int i) {
        getPlayerView().setResizeMode(i);
    }

    public /* bridge */ /* synthetic */ void setShowBack(boolean z) {
        super.setShowBack(z);
    }

    public /* bridge */ /* synthetic */ void setShowVideoSwitch(boolean z) {
        super.setShowVideoSwitch(z);
    }

    public /* bridge */ /* synthetic */ void setTitle(@NonNull String str) {
        super.setTitle(str);
    }

    public /* bridge */ /* synthetic */ void setVerticalFullScreen(boolean z) {
        super.setVerticalFullScreen(z);
    }

    public /* bridge */ /* synthetic */ void setWGh(boolean z) {
        super.setWGh(z);
    }

    public /* bridge */ /* synthetic */ void z(boolean z) {
        super.z(z);
    }
}
