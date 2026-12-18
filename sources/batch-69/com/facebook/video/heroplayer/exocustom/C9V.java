package com.facebook.video.heroplayer.exocustom;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import android.view.Surface;
import android.view.SurfaceHolder;
import android.view.TextureView;
import com.facebook.ads.androidx.media3.common.Timeline;
import com.facebook.ads.redexgen.X.ip;
import com.facebook.ads.redexgen.X.nF;
import com.facebook.ads.redexgen.X.nH;
import com.facebook.ads.redexgen.X.nI;
import com.facebook.ads.redexgen.X.nM;
import com.facebook.ads.redexgen.X.nP;
import com.facebook.ads.redexgen.X.nQ;
import com.facebook.ads.redexgen.X.or;
import com.facebook.ads.redexgen.X.ox;
import com.facebook.ads.redexgen.X.oy;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArraySet;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.9V, reason: invalid class name */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/embedded-9.dex */
public final class C9V extends ox implements nQ {
    public static byte[] A0N;
    public static String[] A0O = {"ryR4HSm2zR8tip5OkgYwdb0JWy9e3v2W", "Fm5MoQAoRuRRmRXPK4I4CJ8bYaju2JW1", "syIAGKVT8Ewa7Rni6nktnCNdH4Ja85Gc", "ScHbfbbxkU", "HZJXjhizoNO31MnMnm7FxQnRU8I8lePN", "YCsl9os6nHqs6yB8LR1hlQvfR5oCt3rk", "Ml6mHBX1GsWDWNWH2EtCrt2HpilhtHKz", "59SI8zfcXXU2xe69nRlPKARsr0343GFe"};
    public float A00;
    public int A01;
    public int A02;
    public Surface A03;
    public SurfaceHolder A04;
    public TextureView A05;
    public oy A06;
    public or A07;
    public or A08;
    public C01335g A09;
    public C01335g A0A;
    public CL A0B;
    public boolean A0C;
    public final Handler A0D;
    public final C9X A0E;
    public final nI A0F;
    public final nF A0G;
    public final CopyOnWriteArraySet<C8D> A0H;
    public final CopyOnWriteArraySet<InterfaceC00672s> A0I;
    public final CopyOnWriteArraySet<B3> A0J;
    public final CopyOnWriteArraySet<InterfaceC0385Fo> A0K;
    public final CopyOnWriteArraySet<nH> A0L;
    public final nM[] A0M;

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException: length=20; index=22
    	at zp5sd9.w888ba.znv64g(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:7)
    	at zp5sd9.w888ba.b4mqaw(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:246)
    	at sw83fg.mye8t4.aq9rv5(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:52)
    	at gk2uvk.tnu2vw.fesvk4(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:9)
    	at jadx.core.dex.visitors.debuginfo.DebugInfoAttachVisitor.aq9rv5(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:1)
     */
    public C9V(Context context, C7H c7h, EK ek, C6S c6s, EU eu, C9U c9u, ip<C3T, nF> ipVar, C3T c3t) {
        this.A0F = new nI(this, null);
        this.A0L = new CopyOnWriteArraySet<>();
        this.A0J = new CopyOnWriteArraySet<>();
        this.A0K = new CopyOnWriteArraySet<>();
        this.A0H = new CopyOnWriteArraySet<>();
        Looper looperMyLooper = Looper.myLooper() != null ? Looper.myLooper() : Looper.getMainLooper();
        this.A0D = new Handler(looperMyLooper);
        this.A0M = c7h.A5Q(this.A0D, this.A0F, this.A0F, this.A0F, this.A0F, c9u);
        this.A00 = 1.0f;
        this.A01 = 0;
        this.A06 = oy.A07;
        this.A02 = 1;
        this.A0E = A06(this.A0M, ek, c6s, eu, c3t);
        this.A0G = (nF) ipVar.A43(c3t);
        this.A0G.AIv(this.A0E, looperMyLooper);
        this.A0I = new CopyOnWriteArraySet<>();
    }

