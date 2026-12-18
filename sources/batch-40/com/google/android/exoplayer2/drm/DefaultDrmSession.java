package com.google.android.exoplayer2.drm;

import android.annotation.SuppressLint;
import android.annotation.TargetApi;
import android.media.NotProvisionedException;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import android.util.Pair;
import androidx.annotation.Nullable;
import c5.n;
import e5.f;
import e5.h0;
import e5.k;
import j3.j;
import java.io.IOException;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import n3.i;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
@TargetApi(18)
public class DefaultDrmSession<T extends i> implements DrmSession<T> {

    @Nullable
    public final List<DrmInitData.SchemeData> a;
    public final com.google.android.exoplayer2.drm.c<T> b;
    public final a<T> c;
    public final b<T> d;
    public final int e;
    public final boolean f;
    public final boolean g;
    public final HashMap<String, String> h;
    public final f<n3.f> i;
    public final n j;
    public final com.google.android.exoplayer2.drm.d k;
    public final UUID l;
    public final DefaultDrmSession<T>.e m;
    public int n;
    public int o;

    @Nullable
    public HandlerThread p;

    @Nullable
    public DefaultDrmSession<T>.c q;

    @Nullable
    public T r;

    @Nullable
    public DrmSession.DrmSessionException s;

    @Nullable
    public byte[] t;
    public byte[] u;

    @Nullable
    public com.google.android.exoplayer2.drm.c.a v;

    @Nullable
    public com.google.android.exoplayer2.drm.c.d w;

    public static final class UnexpectedDrmSessionException extends IOException {
        public UnexpectedDrmSessionException(Throwable th) {
            super("Unexpected " + th.getClass().getSimpleName() + ": " + th.getMessage(), th);
        }
    }

    public interface a<T extends i> {
        void a(DefaultDrmSession<T> defaultDrmSession);

        void onProvisionCompleted();

        void onProvisionError(Exception exc);
    }

    public interface b<T extends i> {
        void a(DefaultDrmSession<T> defaultDrmSession);
    }

    @SuppressLint({"HandlerLeak"})
    public class c extends Handler {
        public c(Looper looper) {
            super(looper);
        }

        public final boolean a(Message message, Exception exc) {
            d dVar = (d) message.obj;
            if (!dVar.a) {
                return false;
            }
            int i = dVar.d + 1;
            dVar.d = i;
            if (i > DefaultDrmSession.this.j.getMinimumLoadableRetryCount(3)) {
                return false;
            }
            long jB = DefaultDrmSession.this.j.b(3, SystemClock.elapsedRealtime() - dVar.b, exc instanceof IOException ? (IOException) exc : new UnexpectedDrmSessionException(exc), dVar.d);
            if (jB == -9223372036854775807L) {
                return false;
            }
            sendMessageDelayed(Message.obtain(message), jB);
            return true;
        }

        public void b(int i, Object obj, boolean z) {
            obtainMessage(i, new d(z, SystemClock.elapsedRealtime(), obj)).sendToTarget();
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            Object objB;
            d dVar = (d) message.obj;
            try {
                int i = message.what;
                if (i == 0) {
                    DefaultDrmSession defaultDrmSession = DefaultDrmSession.this;
                    objB = defaultDrmSession.k.b(defaultDrmSession.l, (com.google.android.exoplayer2.drm.c.d) dVar.c);
                } else {
                    if (i != 1) {
                        throw new RuntimeException();
                    }
                    DefaultDrmSession defaultDrmSession2 = DefaultDrmSession.this;
                    objB = defaultDrmSession2.k.a(defaultDrmSession2.l, (com.google.android.exoplayer2.drm.c.a) dVar.c);
                }
            } catch (Exception e) {
                boolean zA = a(message, e);
                objB = e;
                if (zA) {
                    return;
                }
            }
            DefaultDrmSession.this.m.obtainMessage(message.what, Pair.create(dVar.c, objB)).sendToTarget();
        }
    }

