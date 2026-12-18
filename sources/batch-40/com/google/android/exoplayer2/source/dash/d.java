package com.google.android.exoplayer2.source.dash;

import android.os.Handler;
import android.os.Message;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.metadata.emsg.EventMessage;
import e5.h0;
import e5.r;
import j3.e0;
import java.io.IOException;
import java.util.Iterator;
import java.util.Map;
import java.util.TreeMap;
import m3.e;
import o3.h;
import o3.u;

/* JADX INFO: compiled from: PlayerEmsgHandler.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class d implements Handler.Callback {
    public final c5.b a;
    public final b b;
    public m4.b f;
    public long g;
    public boolean j;
    public boolean k;
    public final TreeMap<Long, Long> e = new TreeMap<>();
    public final Handler d = h0.v(this);
    public final b4.a c = new b4.a();
    public long h = -9223372036854775807L;
    public long i = -9223372036854775807L;

    /* JADX INFO: compiled from: PlayerEmsgHandler.java */
    public interface b {
        void onDashManifestPublishTimeExpired(long j);

        void onDashManifestRefreshRequested();
    }

    /* JADX INFO: compiled from: PlayerEmsgHandler.java */
    public final class c implements u {
        public final i4.h0 a;
        public final e0 b = new e0();
        public final a4.c c = new a4.c();

        public c(c5.b bVar) {
            this.a = new i4.h0(bVar, d.this.d.getLooper(), com.google.android.exoplayer2.drm.a.a());
        }

        public void a(Format format) {
            this.a.a(format);
        }

        public int b(h hVar, int i, boolean z) throws InterruptedException, IOException {
            return this.a.b(hVar, i, z);
        }

        public void c(long j, int i, int i2, int i3, @Nullable u.a aVar) {
            this.a.c(j, i, i2, i3, aVar);
            j();
        }

        public void d(r rVar, int i) {
            this.a.d(rVar, i);
        }

        @Nullable
        public final a4.c e() {
            this.c.clear();
            if (this.a.K(this.b, this.c, false, false, 0L) != -4) {
                return null;
            }
            this.c.c();
            return this.c;
        }

        public boolean f(long j) {
            return d.this.i(j);
        }

        public boolean g(k4.d dVar) {
            return d.this.j(dVar);
        }

        public void h(k4.d dVar) {
            d.this.m(dVar);
        }

        public final void i(long j, long j2) {
            d.this.d.sendMessage(d.this.d.obtainMessage(1, new a(j, j2)));
        }

        public final void j() {
            while (this.a.E(false)) {
                a4.c cVarE = e();
                if (cVarE != null) {
                    long j = ((e) cVarE).d;
                    EventMessage eventMessage = (EventMessage) d.this.c.a(cVarE).c(0);
                    if (d.g(eventMessage.a, eventMessage.b)) {
                        k(j, eventMessage);
                    }
                }
            }
            this.a.o();
        }

        public void l() {
            this.a.M();
        }

        public final void k(long j, EventMessage eventMessage) {
            long jE = d.e(eventMessage);
            if (jE == -9223372036854775807L) {
                return;
            }
            i(j, jE);
        }
    }

    public void n() {
        this.k = true;
        this.d.removeCallbacksAndMessages(null);
    }

    public void p(m4.b bVar) {
        this.j = false;
        this.g = -9223372036854775807L;
        this.f = bVar;
        o();
    }

    /* JADX INFO: compiled from: PlayerEmsgHandler.java */
    public static final class a {
        public final long a;
        public final long b;

        public a(long j, long j2) {
            this.a = j;
            this.b = j2;
        }
    }

    public static long e(EventMessage eventMessage) {
        try {
            return h0.m0(h0.z(eventMessage.e));
        } catch (ParserException unused) {
            return -9223372036854775807L;
        }
    }

    public static boolean g(String str, String str2) {
        return "urn:mpeg:dash:event:2012".equals(str) && ("1".equals(str2) || "2".equals(str2) || "3".equals(str2));
    }

    @Nullable
    public final Map.Entry<Long, Long> d(long j) {
        return this.e.ceilingEntry(Long.valueOf(j));
    }

    public final void f(long j, long j2) {
        Long l = this.e.get(Long.valueOf(j2));
        if (l == null) {
            this.e.put(Long.valueOf(j2), Long.valueOf(j));
        } else if (l.longValue() > j) {
            this.e.put(Long.valueOf(j2), Long.valueOf(j));
        }
    }

    public final void h() {
        long j = this.i;
        if (j == -9223372036854775807L || j != this.h) {
            this.j = true;
            this.i = this.h;
            this.b.onDashManifestRefreshRequested();
        }
    }

    @Override // android.os.Handler.Callback
    public boolean handleMessage(Message message) {
        if (this.k) {
            return true;
        }
        if (message.what != 1) {
            return false;
        }
        a aVar = (a) message.obj;
        f(aVar.a, aVar.b);
        return true;
    }

    public boolean i(long j) {
        m4.b bVar = this.f;
        boolean z = false;
        if (!bVar.d) {
            return false;
        }
        if (this.j) {
            return true;
        }
        Map.Entry<Long, Long> entryD = d(bVar.h);
        if (entryD != null && entryD.getValue().longValue() < j) {
            this.g = entryD.getKey().longValue();
            l();
            z = true;
        }
        if (z) {
            h();
        }
        return z;
    }

    public boolean j(k4.d dVar) {
        if (!this.f.d) {
            return false;
        }
        if (this.j) {
            return true;
        }
        long j = this.h;
        if (!(j != -9223372036854775807L && j < dVar.f)) {
            return false;
        }
        h();
        return true;
    }

    public c k() {
        return new c(this.a);
    }

    public final void l() {
        this.b.onDashManifestPublishTimeExpired(this.g);
    }

    public void m(k4.d dVar) {
        long j = this.h;
        if (j != -9223372036854775807L || dVar.g > j) {
            this.h = dVar.g;
        }
    }

    public final void o() {
        Iterator<Map.Entry<Long, Long>> it = this.e.entrySet().iterator();
        while (it.hasNext()) {
            if (it.next().getKey().longValue() < this.f.h) {
                it.remove();
            }
        }
    }

    public d(m4.b bVar, b bVar2, c5.b bVar3) {
        this.f = bVar;
        this.b = bVar2;
        this.a = bVar3;
    }
}
