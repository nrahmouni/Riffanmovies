package com.facebook.video.heroplayer.exocustom;

import android.os.Handler;
import android.os.SystemClock;
import com.facebook.ads.redexgen.X.o4;
import com.facebook.ads.redexgen.X.or;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Fn, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/embedded-9.dex */
public final class C0384Fn {
    public final Handler A00;
    public final InterfaceC0385Fo A01;

    public C0384Fn(Handler handler, InterfaceC0385Fo interfaceC0385Fo) {
        this.A00 = interfaceC0385Fo != null ? (Handler) C3M.A01(handler) : null;
        this.A01 = interfaceC0385Fo;
    }

    public final void A00(final int i, final long j) {
        if (this.A00 != null) {
            this.A00.post(new Runnable() { // from class: com.facebook.ads.redexgen.X.Fj
                @Override // java.lang.Runnable
                public final void run() {
                    this.A02.A02(i, j);
                }
            });
        }
    }

    public final void A01(final int i, final long j) {
        if (this.A00 != null) {
            this.A00.post(new Runnable() { // from class: com.facebook.ads.redexgen.X.Fa
                @Override // java.lang.Runnable
                public final void run() {
                    this.A02.A03(i, j);
                }
            });
        }
    }

    public final /* synthetic */ void A02(int i, long j) {
        ((InterfaceC0385Fo) AbstractC01014a.A0f(this.A01)).ACr(i, j);
    }

    public final /* synthetic */ void A03(int i, long j) {
        ((InterfaceC0385Fo) AbstractC01014a.A0f(this.A01)).AD7(i, j);
    }

    @MetaExoPlayerCustomization("New event handler")
    public final void A04(int i, or orVar) {
        if (this.A01 != null) {
            this.A00.post(new RunnableC0383Fm(this, i, orVar));
        }
    }

    public final void A05(final or orVar, final C01365j c01365j) {
        if (this.A00 != null) {
            this.A00.post(new Runnable() { // from class: com.facebook.ads.redexgen.X.Fg
                @Override // java.lang.Runnable
                public final void run() {
                    this.A02.A06(orVar, c01365j);
                }
            });
        }
    }

    public final /* synthetic */ void A06(or orVar, C01365j c01365j) {
        ((InterfaceC0385Fo) AbstractC01014a.A0f(this.A01)).AFk(orVar);
        ((InterfaceC0385Fo) AbstractC01014a.A0f(this.A01)).AFl(orVar, c01365j);
    }

    public final void A07(final o4 o4Var) {
        if (this.A00 != null) {
            this.A00.post(new Runnable() { // from class: com.facebook.ads.redexgen.X.Fi
                @Override // java.lang.Runnable
                public final void run() {
                    this.A01.A08(o4Var);
                }
            });
        }
    }

    public final /* synthetic */ void A08(o4 o4Var) {
        ((InterfaceC0385Fo) AbstractC01014a.A0f(this.A01)).AFr(o4Var);
    }

    public final void A09(final C01335g c01335g) {
        c01335g.A02();
        if (this.A00 != null) {
            this.A00.post(new Runnable() { // from class: com.facebook.ads.redexgen.X.Fk
                @Override // java.lang.Runnable
                public final void run() {
                    this.A01.A0B(c01335g);
                }
            });
        }
    }

    public final void A0A(final C01335g c01335g) {
        if (this.A00 != null) {
            this.A00.post(new Runnable() { // from class: com.facebook.ads.redexgen.X.Fe
                @Override // java.lang.Runnable
                public final void run() {
                    this.A01.A0C(c01335g);
                }
            });
        }
    }

    public final /* synthetic */ void A0B(C01335g c01335g) {
        c01335g.A02();
        ((InterfaceC0385Fo) AbstractC01014a.A0f(this.A01)).AFe(c01335g);
    }

    public final /* synthetic */ void A0C(C01335g c01335g) {
        ((InterfaceC0385Fo) AbstractC01014a.A0f(this.A01)).AFf(c01335g);
    }

    public final void A0D(final Object obj) {
        if (this.A00 != null) {
            final long jElapsedRealtime = SystemClock.elapsedRealtime();
            this.A00.post(new Runnable() { // from class: com.facebook.ads.redexgen.X.Ff
                @Override // java.lang.Runnable
                public final void run() {
                    this.A01.A0E(obj, jElapsedRealtime);
                }
            });
        }
    }

    public final /* synthetic */ void A0E(Object obj, long j) {
        ((InterfaceC0385Fo) AbstractC01014a.A0f(this.A01)).AEx(obj, j);
    }

    @MetaExoPlayerCustomization("New event handler")
    public final void A0F(final String str) {
        if (this.A00 != null) {
            this.A00.post(new Runnable() { // from class: com.facebook.ads.redexgen.X.Fh
                @Override // java.lang.Runnable
                public final void run() {
                }
            });
        }
    }

    public final void A0G(final String str, final long j, final long j2) {
        if (this.A00 != null) {
            this.A00.post(new Runnable() { // from class: com.facebook.ads.redexgen.X.Fd
                @Override // java.lang.Runnable
                public final void run() {
                    this.A02.A0H(str, j, j2);
                }
            });
        }
    }

    public final /* synthetic */ void A0H(String str, long j, long j2) {
        ((InterfaceC0385Fo) AbstractC01014a.A0f(this.A01)).AFd(str, j, j2);
    }
}
