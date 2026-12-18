package com.google.android.exoplayer2.drm;

import android.annotation.SuppressLint;
import android.annotation.TargetApi;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import androidx.annotation.Nullable;
import c5.n;
import e5.f;
import e5.h0;
import e5.k;
import j3.j;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.UUID;
import n3.g;
import n3.h;
import n3.i;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
@TargetApi(18)
public class DefaultDrmSessionManager<T extends i> implements com.google.android.exoplayer2.drm.a<T> {
    public final UUID b;
    public final com.google.android.exoplayer2.drm.c.c<T> c;
    public final d d;
    public final HashMap<String, String> e;
    public final f<n3.f> f;
    public final boolean g;
    public final int[] h;
    public final boolean i;
    public final n j;
    public final List<DefaultDrmSession<T>> k;
    public final List<DefaultDrmSession<T>> l;
    public int m;

    @Nullable
    public com.google.android.exoplayer2.drm.c<T> n;

    @Nullable
    public DefaultDrmSession<T> o;

    @Nullable
    public DefaultDrmSession<T> p;

    @Nullable
    public Looper q;
    public int r;

    @Nullable
    public byte[] s;

    @Nullable
    public volatile DefaultDrmSessionManager<T>.c t;

    public static final class MissingSchemeDataException extends Exception {
        public MissingSchemeDataException(UUID uuid) {
            super("Media does not support uuid: " + uuid);
        }
    }

    public class b implements com.google.android.exoplayer2.drm.c.b<T> {
        public b() {
        }
    }

    @SuppressLint({"HandlerLeak"})
    public class c extends Handler {
        public c(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            byte[] bArr = (byte[]) message.obj;
            if (bArr == null) {
                return;
            }
            for (DefaultDrmSession defaultDrmSession : DefaultDrmSessionManager.this.k) {
                if (defaultDrmSession.h(bArr)) {
                    defaultDrmSession.o(message.what);
                    return;
                }
            }
        }
    }

    public static List<DrmInitData.SchemeData> l(DrmInitData drmInitData, UUID uuid, boolean z) {
        ArrayList arrayList = new ArrayList(drmInitData.d);
        for (int i = 0; i < drmInitData.d; i++) {
            DrmInitData.SchemeData schemeDataE = drmInitData.e(i);
            if ((schemeDataE.e(uuid) || (j.c.equals(uuid) && schemeDataE.e(j.b))) && (schemeDataE.e != null || z)) {
                arrayList.add(schemeDataE);
            }
        }
        return arrayList;
    }

    public boolean b(DrmInitData drmInitData) {
        if (this.s != null) {
            return true;
        }
        if (l(drmInitData, this.b, true).isEmpty()) {
            if (drmInitData.d != 1 || !drmInitData.e(0).e(j.b)) {
                return false;
            }
            k.h("DefaultDrmSessionMgr", "DrmInitData only contains common PSSH SchemeData. Assuming support for: " + this.b);
        }
        String str = drmInitData.c;
        if (str == null || "cenc".equals(str)) {
            return true;
        }
        return !("cbc1".equals(str) || "cbcs".equals(str) || "cens".equals(str)) || h0.a >= 25;
    }

    public final void i(Handler handler, n3.f fVar) {
        this.f.a(handler, fVar);
    }

    public final void j(Looper looper) {
        Looper looper2 = this.q;
        e5.a.f(looper2 == null || looper2 == looper);
        this.q = looper;
    }

    public final DefaultDrmSession<T> k(@Nullable List<DrmInitData.SchemeData> list, boolean z) {
        e5.a.e(this.n);
        return new DefaultDrmSession<>(this.b, this.n, null, new h(this), list, this.r, this.i | z, z, this.s, this.e, this.d, (Looper) e5.a.e(this.q), this.f, this.j);
    }

    public final void n(Looper looper) {
        if (this.t == null) {
            this.t = new c(looper);
        }
    }

