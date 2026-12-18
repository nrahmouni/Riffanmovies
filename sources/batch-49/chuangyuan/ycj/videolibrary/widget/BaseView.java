package chuangyuan.ycj.videolibrary.widget;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.drawable.AnimationDrawable;
import android.os.Handler;
import android.os.Message;
import android.transition.ChangeBounds;
import android.transition.TransitionManager;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.OrientationEventListener;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.DrawableRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.widget.AppCompatCheckBox;
import androidx.core.content.ContextCompat;
import chuangyuan.ycj.videolibrary.R;
import chuangyuan.ycj.videolibrary.R$id;
import com.google.android.exoplayer2.ui.ExoPlayerView;
import com.google.android.exoplayer2.ui.PlayerControlView;
import com.google.android.exoplayer2.ui.PlayerView;
import java.util.ArrayList;
import java.util.WeakHashMap;
import q.f;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
abstract class BaseView extends FrameLayout {
    public static final String Q = VideoPlayerView.class.getName();
    public static WeakHashMap<String, Long> R = new WeakHashMap<>();
    public static WeakHashMap<String, Integer> S = new WeakHashMap<>();
    public View.OnClickListener A;
    public boolean B;
    public boolean C;
    public boolean D;
    public boolean E;
    public boolean F;
    public boolean G;
    public boolean H;
    public ArrayList<String> I;
    public AnimationDrawable J;
    public final View.OnTouchListener K;
    public final View.OnTouchListener L;
    public OrientationEventListener M;
    public int N;
    public int O;
    public Handler P;
    public final Activity a;
    public final ExoPlayerView b;
    public TextView c;
    public View d;
    public View e;
    public View f;
    public View g;
    public View h;
    public ImageView i;
    public ImageView j;
    public ImageView k;
    public ImageView l;
    public ImageView m;
    public final GestureControlView n;
    public final ActionControlView o;
    public final chuangyuan.ycj.videolibrary.widget.c p;
    public final chuangyuan.ycj.videolibrary.widget.a q;
    public final PlayerControlView r;
    public chuangyuan.ycj.videolibrary.widget.b s;
    public AlertDialog t;
    public q.c u;
    public int v;
    public int w;
    public int x;

    @DrawableRes
    public int y;
    public f z;

    public class a implements Runnable {
        public final /* synthetic */ ViewGroup a;

        public a(ViewGroup viewGroup) {
            this.a = viewGroup;
        }

        @Override // java.lang.Runnable
        public void run() {
            ViewGroup viewGroup = this.a;
            if (viewGroup != null) {
                viewGroup.removeView(BaseView.this.b);
            }
            BaseView baseView = BaseView.this;
            baseView.addView(baseView.b);
        }
    }

    public class b implements View.OnTouchListener {
        public b() {
        }

        @Override // android.view.View.OnTouchListener
        @SuppressLint({"ClickableViewAccessibility"})
        public boolean onTouch(View view, MotionEvent motionEvent) {
            if (motionEvent.getAction() == 1) {
                BaseView baseView = BaseView.this;
                if (baseView.u == null) {
                    return false;
                }
                if (baseView.A != null) {
                    BaseView.this.A.onClick(view);
                } else {
                    BaseView.this.u.f();
                }
            }
            return false;
        }
    }

    public class c implements View.OnTouchListener {
        public c() {
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View view, MotionEvent motionEvent) {
            if (!BaseView.this.G || BaseView.this.p.d() || !BaseView.this.C) {
                return false;
            }
            if (BaseView.this.z != null) {
                BaseView.this.z.onTouchEvent(motionEvent);
            }
            if ((motionEvent.getAction() & 255) == 1 && BaseView.this.z != null) {
                BaseView.this.z.r();
            }
            return false;
        }
    }

    public class d extends Handler {
        public d() {
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            BaseView baseView = BaseView.this;
            OrientationEventListener orientationEventListener = baseView.M;
            if (orientationEventListener != null) {
                baseView.N = -2;
                orientationEventListener.enable();
            }
        }
    }

