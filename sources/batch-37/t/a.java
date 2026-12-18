package t;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.res.Configuration;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.net.Uri;
import android.util.Log;
import androidx.annotation.CallSuper;
import androidx.annotation.NonNull;
import androidx.annotation.Size;
import chuangyuan.ycj.videolibrary.widget.VideoPlayerView;
import com.google.android.exoplayer2.ExoPlaybackException;
import com.google.android.exoplayer2.source.TrackGroupArray;
import com.google.android.exoplayer2.trackselection.DefaultTrackSelector;
import i4.i;
import j3.k0;
import j3.m0;
import j3.t0;
import j3.u0;
import java.text.DecimalFormat;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import n3.j;
import q.k;
import q.l;
import q.m;

/* JADX INFO: compiled from: ExoUserPlayer.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public class a {
    public static final String C = "t.a";
    public m0.b A;
    public b5.b B;
    public Context a;
    public Long b;
    public Long c;
    public Long d;
    public int e;
    public boolean f;
    public boolean g;
    public boolean h;
    public boolean i;
    public boolean j;
    public ScheduledExecutorService k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public d f63l;
    public t.d m;
    public final CopyOnWriteArraySet<k> n;
    public final CopyOnWriteArraySet<m> o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final CopyOnWriteArraySet<l> f64p;
    public final CopyOnWriteArraySet<q.a> q;
    public final CopyOnWriteArraySet<q.d> r;
    public t0 s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public t.c f65t;
    public k0 u;
    public com.google.android.exoplayer2.drm.a<j> v;
    public VideoPlayerView w;
    public boolean x;
    public long y;
    public final Runnable z;

    /* JADX INFO: renamed from: t.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: ExoUserPlayer.java */
    public class RunnableC0035a implements Runnable {
        public RunnableC0035a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            Iterator<q.d> it = a.this.E().iterator();
            while (it.hasNext()) {
                it.next().u(a.this.C());
            }
        }
    }

    /* JADX INFO: compiled from: ExoUserPlayer.java */
    public class b extends m0.a {
        public boolean a;

        public b() {
        }

        public void n(u0 u0Var, Object obj, int i) {
            if (a.this.h) {
                a.this.h = false;
                this.a = true;
                a.this.s.seekTo(a.this.s.getNextWindowIndex(), a.this.b.longValue());
            }
        }

        public void onPlayerStateChanged(boolean z, int i) {
            Iterator it = a.this.n.iterator();
            while (it.hasNext()) {
                ((k) it.next()).e(a.this.s.getPlayWhenReady());
            }
            Log.d(a.C, "onPlayerStateChanged:" + i + "+playWhenReady:" + z);
            if (i == 1) {
                Log.d(a.C, "onPlayerStateChanged::网络状态差，请检查网络。。。");
                Iterator<q.d> it2 = a.this.E().iterator();
                while (it2.hasNext()) {
                    it2.next().t(0);
                }
                return;
            }
            if (i == 2) {
                if (z) {
                    Iterator<q.d> it3 = a.this.E().iterator();
                    while (it3.hasNext()) {
                        it3.next().g(0);
                    }
                }
                Iterator it4 = a.this.n.iterator();
                while (it4.hasNext()) {
                    ((k) it4.next()).c();
                }
                return;
            }
            if (i != 3) {
                if (i != 4) {
                    return;
                }
                Log.d(a.C, "onPlayerStateChanged:ended。。。");
                a.this.g = true;
                a.this.x();
                Iterator<q.d> it5 = a.this.E().iterator();
                while (it5.hasNext()) {
                    it5.next().h(0);
                }
                Iterator it6 = a.this.n.iterator();
                while (it6.hasNext()) {
                    ((k) it6.next()).d();
                }
                return;
            }
            for (q.d dVar : a.this.E()) {
                dVar.l(8, false);
                dVar.g(8);
                dVar.n(8);
            }
            if (z) {
                a.this.w.z(false);
                Log.d(a.C, "onPlayerStateChanged:准备播放");
                a.this.i = false;
                Iterator it7 = a.this.n.iterator();
                while (it7.hasNext()) {
                    ((k) it7.next()).b(a.this.z());
                }
            }
        }

        public void u(TrackGroupArray trackGroupArray, a5.c cVar) {
            boolean z = true;
            if (a.this.G() > 1) {
                if (this.a) {
                    this.a = false;
                    a.this.f65t.g(a.this.e);
                    return;
                }
                if (!a.this.f64p.isEmpty()) {
                    Iterator it = a.this.f64p.iterator();
                    while (it.hasNext()) {
                        ((l) it.next()).a(a.this.s.getCurrentWindowIndex(), a.this.G());
                    }
                }
                if (a.this.f65t.c() < 0) {
                    return;
                }
                if (a.this.f65t.c() == a.this.s.getCurrentWindowIndex() && a.this.f65t.c() > 0) {
                    z = false;
                }
                Iterator<q.d> it2 = a.this.E().iterator();
                while (it2.hasNext()) {
                    it2.next().j(z);
                }
            }
        }

        public void a(ExoPlaybackException exoPlaybackException) {
            Log.e(a.C, "onPlayerError:" + exoPlaybackException.getMessage());
            a.this.k0();
            if (s.e.j(exoPlaybackException)) {
                a.this.x();
                a.this.i0();
                return;
            }
            Iterator<q.d> it = a.this.E().iterator();
            while (it.hasNext()) {
                it.next().t(0);
            }
            Iterator it2 = a.this.n.iterator();
            while (it2.hasNext()) {
                ((k) it2.next()).a(a.this.s.M());
            }
        }
    }

    /* JADX INFO: compiled from: ExoUserPlayer.java */
    public class c implements b5.b {
        public c() {
        }

        public void a(long j) {
            if (j > a.this.y * 1000) {
                a.this.w.F(0);
                a.this.f0(false);
            } else {
                a.this.w.F(8);
            }
            Log.e(a.C, "onScrubMove" + j);
        }
    }

    public a(@NonNull Context context, @NonNull t.c cVar, @NonNull VideoPlayerView videoPlayerView) {
        this.b = 0L;
        this.c = 0L;
        this.d = 0L;
        this.e = 0;
        this.x = false;
        this.y = 360L;
        this.z = new RunnableC0035a();
        this.A = new b();
        this.B = new c();
        this.a = context.getApplicationContext();
        this.w = videoPlayerView;
        this.f65t = cVar;
        this.n = new CopyOnWriteArraySet<>();
        this.o = new CopyOnWriteArraySet<>();
        this.f64p = new CopyOnWriteArraySet<>();
        this.q = new CopyOnWriteArraySet<>();
        this.r = new CopyOnWriteArraySet<>();
        t.d dVar = new t.d(this);
        this.m = dVar;
        videoPlayerView.setExoPlayerListener(dVar);
        t(videoPlayerView.getComponentListener());
        Iterator<q.d> it = E().iterator();
        while (it.hasNext()) {
            it.next().d(true);
        }
    }

    @CallSuper
    public void L() {
        this.i = true;
        t0 t0Var = this.s;
        if (t0Var != null) {
            this.f = true ^ t0Var.getPlayWhenReady();
            this.s.setPlayWhenReady(false);
        }
    }

    @CallSuper
    public void O() {
        this.i = true;
        t0 t0Var = this.s;
        if (t0Var != null) {
            this.f = true ^ t0Var.getPlayWhenReady();
            R();
        }
    }

    public void a0(@Size(min = 0) float f, @Size(min = 0) float f2) {
        this.u = null;
        k0 k0Var = new k0(f, f2);
        this.u = k0Var;
        t0 t0Var = this.s;
        if (t0Var != null) {
            t0Var.U(k0Var);
        }
    }

    public void g0(@NonNull String str) {
        this.f = false;
        k0();
        if (!(this.f65t.d() instanceof i)) {
            this.f65t.h(Uri.parse(str));
            P();
        } else {
            i iVar = (i) this.f65t.d();
            iVar.T(iVar.X() - 1).c(null);
            iVar.I(this.f65t.f(Uri.parse(str)));
            this.h = true;
        }
    }

    public void l0(int i) {
        this.y = i;
    }

    public void x() {
        this.e = -1;
        this.b = -9223372036854775807L;
    }

    /* JADX INFO: compiled from: ExoUserPlayer.java */
    public final class d extends BroadcastReceiver {
        public long a;

        public d() {
            this.a = 0L;
        }

        public /* synthetic */ d(a aVar, RunnableC0035a runnableC0035a) {
            this();
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            NetworkInfo activeNetworkInfo;
            String action = intent.getAction();
            if (action != null && action.equals("android.net.conn.CONNECTIVITY_CHANGE") && (activeNetworkInfo = ((ConnectivityManager) context.getSystemService("connectivity")).getActiveNetworkInfo()) != null && activeNetworkInfo.isAvailable()) {
                if (activeNetworkInfo.getType() == 0) {
                    if (System.currentTimeMillis() - this.a > 500) {
                        this.a = System.currentTimeMillis();
                        if (!e.a().c() && !a.this.i) {
                            Iterator<q.d> it = a.this.E().iterator();
                            while (it.hasNext()) {
                                it.next().q(a.this.x);
                            }
                            return;
                        }
                        return;
                    }
                    return;
                }
                if (activeNetworkInfo.getType() == 1) {
                    boolean unused = a.this.i;
                }
            }
        }
    }

    public long A() {
        t0 t0Var = this.s;
        if (t0Var == null) {
            return 0L;
        }
        return t0Var.getDuration();
    }

    public t.c B() {
        return this.f65t;
    }

    public final String C() {
        Context context = this.a;
        if (context == null) {
            return "";
        }
        long jE = s.e.e(context);
        long jCurrentTimeMillis = System.currentTimeMillis();
        long jLongValue = jCurrentTimeMillis - this.d.longValue();
        if (jLongValue == 0) {
            return "1 kb/s";
        }
        long jLongValue2 = ((jE - this.c.longValue()) * 1000) / jLongValue;
        this.d = Long.valueOf(jCurrentTimeMillis);
        this.c = Long.valueOf(jE);
        if (jLongValue2 <= 1024) {
            return jLongValue2 + " kb/s";
        }
        return new DecimalFormat("######0.0").format(s.e.c(jLongValue2)) + " MB/s";
    }

    public t0 D() {
        return this.s;
    }

    public CopyOnWriteArraySet<q.d> E() {
        return this.r;
    }

    public VideoPlayerView F() {
        return this.w;
    }

    public int G() {
        t0 t0Var = this.s;
        if (t0Var == null) {
            return 0;
        }
        if (t0Var.getCurrentTimeline().q()) {
            return 1;
        }
        return this.s.getCurrentTimeline().p();
    }

    public boolean H() {
        int playbackState;
        t0 t0Var = this.s;
        return (t0Var == null || (playbackState = t0Var.getPlaybackState()) == 1 || playbackState == 4 || !this.s.getPlayWhenReady()) ? false : true;
    }

    public boolean I() {
        if (s.e.m(this.a) || this.a.getResources().getConfiguration().orientation != 2) {
            return true;
        }
        Iterator<q.d> it = E().iterator();
        while (it.hasNext()) {
            it.next().m();
        }
        return false;
    }

    public void M() {
        t0 t0Var = this.s;
        if (t0Var != null) {
            t0Var.setPlayWhenReady(true);
        }
    }

    public void N() {
        VideoPlayerView videoPlayerView = this.w;
        if (videoPlayerView != null) {
            videoPlayerView.p(this.B);
        }
    }

    public void P() {
        if (this.s == null) {
            y();
        }
        boolean z = this.e != -1;
        if (this.f) {
            this.s.setPlayWhenReady(false);
        } else {
            this.s.setPlayWhenReady(true);
        }
        this.s.U(this.u);
        for (q.d dVar : E()) {
            dVar.l(8, true);
            dVar.e(false, false);
            dVar.v(true);
            dVar.d(false);
            dVar.n(0);
        }
        if (z) {
            this.s.seekTo(this.e, this.b.longValue());
        }
        this.s.e(this.A);
        this.s.a(this.A);
        this.s.Q(this.f65t.d(), !z, false);
        this.g = false;
        this.j = true;
        for (q.d dVar2 : E()) {
            dVar2.onPrepared();
            dVar2.n(0);
        }
    }

    public final void Q() {
        if (this.f63l == null) {
            IntentFilter intentFilter = new IntentFilter("android.net.conn.CONNECTIVITY_CHANGE");
            d dVar = new d(this, null);
            this.f63l = dVar;
            this.a.registerReceiver(dVar, intentFilter);
        }
    }

    public void S() {
        t0 t0Var = this.s;
        if (t0Var != null) {
            t0Var.e(this.A);
            this.s.l();
            this.s.R();
            this.s = null;
        }
    }

    public void T() {
        t0 t0Var = this.s;
        if (t0Var != null) {
            t0Var.l();
            this.s.e(this.A);
            for (q.d dVar : E()) {
                dVar.d(true);
                dVar.reset();
            }
            this.s.R();
            this.s = null;
        }
    }

    public void V(long j) {
        t0 t0Var = this.s;
        if (t0Var != null) {
            t0Var.j(j);
        }
    }

    public final void W() {
        if (this.k == null) {
            ScheduledExecutorService scheduledExecutorServiceNewScheduledThreadPool = Executors.newScheduledThreadPool(2);
            this.k = scheduledExecutorServiceNewScheduledThreadPool;
            scheduledExecutorServiceNewScheduledThreadPool.scheduleWithFixedDelay(this.z, 1000L, 1000L, TimeUnit.MILLISECONDS);
        }
    }

    public void X(com.google.android.exoplayer2.drm.a<j> aVar) {
        this.v = aVar;
    }

    public void Y(@NonNull Uri uri) {
        this.f65t.h(uri);
    }

    public void a() {
        Iterator<m> it = this.o.iterator();
        while (it.hasNext()) {
            it.next().a();
        }
    }

    public void b() {
        Iterator<m> it = this.o.iterator();
        while (it.hasNext()) {
            it.next().b();
        }
    }

    public void b0(int i, long j) {
        this.e = i;
        this.b = Long.valueOf(j);
    }

    public void d0(boolean z) {
        this.x = z;
    }

    public void f0(boolean z) {
        if (this.s != null) {
            if (z) {
                Iterator<q.d> it = E().iterator();
                while (it.hasNext()) {
                    it.next().l(8, false);
                }
            }
            this.s.setPlayWhenReady(z);
        }
    }

    public final void j0() {
        d dVar = this.f63l;
        if (dVar != null) {
            this.a.unregisterReceiver(dVar);
        }
        this.f63l = null;
    }

    public void k0() {
        t0 t0Var = this.s;
        if (t0Var != null) {
            this.e = t0Var.getCurrentWindowIndex();
            this.b = Long.valueOf(Math.max(0L, this.s.getContentPosition()));
        }
    }

    public void s(@NonNull q.a aVar) {
        this.q.add(aVar);
    }

    public void t(@NonNull q.d dVar) {
        this.r.add(dVar);
    }

    public void u(@NonNull l lVar) {
        this.f64p.add(lVar);
    }

    public void v(@NonNull k kVar) {
        this.n.add(kVar);
    }

    public void w(@NonNull m mVar) {
        this.o.add(mVar);
    }

    public void y() {
        DefaultTrackSelector defaultTrackSelector = new DefaultTrackSelector(new com.google.android.exoplayer2.trackselection.a.d());
        W();
        this.s = j3.k.a(this.a, new j3.i(this.a, 1), defaultTrackSelector, new p.b(), this.v);
        Iterator<q.d> it = E().iterator();
        while (it.hasNext()) {
            it.next().o(this.s);
        }
        Iterator<q.a> it2 = this.q.iterator();
        while (it2.hasNext()) {
            it2.next().o(this.s);
        }
    }

    public long z() {
        t0 t0Var = this.s;
        if (t0Var == null) {
            return 0L;
        }
        return t0Var.getCurrentPosition();
    }

    public void J(Configuration configuration) {
        boolean z;
        if (E() != null && E().size() > 0) {
            for (q.d dVar : E()) {
                if (configuration.orientation == 2) {
                    z = true;
                } else {
                    z = false;
                }
                dVar.s(z);
            }
        }
    }

    @CallSuper
    public void K() {
        R();
        Iterator<q.a> it = this.q.iterator();
        while (it.hasNext()) {
            it.next().onDestroy();
        }
        t.c cVar = this.f65t;
        if (cVar != null) {
            cVar.a();
        }
        this.c = 0L;
        this.d = 0L;
        this.b = 0L;
        this.e = 0;
        this.n.clear();
        this.o.clear();
        this.f64p.clear();
        this.q.clear();
        this.r.clear();
        this.g = false;
        this.i = false;
        this.f = false;
        this.k = null;
        this.f65t = null;
        this.A = null;
        this.m = null;
        this.w.p(null);
    }

    public void R() {
        k0();
        j0();
        t0 t0Var = this.s;
        if (t0Var != null) {
            t0Var.e(this.A);
            this.s.l();
            this.s.R();
            this.s = null;
        }
        ScheduledExecutorService scheduledExecutorService = this.k;
        if (scheduledExecutorService != null && !scheduledExecutorService.isShutdown()) {
            this.k.shutdown();
        }
    }

    public void U() {
        i0();
    }

    public void Z(@NonNull String str) {
        Y(Uri.parse(str));
    }

    public void c0(long j) {
        this.b = Long.valueOf(j);
    }

    public void e0(boolean z) {
        Iterator<q.d> it = E().iterator();
        while (it.hasNext()) {
            it.next().f(z);
        }
    }

    public a h0() {
        e.a().f(this);
        this.f = false;
        for (q.d dVar : E()) {
            dVar.c(this);
            dVar.d(false);
            dVar.n(0);
        }
        i0();
        Q();
        return this;
    }

    public void i0() {
        P();
    }

    public a(@NonNull Context context, @NonNull t.c cVar) {
        this.b = 0L;
        this.c = 0L;
        this.d = 0L;
        this.e = 0;
        this.x = false;
        this.y = 360L;
        this.z = new RunnableC0035a();
        this.A = new b();
        this.B = new c();
        this.a = context.getApplicationContext();
        this.n = new CopyOnWriteArraySet<>();
        this.o = new CopyOnWriteArraySet<>();
        this.f64p = new CopyOnWriteArraySet<>();
        this.q = new CopyOnWriteArraySet<>();
        this.r = new CopyOnWriteArraySet<>();
        this.m = new t.d(this);
        this.f65t = cVar;
        Iterator<q.d> it = E().iterator();
        while (it.hasNext()) {
            it.next().d(true);
        }
    }
}