    public final void o(DefaultDrmSession<T> defaultDrmSession) {
        this.k.remove(defaultDrmSession);
        if (this.o == defaultDrmSession) {
            this.o = null;
        }
        if (this.p == defaultDrmSession) {
            this.p = null;
        }
        if (this.l.size() > 1 && this.l.get(0) == defaultDrmSession) {
            this.l.get(1).s();
        }
        this.l.remove(defaultDrmSession);
    }

    public final void prepare() {
        int i = this.m;
        this.m = i + 1;
        if (i == 0) {
            e5.a.f(this.n == null);
            com.google.android.exoplayer2.drm.c<T> cVarAcquireExoMediaDrm = this.c.acquireExoMediaDrm(this.b);
            this.n = cVarAcquireExoMediaDrm;
            cVarAcquireExoMediaDrm.b(new b());
        }
    }

    public final void release() {
        int i = this.m - 1;
        this.m = i;
        if (i == 0) {
            ((com.google.android.exoplayer2.drm.c) e5.a.e(this.n)).release();
            this.n = null;
        }
    }

    @Nullable
    public Class<T> c(DrmInitData drmInitData) {
        if (b(drmInitData)) {
            return ((com.google.android.exoplayer2.drm.c) e5.a.e(this.n)).a();
        }
        return null;
    }

    @Nullable
    public DrmSession<T> d(Looper looper, int i) {
        boolean z;
        j(looper);
        com.google.android.exoplayer2.drm.c cVar = (com.google.android.exoplayer2.drm.c) e5.a.e(this.n);
        if (n3.j.class.equals(cVar.a()) && n3.j.d) {
            z = true;
        } else {
            z = false;
        }
        if (!z && h0.e0(this.h, i) != -1 && cVar.a() != null) {
            n(looper);
            if (this.o == null) {
                DefaultDrmSession<T> defaultDrmSessionK = k(Collections.emptyList(), true);
                this.k.add(defaultDrmSessionK);
                this.o = defaultDrmSessionK;
            }
            this.o.acquire();
            return this.o;
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [com.google.android.exoplayer2.drm.DefaultDrmSessionManager$a] */
    /* JADX WARN: Type inference failed for: r1v1 */
    /* JADX WARN: Type inference failed for: r1v3, types: [com.google.android.exoplayer2.drm.DefaultDrmSession, com.google.android.exoplayer2.drm.DrmSession<T extends n3.i>] */
    /* JADX WARN: Type inference failed for: r1v5, types: [com.google.android.exoplayer2.drm.DefaultDrmSession<T extends n3.i>] */
    /* JADX WARN: Type inference incomplete: some casts might be missing */
    public DrmSession<T> e(Looper looper, DrmInitData drmInitData) {
        List<DrmInitData.SchemeData> listL;
        j(looper);
        n(looper);
        DefaultDrmSession<T> defaultDrmSessionK = (DefaultDrmSession<T>) null;
        if (this.s == null) {
            listL = l(drmInitData, this.b, false);
            if (listL.isEmpty()) {
                MissingSchemeDataException missingSchemeDataException = new MissingSchemeDataException(this.b);
                this.f.b(new g(missingSchemeDataException));
                return new com.google.android.exoplayer2.drm.b(new DrmSession.DrmSessionException(missingSchemeDataException));
            }
        } else {
            listL = null;
        }
        if (!this.g) {
            defaultDrmSessionK = this.p;
        } else {
            for (DefaultDrmSession<T> defaultDrmSession : this.k) {
                if (h0.c(defaultDrmSession.a, listL)) {
                    defaultDrmSessionK = defaultDrmSession;
                    break;
                }
            }
        }
        if (defaultDrmSessionK == 0) {
            defaultDrmSessionK = k(listL, false);
            if (!this.g) {
                this.p = defaultDrmSessionK;
            }
            this.k.add(defaultDrmSessionK);
        }
        ((DefaultDrmSession) defaultDrmSessionK).acquire();
        return (DrmSession<T>) defaultDrmSessionK;
    }
}