    public class e extends OrientationEventListener {
        public e(Context context) {
            super(context);
        }

        @Override // android.view.OrientationEventListener
        public void onOrientationChanged(int i) {
            BaseView baseView = BaseView.this;
            if (baseView.N == -2) {
                baseView.N = i;
            }
            baseView.O = Math.abs(baseView.N - i);
            BaseView baseView2 = BaseView.this;
            if (baseView2.O > 40) {
                baseView2.N = i;
                if (s.c.b(baseView2.a)) {
                    if (BaseView.this.a.getRequestedOrientation() == 4) {
                        return;
                    }
                    BaseView.this.a.setRequestedOrientation(4);
                    return;
                }
                if (BaseView.this.a.getRequestedOrientation() == 4) {
                    if (BaseView.this.getResources().getConfiguration().orientation == 2) {
                        BaseView.this.a.setRequestedOrientation(0);
                        return;
                    } else {
                        BaseView.this.a.setRequestedOrientation(1);
                        return;
                    }
                }
                if (BaseView.this.a.getRequestedOrientation() != 1) {
                    if (i > 45 && i < 135) {
                        if (BaseView.this.a.getRequestedOrientation() != 8) {
                            BaseView.this.a.setRequestedOrientation(8);
                        }
                    } else {
                        if (i <= 225 || i >= 315 || BaseView.this.a.getRequestedOrientation() == 0) {
                            return;
                        }
                        BaseView.this.a.setRequestedOrientation(0);
                    }
                }
            }
        }
    }

    public BaseView(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public BaseView(@NonNull Context context, @Nullable AttributeSet attributeSet, int i) {
        int i2;
        int resourceId;
        int resourceId2;
        int resourceId3;
        super(context, attributeSet, i);
        int i3 = 0;
        this.x = 0;
        this.y = R.drawable.ic_exo_back;
        this.B = true;
        this.G = true;
        this.K = new b();
        this.L = new c();
        this.P = new d();
        this.a = s.e.n(context);
        ViewGroup.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
        ExoPlayerView exoPlayerView = new ExoPlayerView(getContext(), attributeSet, i);
        this.b = exoPlayerView;
        this.r = exoPlayerView.getControllerView();
        this.q = new chuangyuan.ycj.videolibrary.widget.a(getContext(), attributeSet, i, this);
        this.n = new GestureControlView(getContext(), attributeSet, i);
        this.o = new ActionControlView(getContext(), attributeSet, i);
        this.p = new chuangyuan.ycj.videolibrary.widget.c(getContext(), attributeSet, i, this);
        addView(exoPlayerView, layoutParams);
        int resourceId4 = R.layout.simple_exo_play_load;
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = getContext().getTheme().obtainStyledAttributes(attributeSet, R.styleable.VideoPlayerView, 0, 0);
            try {
                this.y = typedArrayObtainStyledAttributes.getResourceId(R.styleable.VideoPlayerView_player_back_image, this.y);
                resourceId = typedArrayObtainStyledAttributes.getResourceId(R.styleable.VideoPlayerView_user_watermark, 0);
                this.D = typedArrayObtainStyledAttributes.getBoolean(R.styleable.VideoPlayerView_player_list, false);
                resourceId2 = typedArrayObtainStyledAttributes.getResourceId(R.styleable.VideoPlayerView_default_artwork, 0);
                resourceId4 = typedArrayObtainStyledAttributes.getResourceId(R.styleable.VideoPlayerView_player_load_layout_id, resourceId4);
                resourceId3 = typedArrayObtainStyledAttributes.getResourceId(R.styleable.VideoPlayerView_player_preview_layout_id, 0);
                int resourceId5 = typedArrayObtainStyledAttributes.getResourceId(R.styleable.VideoPlayerView_player_custom_layout_id, 0);
                int resourceId6 = typedArrayObtainStyledAttributes.getResourceId(R.styleable.VideoPlayerView_controller_layout_id, R.layout.simple_exo_playback_control_view);
                if (resourceId3 == 0 && (resourceId6 == R.layout.simple_exo_playback_list_view || resourceId6 == R.layout.simple_exo_playback_top_view)) {
                    resourceId3 = R.layout.exo_default_preview_layout;
                }
                int resourceId7 = typedArrayObtainStyledAttributes.getResourceId(R.styleable.VideoPlayerView_player_custom_top_ad_id, 0);
                typedArrayObtainStyledAttributes.recycle();
                i2 = resourceId7;
                i3 = resourceId5;
            } catch (Throwable th) {
                typedArrayObtainStyledAttributes.recycle();
                throw th;
            }
        } else {
            i2 = 0;
            resourceId = 0;
            resourceId2 = 0;
            resourceId3 = 0;
        }
        if (i3 != 0) {
            this.g = View.inflate(context, i3, null);
        }
        this.d = View.inflate(context, resourceId4, null);
        if (resourceId3 != 0) {
            this.e = View.inflate(context, resourceId3, null);
        }
        if (i2 != 0) {
            this.h = View.inflate(context, i2, null);
        }
        h();
        g(resourceId, resourceId2);
    }

