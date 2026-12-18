package com.ironsource.adqualitysdk.sdk.i;

import android.graphics.Color;
import android.os.Process;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import com.google.protobuf.ByteString;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public abstract class it implements Runnable {

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private static char[] f300 = {54883, 57639, 47296, 29600, 2841, 49864, 40329, 21884, 27849, 10171, 65378, 46803, 16771, 6520, 'E', 14112, 28374, 42393, 56634, 5306, 19333, 33616, 47792, 61825, 10584, 24807, 38827, 53081, 1628, 'C', 14142, 28357, 42373, 56635, 5298, 48168, 'D', 14135, 28368, 42391, 56609, 5366, 19359, 33540};

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private static long f301 = 5018789748691646290L;

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private static int f302 = 0;

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private static int f303 = 1;

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public abstract void mo233() throws Exception;

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private static String m231(int i, int i2, char c) {
        String str;
        synchronized (a.ﻛ) {
            char[] cArr = new char[i];
            a.ｋ = 0;
            while (true) {
                int i3 = a.ｋ;
                if (i3 < i) {
                    cArr[i3] = (char) ((((long) f300[i2 + i3]) ^ (((long) i3) * f301)) ^ ((long) c));
                    a.ｋ = i3 + 1;
                } else {
                    str = new String(cArr);
                }
            }
        }
        return str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = f303 + 37;
        f302 = i % ByteString.CONCATENATE_BY_COPY_SIZE;
        try {
            if ((i % 2 != 0 ? 'U' : 'F') != 'U') {
                mo233();
            } else {
                mo233();
                throw null;
            }
        } catch (Throwable th) {
            try {
                m232(th);
            } catch (Throwable unused) {
            }
        }
    }

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    public void m232(Throwable th) {
        char c;
        String strIntern = m231(14 - (ViewConfiguration.getTapTimeout() >> 16), ViewConfiguration.getScrollDefaultDelay() >> 16, (char) ((ViewConfiguration.getMaximumFlingVelocity() >> 16) + 54839)).intern();
        StringBuilder sb = new StringBuilder();
        sb.append(m231(15 - TextUtils.indexOf("", "", 0), (ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1)) + 13, (char) (ViewConfiguration.getTouchSlop() >> 8)).intern());
        sb.append(getClass().getName());
        String string = sb.toString();
        StringBuilder sb2 = new StringBuilder();
        sb2.append(m231(6 - (ViewConfiguration.getKeyRepeatDelay() >> 16), 30 - (SystemClock.uptimeMillis() > 0L ? 1 : (SystemClock.uptimeMillis() == 0L ? 0 : -1)), (char) Color.red(0)).intern());
        sb2.append(getClass().getName());
        sb2.append(m231((ViewConfiguration.getScrollDefaultDelay() >> 16) + 1, 35 - (ViewConfiguration.getFadingEdgeLength() >> 16), (char) (TextUtils.indexOf((CharSequence) "", '0', 0) + 48130)).intern());
        kb.ｋ(strIntern, string, sb2.toString(), th);
        String strIntern2 = m231(View.combineMeasuredStates(0, 0) + 14, ViewConfiguration.getScrollDefaultDelay() >> 16, (char) ((ViewConfiguration.getScrollBarFadeDuration() >> 16) + 54839)).intern();
        StringBuilder sb3 = new StringBuilder();
        sb3.append(m231(TextUtils.indexOf((CharSequence) "", '0') + 16, 14 - (ViewConfiguration.getEdgeSlop() >> 16), (char) ((-1) - TextUtils.lastIndexOf("", '0'))).intern());
        sb3.append(getClass().getName());
        n.ｋ(strIntern2, sb3.toString());
        n.ﻛ(m231(Color.blue(0) + 14, (-1) - Process.getGidForName(""), (char) (54839 - Color.alpha(0))).intern(), m231(7 - ExpandableListView.getPackedPositionChild(0L), View.resolveSizeAndState(0, 0, 0) + 36, (char) (ViewConfiguration.getMinimumFlingVelocity() >> 16)).intern(), th);
        int i = f302 + 69;
        f303 = i % ByteString.CONCATENATE_BY_COPY_SIZE;
        if (i % 2 == 0) {
            c = 11;
        } else {
            c = ')';
        }
        if (c != ')') {
            int i2 = 98 / 0;
        }
    }
}
