package com.facebook.ads.redexgen.exocustom;

import android.content.Context;
import android.content.SharedPreferences;
import com.facebook.ads.redexgen.X.Se;
import com.facebook.ads.redexgen.X.Sg;
import com.facebook.ads.redexgen.X.Sh;
import com.facebook.ads.redexgen.X.U7;
import com.facebook.ads.redexgen.X.Ve;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.bn, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/embedded-9.dex */
public final class C0106bn implements Sh {
    public static byte[] A04;
    public Context A00;
    public final Sg A02;
    public final AtomicBoolean A03 = new AtomicBoolean(false);
    public Se A01 = A00();

    static {
        A03();
    }

    public static String A01(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A04, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] ^ i3) ^ 81);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A03() {
        A04 = new byte[]{113, 101, 122, 106, 102, 112, 97, 97, 124, 123, 114, 102, 106, 126, 112, 108};
    }

    public C0106bn(Context context, Sg sg) {
        this.A00 = context;
        this.A02 = sg;
    }

    private Se A00() {
        return Se.A00(Ve.A00(this.A00).getString(A01(0, 16, 100), null));
    }

    private void A02() {
        this.A02.ABw(new C0127ci(this));
    }

    public final void A04(String[] strArr, Integer num, Integer num2) {
        Se se = new Se(strArr, num, num2);
        Se newSettings = this.A01;
        if (se.equals(newSettings)) {
            return;
        }
        this.A01 = se;
        this.A03.set(true);
        SharedPreferences.Editor editorEdit = Ve.A00(this.A00).edit();
        Se newSettings2 = this.A01;
        editorEdit.putString(A01(0, 16, 100), newSettings2.A07()).apply();
    }

    public final Se A7c() {
        A02();
        return this.A01;
    }

    public final boolean AAY() {
        A02();
        if (this.A01 == null) {
            return false;
        }
        Set setA0a = U7.A0a(this.A00);
        String identifier = this.A01.A07();
        Iterator it = setA0a.iterator();
        while (it.hasNext()) {
            if (identifier.contains((String) it.next())) {
                return true;
            }
        }
        return false;
    }

    public final boolean AJC() {
        A02();
        return this.A03.getAndSet(false);
    }
}
