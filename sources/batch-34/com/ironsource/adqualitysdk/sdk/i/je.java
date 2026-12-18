package com.ironsource.adqualitysdk.sdk.i;

import android.content.Context;
import android.os.Handler;
import android.os.HandlerThread;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import java.util.HashMap;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public class je {

    /* JADX INFO: renamed from: ﱡ, reason: contains not printable characters */
    private static int f123 = 1;

    /* JADX INFO: renamed from: ﻏ, reason: contains not printable characters */
    private static int f124 = 0;

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private static long f125 = 0;

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private static Handler f126 = null;

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private static char f127 = 29763;

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private static int f128;

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private id f129;

    public interface c {
        /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
        void m168(String str);
    }

    public interface e {
        /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
        void m169();
    }

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    public static Handler m148() {
        Handler handler;
        synchronized (je.class) {
            if (f126 == null) {
                HandlerThread handlerThread = new HandlerThread(m150((ViewConfiguration.getZoomControlsTimeout() > 0L ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0L ? 0 : -1)) + 1071110201, (char) (21829 - (ViewConfiguration.getLongPressTimeout() >> 16)), "㫣ퟘ䔿払", "㖄\u008c※쬶\ue7beᙘ냢\ueb0fꅆ人麷嗋अ兩ｻ", "\u0000\u0000\u0000\u0000").intern());
                handlerThread.start();
                f126 = new Handler(handlerThread.getLooper());
            }
            handler = f126;
        }
        return handler;
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public static /* synthetic */ void m152(je jeVar, e eVar) {
        int i = f124 + 115;
        f123 = i % 128;
        boolean z = i % 2 == 0;
        jeVar.m149(eVar);
        if (z) {
            throw null;
        }
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    public final void m154(final String str, final String str2, final e eVar) {
        m148().post(new it() { // from class: com.ironsource.adqualitysdk.sdk.i.je.4
            /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
            public final void m167() {
                je.this.m155(str, str2);
                je.m152(je.this, eVar);
            }
        });
        int i = f123 + 119;
        f124 = i % 128;
        if ((i % 2 != 0 ? '*' : 'B') == 'B') {
        } else {
            throw null;
        }
    }

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    public final void m155(String str, String str2) {
        int i = f124 + 119;
        f123 = i % 128;
        int i2 = i % 2;
        m162(str, str2);
        m162(m151(str), Long.toString(ju.m213()));
        int i3 = f124 + 123;
        f123 = i3 % 128;
        if ((i3 % 2 == 0 ? 'B' : '4') != 'B') {
            return;
        }
        int i4 = 67 / 0;
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public final HashMap<String, String> m160(String str, int i) {
        int i2 = f124 + 55;
        f123 = i2 % 128;
        if ((i2 % 2 == 0 ? (char) 27 : '@') == '@') {
            return this.f129.ﾇ(str, i);
        }
        this.f129.ﾇ(str, i);
        throw null;
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private void m149(e eVar) {
        int i = f124 + 63;
        f123 = i % 128;
        if ((i % 2 == 0 ? '[' : (char) 23) != 23) {
            throw null;
        }
        if (eVar != null) {
            s.ｋ(new it(eVar) { // from class: com.ironsource.adqualitysdk.sdk.i.je.3
                /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
                public final void m166() {
                }
            });
        }
        int i2 = f124 + 65;
        f123 = i2 % 128;
        if ((i2 % 2 == 0 ? 'O' : ';') != 'O') {
            return;
        }
        int i3 = 95 / 0;
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public final String m156(String str) {
        int i = f123 + 37;
        f124 = i % 128;
        int i2 = i % 2;
        String str2 = this.f129.ﾒ(str);
        int i3 = f123 + 57;
        f124 = i3 % 128;
        int i4 = i3 % 2;
        return str2;
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public final void m161(String str) {
        int i = f123 + 5;
        f124 = i % 128;
        if (!(i % 2 == 0)) {
            this.f129.ｋ(str);
            throw null;
        }
        this.f129.ｋ(str);
        int i2 = f124 + 119;
        f123 = i2 % 128;
        int i3 = i2 % 2;
    }

    public je(Context context, String str, String str2) {
        this.f129 = new id(context, str, str2);
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public final void m157(final String str, final c cVar) {
        m148().post(new it() { // from class: com.ironsource.adqualitysdk.sdk.i.je.1
            /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
            public final void m163() {
                final String strM156 = je.this.m156(str);
                s.ｋ(new it() { // from class: com.ironsource.adqualitysdk.sdk.i.je.1.1
                    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
                    public final void m164() {
                        cVar.m168(strM156);
                    }
                });
            }
        });
        int i = f124 + 95;
        f123 = i % 128;
        if ((i % 2 == 0 ? '$' : (char) 5) != '$') {
        } else {
            throw null;
        }
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public final void m162(String str, String str2) {
        int i = f123 + 23;
        f124 = i % 128;
        char c2 = i % 2 == 0 ? (char) 31 : (char) 23;
        this.f129.ﾒ(str, str2);
        if (c2 != 31) {
            int i2 = 89 / 0;
        }
    }

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private static String m151(String str) {
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        sb.append(m150(1271534036 - (ExpandableListView.getPackedPositionForGroup(0) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0L ? 0 : -1)), (char) View.MeasureSpec.makeMeasureSpec(0, 0), "풒쨑퉋榤", "茂홣㑕碋猛\uf04f⻯줌鳹\u05cf娋", "\u0000\u0000\u0000\u0000").intern());
        String string = sb.toString();
        int i = f124 + 53;
        f123 = i % 128;
        if ((i % 2 == 0 ? (char) 3 : '0') != 3) {
            return string;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public final void m158(String str, String str2) {
        int i = f123 + 73;
        f124 = i % 128;
        int i2 = i % 2;
        m159(str, str2, null);
        int i3 = f124 + 47;
        f123 = i3 % 128;
        int i4 = i3 % 2;
    }

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private static String m150(int i, char c2, String str, String str2, String str3) {
        String str4;
        Object charArray = str3;
        if (str3 != null) {
            charArray = str3.toCharArray();
        }
        char[] cArr = (char[]) charArray;
        Object charArray2 = str2;
        if (str2 != null) {
            charArray2 = str2.toCharArray();
        }
        char[] cArr2 = (char[]) charArray2;
        Object charArray3 = str;
        if (str != null) {
            charArray3 = str.toCharArray();
        }
        char[] cArr3 = (char[]) charArray3;
        synchronized (j.ﾒ) {
            char[] cArr4 = (char[]) cArr3.clone();
            char[] cArr5 = (char[]) cArr.clone();
            cArr4[0] = (char) (c2 ^ cArr4[0]);
            cArr5[2] = (char) (cArr5[2] + ((char) i));
            int length = cArr2.length;
            char[] cArr6 = new char[length];
            j.ﻐ = 0;
            while (true) {
                int i2 = j.ﻐ;
                if (i2 < length) {
                    int i3 = (i2 + 2) % 4;
                    int i4 = (i2 + 3) % 4;
                    int i5 = cArr4[i2 % 4] * 32718;
                    char c3 = cArr5[i3];
                    char c4 = (char) ((i5 + c3) % 65535);
                    j.ｋ = c4;
                    cArr5[i4] = (char) (((cArr4[i4] * 32718) + c3) / 65535);
                    cArr4[i4] = c4;
                    int i6 = j.ﻐ;
                    cArr6[i6] = (char) (((((long) (c4 ^ cArr2[i6])) ^ f125) ^ ((long) f128)) ^ ((long) f127));
                    j.ﻐ = i6 + 1;
                } else {
                    str4 = new String(cArr6);
                }
            }
        }
        return str4;
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public final void m159(final String str, final String str2, final e eVar) {
        m148().post(new it() { // from class: com.ironsource.adqualitysdk.sdk.i.je.2
            /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
            public final void m165() {
                je.this.m162(str, str2);
                je.m152(je.this, eVar);
            }
        });
        int i = f123 + 23;
        f124 = i % 128;
        if ((i % 2 != 0 ? (char) 29 : 'B') == 'B') {
        } else {
            throw null;
        }
    }

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    public final int m153(String str) {
        int i = f123 + 7;
        f124 = i % 128;
        int i2 = i % 2;
        int i3 = this.f129.ﻛ(str);
        int i4 = f124 + 87;
        f123 = i4 % 128;
        int i5 = i4 % 2;
        return i3;
    }
}
