package com.ironsource.adqualitysdk.sdk.i;

import android.media.AudioTrack;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.text.AndroidCharacter;
import android.text.TextUtils;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import java.io.UnsupportedEncodingException;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final class s {

    /* JADX INFO: renamed from: ﱡ, reason: contains not printable characters */
    private static int f71 = 1;

    /* JADX INFO: renamed from: ﺙ, reason: contains not printable characters */
    private static boolean f72;

    /* JADX INFO: renamed from: ﻏ, reason: contains not printable characters */
    private static int f73;

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private static boolean f74;

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private static final Handler f75;

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private static final Handler f76;

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private static char[] f77;

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private static int f78;

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    public static void m49(it itVar, long j) {
        int i = f71 + 119;
        f73 = i % 128;
        try {
            if ((i % 2 != 0 ? 'b' : '\n') != '\n') {
                m52().postDelayed(itVar, j);
                int i2 = 6 / 0;
            } else {
                m52().postDelayed(itVar, j);
            }
        } catch (Error unused) {
            n.m28(m56(null, 127 - (ViewConfiguration.getLongPressTimeout() >> 16), null, "\u008c\u008b\u008a\u0089\u0088\u0087\u0086\u0085\u0084\u0083\u0082\u0081").intern(), m56(null, 127 - (ViewConfiguration.getTouchSlop() >> 8), null, "\u0082\u0085\u008e\u0096\u0095\u0088\u008f\u0093\u0087\u0085\u0094\u008f\u0093\u0090\u008f\u0082\u008e\u0089\u0085\u0086\u008e\u0082\u008f\u0088\u0092\u0090\u0091\u008f\u0090\u0088\u008f\u0082\u008e\u0086\u0087\u0085\u008d").intern(), false);
        }
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    public static void m50() {
        f74 = true;
        f72 = true;
        f78 = 299;
        f77 = new char[]{364, 399, 380, 416, 396, 407, 404, 415, 420, 382, 367, 374, 369, 400, 331, 410, 411, 414, 409, 408, 403, 413, 402, 397, 398, 406, 383, 365, 370, 343, 345};
    }

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    public static Handler m52() {
        Handler handler;
        int i = f71;
        int i2 = i + 61;
        f73 = i2 % 128;
        if (!(i2 % 2 != 0)) {
            handler = f76;
        } else {
            handler = f76;
            int i3 = 71 / 0;
        }
        int i4 = i + 35;
        f73 = i4 % 128;
        int i5 = i4 % 2;
        return handler;
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public static void m55(it itVar) {
        int i = f71 + 99;
        f73 = i % 128;
        int i2 = i % 2;
        try {
            m52().post(itVar);
            int i3 = f73 + 17;
            f71 = i3 % 128;
            if ((i3 % 2 == 0 ? 'P' : '\b') != 'P') {
                return;
            }
            int i4 = 56 / 0;
        } catch (Error unused) {
            n.m28(m56(null, TextUtils.getOffsetAfter("", 0) + 127, null, "\u008c\u008b\u008a\u0089\u0088\u0087\u0086\u0085\u0084\u0083\u0082\u0081").intern(), m56(null, (AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1)) + 127, null, "\u0082\u0085\u008e\u0096\u0095\u0088\u008f\u0093\u0087\u0085\u0094\u008f\u0093\u0090\u008f\u0088\u0092\u0090\u0091\u008f\u0090\u0088\u008f\u0082\u008e\u0086\u0087\u0085\u008d").intern(), false);
        }
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public static void m57(it itVar) {
        int i = f73 + 77;
        f71 = i % 128;
        try {
            if (!(i % 2 == 0)) {
                m47().post(itVar);
            } else {
                m47().post(itVar);
                int i2 = 93 / 0;
            }
        } catch (Error unused) {
            n.m28(m56(null, ExpandableListView.getPackedPositionGroup(0L) + 127, null, "\u008c\u008b\u008a\u0089\u0088\u0087\u0086\u0085\u0084\u0083\u0082\u0081").intern(), m56(null, 126 - TextUtils.lastIndexOf("", '0', 0), null, "\u0096\u008e\u0086\u0082\u0093\u0085\u0095\u008f\u0082\u0093\u0084\u0090\u0096\u0097\u009a\u0099\u0085\u0098\u008f\u0097\u0093\u0087\u0088\u0088\u008e\u0097\u008f\u0090\u0088\u008f\u0082\u008e\u0086\u0087\u0085\u008d").intern(), false);
        }
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    public static void m51(it itVar, long j) {
        int i = f73 + 9;
        f71 = i % 128;
        try {
            if (!(i % 2 != 0)) {
                m47().postDelayed(itVar, j);
                throw null;
            }
            m47().postDelayed(itVar, j);
            int i2 = f73 + 1;
            f71 = i2 % 128;
            int i3 = i2 % 2;
        } catch (Error unused) {
            n.m28(m56(null, (ViewConfiguration.getScrollBarFadeDuration() >> 16) + 127, null, "\u008c\u008b\u008a\u0089\u0088\u0087\u0086\u0085\u0084\u0083\u0082\u0081").intern(), m56(null, (ViewConfiguration.getScrollBarSize() >> 8) + 127, null, "\u0096\u008e\u0086\u0082\u0093\u0085\u0095\u008f\u0082\u0093\u0084\u0090\u0096\u0097\u009a\u0099\u0085\u0098\u008f\u0097\u0093\u0087\u0088\u0088\u008e\u0097\u008f\u0090\u0088\u008f\u0082\u008e\u0086\u0087\u0085\u008d").intern(), false);
        }
    }

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    public static void m53(it itVar) {
        int i = f71 + 19;
        f73 = i % 128;
        if (i % 2 != 0) {
            m58();
            throw null;
        }
        if (m58()) {
            itVar.run();
            return;
        }
        m55(itVar);
        int i2 = f73 + 45;
        f71 = i2 % 128;
        if (i2 % 2 == 0) {
            throw null;
        }
    }

    static {
        boolean z;
        m50();
        f76 = new Handler(Looper.getMainLooper());
        f75 = m54();
        int i = f71 + 43;
        f73 = i % 128;
        if (i % 2 != 0) {
            z = true;
        } else {
            z = false;
        }
        if (!z) {
        } else {
            throw null;
        }
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private static Handler m54() {
        try {
            HandlerThread handlerThread = new HandlerThread(m56(null, 127 - ExpandableListView.getPackedPositionGroup(0L), null, "\u0082\u0085\u008e\u0096\u0095\u009b\u009d\u009c\u009c\u009b").intern());
            for (int i = 0; i < 3; i++) {
                try {
                    handlerThread.start();
                    Handler handler = new Handler(handlerThread.getLooper());
                    int i2 = f71 + 11;
                    f73 = i2 % 128;
                    if (!(i2 % 2 != 0)) {
                        return handler;
                    }
                    int i3 = 2 / 0;
                    return handler;
                } catch (Error unused) {
                    n.m28(m56(null, (ViewConfiguration.getTouchSlop() >> 8) + 127, null, "\u008c\u008b\u008a\u0089\u0088\u0087\u0086\u0085\u0084\u0083\u0082\u0081").intern(), m56(null, TextUtils.lastIndexOf("", '0', 0, 0) + 128, null, "\u009f\u009f\u009f\u0097\u0093\u0087\u0089\u0096\u0088\u008e\u0096\u008f\u009e\u0096\u008e\u0086\u0082\u0093\u0085\u0095\u008f\u0082\u0093\u0084\u0090\u0096\u0097\u009a\u0099\u0085\u0098\u008f\u008e\u0088\u0085\u008e\u0096\u0099\u008f\u0090\u0088\u008f\u0082\u008e\u0086\u0087\u0085\u008d").intern(), true);
                }
            }
            int i4 = f73 + 49;
            f71 = i4 % 128;
            int i5 = i4 % 2;
        } catch (Error unused2) {
            n.m28(m56(null, AndroidCharacter.getMirror('0') + 'O', null, "\u008c\u008b\u008a\u0089\u0088\u0087\u0086\u0085\u0084\u0083\u0082\u0081").intern(), m56(null, (ViewConfiguration.getJumpTapTimeout() >> 16) + 127, null, "\u0096\u008e\u0086\u0082\u0093\u0085\u0095\u008f\u0082\u0093\u0084\u0090\u0096\u0097\u009a\u0099\u0085\u0098\u008f\u008e\u0088\u0085\u008e\u0096\u0099\u008f\u0090\u0088\u008f\u0082\u008e\u0086\u0087\u0085\u008d").intern(), true);
        }
        int i6 = f71 + 53;
        f73 = i6 % 128;
        if (!(i6 % 2 != 0)) {
            return null;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public static boolean m58() {
        int i = f71 + 49;
        f73 = i % 128;
        int i2 = i % 2;
        if (Looper.myLooper() != Looper.getMainLooper()) {
            return false;
        }
        int i3 = f73 + 47;
        f71 = i3 % 128;
        int i4 = i3 % 2;
        return true;
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private static String m56(int[] iArr, int i, String str, String str2) throws UnsupportedEncodingException {
        Object bytes = str2;
        if (str2 != null) {
            bytes = str2.getBytes("ISO-8859-1");
        }
        byte[] bArr = (byte[]) bytes;
        Object charArray = str;
        if (str != null) {
            charArray = str.toCharArray();
        }
        char[] cArr = (char[]) charArray;
        synchronized (o.f68) {
            char[] cArr2 = f77;
            int i2 = f78;
            if (f72) {
                int length = bArr.length;
                o.f69 = length;
                char[] cArr3 = new char[length];
                o.f70 = 0;
                while (o.f70 < o.f69) {
                    int i3 = o.f70;
                    int i4 = o.f69 - 1;
                    int i5 = o.f70;
                    cArr3[i3] = (char) (cArr2[bArr[i4 - i5] + i] - i2);
                    o.f70 = i5 + 1;
                }
                return new String(cArr3);
            }
            if (f74) {
                int length2 = cArr.length;
                o.f69 = length2;
                char[] cArr4 = new char[length2];
                o.f70 = 0;
                while (o.f70 < o.f69) {
                    int i6 = o.f70;
                    int i7 = o.f69 - 1;
                    int i8 = o.f70;
                    cArr4[i6] = (char) (cArr2[cArr[i7 - i8] - i] - i2);
                    o.f70 = i8 + 1;
                }
                return new String(cArr4);
            }
            int length3 = iArr.length;
            o.f69 = length3;
            char[] cArr5 = new char[length3];
            o.f70 = 0;
            while (o.f70 < o.f69) {
                int i9 = o.f70;
                int i10 = o.f69 - 1;
                int i11 = o.f70;
                cArr5[i9] = (char) (cArr2[iArr[i10 - i11] - i] - i2);
                o.f70 = i11 + 1;
            }
            return new String(cArr5);
        }
    }

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    public static void m48(it itVar) {
        int i = f71 + 107;
        f73 = i % 128;
        int i2 = i % 2;
        if ((m58() ? ' ' : '-') != ' ') {
            itVar.run();
            return;
        }
        int i3 = f71 + 53;
        f73 = i3 % 128;
        int i4 = i3 % 2;
        m57(itVar);
        int i5 = f71 + 15;
        f73 = i5 % 128;
        int i6 = i5 % 2;
    }

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    public static Handler m47() {
        int i = f73 + 31;
        f71 = i % 128;
        if (!(i % 2 == 0)) {
            return f75;
        }
        int i2 = 70 / 0;
        return f75;
    }
}