    public void A(int i) {
        if (i == 0) {
            H();
            this.b.j();
            E(8);
            t(0, true);
            C(8);
            B(8);
            D(8);
            x(8);
        } else {
            J();
        }
        this.o.f(i);
    }

    public void B(int i) {
        if (i == 0) {
            x(8);
            E(8);
            C(8);
            A(8);
        }
        View view = this.d;
        if (view != null) {
            view.setVisibility(i);
        }
    }

    public void C(int i) {
        this.p.g(i);
    }

    public void D(int i) {
        View view = this.e;
        if (view == null || view.getVisibility() == i) {
            return;
        }
        this.e.setVisibility(i);
        ExoPlayerView exoPlayerView = this.b;
        int i2 = R$id.exo_preview_play;
        if (exoPlayerView.findViewById(i2) != null) {
            this.b.findViewById(i2).setVisibility(i);
        }
    }

    public void E(int i) {
        if (i == 0) {
            this.r.G();
            x(8);
            v(8);
            D(8);
            C(8);
            B(8);
            u(0);
            A(8);
            t(0, true);
        }
        this.o.g(i);
    }

    public void F(int i) {
        ActionControlView actionControlView = this.o;
        if (actionControlView != null) {
            actionControlView.i(i);
        }
    }

    public void G() {
        OrientationEventListener orientationEventListener = this.M;
        if (orientationEventListener != null) {
            orientationEventListener.enable();
        }
    }

    public void H() {
        AnimationDrawable animationDrawable = this.J;
        if (animationDrawable == null || animationDrawable.isRunning()) {
            return;
        }
        this.J.start();
    }

    public void I() {
        this.M = new e(this.a);
    }

    public void J() {
        AnimationDrawable animationDrawable = this.J;
        if (animationDrawable != null) {
            animationDrawable.stop();
        }
    }

    public void K() {
        OrientationEventListener orientationEventListener = this.M;
        if (orientationEventListener != null) {
            orientationEventListener.disable();
        }
    }

    public void e(int i) {
        ActionControlView actionControlView = this.o;
        if (actionControlView != null) {
            actionControlView.b(i);
        }
    }

    public void f(int i) {
        ActionControlView actionControlView = this.o;
        if (actionControlView != null) {
            actionControlView.h(i);
        }
    }

    public void g(int i, int i2) {
        if (i != 0) {
            this.i.setImageResource(i);
        }
        if (i2 != 0) {
            setPreviewImage(BitmapFactory.decodeResource(getResources(), i2));
        }
    }

    public boolean getAdRewardVisibilty() {
        ActionControlView actionControlView = this.o;
        return actionControlView != null && actionControlView.getExoPlayAdRewardLayout().getVisibility() == 0;
    }

    @NonNull
    public chuangyuan.ycj.videolibrary.widget.a getAdTopControlView() {
        return this.q;
    }

    @NonNull
    public View getErrorLayout() {
        return this.o.getExoPlayErrorLayout();
    }

