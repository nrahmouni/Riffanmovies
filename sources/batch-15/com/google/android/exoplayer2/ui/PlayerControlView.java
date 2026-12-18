package com.google.android.exoplayer2.ui;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.os.SystemClock;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.DrawableRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.AppCompatCheckBox;
import androidx.core.view.ViewPropertyAnimatorListener;
import chuangyuan.ycj.videolibrary.R;
import com.safedk.android.analytics.brandsafety.DetectTouchUtils;
import e5.h0;
import e5.v;
import j3.d0;
import j3.g;
import j3.j;
import j3.l0;
import j3.m0;
import j3.u0;
import java.util.Arrays;
import java.util.Formatter;
import java.util.Iterator;
import java.util.Locale;
import java.util.concurrent.CopyOnWriteArraySet;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public class PlayerControlView extends FrameLayout {
    public final String A;
    public final String B;

    @DrawableRes
    public int C;
    public final AppCompatCheckBox D;
    public final TextView E;
    public final TextView F;
    public final View G;
    public final View H;
    public View I;
    public View J;
    public View K;
    public s.a.a L;
    public b5.b M;
    public final CopyOnWriteArraySet<s.a.b> N;
    public m0 O;
    public j3.f P;
    public f Q;

    @Nullable
    public l0 R;
    public boolean S;
    public boolean T;
    public boolean U;
    public boolean V;
    public int W;
    public final e a;
    public int a0;
    public final View b;
    public int b0;
    public final View c;
    public int c0;
    public Boolean d;
    public boolean d0;
    public final View e;
    public long e0;
    public final View f;
    public long[] f0;
    public final View g;
    public boolean[] g0;
    public final View h;
    public long[] h0;
    public final View i;
    public boolean[] i0;
    public final View j;
    public final Runnable j0;
    public final ImageView k;
    public final Runnable k0;
    public final View l;
    public d l0;
    public final TextView m;
    public final TextView n;
    public final TextView o;
    public final TextView p;
    public final com.google.android.exoplayer2.ui.a q;
    public final com.google.android.exoplayer2.ui.a r;
    public final StringBuilder s;
    public final Formatter t;
    public final u0.b u;
    public final u0.c v;
    public final Drawable w;
    public final Drawable x;
    public final Drawable y;
    public final String z;

    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            PlayerControlView.this.Z();
        }
    }

    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            PlayerControlView.this.T();
        }
    }

    public class c implements ViewPropertyAnimatorListener {
        public void onAnimationCancel(View view) {
        }

        public void onAnimationStart(View view) {
        }

        public c() {
        }

        public void onAnimationEnd(View view) {
            if (view != null) {
                PlayerControlView.this.E();
            }
        }
    }

    public interface d {
        void a(int i);
    }

    public final class e extends m0.a implements com.google.android.exoplayer2.ui.a.a, View.OnClickListener {
        public e() {
        }

        public /* synthetic */ e(PlayerControlView playerControlView, a aVar) {
            this();
        }

        public void c(com.google.android.exoplayer2.ui.a aVar, long j, boolean z) {
            PlayerControlView.this.V = false;
            if (!z && PlayerControlView.this.O != null && aVar.a()) {
                PlayerControlView.this.Q(j);
            }
            PlayerControlView.this.F();
        }

        public void d(com.google.android.exoplayer2.ui.a aVar, long j) {
            if (PlayerControlView.this.o != null) {
                PlayerControlView.this.o.setText(h0.Q(PlayerControlView.this.s, PlayerControlView.this.t, j));
            }
            if (PlayerControlView.this.p != null) {
                PlayerControlView.this.p.setText(h0.Q(PlayerControlView.this.s, PlayerControlView.this.t, j));
            }
        }

        public void e(com.google.android.exoplayer2.ui.a aVar, long j) {
            if (PlayerControlView.this.M != null) {
                PlayerControlView.this.M.a(j);
            }
            PlayerControlView playerControlView = PlayerControlView.this;
            playerControlView.removeCallbacks(playerControlView.k0);
            PlayerControlView.this.V = true;
        }

        public void n(u0 u0Var, Object obj, int i) {
            PlayerControlView.this.X();
            PlayerControlView.this.c0();
            PlayerControlView.this.Z();
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            PlayerControlView playerControlView = PlayerControlView.this;
            if (playerControlView.O != null) {
                if (playerControlView.c == view) {
                    PlayerControlView.this.O.next();
                } else if (PlayerControlView.this.b == view) {
                    PlayerControlView.this.O.previous();
                } else if (PlayerControlView.this.i == view) {
                    PlayerControlView.this.C();
                } else if (PlayerControlView.this.j == view) {
                    PlayerControlView.this.N();
                } else {
                    PlayerControlView playerControlView2 = PlayerControlView.this;
                    if (playerControlView2.e == view) {
                        if (playerControlView2.O.getPlaybackState() == 1) {
                            if (PlayerControlView.this.R != null) {
                                PlayerControlView.this.R.preparePlayback();
                            }
                        } else if (PlayerControlView.this.O.getPlaybackState() == 4) {
                            PlayerControlView playerControlView3 = PlayerControlView.this;
                            j3.f fVar = playerControlView3.P;
                            m0 m0Var = playerControlView3.O;
                            fVar.a(m0Var, m0Var.getCurrentWindowIndex(), -9223372036854775807L);
                        }
                        PlayerControlView playerControlView4 = PlayerControlView.this;
                        playerControlView4.P.b(playerControlView4.O, true);
                        PlayerControlView.this.z(2);
                    } else if (playerControlView2.f == view) {
                        if (playerControlView2.O.getPlaybackState() == 1) {
                            if (PlayerControlView.this.R != null) {
                                PlayerControlView.this.R.preparePlayback();
                            }
                        } else if (PlayerControlView.this.O.getPlaybackState() == 4) {
                            PlayerControlView playerControlView5 = PlayerControlView.this;
                            j3.f fVar2 = playerControlView5.P;
                            m0 m0Var2 = playerControlView5.O;
                            fVar2.a(m0Var2, m0Var2.getCurrentWindowIndex(), -9223372036854775807L);
                        }
                        PlayerControlView playerControlView6 = PlayerControlView.this;
                        playerControlView6.P.b(playerControlView6.O, true);
                        PlayerControlView.this.z(2);
                    } else if (playerControlView2.g == view) {
                        PlayerControlView playerControlView7 = PlayerControlView.this;
                        playerControlView7.P.b(playerControlView7.O, false);
                        PlayerControlView.this.z(1);
                    } else if (PlayerControlView.this.h == view) {
                        PlayerControlView playerControlView8 = PlayerControlView.this;
                        playerControlView8.P.b(playerControlView8.O, false);
                        PlayerControlView.this.z(1);
                    } else if (PlayerControlView.this.k == view) {
                        PlayerControlView playerControlView9 = PlayerControlView.this;
                        j3.f fVar3 = playerControlView9.P;
                        m0 m0Var3 = playerControlView9.O;
                        fVar3.c(m0Var3, v.a(m0Var3.getRepeatMode(), PlayerControlView.this.c0));
                    } else if (PlayerControlView.this.l == view) {
                        PlayerControlView playerControlView10 = PlayerControlView.this;
                        j3.f fVar4 = playerControlView10.P;
                        m0 m0Var4 = playerControlView10.O;
                        fVar4.d(m0Var4, !m0Var4.getShuffleModeEnabled());
                    }
                }
            }
            PlayerControlView.this.F();
        }

        public void onPlayerStateChanged(boolean z, int i) {
            Activity activityN = s.e.n(PlayerControlView.this.getContext());
            if (activityN == null) {
                return;
            }
            if (z) {
                activityN.getWindow().addFlags(128);
            } else {
                activityN.getWindow().clearFlags(128);
            }
            PlayerControlView.this.Y();
            PlayerControlView.this.Z();
        }

        public void onPositionDiscontinuity(int i) {
            PlayerControlView.this.X();
            PlayerControlView.this.Z();
        }

        public void onRepeatModeChanged(int i) {
            PlayerControlView.this.a0();
            PlayerControlView.this.X();
        }

        public void onShuffleModeEnabledChanged(boolean z) {
            PlayerControlView.this.b0();
            PlayerControlView.this.X();
        }
    }

    public interface f {
        void onVisibilityChange(int i);
    }

    public PlayerControlView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    @SuppressLint({"InlinedApi"})
    public static boolean H(int i) {
        return i == 90 || i == 89 || i == 85 || i == 126 || i == 127 || i == 87 || i == 88;
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent me) {
        DetectTouchUtils.viewOnTouch("com.google.android.exoplayer", this, me);
        return super.dispatchTouchEvent(me);
    }

    @Override // android.widget.FrameLayout, android.view.View
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        if (1 == 0) {
            setMeasuredDimension(0, 0);
        } else {
            super.onMeasure(widthMeasureSpec, heightMeasureSpec);
        }
    }

    static {
        d0.a("goog.exo.ui");
    }

    public PlayerControlView(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, attributeSet);
    }

    public static int D(TypedArray typedArray, int i) {
        return typedArray.getInt(R.styleable.PlayerControlView_repeat_toggle_modes, i);
    }

    public final void C() {
        if (this.a0 <= 0) {
            return;
        }
        long duration = this.O.getDuration();
        long currentPosition = this.O.getCurrentPosition() + ((long) this.a0);
        if (duration != -9223372036854775807L) {
            currentPosition = Math.min(currentPosition, duration);
        }
        P(currentPosition);
    }

    public final void F() {
        removeCallbacks(this.k0);
        if (this.b0 <= 0) {
            this.e0 = -9223372036854775807L;
            return;
        }
        long jUptimeMillis = SystemClock.uptimeMillis();
        int i = this.b0;
        this.e0 = jUptimeMillis + ((long) i);
        if (this.S) {
            postDelayed(this.k0, i);
        }
    }

    public boolean I() {
        m0 m0Var = this.O;
        return (m0Var == null || m0Var.getPlaybackState() == 4 || this.O.getPlaybackState() == 1 || !this.O.getPlayWhenReady()) ? false : true;
    }

    public void K() {
        View view = this.I;
        if (view != null && view.animate() != null) {
            this.I.animate().cancel();
        }
        View view2 = this.K;
        if (view2 != null && view2.animate() != null) {
            this.K.animate().cancel();
        }
        View view3 = this.G;
        if (view3 != null && view3.animate() != null) {
            this.G.animate().cancel();
        }
        View view4 = this.H;
        if (view4 != null && view4.animate() != null) {
            this.H.animate().cancel();
        }
        View view5 = this.J;
        if (view5 == null || view5.animate() == null) {
            return;
        }
        this.J.animate().cancel();
    }

    public void L(@NonNull s.a.b bVar) {
        this.N.remove(bVar);
    }

    public void N() {
        if (this.W <= 0) {
            return;
        }
        P(Math.max(this.O.getCurrentPosition() - ((long) this.W), 0L));
    }

    public final void O(int i, long j) {
        if (this.P.a(this.O, i, j)) {
            return;
        }
        Z();
    }

    public final void P(long j) {
        O(this.O.getCurrentWindowIndex(), j);
    }

    public final void Q(long j) {
        int currentWindowIndex;
        u0 currentTimeline = this.O.getCurrentTimeline();
        if (this.U && !currentTimeline.q()) {
            int iP = currentTimeline.p();
            currentWindowIndex = 0;
            while (true) {
                long jC = currentTimeline.n(currentWindowIndex, this.v).c();
                if (j < jC) {
                    break;
                }
                if (currentWindowIndex == iP - 1) {
                    j = jC;
                    break;
                } else {
                    j -= jC;
                    currentWindowIndex++;
                }
            }
        } else {
            currentWindowIndex = this.O.getCurrentWindowIndex();
        }
        O(currentWindowIndex, j);
    }

    public final void R(boolean z, View view) {
        if (view == null) {
            return;
        }
        view.setEnabled(z);
        view.setAlpha(z ? 1.0f : 0.3f);
        view.setVisibility(0);
    }

    public void S() {
        if (this.F == null || this.G == null) {
            return;
        }
        s.a.a aVar = this.L;
        if (aVar != null) {
            aVar.a(true);
        }
        z(3);
        s.a.a(this.I).setListener(null).start();
        s.a.a(this.G).start();
        if (this.d.booleanValue()) {
            s.a.b(this.J).start();
        }
        View view = this.K;
        if (view != null) {
            s.a.a(view).start();
        }
        View view2 = this.H;
        if (view2 != null) {
            s.a.a(view2).setListener(null).start();
        }
    }

    public void T() {
        if (this.F == null || this.G == null) {
            E();
            return;
        }
        s.a.a aVar = this.L;
        if (aVar != null) {
            aVar.a(false);
        }
        s.a.d(this.G, true).start();
        View view = this.J;
        if (view != null) {
            s.a.e(view).start();
        }
        View view2 = this.H;
        if (view2 != null) {
            s.a.d(view2, true).start();
        }
        View view3 = this.K;
        if (view3 != null) {
            s.a.d(view3, false).start();
        }
        z(3);
        s.a.d(this.I, false).setListener(new c()).start();
    }

    public final void Z() {
        long j;
        long bufferedPosition;
        long j2;
        int i;
        long contentPosition;
        u0.c cVar;
        int i2;
        if (this.S) {
            m0 m0Var = this.O;
            long j3 = 0;
            boolean z = true;
            if (m0Var != null) {
                u0 currentTimeline = m0Var.getCurrentTimeline();
                if (currentTimeline.q()) {
                    j2 = 0;
                    i = 0;
                } else {
                    int currentWindowIndex = this.O.getCurrentWindowIndex();
                    boolean z2 = this.U;
                    int i3 = z2 ? 0 : currentWindowIndex;
                    int iP = z2 ? currentTimeline.p() - 1 : currentWindowIndex;
                    long j4 = 0;
                    j2 = 0;
                    i = 0;
                    while (i3 <= iP) {
                        if (i3 == currentWindowIndex) {
                            j2 = j4;
                        }
                        currentTimeline.n(i3, this.v);
                        u0.c cVar2 = this.v;
                        int i5 = iP;
                        if (cVar2.l == -9223372036854775807L) {
                            e5.a.f(this.U ^ z);
                            break;
                        }
                        int i6 = cVar2.i;
                        while (true) {
                            cVar = this.v;
                            if (i6 <= cVar.j) {
                                currentTimeline.f(i6, this.u);
                                int iC = this.u.c();
                                int i7 = 0;
                                while (i7 < iC) {
                                    long jF = this.u.f(i7);
                                    if (jF == Long.MIN_VALUE) {
                                        i2 = currentWindowIndex;
                                        long j5 = this.u.d;
                                        if (j5 != -9223372036854775807L) {
                                            jF = j5;
                                        }
                                        i7++;
                                        currentWindowIndex = i2;
                                    } else {
                                        i2 = currentWindowIndex;
                                    }
                                    long jL = jF + this.u.l();
                                    if (jL >= 0 && jL <= this.v.l) {
                                        long[] jArr = this.f0;
                                        if (i == jArr.length) {
                                            int length = jArr.length == 0 ? 1 : jArr.length * 2;
                                            this.f0 = Arrays.copyOf(jArr, length);
                                            this.g0 = Arrays.copyOf(this.g0, length);
                                        }
                                        this.f0[i] = j.b(j4 + jL);
                                        this.g0[i] = this.u.m(i7);
                                        i++;
                                    }
                                    i7++;
                                    currentWindowIndex = i2;
                                }
                                i6++;
                            }
                        }
                        j4 += cVar.l;
                        i3++;
                        iP = i5;
                        currentWindowIndex = currentWindowIndex;
                        z = true;
                    }
                    j3 = j4;
                }
                long jB = j.b(j3);
                long jB2 = j.b(j2);
                if (this.O.isPlayingAd()) {
                    contentPosition = jB2 + this.O.getContentPosition();
                    bufferedPosition = contentPosition;
                } else {
                    long currentPosition = this.O.getCurrentPosition() + jB2;
                    bufferedPosition = jB2 + this.O.getBufferedPosition();
                    contentPosition = currentPosition;
                }
                Iterator<s.a.b> it = this.N.iterator();
                while (it.hasNext()) {
                    it.next().b(contentPosition, bufferedPosition, jB);
                }
                if (this.q != null) {
                    int length2 = this.h0.length;
                    int i8 = i + length2;
                    long[] jArr2 = this.f0;
                    if (i8 > jArr2.length) {
                        this.f0 = Arrays.copyOf(jArr2, i8);
                        this.g0 = Arrays.copyOf(this.g0, i8);
                    }
                    System.arraycopy(this.h0, 0, this.f0, i, length2);
                    System.arraycopy(this.i0, 0, this.g0, i, length2);
                    this.q.setAdGroupTimesMs(this.f0, this.g0, i8);
                    com.google.android.exoplayer2.ui.a aVar = this.r;
                    if (aVar != null) {
                        aVar.setAdGroupTimesMs(this.f0, this.g0, i8);
                    }
                }
                j = jB;
                j3 = contentPosition;
            } else {
                j = 0;
                bufferedPosition = 0;
            }
            b5.b bVar = this.M;
            if (bVar != null) {
                bVar.a(j3);
            }
            TextView textView = this.m;
            if (textView != null) {
                textView.setText(h0.Q(this.s, this.t, j));
            }
            TextView textView2 = this.n;
            if (textView2 != null) {
                textView2.setText(h0.Q(this.s, this.t, j));
            }
            TextView textView3 = this.o;
            if (textView3 != null && !this.V) {
                textView3.setText(h0.Q(this.s, this.t, j3));
            }
            TextView textView4 = this.p;
            if (textView4 != null && !this.V) {
                textView4.setText(h0.Q(this.s, this.t, j3));
            }
            com.google.android.exoplayer2.ui.a aVar2 = this.q;
            if (aVar2 != null) {
                aVar2.setPosition(j3);
                this.q.setBufferedPosition(bufferedPosition);
                this.q.setDuration(j);
            }
            com.google.android.exoplayer2.ui.a aVar3 = this.r;
            if (aVar3 != null) {
                aVar3.setPosition(j3);
                this.r.setBufferedPosition(bufferedPosition);
                this.r.setDuration(j);
            }
            removeCallbacks(this.j0);
            m0 m0Var2 = this.O;
            int playbackState = m0Var2 == null ? 1 : m0Var2.getPlaybackState();
            if (playbackState == 1 || playbackState == 4) {
                return;
            }
            postDelayed(this.j0, 1000L);
        }
    }

    public final void c0() {
        m0 m0Var = this.O;
        if (m0Var == null) {
            return;
        }
        this.U = this.T && A(m0Var.getCurrentTimeline(), this.v);
    }

    public View getExoControllerTop() {
        return this.I;
    }

    public AppCompatCheckBox getExoFullscreen() {
        return this.D;
    }

    public View getExo_controller_top_status() {
        return this.K;
    }

    public int getIcFullscreenSelector() {
        return this.C;
    }

    public View getPlayButton() {
        return this.e;
    }

    public View getPlayButton1() {
        return this.f;
    }

    public boolean getShowShuffleButton() {
        return this.d0;
    }

    public int getShowTimeoutMs() {
        return this.b0;
    }

    public TextView getSwitchText() {
        return this.E;
    }

    public com.google.android.exoplayer2.ui.a getTimeBar() {
        return this.q;
    }

    public com.google.android.exoplayer2.ui.a getTimeBar1() {
        return this.r;
    }

    public void setAnimatorListener(s.a.a aVar) {
        this.L = aVar;
    }

    public void setCallBack(d dVar) {
        this.l0 = dVar;
    }

    public void setControlDispatcher(@Nullable j3.f fVar) {
        if (fVar == null) {
            fVar = new g();
        }
        this.P = fVar;
    }

    public void setFastForwardIncrementMs(int i) {
        this.a0 = i;
        X();
    }

    public void setFullscreenStyle(@DrawableRes int i) {
        this.C = i;
        if (getExoFullscreen() != null) {
            getExoFullscreen().setButtonDrawable(i);
        }
    }

    public void setPlayTimeListener(b5.b bVar) {
        this.M = bVar;
    }

    public void setPlaybackPreparer(@Nullable l0 l0Var) {
        this.R = l0Var;
    }

    public void setPlayer(m0 m0Var) {
        m0 m0Var2 = this.O;
        if (m0Var2 == m0Var) {
            return;
        }
        if (m0Var2 != null) {
            m0Var2.e(this.a);
        }
        this.O = m0Var;
        if (m0Var != null) {
            m0Var.a(this.a);
        }
        W();
    }

    public void setRepeatToggleModes(int i) {
        this.c0 = i;
        m0 m0Var = this.O;
        if (m0Var != null) {
            int repeatMode = m0Var.getRepeatMode();
            if (i == 0 && repeatMode != 0) {
                this.P.c(this.O, 0);
                return;
            }
            if (i == 1 && repeatMode == 2) {
                this.P.c(this.O, 1);
            } else if (i == 2 && repeatMode == 1) {
                this.P.c(this.O, 2);
            }
        }
    }

    public void setRewindIncrementMs(int i) {
        this.W = i;
        X();
    }

    public void setShowMultiWindowTimeBar(boolean z) {
        this.T = z;
        c0();
    }

    public void setShowShuffleButton(boolean z) {
        this.d0 = z;
        b0();
    }

    public void setShowTimeoutMs(int i) {
        this.b0 = i;
        if (J()) {
            F();
        }
    }

    public void setTitle(@NonNull String str) {
        this.F.setText(str);
    }

    public void setVisibilityListener(f fVar) {
        this.Q = fVar;
    }

    public void y(@NonNull s.a.b bVar) {
        this.N.add(bVar);
    }

    public void z(int i) {
        d dVar = this.l0;
        if (dVar != null) {
            dVar.a(i);
        }
    }

    public PlayerControlView(Context context, AttributeSet attributeSet, int i, AttributeSet attributeSet2) {
        super(context, attributeSet, i);
        this.d = Boolean.FALSE;
        this.C = R.drawable.ic_fullscreen_selector;
        this.j0 = new a();
        this.k0 = new b();
        this.N = new CopyOnWriteArraySet<>();
        int resourceId = R.layout.exo_player_control_view;
        this.W = 5000;
        this.a0 = 5000;
        this.b0 = 5000;
        this.c0 = 0;
        this.e0 = -9223372036854775807L;
        this.d0 = false;
        if (attributeSet2 != null) {
            TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet2, R.styleable.PlayerControlView, 0, 0);
            try {
                this.W = typedArrayObtainStyledAttributes.getInt(R.styleable.PlayerControlView_rewind_increment, this.W);
                this.a0 = typedArrayObtainStyledAttributes.getInt(R.styleable.PlayerControlView_fastforward_increment, this.a0);
                this.b0 = typedArrayObtainStyledAttributes.getInt(R.styleable.PlayerControlView_show_timeout, this.b0);
                resourceId = typedArrayObtainStyledAttributes.getResourceId(R.styleable.PlayerControlView_controller_layout_id, resourceId);
                this.c0 = D(typedArrayObtainStyledAttributes, this.c0);
                this.d0 = typedArrayObtainStyledAttributes.getBoolean(R.styleable.PlayerControlView_show_shuffle_button, this.d0);
                this.C = typedArrayObtainStyledAttributes.getResourceId(R.styleable.PlayerControlView_player_fullscreen_image_selector, this.C);
                typedArrayObtainStyledAttributes.recycle();
            } catch (Throwable th) {
                typedArrayObtainStyledAttributes.recycle();
                throw th;
            }
        }
        this.u = new u0.b();
        this.v = new u0.c();
        StringBuilder sb = new StringBuilder();
        this.s = sb;
        this.t = new Formatter(sb, Locale.getDefault());
        this.f0 = new long[0];
        this.g0 = new boolean[0];
        this.h0 = new long[0];
        this.i0 = new boolean[0];
        e eVar = new e(this, null);
        this.a = eVar;
        this.P = new g();
        LayoutInflater.from(context).inflate(resourceId, this).setVisibility(8);
        setDescendantFocusability(262144);
        this.m = (TextView) findViewById(R.id.exo_duration);
        this.n = (TextView) findViewById(R.id.exo_duration1);
        this.o = (TextView) findViewById(R.id.exo_position);
        this.p = (TextView) findViewById(R.id.exo_position1);
        com.google.android.exoplayer2.ui.a aVar = (com.google.android.exoplayer2.ui.a) findViewById(R.id.exo_progress);
        this.q = aVar;
        com.google.android.exoplayer2.ui.a aVar2 = (com.google.android.exoplayer2.ui.a) findViewById(R.id.exo_progress1);
        this.r = aVar2;
        AppCompatCheckBox appCompatCheckBox = (AppCompatCheckBox) findViewById(R.id.exo_video_fullscreen);
        this.D = appCompatCheckBox;
        this.E = (TextView) findViewById(R.id.exo_video_switch);
        TextView textView = (TextView) findViewById(R.id.exo_controls_title);
        this.F = textView;
        this.G = findViewById(R.id.exo_controller_bottom);
        this.H = findViewById(R.id.exo_controller_bottom1);
        this.I = findViewById(R.id.exo_controller_top);
        this.J = findViewById(R.id.exo_controller_center_view);
        this.K = findViewById(R.id.exo_controller_top_status);
        if (this.I == null) {
            this.I = textView;
        }
        if (appCompatCheckBox != null) {
            appCompatCheckBox.setButtonDrawable(this.C);
            if (s.e.m(getContext())) {
                appCompatCheckBox.setVisibility(8);
            }
        }
        if (aVar != null) {
            aVar.b(eVar);
        }
        if (aVar2 != null) {
            aVar2.b(eVar);
        }
        View viewFindViewById = findViewById(R.id.exo_play);
        this.e = viewFindViewById;
        View viewFindViewById2 = findViewById(R.id.exo_play1);
        this.f = viewFindViewById2;
        if (viewFindViewById != null) {
            viewFindViewById.setOnClickListener(eVar);
        }
        if (viewFindViewById2 != null) {
            viewFindViewById2.setOnClickListener(eVar);
        }
        View viewFindViewById3 = findViewById(R.id.exo_pause);
        this.g = viewFindViewById3;
        View viewFindViewById4 = findViewById(R.id.exo_pause1);
        this.h = viewFindViewById4;
        if (viewFindViewById3 != null) {
            viewFindViewById3.setOnClickListener(eVar);
        }
        if (viewFindViewById4 != null) {
            viewFindViewById4.setOnClickListener(eVar);
        }
        View viewFindViewById5 = findViewById(R.id.exo_prev);
        this.b = viewFindViewById5;
        if (viewFindViewById5 != null) {
            viewFindViewById5.setOnClickListener(eVar);
        }
        View viewFindViewById6 = findViewById(R.id.exo_next);
        this.c = viewFindViewById6;
        if (viewFindViewById6 != null) {
            viewFindViewById6.setOnClickListener(eVar);
        }
        View viewFindViewById7 = findViewById(R.id.exo_rew);
        this.j = viewFindViewById7;
        if (viewFindViewById7 != null) {
            viewFindViewById7.setOnClickListener(eVar);
        }
        View viewFindViewById8 = findViewById(R.id.exo_ffwd);
        this.i = viewFindViewById8;
        if (viewFindViewById8 != null) {
            viewFindViewById8.setOnClickListener(eVar);
        }
        ImageView imageView = (ImageView) findViewById(R.id.exo_repeat_toggle);
        this.k = imageView;
        if (imageView != null) {
            imageView.setOnClickListener(eVar);
        }
        View viewFindViewById9 = findViewById(R.id.exo_shuffle);
        this.l = viewFindViewById9;
        if (viewFindViewById9 != null) {
            viewFindViewById9.setOnClickListener(eVar);
        }
        Resources resources = context.getResources();
        this.w = resources.getDrawable(R.drawable.exo_controls_repeat_off);
        this.x = resources.getDrawable(R.drawable.exo_controls_repeat_one);
        this.y = resources.getDrawable(R.drawable.exo_controls_repeat_all);
        this.z = resources.getString(R.string.exo_controls_repeat_off_description);
        this.A = resources.getString(R.string.exo_controls_repeat_one_description);
        this.B = resources.getString(R.string.exo_controls_repeat_all_description);
    }

    public static boolean A(u0 u0Var, u0.c cVar) {
        if (u0Var.p() > 100) {
            return false;
        }
        int iP = u0Var.p();
        for (int i = 0; i < iP; i++) {
            if (u0Var.n(i, cVar).l == -9223372036854775807L) {
                return false;
            }
        }
        return true;
    }

    public boolean B(KeyEvent keyEvent) {
        int keyCode = keyEvent.getKeyCode();
        if (this.O == null || !H(keyCode)) {
            return false;
        }
        if (keyEvent.getAction() == 0) {
            if (keyCode == 90) {
                C();
            } else if (keyCode == 89) {
                N();
            } else if (keyEvent.getRepeatCount() == 0) {
                if (keyCode != 85) {
                    if (keyCode != 87) {
                        if (keyCode != 88) {
                            if (keyCode != 126) {
                                if (keyCode == 127) {
                                    this.P.b(this.O, false);
                                }
                            } else {
                                this.P.b(this.O, true);
                            }
                        } else {
                            m0 m0Var = this.O;
                            if (m0Var != null) {
                                m0Var.previous();
                            }
                        }
                    } else {
                        m0 m0Var2 = this.O;
                        if (m0Var2 != null) {
                            m0Var2.next();
                        }
                    }
                } else {
                    j3.f fVar = this.P;
                    m0 m0Var3 = this.O;
                    fVar.b(m0Var3, !m0Var3.getPlayWhenReady());
                }
            }
        }
        return true;
    }

    public void E() {
        if (J()) {
            setVisibility(8);
            f fVar = this.Q;
            if (fVar != null) {
                fVar.onVisibilityChange(getVisibility());
            }
            removeCallbacks(this.k0);
            this.e0 = -9223372036854775807L;
        }
    }

    public void G() {
        if (J()) {
            setVisibility(8);
            removeCallbacks(this.j0);
            removeCallbacks(this.k0);
            this.e0 = -9223372036854775807L;
        }
    }

    public boolean J() {
        if (getVisibility() == 0) {
            return true;
        }
        return false;
    }

    public void M() {
        View view;
        View view2;
        View view3;
        View view4;
        boolean zI = I();
        if (!zI && (view4 = this.e) != null) {
            view4.requestFocus();
            return;
        }
        if (!zI && (view3 = this.f) != null) {
            view3.requestFocus();
            return;
        }
        if (zI && (view2 = this.g) != null) {
            view2.requestFocus();
        } else if (zI && (view = this.h) != null) {
            view.requestFocus();
        }
    }

    public void U() {
        if (!J()) {
            setVisibility(0);
            f fVar = this.Q;
            if (fVar != null) {
                fVar.onVisibilityChange(getVisibility());
            }
            W();
            M();
        }
        F();
    }

    public void V() {
        W();
        M();
        this.P.b(this.O, false);
        removeCallbacks(this.j0);
        removeCallbacks(this.k0);
        this.F.setAlpha(1.0f);
        this.F.setTranslationY(0.0f);
        if (!J()) {
            setVisibility(0);
        }
    }

    public void W() {
        Y();
        X();
        a0();
        b0();
        Z();
    }

    public final void X() {
        u0 currentTimeline;
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        if (J() && this.S) {
            m0 m0Var = this.O;
            if (m0Var != null) {
                currentTimeline = m0Var.getCurrentTimeline();
            } else {
                currentTimeline = null;
            }
            boolean z6 = true;
            if (currentTimeline != null && !currentTimeline.q()) {
                z = true;
            } else {
                z = false;
            }
            if (z && !this.O.isPlayingAd()) {
                currentTimeline.n(this.O.getCurrentWindowIndex(), this.v);
                u0.c cVar = this.v;
                z3 = cVar.f;
                if (!z3 && cVar.g && this.O.getPreviousWindowIndex() == -1) {
                    z2 = false;
                } else {
                    z2 = true;
                }
                if (!this.v.g && this.O.getNextWindowIndex() == -1) {
                    z4 = false;
                } else {
                    z4 = true;
                }
            } else {
                z2 = false;
                z3 = false;
                z4 = false;
            }
            R(z2, this.b);
            R(z4, this.c);
            if (this.a0 > 0 && z3) {
                z5 = true;
            } else {
                z5 = false;
            }
            R(z5, this.i);
            if (this.W <= 0 || !z3) {
                z6 = false;
            }
            R(z6, this.j);
            com.google.android.exoplayer2.ui.a aVar = this.q;
            if (aVar != null) {
                aVar.setEnabled(z3);
            }
            com.google.android.exoplayer2.ui.a aVar2 = this.r;
            if (aVar2 != null) {
                aVar2.setEnabled(z3);
            }
        }
    }

    public void Y() {
        boolean z;
        boolean z2;
        int i;
        boolean z3;
        int i2;
        boolean z4;
        int i3;
        if (J() && this.S) {
            boolean zI = I();
            View view = this.e;
            int i5 = 8;
            boolean z5 = true;
            if (view != null) {
                if (zI && view.isFocused()) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                z = z4 | false;
                View view2 = this.e;
                if (zI) {
                    i3 = 8;
                } else {
                    i3 = 0;
                }
                view2.setVisibility(i3);
            } else {
                z = false;
            }
            View view3 = this.f;
            if (view3 != null) {
                if (zI && view3.isFocused()) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                z |= z3;
                View view4 = this.f;
                if (zI) {
                    i2 = 8;
                } else {
                    i2 = 0;
                }
                view4.setVisibility(i2);
            }
            View view5 = this.g;
            if (view5 != null) {
                if (!zI && view5.isFocused()) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                z |= z2;
                View view6 = this.g;
                if (!zI) {
                    i = 8;
                } else {
                    i = 0;
                }
                view6.setVisibility(i);
            }
            View view7 = this.h;
            if (view7 != null) {
                if (zI || !view7.isFocused()) {
                    z5 = false;
                }
                z |= z5;
                View view8 = this.h;
                if (zI) {
                    i5 = 0;
                }
                view8.setVisibility(i5);
            }
            if (z) {
                M();
            }
        }
    }

    public final void a0() {
        ImageView imageView;
        if (J() && this.S && (imageView = this.k) != null) {
            if (this.c0 == 0) {
                imageView.setVisibility(8);
                return;
            }
            if (this.O == null) {
                R(false, imageView);
                return;
            }
            R(true, imageView);
            int repeatMode = this.O.getRepeatMode();
            if (repeatMode != 0) {
                if (repeatMode != 1) {
                    if (repeatMode == 2) {
                        this.k.setImageDrawable(this.y);
                        this.k.setContentDescription(this.B);
                    }
                } else {
                    this.k.setImageDrawable(this.x);
                    this.k.setContentDescription(this.A);
                }
            } else {
                this.k.setImageDrawable(this.w);
                this.k.setContentDescription(this.z);
            }
            this.k.setVisibility(0);
        }
    }

    public final void b0() {
        View view;
        float f2;
        if (J() && this.S && (view = this.l) != null) {
            if (!this.d0) {
                view.setVisibility(8);
                return;
            }
            m0 m0Var = this.O;
            if (m0Var == null) {
                R(false, view);
                return;
            }
            if (m0Var.getShuffleModeEnabled()) {
                f2 = 1.0f;
            } else {
                f2 = 0.3f;
            }
            view.setAlpha(f2);
            this.l.setEnabled(true);
            this.l.setVisibility(0);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        if (!B(keyEvent) && !super.dispatchKeyEvent(keyEvent)) {
            return false;
        }
        return true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.S = true;
        long j = this.e0;
        if (j != -9223372036854775807L) {
            long jUptimeMillis = j - SystemClock.uptimeMillis();
            if (jUptimeMillis <= 0) {
                E();
            } else {
                postDelayed(this.k0, jUptimeMillis);
            }
        } else if (J()) {
            F();
        }
        W();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.S = false;
        removeCallbacks(this.j0);
        removeCallbacks(this.k0);
        K();
    }

    public void setFull(boolean z) {
        this.d = Boolean.valueOf(z);
    }
}
