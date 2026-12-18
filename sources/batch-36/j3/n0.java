package j3;

import android.os.Handler;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.ExoPlaybackException;

/* JADX INFO: compiled from: PlayerMessage.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public final class n0 {
    public final b a;
    public final a b;
    public final u0 c;
    public int d;

    @Nullable
    public Object e;
    public Handler f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f101g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public long f102h = -9223372036854775807L;
    public boolean i = true;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f103j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f104k;
    public boolean l;
    public boolean m;

    /* JADX INFO: compiled from: PlayerMessage.java */
    public interface a {
        void d(n0 n0Var);
    }

    /* JADX INFO: compiled from: PlayerMessage.java */
    public interface b {
        void handleMessage(int i, @Nullable Object obj) throws ExoPlaybackException;
    }

    public synchronized boolean a() throws InterruptedException {
        e5.a.f(this.f103j);
        e5.a.f(this.f.getLooper().getThread() != Thread.currentThread());
        while (!this.l) {
            wait();
        }
        return this.f104k;
    }

    public synchronized boolean i() {
        return this.m;
    }

    public synchronized void j(boolean z) {
        this.f104k = z | this.f104k;
        this.l = true;
        notifyAll();
    }

    public boolean b() {
        return this.i;
    }

    public Handler c() {
        return this.f;
    }

    @Nullable
    public Object d() {
        return this.e;
    }

    public long e() {
        return this.f102h;
    }

    public b f() {
        return this.a;
    }

    public u0 g() {
        return this.c;
    }

    public int getType() {
        return this.d;
    }

    public int h() {
        return this.f101g;
    }

    public n0 k() {
        e5.a.f(!this.f103j);
        if (this.f102h == -9223372036854775807L) {
            e5.a.a(this.i);
        }
        this.f103j = true;
        this.b.d(this);
        return this;
    }

    public n0 l(@Nullable Object obj) {
        e5.a.f(!this.f103j);
        this.e = obj;
        return this;
    }

    public n0 m(int i) {
        e5.a.f(!this.f103j);
        this.d = i;
        return this;
    }

    public n0(a aVar, b bVar, u0 u0Var, int i, Handler handler) {
        this.b = aVar;
        this.a = bVar;
        this.c = u0Var;
        this.f = handler;
        this.f101g = i;
    }
}