    public static String A07(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A0N, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] - i3) - 61);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A0E() {
        A0N = new byte[]{-41, -19, -15, -12, -16, -23, -55, -4, -13, -44, -16, -27, -3, -23, -10, 12, 46, 43, 31, 26, 28, 30, 13, 30, 49, 45, 46, 43, 30, 5, 34, 44, 45, 30, 39, 30, 43, -39, 26, 37, 43, 30, 26, 29, 50, -39, 46, 39, 44, 30, 45, -39, 40, 43, -39, 43, 30, 41, 37, 26, 28, 30, 29, -25};
    }

    static {
        A0E();
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.ip != com.google.common.base.Function<com.facebook.ads.androidx.media3.common.util.Clock, com.facebook.ads.androidx.media3.exoplayer.analytics.AnalyticsCollector> */
    public C9V(Context context, C7H c7h, EK ek, C6S c6s, EU eu, C9U c9u, ip<C3T, nF> ipVar) {
        this(context, c7h, ek, c6s, eu, c9u, ipVar, C3T.A00);
    }

    @Deprecated
    public C9V(C7H c7h, EK ek, C6S c6s, EU eu, C9U c9u) {
        this(null, c7h, ek, c6s, eu, c9u, new nP());
    }

    private final C9X A06(nM[] nMVarArr, EK ek, C6S c6s, EU eu, C3T c3t) {
        return new C9X(nMVarArr, ek, c6s, eu, c3t);
    }

    private void A0D() {
        if (this.A05 != null) {
            if (this.A05.getSurfaceTextureListener() != this.A0F) {
                Log.w(A07(0, 15, 71), A07(15, 49, 124));
            } else {
                this.A05.setSurfaceTextureListener(null);
            }
            this.A05 = null;
        }
        if (this.A04 != null) {
            this.A04.removeCallback(this.A0F);
            String[] strArr = A0O;
            if (strArr[6].length() == strArr[3].length()) {
                throw new RuntimeException();
            }
            String[] strArr2 = A0O;
            strArr2[6] = "1mt3T64XRkFMJTK0AHNCLCnfNjMbTppi";
            strArr2[3] = "rnp4JtgfYQ";
            this.A04 = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void A0F(Surface surface, boolean z) {
        ArrayList arrayList = new ArrayList();
        for (nM nMVar : this.A0M) {
            if (nMVar.A9F() == 2) {
                arrayList.add(this.A0E.A0L(nMVar).A07(1).A08(surface).A06());
            }
        }
        if (this.A03 != null && this.A03 != surface) {
            try {
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    ((AnonymousClass71) it.next()).A0C();
                }
            } catch (InterruptedException unused) {
                Thread.currentThread().interrupt();
            }
            if (this.A0C) {
                this.A03.release();
            }
        }
        this.A03 = surface;
        this.A0C = z;
    }

    public final void A0H(int i, long j) {
        this.A0G.AC5();
        this.A0E.A0H(i, j);
    }

    public final int A0I() {
        return this.A01;
    }

    public final or A0J() {
        return this.A07;
    }

    public final or A0K() {
        return this.A08;
    }

    public final void A0L() {
        this.A0E.A0M();
        A0D();
        if (this.A03 != null) {
            if (this.A0C) {
                this.A03.release();
            }
            this.A03 = null;
        }
        if (this.A0B != null) {
            this.A0B.AHi(this.A0G);
            this.A0B = null;
        }
    }

    public final void A0M(float f) {
        float fA00 = AbstractC01014a.A00(f, 0.0f, 1.0f);
        if (this.A00 == fA00) {
            return;
        }
        this.A00 = fA00;
        for (nM nMVar : this.A0M) {
            if (nMVar.A9F() == 1) {
                this.A0E.A0L(nMVar).A07(2).A08(Float.valueOf(fA00)).A06();
            }
        }
    }

    public final void A0N(Surface surface) {
        A0D();
        A0F(surface, false);
    }

    public final void A0O(InterfaceC00672s interfaceC00672s) {
        this.A0E.A0O(interfaceC00672s);
        this.A0I.add(interfaceC00672s);
    }

    public final void A0P(nH nHVar) {
        this.A0L.add(nHVar);
    }

    public final void A0Q(CL cl) {
        A0R(cl, true, true);
    }

    public final void A0R(CL cl, boolean z, boolean z2) {
        if (this.A0B != null) {
            this.A0B.AHi(this.A0G);
        }
        this.A0B = cl;
        cl.A3r(this.A0D, this.A0G);
        this.A0E.A0P(cl, z, z2);
    }

    public final void A0S(boolean z) {
        this.A0E.A0Q(z);
    }

    public final boolean A0T() {
        return this.A0E.A0R();
    }

    @Override // com.facebook.video.heroplayer.exocustom.InterfaceC00742z
    public final long A6z() {
        return this.A0E.A6z();
    }

    @Override // com.facebook.video.heroplayer.exocustom.InterfaceC00742z
    public final long A7L() {
        return this.A0E.A7L();
    }

    @Override // com.facebook.video.heroplayer.exocustom.InterfaceC00742z
    public final int A7Q() {
        return this.A0E.A7Q();
    }

    @Override // com.facebook.video.heroplayer.exocustom.InterfaceC00742z
    public final int A7R() {
        return this.A0E.A7R();
    }

    @Override // com.facebook.video.heroplayer.exocustom.InterfaceC00742z
    public final int A7T() {
        return this.A0E.A7T();
    }

    @Override // com.facebook.video.heroplayer.exocustom.InterfaceC00742z
    public final int A7U() {
        return this.A0E.A7U();
    }

    @Override // com.facebook.video.heroplayer.exocustom.InterfaceC00742z
    public final long A7W() {
        return this.A0E.A7W();
    }

    @Override // com.facebook.video.heroplayer.exocustom.InterfaceC00742z
    public final Timeline A7Y() {
        return this.A0E.A7Y();
    }

    @Override // com.facebook.video.heroplayer.exocustom.InterfaceC00742z
    public final int A7Z() {
        return this.A0E.A7Z();
    }

    @Override // com.facebook.video.heroplayer.exocustom.InterfaceC00742z
    public final long A7k() {
        return this.A0E.A7k();
    }

    @Override // com.facebook.video.heroplayer.exocustom.InterfaceC00742z
    public final long A9B() {
        return this.A0E.A9B();
    }

    @Override // com.facebook.video.heroplayer.exocustom.InterfaceC00742z
    public final boolean AAU() {
        return this.A0E.AAU();
    }

    @Override // com.facebook.video.heroplayer.exocustom.InterfaceC00742z
    public final void AJV(boolean z) {
        this.A0E.AJV(z);
        if (this.A0B != null) {
            this.A0B.AHi(this.A0G);
            this.A0B = null;
            if (z) {
                this.A0B = null;
            }
        }
    }
}