    @SuppressLint({"HandlerLeak"})
    public class e extends Handler {
        public e(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            Pair pair = (Pair) message.obj;
            Object obj = pair.first;
            Object obj2 = pair.second;
            int i = message.what;
            if (i == 0) {
                DefaultDrmSession.this.p(obj, obj2);
            } else {
                if (i != 1) {
                    return;
                }
                DefaultDrmSession.this.l(obj, obj2);
            }
        }
    }

    public void o(int i) {
        if (i != 2) {
            return;
        }
        n();
    }

    public static final class d {
        public final boolean a;
        public final long b;
        public final Object c;
        public int d;

        public d(boolean z, long j, Object obj) {
            this.a = z;
            this.b = j;
            this.c = obj;
        }
    }

    public void acquire() {
        e5.a.f(this.o >= 0);
        int i = this.o + 1;
        this.o = i;
        if (i == 1) {
            e5.a.f(this.n == 2);
            HandlerThread handlerThread = new HandlerThread("DrmRequestHandler");
            this.p = handlerThread;
            handlerThread.start();
            this.q = new c(this.p.getLooper());
            if (q(true)) {
                f(true);
            }
        }
    }

    public final void f(boolean z) {
        if (this.g) {
            return;
        }
        byte[] bArr = (byte[]) h0.i(this.t);
        int i = this.e;
        if (i != 0 && i != 1) {
            if (i == 2) {
                if (this.u == null || t()) {
                    r(bArr, 2, z);
                    return;
                }
                return;
            }
            if (i != 3) {
                return;
            }
            e5.a.e(this.u);
            e5.a.e(this.t);
            if (t()) {
                r(this.u, 3, z);
                return;
            }
            return;
        }
        if (this.u == null) {
            r(bArr, 1, z);
            return;
        }
        if (this.n == 4 || t()) {
            long jG = g();
            if (this.e != 0 || jG > 60) {
                if (jG <= 0) {
                    k(new KeysExpiredException());
                    return;
                } else {
                    this.n = 4;
                    this.i.b(new n3.b());
                    return;
                }
            }
            k.b("DefaultDrmSession", "Offline license has expired or will expire soon. Remaining seconds: " + jG);
            r(bArr, 2, z);
        }
    }

    public final long g() {
        if (!j.d.equals(this.l)) {
            return Long.MAX_VALUE;
        }
        Pair pair = (Pair) e5.a.e(n3.k.b(this));
        return Math.min(((Long) pair.first).longValue(), ((Long) pair.second).longValue());
    }

    @Nullable
    public final DrmSession.DrmSessionException getError() {
        if (this.n == 1) {
            return this.s;
        }
        return null;
    }

    @Nullable
    public final T getMediaCrypto() {
        return this.r;
    }

    public final int getState() {
        return this.n;
    }

    public boolean h(byte[] bArr) {
        return Arrays.equals(this.t, bArr);
    }

    public final boolean i() {
        int i = this.n;
        return i == 3 || i == 4;
    }

    public final void k(Exception exc) {
        this.s = new DrmSession.DrmSessionException(exc);
        this.i.b(new n3.e(exc));
        if (this.n != 4) {
            this.n = 1;
        }
    }

    public final void l(Object obj, Object obj2) {
        if (obj == this.v && i()) {
            this.v = null;
            if (obj2 instanceof Exception) {
                m((Exception) obj2);
                return;
            }
            try {
                byte[] bArr = (byte[]) obj2;
                if (this.e == 3) {
                    this.b.provideKeyResponse((byte[]) h0.i(this.u), bArr);
                    this.i.b(new n3.b());
                    return;
                }
                byte[] bArrProvideKeyResponse = this.b.provideKeyResponse(this.t, bArr);
                int i = this.e;
                if ((i == 2 || (i == 0 && this.u != null)) && bArrProvideKeyResponse != null && bArrProvideKeyResponse.length != 0) {
                    this.u = bArrProvideKeyResponse;
                }
                this.n = 4;
                this.i.b(new n3.d());
            } catch (Exception e2) {
                m(e2);
            }
        }
    }

