package com.facebook.video.heroplayer.exocustom;

import android.os.SystemClock;
import com.facebook.ads.redexgen.X.hn;
import com.facebook.ads.redexgen.X.ho;
import com.facebook.ads.redexgen.X.hq;
import com.facebook.ads.redexgen.X.hr;
import com.facebook.ads.redexgen.X.hv;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArraySet;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/embedded-9.dex */
public final class AV {
    public static byte[] A06;
    public static String[] A07 = {"eoBlep8s1FBIN6Rt", "z5PVad8lFvymSbVcRUVN6mCVOAyUTpZZ", "CSzRbjHFCczJ9I", "vibjkM4Umklha9WpeyLj2yq757BqeZSZ", "UWrS", "", "nE8lp", "HlO2gnmnWOpwEq19Q9DE2Hcik4TJ8nc9"};
    public static final AV A08;

    @Nullable
    public hr A01;

    @Nullable
    public Boolean A02;
    public volatile Map<String, Set<AO>> A04 = new HashMap();
    public final AU A03 = new AU(this);
    public int A00 = 0;
    public volatile long A05 = -1L;

    public static String A05(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A06, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] - i3) - 74);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A08() {
        A06 = new byte[]{-63, -71, -56, -75, -126, -72, -75, -54, -123, -72, -126, -75, -54, -123, -126, -72, -71, -73, -61, -72, -71, -58};
    }

    /* JADX WARN: Code duplicated, block: B:46:0x0082 */
    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException: length=10; index=10
    	at zp5sd9.w888ba.b4mqaw(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:204)
    	at sw83fg.mye8t4.aq9rv5(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:52)
    	at gk2uvk.tnu2vw.fesvk4(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:9)
    	at jadx.core.dex.visitors.debuginfo.DebugInfoAttachVisitor.aq9rv5(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:1)
     */
    private void A0C(boolean z, hv hvVar, hq hqVar, String str, AO ao) {
        if (A0I(z, hvVar) && A0G(str, hvVar)) {
            boolean z2 = true;
            synchronized (this) {
                if (this.A00 < hvVar.A05) {
                    Set<AO> setA06 = this.A04.get(str);
                    if (setA06 == null) {
                        setA06 = A06();
                        this.A04.put(str, setA06);
                    }
                    if (setA06.contains(ao)) {
                        z2 = false;
                    } else if (((z && hvVar.A0M) || (!z && hvVar.A0L)) && setA06.size() < hvVar.A04) {
                        setA06.add(ao);
                        this.A00++;
                        z2 = false;
                    }
                }
                if (!z2) {
                    try {
                        try {
                            this.A05 = SystemClock.elapsedRealtime();
                            ao.reset();
                            A03().A09(hqVar, ao.hashCode());
                            this.A05 = -1L;
                            return;
                        } catch (IllegalStateException unused) {
                            A0B(str, ao);
                            this.A05 = -1L;
                            try {
                                if (hvVar.A0Q) {
                                    ao.stop();
                                } else {
                                    ao.stop();
                                }
                            } finally {
                                A03().A08(hqVar, ao.hashCode());
                                ao.AGr();
                                A03().A07(hqVar, ao.hashCode());
                            }
                        }
                    } catch (Throwable th) {
                        this.A05 = -1L;
                        throw th;
                    }
                }
            }
        }
        try {
            if (hvVar.A0Q || (!z && !hvVar.A0P)) {
                ao.stop();
            }
        } finally {
            A03().A08(hqVar, ao.hashCode());
            ao.AGr();
            A03().A07(hqVar, ao.hashCode());
        }
    }

    static {
        A08();
        A08 = new AV();
    }

    private AO A01(boolean z, hv hvVar, hq hqVar, String str) throws Exception {
        if (A0I(z, hvVar) && A0G(str, hvVar)) {
            synchronized (this) {
                Set<AO> set = this.A04.get(str);
                if (set != null && !set.isEmpty()) {
                    this.A00--;
                    Iterator<AO> it = set.iterator();
                    AO ret = it.next();
                    it.remove();
                    A03().A0A(z, str, hqVar, ret.hashCode());
                    return ret;
                }
            }
        }
        try {
            ho hoVarA05 = A03().A05(z, str, hqVar);
            AO aoA03 = this.A03.A03(z, str);
            A03().A06(hoVarA05, aoA03.hashCode());
            return aoA03;
        } catch (Exception e) {
            throw new hn(str, e);
        }
    }

    public static AV A02() {
        AV av = A08;
        String[] strArr = A07;
        if (strArr[6].length() == strArr[4].length()) {
            throw new RuntimeException();
        }
        String[] strArr2 = A07;
        strArr2[6] = "gdX1n";
        strArr2[4] = "uqN6";
        return av;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public hr A03() {
        if (this.A01 != null) {
            return this.A01;
        }
        return NoOpMediaCodecPoolTracker.A02;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Set<AO> A06() {
        if (this.A02 != null && this.A02.booleanValue()) {
            return new CopyOnWriteArraySet();
        }
        return new HashSet();
    }

    private void A09(hr hrVar) {
        if (this.A01 == null) {
            this.A01 = hrVar;
        }
    }

    private void A0A(hv hvVar) {
        if (this.A02 == null) {
            synchronized (this) {
                if (this.A02 == null) {
                    this.A02 = Boolean.valueOf(hvVar.A0R);
                    if (this.A02.booleanValue()) {
                        this.A04 = new ConcurrentHashMap();
                    }
                }
            }
        }
    }

    private void A0B(String str, AO ao) {
        Set<AO> set = this.A04.get(str);
        if (set != null && set.remove(ao)) {
            int i = this.A00;
            String[] strArr = A07;
            if (strArr[3].charAt(31) != strArr[1].charAt(31)) {
                throw new RuntimeException();
            }
            String[] strArr2 = A07;
            strArr2[3] = "FxBrmOrzGAHEl951IE67fieu752sH0JZ";
            strArr2[1] = "QwM4isUBZzXVsf3PyxWpFGvjBfZOcOMZ";
            this.A00 = i - 1;
        }
    }

    public static boolean A0E(String str) {
        return str.equals(A05(0, 22, 10));
    }

    public static boolean A0G(String str, hv hvVar) {
        if (A0E(str) && hvVar.A0A) {
            return false;
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean A0I(boolean z, hv hvVar) {
        if (hvVar.A0C && this.A05 != -1 && SystemClock.elapsedRealtime() - this.A05 > 5000) {
            return false;
        }
        return A0J(z, hvVar);
    }

    public static boolean A0J(boolean z, hv hvVar) {
        return (z && hvVar.A0M) || (!z && hvVar.A0L);
    }

    public final AO A0K(boolean z, hv hvVar, hr hrVar, hq hqVar, String str) throws Exception {
        A09(hrVar);
        A0A(hvVar);
        if (hvVar.A0J) {
            AO aoA02 = this.A03.A02(z, hvVar, hqVar, str);
            String[] strArr = A07;
            if (strArr[5].length() == strArr[0].length()) {
                throw new RuntimeException();
            }
            String[] strArr2 = A07;
            strArr2[3] = "ttyEUrXfsAwEm9Eniby4AXTGkmRMb34Z";
            strArr2[1] = "BAFCEyHtTeugEvQpUcdazZ0OUcRhptwZ";
            return aoA02;
        }
        return A01(z, hvVar, hqVar, str);
    }

    public final void A0L(boolean z, hv hvVar, hr hrVar, hq hqVar, String str, AO ao) throws Throwable {
        A09(hrVar);
        if (hvVar.A0J) {
            this.A03.A0A(z, hvVar, hqVar, str, ao);
        } else {
            A0C(z, hvVar, hqVar, str, ao);
        }
    }
}
