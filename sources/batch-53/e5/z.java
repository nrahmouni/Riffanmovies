package e5;

import j3.k0;

/* JADX INFO: compiled from: StandaloneMediaClock.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final class z implements m {
    public final b a;
    public boolean b;
    public long c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public long f92d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public k0 f93e = k0.e;

    public void a(long j) {
        this.c = j;
        if (this.b) {
            this.f92d = this.a.elapsedRealtime();
        }
    }

    @Override // e5.m
    public void b(k0 k0Var) {
        if (this.b) {
            a(getPositionUs());
        }
        this.f93e = k0Var;
    }

    public void c() {
        if (this.b) {
            return;
        }
        this.f92d = this.a.elapsedRealtime();
        this.b = true;
    }

    public void d() {
        if (this.b) {
            a(getPositionUs());
            this.b = false;
        }
    }

    @Override // e5.m
    public k0 getPlaybackParameters() {
        return this.f93e;
    }

    @Override // e5.m
    public long getPositionUs() {
        long j = this.c;
        if (!this.b) {
            return j;
        }
        long jElapsedRealtime = this.a.elapsedRealtime() - this.f92d;
        k0 k0Var = this.f93e;
        return j + (k0Var.a == 1.0f ? j3.j.a(jElapsedRealtime) : k0Var.a(jElapsedRealtime));
    }

    public z(b bVar) {
        this.a = bVar;
    }
}
