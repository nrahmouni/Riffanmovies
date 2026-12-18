package t;

import android.app.Activity;
import android.content.Context;
import android.view.View;
import androidx.annotation.IdRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import chuangyuan.ycj.videolibrary.widget.VideoPlayerView;
import com.google.android.exoplayer2.ui.PlayerControlView;
import j3.t0;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArraySet;
import n3.j;
import q.g;
import q.h;
import q.i;
import q.k;
import q.l;

/* JADX INFO: compiled from: VideoPlayerManager.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public class e {
    public t.a a;
    public boolean b;

    /* JADX INFO: compiled from: VideoPlayerManager.java */
    public static class b {
        public Context a;
        public VideoPlayerView b;
        public PlayerControlView c;
        public q.b d;
        public t.c e;
        public int f;
        public com.google.android.exoplayer2.drm.a<j> g;
        public g h;
        public q.j i;
        public i j;
        public h k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public boolean f68l;
        public final CopyOnWriteArraySet<k> m;
        public final CopyOnWriteArraySet<l> n;
        public long o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        public int f69p;
        public View.OnClickListener q;
        public q.e r;
        public boolean s;

        /* JADX INFO: compiled from: VideoPlayerManager.java */
        public class a implements q.a {
            public void onDestroy() {
            }

            public a() {
            }

            public void o(t0 t0Var) {
                b.this.c.setPlayer(t0Var);
            }
        }

        public b(Activity activity, int i, @IdRes int i2) {
            this(i, (VideoPlayerView) activity.findViewById(i2));
        }

        public b(int i, @NonNull VideoPlayerView videoPlayerView) {
            this.f = 1;
            this.f68l = true;
            this.f69p = -1;
            this.a = s.e.n(videoPlayerView.getContext());
            this.b = videoPlayerView;
            this.f = i;
            this.m = new CopyOnWriteArraySet<>();
            this.n = new CopyOnWriteArraySet<>();
        }

        public final void c() {
            if (this.e == null) {
                try {
                    int i = u.a.g;
                    this.e = (t.c) u.a.class.getConstructor(Context.class, q.b.class).newInstance(this.a, this.d);
                } catch (Exception unused) {
                    this.e = new t.c(this.a, this.d);
                }
            }
        }

        public b d(@NonNull t.c cVar) {
            this.e = cVar;
            return this;
        }

        public b e(@NonNull g gVar) {
            this.h = gVar;
            return this;
        }

        public b f(@NonNull h hVar) {
            this.k = hVar;
            return this;
        }

        public b g(@NonNull q.j jVar) {
            this.i = jVar;
            return this;
        }

        public b h(boolean z) {
            this.f68l = z;
            return this;
        }

        public b i(boolean z) {
            this.s = z;
            return this;
        }

        public b j(@NonNull String str) {
            this.b.setTitle(str);
            return this;
        }

        public b k(boolean z) {
            this.b.setVerticalFullScreen(z);
            return this;
        }

        public t.a b() {
            t.a aVar;
            c();
            if (this.b != null) {
                aVar = new t.a(this.a, this.e, this.b);
                aVar.e0(this.s);
                t.b bVar = new t.b((Activity) this.b.getContext(), aVar);
                if (this.f == 1) {
                    bVar.J(this.h);
                    bVar.L(this.j);
                    bVar.M(this.i);
                    bVar.K(this.k);
                    aVar.s(bVar);
                }
                q.e eVar = this.r;
                if (eVar != null) {
                    eVar.a(this.b.getPreviewImage());
                }
                this.b.setOnEndGestureListener(bVar);
                this.b.setPlayerGestureOnTouch(this.f68l);
                this.b.setOnPlayClickListener(this.q);
            } else {
                aVar = new t.a(this.a, this.e);
                aVar.s(new a());
            }
            aVar.y();
            aVar.X(this.g);
            Iterator<k> it = this.m.iterator();
            while (it.hasNext()) {
                aVar.v(it.next());
            }
            Iterator<l> it2 = this.n.iterator();
            while (it2.hasNext()) {
                aVar.u(it2.next());
            }
            int i = this.f69p;
            if (i != -1) {
                aVar.b0(i, this.o);
            } else {
                aVar.c0(this.o);
            }
            return aVar;
        }
    }

    /* JADX INFO: compiled from: VideoPlayerManager.java */
    public static class c {
        public static e a = new e();
    }

    public e() {
        this.b = false;
    }

    public static e a() {
        return c.a;
    }

    @Nullable
    public t.a b() {
        t.a aVar = this.a;
        if (aVar == null || aVar.D() == null) {
            return null;
        }
        return this.a;
    }

    public boolean c() {
        return this.b;
    }

    public void d() {
        t.a aVar = this.a;
        if (aVar != null) {
            aVar.T();
        }
        this.a = null;
    }

    public void e(boolean z) {
        this.b = z;
    }

    public void f(@NonNull t.a aVar) {
        if (this.a == null || !aVar.toString().equals(this.a.toString())) {
            d();
        }
        this.a = aVar;
    }
}
