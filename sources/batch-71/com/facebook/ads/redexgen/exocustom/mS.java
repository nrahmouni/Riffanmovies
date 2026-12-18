package com.facebook.ads.redexgen.exocustom;

import android.os.Handler;
import android.os.Looper;
import com.facebook.ads.androidx.media3.common.Timeline;
import com.facebook.ads.redexgen.X.3M;
import com.facebook.ads.redexgen.X.5H;
import com.facebook.ads.redexgen.X.7m;
import com.facebook.ads.redexgen.X.9P;
import com.facebook.ads.redexgen.X.CK;
import com.facebook.ads.redexgen.X.CL;
import com.facebook.ads.redexgen.X.CW;
import com.facebook.ads.redexgen.X.CX;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/embedded-9.dex */
public abstract class mS implements CL {
    public static String[] A07 = {"KBisateWM8YQ4arKDgRYpdTDxezzMkCv", "VJ2uSooodcJBZOLyoDYKaqw5tYDrMz4W", "bemaZsDF2tY6J54Bg3tOUH55klLpC", "LnVxhCvG0lD6F7ZPu", "7ofy39p1yDzqV7NnIWFVVnn8VzEJdml2", "3pklWVRHTZe0TjeZrFE3TnxhkITdP", "TfKHOeXRiNIOMg3PDS", "WMeybOD3P6lu5fyh7Idh"};
    public Looper A00;
    public Timeline A01;
    public 7m A02;
    public final ArrayList<CK> A05 = new ArrayList<>(1);
    public final HashSet<CK> A06 = new HashSet<>(1);
    public final CW A04 = new CW();
    public final 9P A03 = new 9P();

    public abstract void A09();

    public abstract void A0A(5H r1);

    public final 7m A00() {
        return (7m) 3M.A02(this.A02);
    }

    public final 9P A01(mL mLVar) {
        return this.A03.A00(0, mLVar);
    }

    public final CW A02(mL mLVar) {
        return this.A04.A02(0, mLVar, 0L);
    }

    public void A03() {
    }

    public void A04() {
    }

    public final void A05(Timeline timeline) {
        this.A01 = timeline;
        Iterator<CK> it = this.A05.iterator();
        while (it.hasNext()) {
            it.next().AFI(this, timeline);
        }
    }

    public final void A06(CK ck) {
        boolean z = !this.A06.isEmpty();
        this.A06.remove(ck);
        if (z) {
            boolean wasEnabled = this.A06.isEmpty();
            if (wasEnabled) {
                A03();
            }
        }
    }

    public final void A07(CK ck) {
        3M.A01(this.A00);
        boolean zIsEmpty = this.A06.isEmpty();
        this.A06.add(ck);
        if (zIsEmpty) {
            A04();
        }
    }

    /* JADX WARN: Code duplicated, block: B:6:0x000c */
    public final void A08(CK ck, 5H r5, 7m r6) {
        boolean z;
        Looper looperMyLooper = Looper.myLooper();
        Looper looper = this.A00;
        if (looper != null) {
            Looper looper2 = this.A00;
            if (looper2 == looperMyLooper) {
                z = true;
            } else {
                z = false;
            }
        } else {
            z = true;
        }
        3M.A07(z);
        this.A02 = r6;
        Timeline timeline = this.A01;
        this.A05.add(ck);
        Looper looper3 = this.A00;
        if (looper3 == null) {
            this.A00 = looperMyLooper;
            this.A06.add(ck);
            A0A(r5);
        } else {
            if (timeline == null) {
                return;
            }
            A07(ck);
            ck.AFI(this, timeline);
        }
    }

    public final void A3r(Handler handler, CX cx) {
        3M.A01(handler);
        3M.A01(cx);
        this.A04.A04(handler, cx);
    }

    public final void AGN(CK ck, 5H r3) {
        A08(ck, r3, 7m.A03);
    }

    public final void AH1(CK ck) {
        this.A05.remove(ck);
        if (this.A05.isEmpty()) {
            this.A00 = null;
            this.A01 = null;
            this.A02 = null;
            this.A06.clear();
            String[] strArr = A07;
            if (strArr[2].length() != strArr[5].length()) {
                throw new RuntimeException();
            }
            String[] strArr2 = A07;
            strArr2[3] = "pnZ7WVnnf2PAl7J7h";
            strArr2[6] = "ddcJoNElLz9Uvwup8w";
            A09();
            return;
        }
        A06(ck);
    }

    public final void AHi(CX cx) {
        this.A04.A0D(cx);
    }
}
