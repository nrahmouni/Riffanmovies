package r4;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.text.SubtitleDecoderException;
import e5.h0;
import e5.n;
import j3.e0;
import j3.p0;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: TextRenderer.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final class k extends j3.e implements Handler.Callback {

    @Nullable
    public final Handler l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final j f46m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final g f47n;
    public final e0 o;
    public boolean p;
    public boolean q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public int f48r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @Nullable
    public Format f49s;

    @Nullable
    public f t;

    @Nullable
    public h u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    @Nullable
    public i f50v;

    @Nullable
    public i w;
    public int x;

    public k(j jVar, @Nullable Looper looper) {
        this(jVar, looper, g.a);
    }

    public final void B() {
        this.u = null;
        this.x = -1;
        i iVar = this.f50v;
        if (iVar != null) {
            iVar.release();
            this.f50v = null;
        }
        i iVar2 = this.w;
        if (iVar2 != null) {
            iVar2.release();
            this.w = null;
        }
    }

    public boolean isReady() {
        return true;
    }

    @Override // j3.e
    public void n() {
        this.f49s = null;
        x();
        C();
    }

    @Override // j3.e
    public void p(long j2, boolean z) {
        this.p = false;
        this.q = false;
        E();
    }

    @Override // j3.e
    public void t(Format[] formatArr, long j2) {
        Format format = formatArr[0];
        this.f49s = format;
        if (this.t != null) {
            this.f48r = 1;
        } else {
            this.t = this.f47n.b(format);
        }
    }

    public k(j jVar, @Nullable Looper looper, g gVar) {
        super(3);
        this.f46m = (j) e5.a.e(jVar);
        this.l = looper == null ? null : h0.w(looper, this);
        this.f47n = gVar;
        this.o = new e0();
    }

    public final void A(List<b> list) {
        this.f46m.onCues(list);
    }

    public final void F(List<b> list) {
        Handler handler = this.l;
        if (handler != null) {
            handler.obtainMessage(0, list).sendToTarget();
        } else {
            A(list);
        }
    }

    public int a(Format format) {
        if (this.f47n.a(format)) {
            return p0.create(j3.e.w(null, format.l) ? 4 : 2);
        }
        return n.m(format.i) ? p0.create(1) : p0.create(0);
    }

    @Override // android.os.Handler.Callback
    public boolean handleMessage(Message message) {
        if (message.what != 0) {
            throw new IllegalStateException();
        }
        A((List) message.obj);
        return true;
    }

    public boolean isEnded() {
        return this.q;
    }

    public void render(long j2, long j4) {
        boolean z;
        if (this.q) {
            return;
        }
        if (this.w == null) {
            this.t.setPositionUs(j2);
            try {
                this.w = (i) this.t.dequeueOutputBuffer();
            } catch (SubtitleDecoderException e) {
                z(e);
                return;
            }
        }
        if (getState() != 2) {
            return;
        }
        if (this.f50v != null) {
            long jY = y();
            z = false;
            while (jY <= j2) {
                this.x++;
                jY = y();
                z = true;
            }
        } else {
            z = false;
        }
        i iVar = this.w;
        if (iVar != null) {
            if (iVar.isEndOfStream()) {
                if (!z && y() == Long.MAX_VALUE) {
                    if (this.f48r == 2) {
                        D();
                    } else {
                        B();
                        this.q = true;
                    }
                }
            } else if (((m3.f) this.w).timeUs <= j2) {
                i iVar2 = this.f50v;
                if (iVar2 != null) {
                    iVar2.release();
                }
                i iVar3 = this.w;
                this.f50v = iVar3;
                this.w = null;
                this.x = iVar3.getNextEventTimeIndex(j2);
                z = true;
            }
        }
        if (z) {
            F(this.f50v.getCues(j2));
        }
        if (this.f48r == 2) {
            return;
        }
        while (!this.p) {
            try {
                if (this.u == null) {
                    h hVar = (h) this.t.dequeueInputBuffer();
                    this.u = hVar;
                    if (hVar == null) {
                        return;
                    }
                }
                if (this.f48r == 1) {
                    this.u.setFlags(4);
                    this.t.queueInputBuffer(this.u);
                    this.u = null;
                    this.f48r = 2;
                    return;
                }
                int iU = u(this.o, this.u, false);
                if (iU == -4) {
                    if (this.u.isEndOfStream()) {
                        this.p = true;
                    } else {
                        h hVar2 = this.u;
                        hVar2.g = this.o.c.m;
                        hVar2.c();
                    }
                    this.t.queueInputBuffer(this.u);
                    this.u = null;
                } else if (iU == -3) {
                    return;
                }
            } catch (SubtitleDecoderException e2) {
                z(e2);
                return;
            }
        }
    }

    public final long y() {
        int i = this.x;
        if (i == -1 || i >= this.f50v.getEventTimeCount()) {
            return Long.MAX_VALUE;
        }
        return this.f50v.getEventTime(this.x);
    }

    public final void z(SubtitleDecoderException subtitleDecoderException) {
        e5.k.d("TextRenderer", "Subtitle decoding failed. streamFormat=" + this.f49s, subtitleDecoderException);
        E();
    }

    public final void C() {
        B();
        this.t.release();
        this.t = null;
        this.f48r = 0;
    }

    public final void D() {
        C();
        this.t = this.f47n.b(this.f49s);
    }

    public final void E() {
        x();
        if (this.f48r != 0) {
            D();
        } else {
            B();
            this.t.flush();
        }
    }

    public final void x() {
        F(Collections.emptyList());
    }
}
