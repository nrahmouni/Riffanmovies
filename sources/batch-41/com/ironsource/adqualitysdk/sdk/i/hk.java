package com.ironsource.adqualitysdk.sdk.i;

import android.view.MotionEvent;
import android.view.View;
import com.google.protobuf.ByteString;
import java.io.UnsupportedEncodingException;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class hk extends gy<View.OnTouchListener> implements View.OnTouchListener {

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private static int f132 = 0;

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private static int f133 = 1;

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private static char[] f134 = {'w', 254, 257, 257, 274, 268, 261, 250, 250, 270, 275, 268, 265, 265, 267, 251, 244, 260, 265, 272, 265, 266, 273, 272, 'I', 'l', 'k', 133, 128, '|', 127, 147, 152, 145, 142, 142, 144, 'n', 'l', 147, 134, 134, 151, 145, 138, '{', 128, 151, 149, 149, 'n', 'i'};

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private d f135;

    public interface d {
        /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
        boolean m73(hk hkVar, View view, MotionEvent motionEvent);
    }

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private static String m72(boolean z, int[] iArr, String str) throws UnsupportedEncodingException {
        String str2;
        Object bytes = str;
        if (str != null) {
            bytes = str.getBytes("ISO-8859-1");
        }
        byte[] bArr = (byte[]) bytes;
        synchronized (h.ﾒ) {
            int i = iArr[0];
            int i2 = iArr[1];
            int i3 = iArr[2];
            int i4 = iArr[3];
            char[] cArr = new char[i2];
            System.arraycopy(f134, i, cArr, 0, i2);
            if (bArr != null) {
                char[] cArr2 = new char[i2];
                h.ﾇ = 0;
                char c = 0;
                while (true) {
                    int i5 = h.ﾇ;
                    if (i5 >= i2) {
                        break;
                    }
                    if (bArr[i5] == 1) {
                        cArr2[i5] = (char) (((cArr[i5] << 1) + 1) - c);
                    } else {
                        cArr2[i5] = (char) ((cArr[i5] << 1) - c);
                    }
                    c = cArr2[i5];
                    h.ﾇ = i5 + 1;
                }
                cArr = cArr2;
            }
            if (i4 > 0) {
                char[] cArr3 = new char[i2];
                System.arraycopy(cArr, 0, cArr3, 0, i2);
                int i6 = i2 - i4;
                System.arraycopy(cArr3, 0, cArr, i6, i4);
                System.arraycopy(cArr3, i4, cArr, 0, i6);
            }
            if (z) {
                char[] cArr4 = new char[i2];
                h.ﾇ = 0;
                while (true) {
                    int i7 = h.ﾇ;
                    if (i7 >= i2) {
                        break;
                    }
                    cArr4[i7] = cArr[(i2 - i7) - 1];
                    h.ﾇ = i7 + 1;
                }
                cArr = cArr4;
            }
            if (i3 > 0) {
                h.ﾇ = 0;
                while (true) {
                    int i8 = h.ﾇ;
                    if (i8 >= i2) {
                        break;
                    }
                    cArr[i8] = (char) (cArr[i8] - iArr[2]);
                    h.ﾇ = i8 + 1;
                }
            }
            str2 = new String(cArr);
        }
        return str2;
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        int i = f132 + 29;
        f133 = i % ByteString.CONCATENATE_BY_COPY_SIZE;
        try {
            if ((i % 2 == 0 ? '\\' : ')') == '\\') {
                this.f135.m73(this, view, motionEvent);
                throw null;
            }
            this.f135.m73(this, view, motionEvent);
            if (!(mo50() == null)) {
                return mo50().onTouch(view, motionEvent);
            }
            int i2 = f133 + 13;
            f132 = i2 % ByteString.CONCATENATE_BY_COPY_SIZE;
            int i3 = i2 % 2;
            return false;
        } catch (Throwable th) {
            kb.ﾇ(m72(false, new int[]{0, 24, 160, 0}, "\u0001\u0001\u0000\u0001\u0000\u0000\u0001\u0000\u0001\u0000\u0001\u0001\u0001\u0001\u0001\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0001\u0001").intern(), m72(false, new int[]{24, 28, 37, 21}, "\u0001\u0000\u0001\u0001\u0000\u0000\u0001\u0000\u0001\u0001\u0001\u0001\u0001\u0000\u0001\u0001\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0001\u0000\u0001").intern(), th, false);
        }
    }

    public hk(View.OnTouchListener onTouchListener, d dVar) {
        super(onTouchListener);
        this.f135 = dVar;
    }
}