    public AppCompatCheckBox getExoFullscreen() {
        return this.r.getExoFullscreen();
    }

    @NonNull
    public View getExoLoadFirst() {
        return this.m;
    }

    @NonNull
    public View getGestureAudioLayout() {
        return this.n.getExoAudioLayout();
    }

    @NonNull
    public View getGestureBrightnessLayout() {
        return this.n.getExoBrightnessLayout();
    }

    @NonNull
    public View getGestureFastForwardLayout() {
        return this.n.getExoFastForwardLayout();
    }

    @NonNull
    public View getGestureProgressLayout() {
        return this.n.getDialogProLayout();
    }

    public boolean getLeLinkVisibilty() {
        ActionControlView actionControlView = this.o;
        return actionControlView != null && actionControlView.getExoPlayerLelinkLayout().getVisibility() == 0;
    }

    @NonNull
    public View getLoadLayout() {
        return this.d;
    }

    @NonNull
    public chuangyuan.ycj.videolibrary.widget.c getLockControlView() {
        return this.p;
    }

    public ArrayList<String> getNameSwitch() {
        ArrayList<String> arrayList = this.I;
        if (arrayList != null) {
            return arrayList;
        }
        ArrayList<String> arrayList2 = new ArrayList<>();
        this.I = arrayList2;
        return arrayList2;
    }

    @NonNull
    public View getPlayHintLayout() {
        return this.o.getPlayBtnHintLayout();
    }

    @NonNull
    public PlayerControlView getPlaybackControlView() {
        return this.r;
    }

    @NonNull
    public PlayerView getPlayerView() {
        return this.b;
    }

    @NonNull
    public ImageView getPreviewImage() {
        return this.j;
    }

    @NonNull
    public View getReplayLayout() {
        return this.o.getPlayReplayLayout();
    }

    public boolean getShareStateVisibilty() {
        ActionControlView actionControlView = this.o;
        return actionControlView != null && actionControlView.getExoPlayShareLayout().getVisibility() == 0;
    }

    public int getSwitchIndex() {
        return this.w;
    }

    @NonNull
    public TextView getSwitchText() {
        return this.r.getSwitchText();
    }

    @NonNull
    public ExoDefaultTimeBar getTimeBar() {
        return (ExoDefaultTimeBar) this.r.getTimeBar();
    }

    public final void h() {
        ImageView imageView = new ImageView(getContext());
        this.l = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        int iA = s.e.a(getContext(), 7.0f);
        this.l.setId(R$id.exo_controls_back);
        this.l.setImageDrawable(ContextCompat.getDrawable(getContext(), this.y));
        this.l.setPadding(iA, iA, iA, iA);
        FrameLayout contentFrameLayout = this.b.getContentFrameLayout();
        contentFrameLayout.setBackgroundColor(ContextCompat.getColor(getContext(), R.color.exo_player_background_color));
        this.d.setBackgroundColor(0);
        this.d.setVisibility(8);
        this.d.setClickable(true);
        contentFrameLayout.addView(this.n, contentFrameLayout.getChildCount());
        contentFrameLayout.addView(this.o, contentFrameLayout.getChildCount());
        contentFrameLayout.addView(this.p, contentFrameLayout.getChildCount());
        View view = this.e;
        if (view != null) {
            contentFrameLayout.addView(view, contentFrameLayout.getChildCount());
        }
        contentFrameLayout.addView(this.d, contentFrameLayout.getChildCount());
        contentFrameLayout.addView(this.l, contentFrameLayout.getChildCount(), new FrameLayout.LayoutParams(s.e.a(getContext(), 38.0f), s.e.a(getContext(), 60.0f)));
        int iIndexOfChild = contentFrameLayout.indexOfChild(findViewById(R$id.exo_controller_barrage));
        if (this.g != null) {
            contentFrameLayout.removeViewAt(iIndexOfChild);
            this.g.setBackgroundColor(0);
            contentFrameLayout.addView(this.g, iIndexOfChild);
        }
        this.i = (ImageView) this.b.findViewById(R$id.exo_player_watermark);
        this.c = (TextView) this.b.findViewById(R$id.exo_loading_show_text);
        this.k = (ImageView) this.b.findViewById(R$id.exo_preview_image_bottom);
        ImageView imageView2 = (ImageView) this.b.findViewById(R$id.exo_load_first);
        this.m = imageView2;
        if (imageView2 != null) {
            this.J = (AnimationDrawable) imageView2.getBackground();
        }
        ExoPlayerView exoPlayerView = this.b;
        int i = R$id.exo_preview_image;
        if (exoPlayerView.findViewById(i) != null) {
            ImageView imageView3 = (ImageView) this.b.findViewById(i);
            this.j = imageView3;
            imageView3.setBackgroundResource(android.R.color.transparent);
        } else {
            this.j = this.k;
        }
        this.x = this.a.getWindow().getDecorView().getSystemUiVisibility();
        this.f = this.b.findViewById(R$id.exo_preview_play);
        contentFrameLayout.addView(this.q, contentFrameLayout.getChildCount());
        this.q.setVisibility(8);
    }