    public final void m(Exception exc) {
        if (exc instanceof NotProvisionedException) {
            this.c.a(this);
        } else {
            k(exc);
        }
    }

    public final void n() {
        if (this.e == 0 && this.n == 4) {
            h0.i(this.t);
            f(false);
        }
    }

    public final void p(Object obj, Object obj2) {
        if (obj == this.w) {
            if (this.n == 2 || i()) {
                this.w = null;
                if (obj2 instanceof Exception) {
                    this.c.onProvisionError((Exception) obj2);
                    return;
                }
                try {
                    this.b.provideProvisionResponse((byte[]) obj2);
                    this.c.onProvisionCompleted();
                } catch (Exception e2) {
                    this.c.onProvisionError(e2);
                }
            }
        }
    }

    public boolean playClearSamplesWithoutKeys() {
        return this.f;
    }

    @Nullable
    public Map<String, String> queryKeyStatus() {
        byte[] bArr = this.t;
        if (bArr == null) {
            return null;
        }
        return this.b.queryKeyStatus(bArr);
    }

    public final void r(byte[] bArr, int i, boolean z) {
        try {
            this.v = this.b.getKeyRequest(bArr, this.a, i, this.h);
            ((c) h0.i(this.q)).b(1, e5.a.e(this.v), z);
        } catch (Exception e2) {
            m(e2);
        }
    }

    public void release() {
        int i = this.o - 1;
        this.o = i;
        if (i == 0) {
            this.n = 0;
            ((e) h0.i(this.m)).removeCallbacksAndMessages(null);
            ((c) h0.i(this.q)).removeCallbacksAndMessages(null);
            this.q = null;
            ((HandlerThread) h0.i(this.p)).quit();
            this.p = null;
            this.r = null;
            this.s = null;
            this.v = null;
            this.w = null;
            byte[] bArr = this.t;
            if (bArr != null) {
                this.b.closeSession(bArr);
                this.t = null;
                this.i.b(new n3.c());
            }
            this.d.a(this);
        }
    }

    public void s() {
        this.w = this.b.getProvisionRequest();
        ((c) h0.i(this.q)).b(0, e5.a.e(this.w), true);
    }

    public final boolean t() {
        try {
            this.b.restoreKeys(this.t, this.u);
            return true;
        } catch (Exception e2) {
            k.d("DefaultDrmSession", "Error trying to restore keys.", e2);
            k(e2);
            return false;
        }
    }

    public DefaultDrmSession(UUID uuid, com.google.android.exoplayer2.drm.c<T> cVar, a<T> aVar, b<T> bVar, @Nullable List<DrmInitData.SchemeData> list, int i, boolean z, boolean z2, @Nullable byte[] bArr, HashMap<String, String> map, com.google.android.exoplayer2.drm.d dVar, Looper looper, f<n3.f> fVar, n nVar) {
        if (i == 1 || i == 3) {
            e5.a.e(bArr);
        }
        this.l = uuid;
        this.c = aVar;
        this.d = bVar;
        this.b = cVar;
        this.e = i;
        this.f = z;
        this.g = z2;
        if (bArr != null) {
            this.u = bArr;
            this.a = null;
        } else {
            this.a = Collections.unmodifiableList((List) e5.a.e(list));
        }
        this.h = map;
        this.k = dVar;
        this.i = fVar;
        this.j = nVar;
        this.n = 2;
        this.m = new e(looper);
    }

    public final boolean q(boolean z) {
        if (i()) {
            return true;
        }
        try {
            byte[] bArrOpenSession = this.b.openSession();
            this.t = bArrOpenSession;
            this.r = (T) this.b.createMediaCrypto(bArrOpenSession);
            this.i.b(new n3.a());
            this.n = 3;
            e5.a.e(this.t);
            return true;
        } catch (NotProvisionedException e2) {
            if (z) {
                this.c.a(this);
                return false;
            }
            k(e2);
            return false;
        } catch (Exception e3) {
            k(e3);
            return false;
        }
    }
}
