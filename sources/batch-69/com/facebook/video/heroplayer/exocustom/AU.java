package com.facebook.video.heroplayer.exocustom;

import android.media.MediaCodec;
import android.os.SystemClock;
import android.util.Log;
import com.facebook.ads.redexgen.X.hn;
import com.facebook.ads.redexgen.X.ho;
import com.facebook.ads.redexgen.X.hq;
import com.facebook.ads.redexgen.X.hv;
import com.facebook.ads.redexgen.X.mf;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.ConcurrentLinkedQueue;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/embedded-9.dex */
public class AU {
    public static byte[] A03;
    public boolean A00 = false;
    public final ConcurrentLinkedQueue<AS> A01 = new ConcurrentLinkedQueue<>();
    public final /* synthetic */ AV A02;

    static {
        A05();
    }

    public static String A04(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A03, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] - i3) - 52);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A05() {
        A03 = new byte[]{-89, -38, -59, -57, -46, -42, -53, -47, -48, -126, -39, -54, -57, -48, -126, -42, -44, -37, -53, -48, -55, -126, -42, -47, -126, -53, -48, -43, -42, -61, -48, -42, -53, -61, -42, -57, -126, -121, -43, -100, -126, -121, -43, -72, -48, -49, -44, -52, -82, -38, -49, -48, -50, -69, -38, -38, -41, -70, -37, -33, -44, -40, -44, -27, -48, -49, -59, -46, -46, -49, -46, -115, -41, -56, -55, -52, -59, -115, -46, -59, -52, -59, -63, -45, -59, -115, -61, -49, -60, -59, -61, -115, -58, -46, -49, -51, -115, -45, -59, -44, -115, -58, -55, -50, -63, -52, -52, -39, -102, -128, -123, -45, -40, -27, -27, -30, -27, -96, -22, -37, -36, -33, -40, -96, -27, -40, -33, -40, -44, -26, -40, -96, -42, -30, -41, -40, -42, -96, -39, -27, -30, -32, -96, -26, -40, -25, -83, -109, -104, -26, -34, -15, -24, -23, -27, -38, -14, -34, -21, -85, -89, -38, -17, -86, -89, -20, -21, -36, -89, -67, -38, -17, -86, -35, -58, -34, -35, -30, -38, -68, -24, -35, -34, -36, -70, -35, -38, -23, -19, -34, -21};
    }

    public AU(AV av) {
        this.A02 = av;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public AO A02(boolean z, hv hvVar, hq hqVar, String str) throws Exception {
        Set<AO> set;
        if (this.A02.A0I(z, hvVar) && AV.A0G(str, hvVar)) {
            synchronized (this.A02.A04) {
                set = this.A02.A04.get(str);
            }
            if (set != null) {
                synchronized (set) {
                    if (!set.isEmpty()) {
                        this.A02.A00--;
                        Iterator<AO> it = set.iterator();
                        AO ret = it.next();
                        it.remove();
                        this.A02.A03().A0A(z, str, hqVar, ret.hashCode());
                        return ret;
                    }
                }
            }
        }
        try {
            ho hoVarA05 = this.A02.A03().A05(z, str, hqVar);
            AO aoA03 = A03(z, str);
            this.A02.A03().A06(hoVarA05, aoA03.hashCode());
            return aoA03;
        } catch (Exception e) {
            throw new hn(str, e);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public AO A03(boolean z, String str) throws Exception {
        String strA04 = A04(150, 41, 69);
        if (z && AV.A0E(str)) {
            try {
                return (AO) Class.forName(strA04).getConstructor(new Class[0]).newInstance(new Object[0]);
            } catch (Exception e) {
                Log.w(A04(43, 23, 55), String.format(A04(0, 43, 46), strA04, e.getMessage()));
            }
        }
        return new mf(MediaCodec.createByCodecName(str));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: A07, reason: merged with bridge method [inline-methods] */
    public void A0B(hq hqVar) {
        String strA04;
        String str;
        AV av;
        Set<AO> set;
        for (AS as : this.A01) {
            try {
                try {
                    if (!as.A05) {
                        A08(as.A01, hqVar, Boolean.valueOf(as.A04), as.A00);
                    } else {
                        try {
                            try {
                                this.A02.A05 = SystemClock.elapsedRealtime();
                                as.A00.reset();
                                av = this.A02;
                            } catch (Throwable th) {
                                this.A02.A05 = -1L;
                                throw th;
                            }
                        } catch (IllegalStateException unused) {
                            A09(as.A02, as.A00);
                            av = this.A02;
                        }
                        av.A05 = -1L;
                        if (as.A03) {
                            synchronized (this.A02.A04) {
                                set = this.A02.A04.get(as.A02);
                            }
                            if (set != null) {
                                synchronized (set) {
                                    set.add(as.A00);
                                    this.A02.A00++;
                                }
                            }
                        }
                    }
                    try {
                        synchronized (this.A01) {
                            try {
                                this.A01.remove(as);
                            } catch (Throwable th2) {
                                throw th2;
                            }
                        }
                    } catch (Exception e) {
                        strA04 = A04(43, 23, 55);
                        str = String.format(A04(66, 46, 44), e.getMessage());
                        Log.w(strA04, str);
                    }
                } catch (Exception e2) {
                    Log.w(A04(43, 23, 55), String.format(A04(112, 38, 63), e2.getMessage()));
                    try {
                        synchronized (this.A01) {
                            try {
                                this.A01.remove(as);
                            } catch (Throwable th3) {
                                throw th3;
                            }
                        }
                    } catch (Exception e3) {
                        strA04 = A04(43, 23, 55);
                        str = String.format(A04(66, 46, 44), e3.getMessage());
                        Log.w(strA04, str);
                    }
                }
            } catch (Throwable th4) {
                try {
                    synchronized (this.A01) {
                        this.A01.remove(as);
                        throw th4;
                    }
                } catch (Exception e4) {
                    Log.w(A04(43, 23, 55), String.format(A04(66, 46, 44), e4.getMessage()));
                }
            }
        }
    }

    private void A08(hv hvVar, hq hqVar, Boolean bool, AO ao) {
        try {
            if (!hvVar.A0Q || (!bool.booleanValue() && !hvVar.A0P)) {
                ao.stop();
            }
        } finally {
            this.A02.A03().A08(hqVar, ao.hashCode());
            ao.AGr();
            this.A02.A03().A07(hqVar, ao.hashCode());
        }
    }

    private void A09(String str, AO ao) {
        Set<AO> set;
        synchronized (this.A02.A04) {
            set = this.A02.A04.get(str);
        }
        if (set != null) {
            synchronized (set) {
                if (set.remove(ao)) {
                    this.A02.A00--;
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Bottom block not found for handler: all -> 0x00e0 */
    /* JADX WARN: Code duplicated, block: B:106:0x0120 */
    /* JADX WARN: Code duplicated, block: B:82:0x00f5 */
    /* JADX WARN: Code duplicated, block: B:89:0x0108 */
    /* JADX WARN: Code duplicated, block: B:91:0x0110 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void A0A(boolean r24, com.facebook.ads.redexgen.X.hv r25, final com.facebook.ads.redexgen.X.hq r26, java.lang.String r27, com.facebook.video.heroplayer.exocustom.AO r28) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 298
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.video.heroplayer.exocustom.AU.A0A(boolean, com.facebook.ads.redexgen.X.hv, com.facebook.ads.redexgen.X.hq, java.lang.String, com.facebook.ads.redexgen.X.AO):void");
    }
}