    public boolean i() {
        return this.C;
    }

    public boolean j() {
        return this.D;
    }

    public boolean k() {
        return this.d.getVisibility() == 0;
    }

    public boolean l() {
        return this.E;
    }

    public boolean m() {
        return this.H;
    }

    public boolean n() {
        return this.F;
    }

    public void o() {
        AlertDialog alertDialog = this.t;
        if (alertDialog != null) {
            alertDialog.dismiss();
        }
        ImageView imageView = this.l;
        if (imageView != null && imageView.animate() != null) {
            this.l.animate().cancel();
        }
        chuangyuan.ycj.videolibrary.widget.c cVar = this.p;
        if (cVar != null) {
            cVar.e();
        }
        Activity activity = this.a;
        if (activity != null && activity.isDestroyed()) {
            R.clear();
            S.clear();
            this.s = null;
            this.t = null;
        }
        this.I = null;
    }

    public void p(b5.b bVar) {
        PlayerControlView playerControlView = this.r;
        if (playerControlView == null || bVar == null) {
            return;
        }
        playerControlView.setPlayTimeListener(bVar);
    }

    public final void s() {
        ViewGroup viewGroup = (ViewGroup) this.a.findViewById(android.R.id.content);
        ViewGroup viewGroup2 = (ViewGroup) this.b.getParent();
        if (!this.C) {
            new FrameLayout.LayoutParams(-1, -1);
            ChangeBounds changeBounds = new ChangeBounds();
            changeBounds.setDuration(600L);
            TransitionManager.beginDelayedTransition(viewGroup, changeBounds);
            ViewGroup.LayoutParams layoutParams = this.b.getLayoutParams();
            layoutParams.width = getWidth();
            layoutParams.height = getHeight();
            this.b.setLayoutParams(layoutParams);
            postDelayed(new a(viewGroup2), 600L);
            return;
        }
        if (viewGroup2 != null) {
            viewGroup2.removeView(this.b);
        }
        viewGroup.addView(this.b, new FrameLayout.LayoutParams(getWidth(), getHeight()));
        ChangeBounds changeBounds2 = new ChangeBounds();
        changeBounds2.setDuration(600L);
        TransitionManager.beginDelayedTransition(viewGroup, changeBounds2);
        ViewGroup.LayoutParams layoutParams2 = this.b.getLayoutParams();
        layoutParams2.height = -1;
        layoutParams2.width = -1;
        this.b.setLayoutParams(layoutParams2);
    }

    public void setExoPlayWatermarkImg(int i) {
        ImageView imageView = this.i;
        if (imageView != null) {
            imageView.setImageResource(i);
        }
    }

    public void setExoPlayerListener(q.c cVar) {
        this.u = cVar;
    }

    public void setFullscreenStyle(@DrawableRes int i) {
        this.r.setFullscreenStyle(i);
    }

    public void setLand(boolean z) {
        this.C = z;
    }

