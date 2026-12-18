package com.facebook.ads.redexgen.exocustom;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import com.facebook.ads.redexgen.X.0O;
import com.facebook.ads.redexgen.X.0Q;
import com.facebook.ads.redexgen.X.0z;
import com.facebook.ads.redexgen.X.13;
import com.facebook.ads.redexgen.X.38;
import com.facebook.ads.redexgen.X.7H;
import com.facebook.ads.redexgen.X.7p;
import com.facebook.ads.redexgen.X.8D;
import com.facebook.ads.redexgen.X.9U;
import com.facebook.ads.redexgen.X.Ar;
import com.facebook.ads.redexgen.X.B3;
import com.facebook.ads.redexgen.X.Dn;
import com.facebook.ads.redexgen.X.Dq;
import com.facebook.ads.redexgen.X.Fo;
import java.lang.reflect.Constructor;
import java.util.ArrayList;
import java.util.Arrays;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/embedded-9.dex */
public final class nS implements 7H {
    public static byte[] A05;
    public Dn A00;
    public final int A01;
    public final long A02;
    public final Context A03;
    public final 9U A04;

    static {
        A01();
    }

    public static String A00(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A05, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] - i3) - 82);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A01() {
        A05 = new byte[]{-77, -44, -43, -48, -28, -37, -29, -63, -44, -35, -45, -44, -31, -44, -31, -30, -75, -48, -46, -29, -34, -31, -24, -95, -50, -50, -53, -50, 124, -59, -54, -49, -48, -67, -54, -48, -59, -67, -48, -59, -54, -61, 124, -94, -94, -55, -52, -63, -61, 124, -63, -44, -48, -63, -54, -49, -59, -53, -54, -70, -25, -25, -28, -25, -107, -34, -29, -24, -23, -42, -29, -23, -34, -42, -23, -34, -29, -36, -107, -69, -63, -74, -72, -107, -38, -19, -23, -38, -29, -24, -34, -28, -29, -12, 33, 33, 30, 33, -49, 24, 29, 34, 35, 16, 29, 35, 24, 16, 35, 24, 29, 22, -49, -2, 31, 36, 34, -49, 20, 39, 35, 20, 29, 34, 24, 30, 29, 6, 51, 51, 48, 51, -31, 42, 47, 52, 53, 34, 47, 53, 42, 34, 53, 42, 47, 40, -31, 23, 17, -6, -31, 38, 57, 53, 38, 47, 52, 42, 48, 47, 16, 51, 37, 40, 41, 40, -28, 10, 42, 49, 52, 41, 43, 5, 57, 40, 45, 51, 22, 41, 50, 40, 41, 54, 41, 54, -14, 14, 49, 35, 38, 39, 38, -30, 14, 43, 36, 40, 46, 35, 37, 3, 55, 38, 43, 49, 20, 39, 48, 38, 39, 52, 39, 52, -16, 6, 41, 27, 30, 31, 30, -38, 6, 35, 28, 41, 42, 47, 45, -5, 47, 30, 35, 41, 12, 31, 40, 30, 31, 44, 31, 44, -24, 4, 39, 25, 28, 29, 28, -40, 4, 33, 26, 46, 40, 48, 14, 33, 28, 29, 39, 10, 29, 38, 28, 29, 42, 29, 42, -26, -7, 5, 3, -60, -4, -9, -7, -5, -8, 5, 5, 1, -60, -9, -6, 9, -60, -9, 4, -6, 8, 5, -1, -6, 14, -60, 3, -5, -6, -1, -9, -55, -60, -5, 14, 5, 6, 2, -9, 15, -5, 8, -60, -5, 14, 10, -60, -4, -4, 3, 6, -5, -3, -60, -36, -4, 3, 6, -5, -3, -41, 11, -6, -1, 5, -24, -5, 4, -6, -5, 8, -5, 8, 27, 39, 37, -26, 30, 25, 27, 29, 26, 39, 39, 35, -26, 25, 28, 43, -26, 25, 38, 28, 42, 39, 33, 28, 48, -26, 37, 29, 28, 33, 25, -21, -26, 29, 48, 39, 40, 36, 25, 49, 29, 42, -26, 29, 48, 44, -26, 30, 36, 25, 27, -26, 4, 33, 26, 30, 36, 25, 27, -7, 45, 28, 33, 39, 10, 29, 38, 28, 29, 42, 29, 42, -56, -44, -46, -109, -53, -58, -56, -54, -57, -44, -44, -48, -109, -58, -55, -40, -109, -58, -45, -55, -41, -44, -50, -55, -35, -109, -46, -54, -55, -50, -58, -104, -109, -54, -35, -44, -43, -47, -58, -34, -54, -41, -109, -54, -35, -39, -109, -44, -43, -38, -40, -109, -79, -50, -57, -44, -43, -38, -40, -90, -38, -55, -50, -44, -73, -54, -45, -55, -54, -41, -54, -41, 35, 47, 45, -18, 38, 33, 35, 37, 34, 47, 47, 43, -18, 33, 36, 51, -18, 33, 46, 36, 50, 47, 41, 36, 56, -18, 45, 37, 36, 41, 33, -13, -18, 37, 56, 47, 48, 44, 33, 57, 37, 50, -18, 37, 56, 52, -18, 54, 48, -7, -18, 12, 41, 34, 54, 48, 56, 22, 41, 36, 37, 47, 18, 37, 46, 36, 37, 50, 37, 50};
    }

    public nS(Context context) {
        this(context, 0);
    }

    public nS(Context context, int i) {
        this(context, null, i, 5000L);
    }

    @Deprecated
    public nS(Context context, 9U r3, int i, long j) {
        this.A00 = new nT(this);
        this.A03 = context;
        this.A01 = i;
        this.A02 = j;
        this.A04 = r3;
    }

    private final void A02(Context context, 9U r34, long j, Handler handler, Fo fo, int extensionRendererIndex, ArrayList<nM> arrayList) throws Exception {
        Exception e;
        arrayList.add(new 0O(context, C0260hv.A0S, new MediaCodecRendererMetaParameters(null, false), Ar.A00, j, r34, false, false, handler, fo, 50, 5, 0, 0, 0));
        if (extensionRendererIndex == 0) {
            return;
        }
        int size = arrayList.size();
        if (extensionRendererIndex == 2) {
            size--;
        }
        try {
            try {
                Class<?> cls = Class.forName(A00(487, 70, 110));
                Class<?> clazz = Boolean.TYPE;
                Class<?> clazz2 = Long.TYPE;
                Class<?> clazz3 = Integer.TYPE;
                try {
                    arrayList.add(size, (nM) cls.getConstructor(clazz, clazz2, Handler.class, Fo.class, clazz3, clazz3).newInstance(true, Long.valueOf(j), handler, fo, 50, 5));
                    Log.i(A00(0, 23, 29), A00(243, 27, 102));
                } catch (Exception e2) {
                    e = e2;
                    throw new RuntimeException(A00(127, 33, 111), e);
                }
            } catch (Exception e3) {
                e = e3;
            }
        } catch (ClassNotFoundException unused) {
        }
    }

    private final void A03(Context context, 9U r25, 38[] r26, Handler handler, 8D r28, int extensionRendererIndex, ArrayList<nM> arrayList) throws Exception {
        Exception e;
        int extensionRendererIndex2;
        Exception e2;
        int extensionRendererIndex3;
        Exception e3;
        String strA00 = A00(0, 23, 29);
        arrayList.add(new 0Q(context, C0260hv.A0S, new MediaCodecRendererMetaParameters(null, false), Ar.A00, r25, false, false, false, handler, r28, 7p.A02(context), r26));
        if (extensionRendererIndex == 0) {
            return;
        }
        int size = arrayList.size();
        if (extensionRendererIndex == 2) {
            size--;
        }
        try {
            extensionRendererIndex2 = size + 1;
            try {
                arrayList.add(size, (nM) Class.forName(A00(415, 72, 19)).getConstructor(Handler.class, 8D.class, 38[].class).newInstance(handler, r28, r26));
                Log.i(strA00, A00(215, 28, 104));
            } catch (ClassNotFoundException unused) {
                size = extensionRendererIndex2;
                extensionRendererIndex2 = size;
            } catch (Exception e4) {
                e = e4;
                throw new RuntimeException(A00(93, 34, 93), e);
            }
        } catch (ClassNotFoundException unused2) {
        } catch (Exception e5) {
            e = e5;
        }
        try {
            Constructor<?> constructor = Class.forName(A00(343, 72, 102)).getConstructor(Handler.class, 8D.class, 38[].class);
            extensionRendererIndex3 = extensionRendererIndex2 + 1;
            try {
                arrayList.add(extensionRendererIndex2, (nM) constructor.newInstance(handler, r28, r26));
                Log.i(strA00, A00(187, 28, 112));
            } catch (ClassNotFoundException unused3) {
                extensionRendererIndex2 = extensionRendererIndex3;
                extensionRendererIndex3 = extensionRendererIndex2;
            } catch (Exception e6) {
                e2 = e6;
                throw new RuntimeException(A00(59, 34, 35), e2);
            }
        } catch (ClassNotFoundException unused4) {
        } catch (Exception e7) {
            e2 = e7;
        }
        try {
            try {
                Constructor<?> constructor2 = Class.forName(A00(270, 73, 68)).getConstructor(Handler.class, 8D.class, 38[].class);
                try {
                    arrayList.add(extensionRendererIndex3, (nM) constructor2.newInstance(handler, r28, r26));
                    Log.i(strA00, A00(160, 27, 114));
                } catch (Exception e8) {
                    e3 = e8;
                    throw new RuntimeException(A00(23, 36, 10), e3);
                }
            } catch (Exception e9) {
                e3 = e9;
            }
        } catch (ClassNotFoundException unused5) {
        }
    }

    private final void A04(Context context, B3 b3, Looper looper, int i, ArrayList<nM> arrayList) {
        arrayList.add(new 13(b3, looper));
    }

    private final void A05(Context context, Dq dq, Looper looper, int i, ArrayList<nM> arrayList) {
        arrayList.add(new 0z(dq, looper, this.A00));
    }

    private final 38[] A06() {
        return new 38[0];
    }

    public final nM[] A5Q(Handler handler, Fo fo, 8D r23, Dq dq, B3 b3, 9U r26) throws Exception {
        9U r5 = r26;
        if (r5 == null) {
            r5 = this.A04;
        }
        ArrayList<nM> arrayList = new ArrayList<>();
        A02(this.A03, r5, this.A02, handler, fo, this.A01, arrayList);
        A03(this.A03, r5, A06(), handler, r23, this.A01, arrayList);
        A05(this.A03, dq, handler.getLooper(), this.A01, arrayList);
        A04(this.A03, b3, handler.getLooper(), this.A01, arrayList);
        return (nM[]) arrayList.toArray(new nM[arrayList.size()]);
    }
}
