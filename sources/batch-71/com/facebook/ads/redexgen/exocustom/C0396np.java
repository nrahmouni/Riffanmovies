package com.facebook.ads.redexgen.exocustom;

import android.os.Handler;
import android.os.Looper;
import com.facebook.ads.redexgen.X.3u;
import com.facebook.ads.redexgen.X.3v;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.np, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/embedded-9.dex */
public final class C0396np implements 3v {
    public static final List<C0397nq> A01 = new ArrayList(50);
    public final Handler A00;

    public C0396np(Handler handler) {
        this.A00 = handler;
    }

    public static C0397nq A00() {
        C0397nq c0397nq;
        synchronized (A01) {
            c0397nq = A01.isEmpty() ? new C0397nq(null) : A01.remove(A01.size() - 1);
        }
        return c0397nq;
    }

    public static void A01(C0397nq c0397nq) {
        synchronized (A01) {
            if (A01.size() < 50) {
                A01.add(c0397nq);
            }
        }
    }

    public final boolean A03(Runnable runnable) {
        return this.A00.post(runnable);
    }

    public final Looper A8J() {
        return this.A00.getLooper();
    }

    public final boolean A9f(int i) {
        return this.A00.hasMessages(i);
    }

    public final C0397nq AC7(int i) {
        return A00().A01(this.A00.obtainMessage(i), this);
    }

    public final C0397nq AC8(int i, int i2, int i3) {
        return A00().A01(this.A00.obtainMessage(i, i2, i3), this);
    }

    public final C0397nq AC9(int i, int i2, int i3, Object obj) {
        return A00().A01(this.A00.obtainMessage(i, i2, i3, obj), this);
    }

    public final C0397nq ACA(int i, Object obj) {
        return A00().A01(this.A00.obtainMessage(i, obj), this);
    }

    public final void AHj(int i) {
        this.A00.removeMessages(i);
    }

    public final boolean AIQ(int i) {
        return this.A00.sendEmptyMessage(i);
    }

    public final boolean AIR(int i, long j) {
        return this.A00.sendEmptyMessageAtTime(i, j);
    }

    public final boolean AIT(3u r2) {
        return ((C0397nq) r2).A03(this.A00);
    }
}
