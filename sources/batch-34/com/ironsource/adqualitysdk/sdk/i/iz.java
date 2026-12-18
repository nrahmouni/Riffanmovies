package com.ironsource.adqualitysdk.sdk.i;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.graphics.Color;
import android.graphics.ImageFormat;
import android.graphics.drawable.Drawable;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.Process;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.ViewConfiguration;
import com.google.android.material.internal.StaticLayoutBuilderCompat;
import com.inmobi.commons.core.configs.RootConfig;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public final class iz extends BroadcastReceiver {

    /* JADX INFO: renamed from: ﮐ, reason: contains not printable characters */
    private static int f55 = 1;

    /* JADX INFO: renamed from: ﱡ, reason: contains not printable characters */
    private static int f56;

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private static int[] f57;

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private static String f58;

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private Context f60;

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private boolean f61 = false;

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private Set<ir> f59 = new HashSet();

    /* JADX INFO: renamed from: ﱟ, reason: contains not printable characters */
    private synchronized Set<ir> m88() {
        HashSet hashSet = new HashSet(this.f59);
        int i = f56 + 89;
        f55 = i % 128;
        if ((i % 2 == 0 ? (char) 21 : 'a') != 21) {
            return hashSet;
        }
        int i2 = 68 / 0;
        return hashSet;
    }

    /* JADX INFO: renamed from: ﺙ, reason: contains not printable characters */
    public static void m89() {
        f57 = new int[]{2122278966, -1028962310, -1551100526, 1750173566, -367908708, 1556435544, -1104251555, 1576056311, -877537701, 831993725, 889648699, 1487514202, -1075654584, -264053196, -1240711573, -1145202918, 145654545, -1923854875};
    }

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    public static /* synthetic */ String m91() {
        int i = f56 + 59;
        f55 = i % 128;
        if (i % 2 != 0) {
            return f58;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    public final synchronized void m98(ir irVar) {
        int i = f56 + 123;
        f55 = i % 128;
        if (!(i % 2 != 0)) {
            this.f59.add(irVar);
            throw null;
        }
        this.f59.add(irVar);
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    public final void m99() {
        int i = f55 + 89;
        f56 = i % 128;
        int i2 = i % 2;
        this.f60.unregisterReceiver(this);
        int i3 = f56 + 81;
        f55 = i3 % 128;
        int i4 = i3 % 2;
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public final void m100() {
        Iterator<ir> it = m88().iterator();
        while (true) {
            if (!(it.hasNext())) {
                int i = f55 + 61;
                f56 = i % 128;
                int i2 = i % 2;
                return;
            } else {
                it.next().ｋ();
                int i3 = f56 + 57;
                f55 = i3 % 128;
                int i4 = i3 % 2;
            }
        }
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public final synchronized void m101(ir irVar) {
        int i = f56 + 103;
        f55 = i % 128;
        int i2 = i % 2;
        this.f59.remove(irVar);
        int i3 = f56 + 89;
        f55 = i3 % 128;
        int i4 = i3 % 2;
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private static boolean m90(Context context) {
        int i = f56 + 97;
        f55 = i % 128;
        int i2 = i % 2;
        NetworkInfo networkInfoM96 = m96(context);
        if (networkInfoM96 != null) {
            int i3 = f56 + 73;
            f55 = i3 % 128;
            if (!(i3 % 2 != 0)) {
                networkInfoM96.isConnected();
                throw null;
            }
            if (networkInfoM96.isConnected()) {
                String str = f58;
                StringBuilder sb = new StringBuilder();
                sb.append(m92(new int[]{1629707547, 657328492, 1474289885, 1342520013}, TextUtils.indexOf((CharSequence) RootConfig.DEFAULT_URL, '0', 0) + 9).intern());
                sb.append(networkInfoM96.getTypeName());
                sb.append(m92(new int[]{2124198339, 179647037, 1262350957, -1871878628, 686545111, -1211493575}, (ViewConfiguration.getScrollBarSize() >> 8) + 11).intern());
                n.ﾒ(str, sb.toString());
                return true;
            }
        }
        int i4 = f55 + 13;
        f56 = i4 % 128;
        if ((i4 % 2 != 0 ? '!' : '@') == '@') {
            return false;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    public static /* synthetic */ void m93(iz izVar, boolean z) {
        int i = f56 + 41;
        f55 = i % 128;
        int i2 = i % 2;
        izVar.m95(z);
        int i3 = f56 + 79;
        f55 = i3 % 128;
        int i4 = i3 % 2;
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(final Context context, final Intent intent) {
        s.ﾒ(new it() { // from class: com.ironsource.adqualitysdk.sdk.i.iz.2

            /* JADX INFO: renamed from: ﱟ, reason: contains not printable characters */
            private static int f62 = 1;

            /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
            private static int[] f63 = {2005493371, -841400590, 148556833, -27146506, -979854212, -204338742, -634901745, -435974402, -1622115050, 1237570580, 1516339807, 1823527510, -623880020, 292068933, -1174726423, -1703220422, -24503458, -804044852};

            /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
            private static int f64;

            /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
            private static String m103(int[] iArr, int i) {
                String str;
                synchronized (d.ﾇ) {
                    char[] cArr = new char[4];
                    char[] cArr2 = new char[iArr.length << 1];
                    int[] iArr2 = (int[]) f63.clone();
                    d.ﻛ = 0;
                    while (true) {
                        int i2 = d.ﻛ;
                        if (i2 < iArr.length) {
                            int i3 = iArr[i2];
                            char c = (char) (i3 >> 16);
                            cArr[0] = c;
                            char c2 = (char) i3;
                            cArr[1] = c2;
                            char c3 = (char) (iArr[i2 + 1] >> 16);
                            cArr[2] = c3;
                            char c4 = (char) iArr[i2 + 1];
                            cArr[3] = c4;
                            d.ﾒ = (c << 16) + c2;
                            d.ｋ = (c3 << 16) + c4;
                            d.ﾒ(iArr2);
                            for (int i4 = 0; i4 < 16; i4++) {
                                int i5 = d.ﾒ ^ iArr2[i4];
                                d.ﾒ = i5;
                                d.ｋ = d.ｋ(i5) ^ d.ｋ;
                                int i6 = d.ﾒ;
                                d.ﾒ = d.ｋ;
                                d.ｋ = i6;
                            }
                            int i7 = d.ﾒ;
                            d.ﾒ = d.ｋ;
                            d.ｋ = i7;
                            d.ｋ = i7 ^ iArr2[16];
                            d.ﾒ ^= iArr2[17];
                            int i9 = d.ﻛ;
                            int i10 = d.ﾒ;
                            cArr[0] = (char) (i10 >>> 16);
                            cArr[1] = (char) i10;
                            int i11 = d.ｋ;
                            cArr[2] = (char) (i11 >>> 16);
                            cArr[3] = (char) i11;
                            d.ﾒ(iArr2);
                            int i12 = d.ﻛ;
                            cArr2[i12 << 1] = cArr[0];
                            cArr2[(i12 << 1) + 1] = cArr[1];
                            cArr2[(i12 << 1) + 2] = cArr[2];
                            cArr2[(i12 << 1) + 3] = cArr[3];
                            d.ﻛ = i12 + 2;
                        } else {
                            str = new String(cArr2, 0, i);
                        }
                    }
                }
                return str;
            }

            /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
            public final void m104() {
                int i = f64 + 63;
                f62 = i % 128;
                try {
                    if (i % 2 == 0) {
                        if (!intent.getAction().equals(m103(new int[]{-99749323, 1845556534, 1803633288, 1179482042, -1184329417, -567585717, -133392581, 103764985, -2133062953, -1239390194, -2034173888, 1398933603, -33327527, 955762279, -1190007795, -752253118, -133220279, 1932281308}, 74 / (ViewConfiguration.getPressedStateDuration() >> 107)).intern())) {
                            return;
                        }
                    } else {
                        if (!intent.getAction().equals(m103(new int[]{-99749323, 1845556534, 1803633288, 1179482042, -1184329417, -567585717, -133392581, 103764985, -2133062953, -1239390194, -2034173888, 1398933603, -33327527, 955762279, -1190007795, -752253118, -133220279, 1932281308}, (ViewConfiguration.getPressedStateDuration() >> 16) + 36).intern())) {
                            return;
                        }
                    }
                    n.ﾒ(iz.m91(), m103(new int[]{-525164393, 744399271, 261125374, -2132164689, -133392581, 103764985, -945656816, -1195558763, 957672357, -354227765, -1152515314, -1011681112, 1755163892, -1620884688}, Color.green(0) + 27).intern());
                    if (!intent.getBooleanExtra(m103(new int[]{-2016248418, -731969610, 1737838229, -700703233, -161254375, -556305078, -2135494626, -1708897537}, 14 - (ViewConfiguration.getJumpTapTimeout() >> 16)).intern(), false)) {
                        if (iz.m94(iz.this, context)) {
                            s.ｋ(new it() { // from class: com.ironsource.adqualitysdk.sdk.i.iz.2.4
                                /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
                                public final void m106() {
                                    iz.m93(iz.this, true);
                                    iz.this.m100();
                                }
                            });
                            return;
                        } else {
                            s.ｋ(new it() { // from class: com.ironsource.adqualitysdk.sdk.i.iz.2.1
                                /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
                                public final void m105() {
                                    iz.m93(iz.this, false);
                                    iz.this.m97();
                                }
                            });
                            return;
                        }
                    }
                    n.ﾒ(iz.m91(), m103(new int[]{1299578726, -1743615335, 1864001520, -1117432411, 959356649, -144690878, 191461418, -661585442, 1132738218, 1886173234, 1952749992, 1394423201, -1818828902, -844891427, 2045928282, 315570959}, ImageFormat.getBitsPerPixel(0) + 32).intern());
                    s.ｋ(new it() { // from class: com.ironsource.adqualitysdk.sdk.i.iz.2.5
                        /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
                        public final void m107() {
                            iz.this.m97();
                            iz.m93(iz.this, false);
                        }
                    });
                    int i2 = f62 + 85;
                    f64 = i2 % 128;
                    if (i2 % 2 != 0) {
                        int i3 = 52 / 0;
                    }
                } catch (Exception e) {
                    kb.m280(iz.m91(), m103(new int[]{-972276052, 1405703199, -1817963556, 341685493, 716079971, 617782936, 382410257, 1806188021, 1407827197, -843576403}, 18 - (TypedValue.complexToFloat(0) > StaticLayoutBuilderCompat.DEFAULT_LINE_SPACING_ADD ? 1 : (TypedValue.complexToFloat(0) == StaticLayoutBuilderCompat.DEFAULT_LINE_SPACING_ADD ? 0 : -1))).intern(), (Throwable) e, false);
                }
            }
        });
        int i = f56 + 75;
        f55 = i % 128;
        int i2 = i % 2;
    }

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    public final void m97() {
        int i = f55 + 111;
        f56 = i % 128;
        int i2 = i % 2;
        Iterator<ir> it = m88().iterator();
        int i3 = f56 + 87;
        f55 = i3 % 128;
        int i4 = i3 % 2;
        while (true) {
            if (!(it.hasNext())) {
                return;
            }
            int i5 = f56 + 5;
            f55 = i5 % 128;
            int i6 = i5 % 2;
            it.next();
        }
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public final synchronized boolean m102() {
        boolean z;
        int i = f55;
        int i2 = i + 19;
        f56 = i2 % 128;
        if ((i2 % 2 != 0 ? (char) 23 : 'I') != 'I') {
            throw null;
        }
        z = this.f61;
        int i3 = i + 13;
        f56 = i3 % 128;
        int i4 = i3 % 2;
        return z;
    }

    static {
        boolean z;
        m89();
        f58 = m92(new int[]{1629707547, 657328492, 1858167539, -1219310141, -1651965719, 1346697530, -1156818960, -1995905252, -1348457785, 1815394219}, 20 - (Process.myPid() >> 22)).intern();
        int i = f56 + 67;
        f55 = i % 128;
        if (i % 2 == 0) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
        } else {
            throw null;
        }
    }

    public iz(Context context) {
        this.f60 = context.getApplicationContext();
        n.ﱡ(f58, m92(new int[]{1895305721, 1332865827, -1545500110, 243575598, -1149866182, -1645084613, 2145995328, -1912767410, -44128612, -1034827097, -1985035452, -1897914413, 1968464475, -1872792716, 1595739492, 1366971894}, (Process.myTid() >> 22) + 30).intern());
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction(m92(new int[]{-1072575139, -379969675, 1534352560, -567546495, -8009819, -1266244966, 702640470, -1164157678, -164169340, 1142584323, -1029995911, 2130581777, 2059563727, 183758623, 637897614, -1002058098, 180745230, 920622199}, 36 - (Process.myTid() >> 22)).intern());
        this.f60.registerReceiver(this, intentFilter);
    }

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    public static /* synthetic */ boolean m94(iz izVar, Context context) {
        int i = f56 + 81;
        f55 = i % 128;
        if (!(i % 2 == 0)) {
            return m90(context);
        }
        m90(context);
        throw null;
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private static NetworkInfo m96(Context context) {
        int i = f56 + 53;
        f55 = i % 128;
        int i2 = i % 2;
        if (!(context != null)) {
            return null;
        }
        NetworkInfo activeNetworkInfo = ((ConnectivityManager) context.getSystemService(m92(new int[]{702640470, -1164157678, -1392051323, -1684407193, -376239105, -269561256}, Drawable.resolveOpacity(0, 0) + 12).intern())).getActiveNetworkInfo();
        int i3 = f56 + 23;
        f55 = i3 % 128;
        int i4 = i3 % 2;
        return activeNetworkInfo;
    }

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private static String m92(int[] iArr, int i) {
        String str;
        synchronized (d.ﾇ) {
            char[] cArr = new char[4];
            char[] cArr2 = new char[iArr.length << 1];
            int[] iArr2 = (int[]) f57.clone();
            d.ﻛ = 0;
            while (true) {
                int i2 = d.ﻛ;
                if (i2 < iArr.length) {
                    int i3 = iArr[i2];
                    char c = (char) (i3 >> 16);
                    cArr[0] = c;
                    char c2 = (char) i3;
                    cArr[1] = c2;
                    char c3 = (char) (iArr[i2 + 1] >> 16);
                    cArr[2] = c3;
                    char c4 = (char) iArr[i2 + 1];
                    cArr[3] = c4;
                    d.ﾒ = (c << 16) + c2;
                    d.ｋ = (c3 << 16) + c4;
                    d.ﾒ(iArr2);
                    for (int i4 = 0; i4 < 16; i4++) {
                        int i5 = d.ﾒ ^ iArr2[i4];
                        d.ﾒ = i5;
                        d.ｋ = d.ｋ(i5) ^ d.ｋ;
                        int i6 = d.ﾒ;
                        d.ﾒ = d.ｋ;
                        d.ｋ = i6;
                    }
                    int i7 = d.ﾒ;
                    d.ﾒ = d.ｋ;
                    d.ｋ = i7;
                    d.ｋ = i7 ^ iArr2[16];
                    d.ﾒ ^= iArr2[17];
                    int i9 = d.ﻛ;
                    int i10 = d.ﾒ;
                    cArr[0] = (char) (i10 >>> 16);
                    cArr[1] = (char) i10;
                    int i11 = d.ｋ;
                    cArr[2] = (char) (i11 >>> 16);
                    cArr[3] = (char) i11;
                    d.ﾒ(iArr2);
                    int i12 = d.ﻛ;
                    cArr2[i12 << 1] = cArr[0];
                    cArr2[(i12 << 1) + 1] = cArr[1];
                    cArr2[(i12 << 1) + 2] = cArr[2];
                    cArr2[(i12 << 1) + 3] = cArr[3];
                    d.ﻛ = i12 + 2;
                } else {
                    str = new String(cArr2, 0, i);
                }
            }
        }
        return str;
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private synchronized void m95(boolean z) {
        int i = f56;
        int i2 = i + 71;
        f55 = i2 % 128;
        int i3 = i2 % 2;
        this.f61 = z;
        int i4 = i + 59;
        f55 = i4 % 128;
        int i5 = i4 % 2;
    }
}
