package com.instagram.common.viewpoint.core;

import android.os.Bundle;
import com.facebook.ads.redexgen.X.1R;
import com.facebook.ads.redexgen.X.1S;
import com.facebook.ads.redexgen.X.2F;
import com.facebook.ads.redexgen.X.2I;
import com.facebook.ads.redexgen.X.2Q;
import com.facebook.ads.redexgen.X.3M;
import com.facebook.ads.redexgen.X.4a;
import com.facebook.ads.redexgen.X.9r;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.oi, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/embedded-9.dex */
public final class C0008oi implements 1S {
    public final C0011om A00;

    @Deprecated
    public final 9r A01;
    public final ok A02;
    public final 2Q A03;

    @Deprecated
    public final C0009oj A04;
    public final C0006og A05;
    public final String A06;
    public static String[] A07 = {"wAM8vtdO0lmHfSdh0aX8JSKdnwpCp9D2", "", "J6SB4ddL0FfEeVIHYuGnUGetWM2QRdUO", "0HTq7SjPEUFdYYph8tikUta3pLjb69Rn", "wGA6vSFg01QHk42FD2L8p637KRkqAXcn", "9eG6h6QaFREs2gWO0", "Z5vutuZNVsi2rK7c87KXUNl8wBJYnGEL", "V2BGt2aUfGoyLxnwwGFsOMeTNor3H3xe"};
    public static final C0008oi A09 = new 2I().A05();
    public static final 1R<C0008oi> A08 = new 1R() { // from class: com.facebook.ads.redexgen.X.oo
        public final 1S A6X(Bundle bundle) {
            return C0008oi.A00(bundle);
        }
    };

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException: length=8; index=8
    	at zp5sd9.w888ba.znv64g(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:7)
    	at zp5sd9.w888ba.b4mqaw(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:289)
    	at sw83fg.mye8t4.aq9rv5(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:52)
    	at gk2uvk.tnu2vw.fesvk4(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:9)
    	at jadx.core.dex.visitors.debuginfo.DebugInfoAttachVisitor.aq9rv5(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:1)
     */
    public static C0008oi A00(Bundle bundle) {
        String str = (String) 3M.A01(bundle.getString(A02(0), ""));
        Bundle bundle2 = bundle.getBundle(A02(1));
        ok okVar = bundle2 == null ? ok.A07 : (ok) ok.A06.A6X(bundle2);
        Bundle bundle3 = bundle.getBundle(A02(2));
        C0006og c0006og = bundle3 == null ? C0006og.A0Z : (C0006og) C0006og.A0Y.A6X(bundle3);
        Bundle bundle4 = bundle.getBundle(A02(3));
        return new C0008oi(str, bundle4 == null ? 9r.A00 : (9r) C0011om.A05.A6X(bundle4), null, okVar, c0006og);
    }

    public C0008oi(String str, 9r r2, C0009oj c0009oj, ok okVar, C0006og c0006og) {
        this.A06 = str;
        this.A03 = c0009oj;
        this.A04 = c0009oj;
        this.A02 = okVar;
        this.A05 = c0006og;
        this.A00 = r2;
        this.A01 = r2;
    }

    public /* synthetic */ C0008oi(String str, 9r r2, C0009oj c0009oj, ok okVar, C0006og c0006og, 2F r6) {
        this(str, r2, c0009oj, okVar, c0006og);
    }

    public static String A02(int i) {
        return Integer.toString(i, 36);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0008oi)) {
            return false;
        }
        C0008oi c0008oi = (C0008oi) obj;
        if (4a.A1E(this.A06, c0008oi.A06)) {
            C0011om c0011om = this.A00;
            C0011om c0011om2 = c0008oi.A00;
            String[] strArr = A07;
            if (strArr[7].charAt(22) != strArr[2].charAt(22)) {
                throw new RuntimeException();
            }
            String[] strArr2 = A07;
            strArr2[7] = "WE1TlvFnuMEFfhCqOSZQGPel0cAOxnij";
            strArr2[2] = "QIjSvgjDyRqWUwkha5pDZVewjWBdao8T";
            if (c0011om.equals(c0011om2) && 4a.A1E(this.A03, c0008oi.A03) && 4a.A1E(this.A02, c0008oi.A02) && 4a.A1E(this.A05, c0008oi.A05)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int result = this.A06.hashCode();
        int i = result * 31;
        int result2 = this.A03 != null ? this.A03.hashCode() : 0;
        int iHashCode = (((i + result2) * 31) + this.A02.hashCode()) * 31;
        C0011om c0011om = this.A00;
        String[] strArr = A07;
        String str = strArr[4];
        String str2 = strArr[3];
        int iCharAt = str.charAt(31);
        int result3 = str2.charAt(31);
        if (iCharAt != result3) {
            throw new RuntimeException();
        }
        String[] strArr2 = A07;
        strArr2[7] = "oKnJE1KY80M0C2djBAWfSHeSjkObNKTB";
        strArr2[2] = "bdrBBUaZbF1SVnsIGw0ZL6eMFfyDgZAn";
        int result4 = c0011om.hashCode();
        return ((iHashCode + result4) * 31) + this.A05.hashCode();
    }
}