    public void setLeLinkState(int i) {
        ActionControlView actionControlView = this.o;
        if (actionControlView != null) {
            actionControlView.e(i);
        }
    }

    public void setNameSwitch(ArrayList<String> arrayList) {
        this.I = arrayList;
    }

    public void setOnEndGestureListener(f fVar) {
        this.z = fVar;
    }

    public void setOnPlayClickListener(@Nullable View.OnClickListener onClickListener) {
        this.A = onClickListener;
    }

    public void setOpenLock(boolean z) {
        this.p.setOpenLock(z);
    }

    public void setOpenProgress2(boolean z) {
        this.p.setProgress(z);
    }

    public void setPlayerGestureOnTouch(boolean z) {
        this.G = z;
    }

    public void setPreviewImage(Bitmap bitmap) {
        this.j.setImageBitmap(bitmap);
    }

    public void setShowBack(boolean z) {
        this.B = z;
    }

    public void setShowVideoSwitch(boolean z) {
        this.E = z;
    }

    public void setTitle(@NonNull String str) {
        this.r.setTitle(str);
    }

    public void setVerticalFullScreen(boolean z) {
        this.H = z;
    }

    public void setWGh(boolean z) {
        this.F = z;
    }

    public void t(int i, boolean z) {
        ImageView imageView = this.l;
        if (imageView != null) {
            if (!this.B && !this.C) {
                imageView.setVisibility(8);
                return;
            }
            if (j() && !this.C) {
                this.l.setVisibility(8);
                return;
            }
            if (i == 0 && z) {
                this.l.setTranslationY(0.0f);
                this.l.setAlpha(1.0f);
            }
            this.l.setVisibility(i);
        }
    }

    public void u(int i) {
        this.k.setVisibility(i);
        if (i == 0) {
            this.k.setImageDrawable(this.j.getDrawable());
        }
    }

    public void v(int i) {
        if (i == 0) {
            E(8);
            x(8);
            D(8);
            B(8);
            A(8);
            t(0, true);
        }
        this.o.c(i);
    }

    public void w(int i) {
        if (this.r.getExo_controller_top_status() != null) {
            if (this.C) {
                this.r.getExo_controller_top_status().setVisibility(0);
            } else {
                this.r.getExo_controller_top_status().setVisibility(8);
            }
        }
    }

    public void x(int i) {
        if (i == 0) {
            this.b.j();
            E(8);
            t(0, true);
            C(8);
            B(8);
            D(8);
            A(8);
        }
        this.o.d(i);
    }

    public void z(boolean z) {
        View view = this.d;
        if (view != null) {
            view.setClickable(z);
        }
    }

    public void q() {
        if (getTag() != null) {
            R.put(getTag().toString(), Long.valueOf(getPlayerView().getPlayer().getCurrentPosition()));
            S.put(getTag().toString(), Integer.valueOf(getPlayerView().getPlayer().getCurrentWindowIndex()));
        }
        this.p.f();
        View view = this.d;
        if (view != null) {
            view.setVisibility(8);
        }
        ActionControlView actionControlView = this.o;
        if (actionControlView != null) {
            actionControlView.a();
        }
        getPlaybackControlView().V();
    }

    public void r() {
        if (m()) {
            s();
            return;
        }
        ViewGroup viewGroup = (ViewGroup) this.a.findViewById(android.R.id.content);
        ViewGroup viewGroup2 = (ViewGroup) this.b.getParent();
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
        if (viewGroup2 != null) {
            viewGroup2.removeView(this.b);
        }
        if (this.C) {
            viewGroup.addView(this.b, layoutParams);
        } else {
            addView(this.b, layoutParams);
        }
    }

    public void y(int i) {
        if (j()) {
            if (i == 0) {
                this.l.setVisibility(0);
                this.v = this.r.getExoControllerTop().getPaddingLeft();
                this.r.getExoControllerTop().setPadding(s.e.a(getContext(), 35.0f), 0, 0, 0);
            } else {
                this.r.getExoControllerTop().setPadding(this.v, 0, 0, 0);
            }
            t(i, false);
        }
    }
}
