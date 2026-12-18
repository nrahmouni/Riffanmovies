package ik;

import java.io.IOException;

/* JADX INFO: compiled from: AbstractConnection.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes9.dex */
public abstract class b implements j {
    public static final vk.c c = vk.b.a(b.class);
    public final long a;
    public final k b;

    public b(k kVar) {
        this.b = kVar;
        this.a = System.currentTimeMillis();
    }

    public String toString() {
        return String.format("%s@%x", getClass().getSimpleName(), Integer.valueOf(hashCode()));
    }

    @Override // ik.j
    public void a(long j2) {
        try {
            c.i("onIdleExpired {}ms {} {}", new Object[]{Long.valueOf(j2), this, this.b});
            if (this.b.z() || this.b.w()) {
                this.b.close();
            } else {
                this.b.o();
            }
        } catch (IOException e) {
            c.h(e);
            try {
                this.b.close();
            } catch (IOException e2) {
                c.h(e2);
            }
        }
    }

    @Override // ik.j
    public long d() {
        return this.a;
    }

    public k f() {
        return this.b;
    }

    public b(k kVar, long j2) {
        this.b = kVar;
        this.a = j2;
    }
}
