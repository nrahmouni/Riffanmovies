package com.applovin.impl;

import android.R;
import android.app.Activity;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Color;
import android.graphics.drawable.AnimatedVectorDrawable;
import android.media.MediaPlayer;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.StrictMode;
import android.os.SystemClock;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.ProgressBar;
import com.applovin.adview.AppLovinAdView;
import com.applovin.communicator.AppLovinCommunicator;
import com.applovin.communicator.AppLovinCommunicatorMessage;
import com.applovin.communicator.AppLovinCommunicatorSubscriber;
import com.applovin.impl.adview.AppLovinTouchToClickListener;
import com.applovin.impl.adview.AppLovinVideoView;
import com.applovin.impl.sdk.utils.CollectionUtils;
import com.applovin.impl.sdk.utils.ImageViewUtils;
import com.applovin.impl.sdk.utils.StringUtils;
import com.applovin.sdk.AppLovinAdClickListener;
import com.applovin.sdk.AppLovinAdDisplayListener;
import com.applovin.sdk.AppLovinAdVideoPlaybackListener;
import com.applovin.sdk.AppLovinSdkUtils;
import com.iab.omid.library.applovin.adsession.FriendlyObstructionPurpose;
import com.safedk.android.analytics.brandsafety.creatives.CreativeInfoManager;
import com.safedk.android.internal.partials.AppLovinVideoBridge;
import com.safedk.android.internal.special.SpecialsBridge;
import com.safedk.android.utils.Logger;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public class v1 extends r1 implements AppLovinCommunicatorSubscriber {
    private final w1 N;
    private MediaPlayer O;
    private final View P;
    public final AppLovinVideoView Q;
    public final com.applovin.impl.a R;
    public final com.applovin.impl.adview.g S;
    public e0 T;
    public final ImageView U;
    public com.applovin.impl.adview.l V;
    public final ProgressBar W;
    public ProgressBar X;
    public ImageView Y;
    private final e Z;
    private final d a0;
    private final Handler b0;
    private final Handler c0;
    public final w0 d0;
    public final w0 e0;
    private final boolean f0;
    public boolean g0;
    public long h0;
    private int i0;
    private int j0;
    public boolean k0;
    private boolean l0;
    private final AtomicBoolean m0;
    private final AtomicBoolean n0;
    private long o0;
    private long p0;

    public class a implements w0.b {
        public final /* synthetic */ int a;

        public a(int i) {
            this.a = i;
        }

        public void a() {
            v1 v1Var = v1.this;
            if (v1Var.T != null) {
                long seconds = ((long) this.a) - TimeUnit.MILLISECONDS.toSeconds(v1Var.Q.getCurrentPosition());
                if (seconds <= 0) {
                    ((r1) v1.this).v = true;
                } else if (v1.this.R()) {
                    v1.this.T.setProgress((int) seconds);
                }
            }
        }

        public boolean b() {
            return v1.this.R();
        }
    }

    public class b implements w0.b {
        public final /* synthetic */ Integer a;

        public b(Integer num) {
            this.a = num;
        }

        public void a() {
            v1 v1Var = v1.this;
            if (v1Var.k0) {
                v1Var.W.setVisibility(8);
            } else {
                v1.this.W.setProgress((int) ((v1Var.Q.getCurrentPosition() / v1.this.h0) * this.a.intValue()));
            }
        }

        public boolean b() {
            return !v1.this.k0;
        }
    }

    public class c implements w0.b {
        public final /* synthetic */ long a;
        public final /* synthetic */ Integer b;
        public final /* synthetic */ Long c;

        public c(long j, Integer num, Long l) {
            this.a = j;
            this.b = num;
            this.c = l;
        }

        public void a() {
            v1.this.X.setProgress((int) ((((r1) v1.this).r / this.a) * this.b.intValue()));
            ((r1) v1.this).r += this.c.longValue();
        }

        public boolean b() {
            return ((r1) v1.this).r < this.a;
        }
    }

    public class d implements z7.a {
        private d() {
        }

        public void a(com.applovin.impl.adview.l lVar) {
            com.applovin.impl.sdk.o oVar = ((r1) v1.this).c;
            if (com.applovin.impl.sdk.o.a()) {
                ((r1) v1.this).c.a("AppLovinFullscreenActivity", "Closing ad from video button...");
            }
            v1.this.a("video_button");
        }

        public void b(com.applovin.impl.adview.l lVar) {
            com.applovin.impl.sdk.o oVar = ((r1) v1.this).c;
            if (com.applovin.impl.sdk.o.a()) {
                ((r1) v1.this).c.a("AppLovinFullscreenActivity", "Clicking through from video button...");
            }
            v1.this.a(lVar.getAndClearLastClickEvent(), (Bundle) null);
        }

        public /* synthetic */ d(v1 v1Var, a aVar) {
            this();
        }

        public void c(com.applovin.impl.adview.l lVar) {
            com.applovin.impl.sdk.o oVar = ((r1) v1.this).c;
            if (com.applovin.impl.sdk.o.a()) {
                ((r1) v1.this).c.a("AppLovinFullscreenActivity", "Fully Watched from video button...");
            }
            ((r1) v1.this).K = true;
        }

        public void d(com.applovin.impl.adview.l lVar) {
            com.applovin.impl.sdk.o oVar = ((r1) v1.this).c;
            if (com.applovin.impl.sdk.o.a()) {
                ((r1) v1.this).c.a("AppLovinFullscreenActivity", "Skipping video from video button...");
            }
            v1.this.V();
        }

        public void a(com.applovin.impl.adview.l lVar, Bundle bundle) {
            com.applovin.impl.sdk.o oVar = ((r1) v1.this).c;
            if (com.applovin.impl.sdk.o.a()) {
                ((r1) v1.this).c.a("AppLovinFullscreenActivity", "Attempting to launch Direct Download from video button...");
            }
            v1.this.a(lVar.getAndClearLastClickEvent(), bundle);
        }

        public void b(Uri uri, com.applovin.impl.adview.l lVar) {
            com.applovin.impl.sdk.o oVar = ((r1) v1.this).c;
            if (com.applovin.impl.sdk.o.a()) {
                ((r1) v1.this).c.a("AppLovinFullscreenActivity", "Attempting to report a template error from video button...");
            }
            x6.c(uri, ((r1) v1.this).i.getController().g(), ((r1) v1.this).b);
        }

        public void a(Uri uri, com.applovin.impl.adview.l lVar) {
            com.applovin.impl.sdk.o oVar = ((r1) v1.this).c;
            if (com.applovin.impl.sdk.o.a()) {
                ((r1) v1.this).c.a("AppLovinFullscreenActivity", "Attempting to load a url from video button...");
            }
            x6.a(uri, ((r1) v1.this).i.getController(), ((r1) v1.this).b);
        }
    }

    public class e implements MediaPlayer.OnPreparedListener, MediaPlayer.OnErrorListener, MediaPlayer.OnInfoListener, MediaPlayer.OnCompletionListener, AppLovinTouchToClickListener.OnClickListener {
        private e() {
        }

        @Override // android.media.MediaPlayer.OnCompletionListener
        public void onCompletion(MediaPlayer mediaPlayer) {
            Logger.d("AppLovin|SafeDK: Execution> Lcom/applovin/impl/v1$e;->onCompletion(Landroid/media/MediaPlayer;)V");
            CreativeInfoManager.onVideoCompleted("com.applovin", mediaPlayer);
            safedk_v1$e_onCompletion_919768a5170910fa1e26610b1624fec5(mediaPlayer);
        }

        public /* synthetic */ e(v1 v1Var, a aVar) {
            this();
        }

        public void onClick(View view, MotionEvent motionEvent) {
            v1.this.a(motionEvent, (Bundle) null);
        }

        @Override // android.media.MediaPlayer.OnErrorListener
        public boolean onError(MediaPlayer mediaPlayer, int i, int i2) {
            v1.this.g("Video view error (" + i + "," + i2 + ")");
            AppLovinVideoBridge.VideoViewPlay(v1.this.Q);
            return true;
        }

        @Override // android.media.MediaPlayer.OnInfoListener
        public boolean onInfo(MediaPlayer mediaPlayer, int i, int i2) {
            com.applovin.impl.sdk.o oVar = ((r1) v1.this).c;
            if (com.applovin.impl.sdk.o.a()) {
                ((r1) v1.this).c.a("AppLovinFullscreenActivity", "MediaPlayer Info: (" + i + ", " + i2 + ")");
            }
            if (i == 701) {
                v1.this.T();
                return false;
            }
            if (i != 3) {
                if (i != 702) {
                    return false;
                }
                v1.this.F();
                return false;
            }
            v1.this.d0.b();
            v1 v1Var = v1.this;
            if (v1Var.S != null) {
                v1Var.Q();
            }
            v1.this.F();
            if (!((r1) v1.this).H.b()) {
                return false;
            }
            v1.this.w();
            return false;
        }

        @Override // android.media.MediaPlayer.OnPreparedListener
        public void onPrepared(MediaPlayer mediaPlayer) {
            v1.this.O = mediaPlayer;
            mediaPlayer.setOnInfoListener(v1.this.Z);
            mediaPlayer.setOnErrorListener(v1.this.Z);
            float f = !v1.this.g0 ? 1 : 0;
            mediaPlayer.setVolume(f, f);
            ((r1) v1.this).u = (int) TimeUnit.MILLISECONDS.toSeconds(mediaPlayer.getDuration());
            v1.this.d(mediaPlayer.getDuration());
            v1.this.P();
            com.applovin.impl.sdk.o oVar = ((r1) v1.this).c;
            if (com.applovin.impl.sdk.o.a()) {
                ((r1) v1.this).c.a("AppLovinFullscreenActivity", "MediaPlayer prepared: " + v1.this.O);
            }
        }

        public void safedk_v1$e_onCompletion_919768a5170910fa1e26610b1624fec5(MediaPlayer p0) {
            com.applovin.impl.sdk.o oVar = ((r1) v1.this).c;
            if (com.applovin.impl.sdk.o.a()) {
                ((r1) v1.this).c.a("AppLovinFullscreenActivity", "Video completed");
            }
            v1.this.l0 = true;
            v1 v1Var = v1.this;
            if (!((r1) v1Var).t) {
                v1Var.U();
            } else if (v1Var.i()) {
                v1.this.B();
            }
        }
    }

    public class f implements View.OnClickListener {
        private f() {
        }

        public /* synthetic */ f(v1 v1Var, a aVar) {
            this();
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            v1 v1Var = v1.this;
            if (view == v1Var.S) {
                v1Var.V();
                return;
            }
            if (view == v1Var.U) {
                v1Var.W();
                return;
            }
            if (com.applovin.impl.sdk.o.a()) {
                ((r1) v1.this).c.b("AppLovinFullscreenActivity", "Unhandled click on widget: " + view);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void I() {
        com.applovin.impl.a aVar = this.R;
        if (aVar != null) {
            aVar.b();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void J() {
        com.applovin.impl.a aVar = this.R;
        if (aVar != null) {
            aVar.a();
            com.applovin.impl.a aVar2 = this.R;
            Objects.requireNonNull(aVar2);
            a(new ae(aVar2), 2000L);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void K() {
        this.o0 = -1L;
        this.p0 = SystemClock.elapsedRealtime();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void L() {
        com.applovin.impl.a aVar = this.R;
        if (aVar != null) {
            aVar.a();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void M() {
        ((r1) this).q = SystemClock.elapsedRealtime();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean a(View view, MotionEvent motionEvent) {
        return true;
    }

    private void f(boolean z) {
        this.i0 = D();
        if (z) {
            this.Q.pause();
        } else {
            AppLovinVideoBridge.VideoViewStop(this.Q);
        }
    }

    public int D() {
        long currentPosition = this.Q.getCurrentPosition();
        if (this.l0) {
            return 100;
        }
        return currentPosition > 0 ? (int) ((currentPosition / this.h0) * 100.0f) : this.i0;
    }

    public void E() {
        ((r1) this).y++;
        if (((r1) this).a.E()) {
            if (com.applovin.impl.sdk.o.a()) {
                ((r1) this).c.a("AppLovinFullscreenActivity", "Dismissing ad on video skip...");
            }
            a("video_skip");
        } else {
            if (com.applovin.impl.sdk.o.a()) {
                ((r1) this).c.a("AppLovinFullscreenActivity", "Skipping video...");
            }
            U();
        }
    }

    public void F() {
        AppLovinSdkUtils.runOnUiThread(new be(this));
    }

    public boolean G() {
        if (((r1) this).K && ((r1) this).a.j1()) {
            return true;
        }
        return H();
    }

    public boolean H() {
        return D() >= ((r1) this).a.q0();
    }

    public void g(String str) {
        if (com.applovin.impl.sdk.o.a()) {
            ((r1) this).c.b("AppLovinFullscreenActivity", "Encountered media error: " + str + " for ad: " + ((r1) this).a);
        }
        if (this.m0.compareAndSet(false, true)) {
            if (((Boolean) ((r1) this).b.a(l4.L0)).booleanValue()) {
                ((r1) this).b.H().d(((r1) this).a, com.applovin.impl.sdk.k.o());
            }
            AppLovinAdDisplayListener appLovinAdDisplayListener = ((r1) this).F;
            if (appLovinAdDisplayListener instanceof f2) {
                ((f2) appLovinAdDisplayListener).onAdDisplayFailed(str);
            }
            String str2 = ((r1) this).a instanceof b7 ? "handleVastVideoError" : "handleVideoError";
            ((r1) this).b.E().a(str2, str, ((r1) this).a);
            HashMap mapHashMap = CollectionUtils.hashMap("source", str2);
            CollectionUtils.putStringIfValid("error_message", str, mapHashMap);
            ((r1) this).b.g().a(y1.s, ((r1) this).a, mapHashMap);
            a("media_error");
        }
    }

    public String getCommunicatorId() {
        return "FullscreenVideoAdPresenter";
    }

    public void x() {
        a((ViewGroup) null);
    }

    private void N() {
        com.applovin.impl.adview.l lVar;
        q7 q7VarM0 = ((r1) this).a.m0();
        if (q7VarM0 == null || !q7VarM0.j() || this.k0 || (lVar = this.V) == null) {
            return;
        }
        AppLovinSdkUtils.runOnUiThread(new zd(this, lVar.getVisibility() == 4, q7VarM0.h()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void O() {
        if (this.k0) {
            if (com.applovin.impl.sdk.o.a()) {
                ((r1) this).c.k("AppLovinFullscreenActivity", "Skip video resume - postitial shown");
                return;
            }
            return;
        }
        if (((r1) this).b.m0().isApplicationPaused()) {
            if (com.applovin.impl.sdk.o.a()) {
                ((r1) this).c.k("AppLovinFullscreenActivity", "Skip video resume - app paused");
                return;
            }
            return;
        }
        if (this.j0 < 0) {
            if (com.applovin.impl.sdk.o.a()) {
                ((r1) this).c.a("AppLovinFullscreenActivity", "Invalid last video position");
                return;
            }
            return;
        }
        if (com.applovin.impl.sdk.o.a()) {
            ((r1) this).c.a("AppLovinFullscreenActivity", "Resuming video at position " + this.j0 + "ms for MediaPlayer: " + this.O);
        }
        this.Q.seekTo(this.j0);
        AppLovinVideoBridge.VideoViewPlay(this.Q);
        this.d0.b();
        this.j0 = -1;
        a(new he(this), 250L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Q() {
        if (this.n0.compareAndSet(false, true)) {
            a(this.S, ((r1) this).a.o0(), new ie(this));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void h(String str) {
        b8.a(this.V, str, "AppLovinFullscreenActivity", ((r1) this).b);
    }

    public void B() {
        this.N.a(((r1) this).l);
        ((r1) this).q = SystemClock.elapsedRealtime();
    }

    public void P() {
        long jZ;
        long millis;
        if (((r1) this).a.Y() >= 0 || ((r1) this).a.Z() >= 0) {
            if (((r1) this).a.Y() >= 0) {
                jZ = ((r1) this).a.Y();
            } else {
                com.applovin.impl.sdk.ad.a aVar = (com.applovin.impl.sdk.ad.a) ((r1) this).a;
                long j = this.h0;
                long j2 = j > 0 ? j : 0L;
                if (aVar.f1()) {
                    int iP1 = (int) ((com.applovin.impl.sdk.ad.a) ((r1) this).a).p1();
                    if (iP1 > 0) {
                        millis = TimeUnit.SECONDS.toMillis(iP1);
                    } else {
                        int iS = (int) aVar.s();
                        if (iS > 0) {
                            millis = TimeUnit.SECONDS.toMillis(iS);
                        }
                    }
                    j2 += millis;
                }
                jZ = (long) (j2 * (((double) ((r1) this).a.Z()) / 100.0d));
            }
            c(jZ);
        }
    }

    public boolean R() {
        return (((r1) this).v || this.k0 || !this.Q.isPlaying()) ? false : true;
    }

    public void T() {
        AppLovinSdkUtils.runOnUiThread(new ge(this));
    }

    public void W() {
        MediaPlayer mediaPlayer = this.O;
        if (mediaPlayer == null) {
            return;
        }
        try {
            float f2 = this.g0 ? 1.0f : 0.0f;
            mediaPlayer.setVolume(f2, f2);
            boolean z = !this.g0;
            this.g0 = z;
            e(z);
            a(this.g0, 0L);
        } catch (Throwable unused) {
        }
    }

    public void b(boolean z) {
        super.b(z);
        if (z) {
            b(0L);
            if (this.k0) {
                this.e0.b();
                return;
            }
            return;
        }
        if (this.k0) {
            this.e0.c();
        } else {
            w();
        }
    }

    public void d(long j) {
        this.h0 = j;
    }

    public v1(com.applovin.impl.sdk.ad.b bVar, Activity activity, Map map, com.applovin.impl.sdk.k kVar, AppLovinAdClickListener appLovinAdClickListener, AppLovinAdDisplayListener appLovinAdDisplayListener, AppLovinAdVideoPlaybackListener appLovinAdVideoPlaybackListener) {
        super(bVar, activity, map, kVar, appLovinAdClickListener, appLovinAdDisplayListener, appLovinAdVideoPlaybackListener);
        this.N = new w1(((r1) this).a, ((r1) this).d, ((r1) this).b);
        a aVar = null;
        this.Y = null;
        e eVar = new e(this, aVar);
        this.Z = eVar;
        d dVar = new d(this, aVar);
        this.a0 = dVar;
        Handler handler = new Handler(Looper.getMainLooper());
        this.b0 = handler;
        Handler handler2 = new Handler(Looper.getMainLooper());
        this.c0 = handler2;
        w0 w0Var = new w0(handler, ((r1) this).b);
        this.d0 = w0Var;
        this.e0 = new w0(handler2, ((r1) this).b);
        boolean zQ0 = ((r1) this).a.Q0();
        this.f0 = zQ0;
        this.g0 = a7.e(((r1) this).b);
        this.j0 = -1;
        this.m0 = new AtomicBoolean();
        this.n0 = new AtomicBoolean();
        this.o0 = -2L;
        this.p0 = 0L;
        if (bVar.hasVideoUrl()) {
            AppLovinVideoView appLovinVideoView = new AppLovinVideoView(activity);
            this.Q = appLovinVideoView;
            appLovinVideoView.setOnPreparedListener(eVar);
            appLovinVideoView.setOnCompletionListener(eVar);
            appLovinVideoView.setOnErrorListener(eVar);
            bVar.h().putString("video_view_address", r7.a(appLovinVideoView));
            View view = new View(activity);
            this.P = view;
            boolean z = false;
            view.setBackgroundColor(Color.argb(254, 0, 0, 0));
            if (((Boolean) kVar.a(l4.k1)).booleanValue()) {
                view.setOnTouchListener(new AppLovinTouchToClickListener(kVar, l4.i0, activity, eVar));
            } else {
                appLovinVideoView.setOnTouchListener(new AppLovinTouchToClickListener(kVar, l4.i0, activity, eVar));
                view.setOnTouchListener(new ee());
            }
            f fVar = new f(this, aVar);
            if (bVar.o0() >= 0) {
                com.applovin.impl.adview.g gVar = new com.applovin.impl.adview.g(bVar.e0(), activity);
                this.S = gVar;
                gVar.setVisibility(8);
                gVar.setOnClickListener(fVar);
            } else {
                this.S = null;
            }
            if (a(this.g0, kVar)) {
                ImageView imageView = new ImageView(activity);
                this.U = imageView;
                imageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
                imageView.setClickable(true);
                imageView.setOnClickListener(fVar);
                e(this.g0);
            } else {
                this.U = null;
            }
            String strL0 = bVar.l0();
            if (StringUtils.isValidString(strL0)) {
                z7 z7Var = new z7(kVar);
                z7Var.a(new WeakReference(dVar));
                com.applovin.impl.adview.l lVar = new com.applovin.impl.adview.l(bVar.k0(), bVar, z7Var, activity);
                this.V = lVar;
                lVar.a(strL0);
            } else {
                this.V = null;
            }
            if (zQ0) {
                com.applovin.impl.a aVar2 = new com.applovin.impl.a(activity, ((Integer) kVar.a(l4.n2)).intValue(), R.attr.progressBarStyleLarge);
                this.R = aVar2;
                aVar2.setColor(Color.parseColor("#75FFFFFF"));
                aVar2.setBackgroundColor(Color.parseColor("#00000000"));
                aVar2.setVisibility(8);
                AppLovinCommunicator.getInstance(activity).subscribe(this, "video_caching_failed");
            } else {
                this.R = null;
            }
            int iD = d();
            if (((Boolean) kVar.a(l4.S1)).booleanValue() && iD > 0) {
                z = true;
            }
            if (this.T == null && z) {
                this.T = new e0(activity);
                int iT = bVar.t();
                this.T.setTextColor(iT);
                this.T.setTextSize(((Integer) kVar.a(l4.R1)).intValue());
                this.T.setFinishedStrokeColor(iT);
                this.T.setFinishedStrokeWidth(((Integer) kVar.a(l4.Q1)).intValue());
                this.T.setMax(iD);
                this.T.setProgress(iD);
                w0Var.a("COUNTDOWN_CLOCK", TimeUnit.SECONDS.toMillis(1L), new a(iD));
            }
            if (bVar.v0()) {
                Long l = (Long) kVar.a(l4.k2);
                Integer num = (Integer) kVar.a(l4.l2);
                ProgressBar progressBar = new ProgressBar(activity, null, R.attr.progressBarStyleHorizontal);
                this.W = progressBar;
                a(progressBar, bVar.u0(), num.intValue());
                w0Var.a("PROGRESS_BAR", l.longValue(), new b(num));
                return;
            }
            this.W = null;
            return;
        }
        throw new IllegalStateException("Attempting to use fullscreen video ad presenter for non-video ad");
    }

    private void e(boolean z) {
        Uri uriJ0;
        int i;
        if (k0.d()) {
            Activity activity = ((r1) this).d;
            if (z) {
                i = com.applovin.sdk.R.drawable.applovin_ic_unmute_to_mute;
            } else {
                i = com.applovin.sdk.R.drawable.applovin_ic_mute_to_unmute;
            }
            AnimatedVectorDrawable animatedVectorDrawable = (AnimatedVectorDrawable) activity.getDrawable(i);
            if (animatedVectorDrawable != null) {
                this.U.setScaleType(ImageView.ScaleType.FIT_XY);
                this.U.setImageDrawable(animatedVectorDrawable);
                animatedVectorDrawable.start();
                return;
            }
        }
        if (z) {
            uriJ0 = ((r1) this).a.Q();
        } else {
            uriJ0 = ((r1) this).a.j0();
        }
        ImageViewUtils.setImageUri(this.U, uriJ0, ((r1) this).b);
    }

    public boolean S() {
        if (i() && !G()) {
            return true;
        }
        return false;
    }

    public void U() {
        if (com.applovin.impl.sdk.o.a()) {
            ((r1) this).c.a("AppLovinFullscreenActivity", "Showing postitial...");
        }
        f(((r1) this).a.m1());
        long jW = ((r1) this).a.W();
        if (jW > 0) {
            ((r1) this).r = 0L;
            Long l = (Long) ((r1) this).b.a(l4.t2);
            Integer num = (Integer) ((r1) this).b.a(l4.w2);
            ProgressBar progressBar = new ProgressBar(((r1) this).d, null, R.attr.progressBarStyleHorizontal);
            this.X = progressBar;
            a(progressBar, ((r1) this).a.V(), num.intValue());
            this.e0.a("POSTITIAL_PROGRESS_BAR", l.longValue(), new c(jW, num, l));
            this.e0.b();
        }
        this.N.a(((r1) this).k, ((r1) this).j, ((r1) this).i, this.X);
        a("javascript:al_onPoststitialShow(" + ((r1) this).y + "," + ((r1) this).z + ");", ((r1) this).a.H());
        if (((r1) this).k != null) {
            if (((r1) this).a.s() >= 0) {
                a(((r1) this).k, ((r1) this).a.s(), new yd(this));
            } else {
                ((r1) this).k.setVisibility(0);
            }
        }
        ArrayList arrayList = new ArrayList();
        com.applovin.impl.adview.g gVar = ((r1) this).k;
        if (gVar != null) {
            arrayList.add(new u3(gVar, FriendlyObstructionPurpose.CLOSE_AD, "close button"));
        }
        com.applovin.impl.adview.k kVar = ((r1) this).j;
        if (kVar != null && kVar.a()) {
            com.applovin.impl.adview.k kVar2 = ((r1) this).j;
            arrayList.add(new u3(kVar2, FriendlyObstructionPurpose.NOT_VISIBLE, kVar2.getIdentifier()));
        }
        ProgressBar progressBar2 = this.X;
        if (progressBar2 != null) {
            arrayList.add(new u3(progressBar2, FriendlyObstructionPurpose.OTHER, "postitial progress bar"));
        }
        ((r1) this).a.getAdEventTracker().b(((r1) this).i, arrayList);
        q();
        this.k0 = true;
    }

    public void V() {
        this.o0 = SystemClock.elapsedRealtime() - this.p0;
        if (com.applovin.impl.sdk.o.a()) {
            ((r1) this).c.a("AppLovinFullscreenActivity", "Attempting to skip video with skip time: " + this.o0 + "ms");
        }
        if (S()) {
            w();
            o();
            if (com.applovin.impl.sdk.o.a()) {
                ((r1) this).c.a("AppLovinFullscreenActivity", "Prompting incentivized ad close warning");
            }
            ((r1) this).H.e();
            return;
        }
        E();
    }

    public void n() {
        super.a(D(), this.f0, G(), this.o0);
    }

    public void onMessageReceived(AppLovinCommunicatorMessage appLovinCommunicatorMessage) {
        if ("video_caching_failed".equals(appLovinCommunicatorMessage.getTopic())) {
            Bundle messageData = appLovinCommunicatorMessage.getMessageData();
            if (messageData.getLong("ad_id") == ((r1) this).a.getAdIdNumber() && this.f0) {
                int i = messageData.getInt("load_response_code");
                String string = messageData.getString("load_exception_message");
                if ((string != null || i < 200 || i >= 300) && !this.l0 && !this.Q.isPlaying()) {
                    g("Video cache error during stream. ResponseCode=" + i + ", exception=" + string);
                }
            }
        }
    }

    public void s() {
        if (com.applovin.impl.sdk.o.a()) {
            ((r1) this).c.d("AppLovinFullscreenActivity", "Destroying video components");
        }
        try {
            if (((Boolean) ((r1) this).b.a(l4.R5)).booleanValue()) {
                b8.b(this.V);
                this.V = null;
            }
            if (this.f0) {
                AppLovinCommunicator.getInstance(((r1) this).d).unsubscribe(this, "video_caching_failed");
            }
            AppLovinVideoView appLovinVideoView = this.Q;
            if (appLovinVideoView != null) {
                appLovinVideoView.pause();
                AppLovinVideoBridge.VideoViewStop(this.Q);
            }
            MediaPlayer mediaPlayer = this.O;
            if (mediaPlayer != null) {
                mediaPlayer.release();
            }
        } catch (Throwable th) {
            com.applovin.impl.sdk.o.c("AppLovinFullscreenActivity", "Unable to destroy presenter", th);
        }
        super.s();
    }

    public void w() {
        if (com.applovin.impl.sdk.o.a()) {
            ((r1) this).c.a("AppLovinFullscreenActivity", "Pausing video");
        }
        this.j0 = this.Q.getCurrentPosition();
        this.Q.pause();
        this.d0.c();
        if (com.applovin.impl.sdk.o.a()) {
            ((r1) this).c.a("AppLovinFullscreenActivity", "Paused video at position " + this.j0 + "ms");
        }
    }

    public void a(ViewGroup viewGroup) {
        String str;
        this.N.a(this.U, this.S, this.V, this.R, this.W, this.T, this.Q, this.P, ((r1) this).i, ((r1) this).j, this.Y, viewGroup);
        if (k0.g() && (str = (String) ((r1) this).b.n0().getExtraParameters().get("audio_focus_request")) != null) {
            xd.a(this.Q, Integer.parseInt(str));
        }
        StrictMode.ThreadPolicy threadPolicyAllowThreadDiskReads = StrictMode.allowThreadDiskReads();
        if (a(!this.f0)) {
            return;
        }
        AppLovinVideoBridge.VideoViewSetVideoUri(this.Q, ((r1) this).a.w0());
        StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskReads);
        com.applovin.impl.adview.k kVar = ((r1) this).j;
        if (kVar != null) {
            kVar.b();
        }
        AppLovinVideoBridge.VideoViewPlay(this.Q);
        if (this.f0) {
            T();
        }
        SpecialsBridge.appLovinAdViewRenderAd(((r1) this).i, ((r1) this).a);
        if (this.S != null) {
            ((r1) this).b.q0().a(new f6(((r1) this).b, "scheduleSkipButton", new fe(this)), r5.b.d, ((r1) this).a.p0(), true);
        }
        super.c(this.g0);
    }

    public void f() {
        super.f();
        B();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void b(boolean z, long j) {
        if (z) {
            r7.a(this.V, j, null);
        } else {
            r7.b(this.V, j, null);
        }
    }

    public void b(long j) {
        a(new ce(this), j);
    }

    public void b() {
        if (com.applovin.impl.sdk.o.a()) {
            ((r1) this).c.a("AppLovinFullscreenActivity", "Continue video from prompt - will resume in onWindowFocusChanged(true) when alert dismisses");
        }
    }

    public void g() {
        super.g();
        this.N.a(this.V);
        this.N.a((View) this.S);
        if (!i() || this.k0) {
            B();
        }
    }

    public void a(String str, long j) {
        super.a(str, j);
        if (this.V == null || j < 0 || !StringUtils.isValidString(str)) {
            return;
        }
        a(new de(this, str), j);
    }

    private void a(ProgressBar progressBar, int i, int i2) {
        progressBar.setMax(i2);
        progressBar.setPadding(0, 0, 0, 0);
        if (k0.d()) {
            progressBar.setProgressTintList(ColorStateList.valueOf(i));
        }
    }

    public void a(String str) {
        this.d0.a();
        this.e0.a();
        this.b0.removeCallbacksAndMessages(null);
        this.c0.removeCallbacksAndMessages(null);
        if (!((Boolean) ((r1) this).b.a(l4.l6)).booleanValue()) {
            com.applovin.impl.sdk.ad.b bVar = ((r1) this).a;
            if (bVar != null) {
                bVar.a(str);
            }
            n();
        }
        super.a(str);
    }

    public void a(MotionEvent motionEvent, Bundle bundle) {
        Context context;
        if (((r1) this).a.P0()) {
            if (com.applovin.impl.sdk.o.a()) {
                ((r1) this).c.a("AppLovinFullscreenActivity", "Clicking through video");
            }
            Uri uriN0 = ((r1) this).a.n0();
            if (uriN0 != null) {
                if (!((Boolean) ((r1) this).b.a(l4.x)).booleanValue() || (context = ((r1) this).d) == null) {
                    AppLovinAdView appLovinAdView = ((r1) this).i;
                    context = appLovinAdView != null ? appLovinAdView.getContext() : com.applovin.impl.sdk.k.o();
                }
                ((r1) this).b.k().trackAndLaunchVideoClick(((r1) this).a, uriN0, motionEvent, bundle, this, context);
                l2.a(((r1) this).E, ((r1) this).a);
                ((r1) this).z++;
                return;
            }
            return;
        }
        N();
    }

    private static boolean a(boolean z, com.applovin.impl.sdk.k kVar) {
        if (!((Boolean) kVar.a(l4.c2)).booleanValue()) {
            return false;
        }
        if (!((Boolean) kVar.a(l4.d2)).booleanValue() || z) {
            return true;
        }
        return ((Boolean) kVar.a(l4.f2)).booleanValue();
    }

    public void a() {
        if (com.applovin.impl.sdk.o.a()) {
            ((r1) this).c.a("AppLovinFullscreenActivity", "Skipping video from prompt");
        }
        E();
    }
}
