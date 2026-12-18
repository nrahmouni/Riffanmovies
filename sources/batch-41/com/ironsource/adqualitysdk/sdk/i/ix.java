package com.ironsource.adqualitysdk.sdk.i;

import android.content.Context;
import android.graphics.Color;
import android.graphics.PointF;
import android.media.AudioTrack;
import android.os.Process;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import com.google.protobuf.ByteString;
import com.safedk.android.internal.partials.IronSourceVideoBridge;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class ix {

    /* JADX INFO: renamed from: ﮐ, reason: contains not printable characters */
    private static int f344 = 0;

    /* JADX INFO: renamed from: ﱡ, reason: contains not printable characters */
    private static int f345 = 0;

    /* JADX INFO: renamed from: ﻏ, reason: contains not printable characters */
    private static int f346 = 1;

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private static String f347;

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private String f348;

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private je f349;

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private iw f350;

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private List<Runnable> f351 = new ArrayList();

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    public static /* synthetic */ iw m266(ix ixVar) {
        int i = f346 + 41;
        f345 = i % ByteString.CONCATENATE_BY_COPY_SIZE;
        boolean z = i % 2 != 0;
        iw iwVar = ixVar.f350;
        if (z) {
            throw null;
        }
        return iwVar;
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    public static void m268() {
        f344 = 40;
    }

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    public static /* synthetic */ je m269(ix ixVar) {
        int i = f346 + 5;
        int i2 = i % ByteString.CONCATENATE_BY_COPY_SIZE;
        f345 = i2;
        int i3 = i % 2;
        je jeVar = ixVar.f349;
        int i4 = i2 + 65;
        f346 = i4 % ByteString.CONCATENATE_BY_COPY_SIZE;
        if (i4 % 2 != 0) {
            return jeVar;
        }
        int i5 = 23 / 0;
        return jeVar;
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public static /* synthetic */ List m272(ix ixVar) {
        int i = f345;
        int i2 = i + 23;
        f346 = i2 % ByteString.CONCATENATE_BY_COPY_SIZE;
        char c = i2 % 2 == 0 ? '\n' : 'U';
        List<Runnable> list = ixVar.f351;
        if (c == '\n') {
            int i3 = 63 / 0;
        }
        int i4 = i + 95;
        f346 = i4 % ByteString.CONCATENATE_BY_COPY_SIZE;
        if (!(i4 % 2 == 0)) {
            return list;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public static /* synthetic */ void m273(ix ixVar, jb jbVar, ip ipVar) {
        int i = f346 + 113;
        f345 = i % ByteString.CONCATENATE_BY_COPY_SIZE;
        char c = i % 2 != 0 ? '?' : 'Q';
        ixVar.m274(jbVar, ipVar);
        if (c != 'Q') {
            int i2 = 98 / 0;
        }
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private static String m267(int i, int i2, int i3, String str, boolean z) {
        String str2;
        Object charArray = str;
        if (str != null) {
            charArray = str.toCharArray();
        }
        char[] cArr = (char[]) charArray;
        synchronized (b.ﻛ) {
            char[] cArr2 = new char[i2];
            b.ｋ = 0;
            while (true) {
                int i4 = b.ｋ;
                if (i4 >= i2) {
                    break;
                }
                b.ﻐ = cArr[i4];
                cArr2[b.ｋ] = (char) (b.ﻐ + i3);
                int i5 = b.ｋ;
                cArr2[i5] = (char) (cArr2[i5] - f344);
                b.ｋ = i5 + 1;
            }
            if (i > 0) {
                b.ﾇ = i;
                char[] cArr3 = new char[i2];
                System.arraycopy(cArr2, 0, cArr3, 0, i2);
                int i6 = b.ﾇ;
                System.arraycopy(cArr3, 0, cArr2, i2 - i6, i6);
                int i7 = b.ﾇ;
                System.arraycopy(cArr3, i7, cArr2, 0, i2 - i7);
            }
            if (z) {
                char[] cArr4 = new char[i2];
                b.ｋ = 0;
                while (true) {
                    int i8 = b.ｋ;
                    if (i8 >= i2) {
                        break;
                    }
                    cArr4[i8] = cArr2[(i2 - i8) - 1];
                    b.ｋ = i8 + 1;
                }
                cArr2 = cArr4;
            }
            str2 = new String(cArr2);
        }
        return str2;
    }

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    public static /* synthetic */ String m270() {
        int i = f346 + 13;
        int i2 = i % ByteString.CONCATENATE_BY_COPY_SIZE;
        f345 = i2;
        int i3 = i % 2;
        String str = f347;
        int i4 = i2 + 81;
        f346 = i4 % ByteString.CONCATENATE_BY_COPY_SIZE;
        int i5 = i4 % 2;
        return str;
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private synchronized String m271() {
        String str;
        int i = f346 + 3;
        int i2 = i % ByteString.CONCATENATE_BY_COPY_SIZE;
        f345 = i2;
        if ((i % 2 != 0 ? '\\' : '7') != '7') {
            throw null;
        }
        str = this.f348;
        int i3 = i2 + 71;
        f346 = i3 % ByteString.CONCATENATE_BY_COPY_SIZE;
        int i4 = i3 % 2;
        return str;
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private void m274(final jb jbVar, final ip ipVar) {
        String str = jbVar.ﾒ();
        StringBuilder sb = new StringBuilder();
        sb.append(m271());
        sb.append(m267(1 - (ViewConfiguration.getPressedStateDuration() >> 16), (SystemClock.elapsedRealtime() > 0L ? 1 : (SystemClock.elapsedRealtime() == 0L ? 0 : -1)), 87 - TextUtils.indexOf("", "", 0), "\u0000", true).intern());
        sb.append(str);
        final String string = sb.toString();
        final String str2 = jbVar.ﻐ();
        if (!(as.ﻐ().ｋ())) {
            return;
        }
        if (!as.ﻐ().ﾒ()) {
            int i = f345 + 81;
            f346 = i % ByteString.CONCATENATE_BY_COPY_SIZE;
            if (i % 2 == 0) {
                this.f349.ﾇ(str2);
                try {
                    throw null;
                } catch (Throwable th) {
                    throw th;
                }
            } else if (this.f349.ﾇ(str2) != null) {
                return;
            }
        }
        ju.ﻐ(new it() { // from class: com.ironsource.adqualitysdk.sdk.i.ix.4

            /* JADX INFO: renamed from: ﮐ, reason: contains not printable characters */
            private static int f353 = 0;

            /* JADX INFO: renamed from: ﱟ, reason: contains not printable characters */
            private static int f354 = 1;

            /* JADX INFO: renamed from: ﱡ, reason: contains not printable characters */
            private static char f355 = 6;

            /* JADX INFO: renamed from: ﺙ, reason: contains not printable characters */
            private static char[] f356 = {'U', 'S', '-', 'A', 'C', 'I', 'R', 'e', 'm', 'o', 't', 'D', 'B', 'c', 'r', 'y', 'p', 'd', ' ', 's', 'i', 'n', 'g', 'f', 'a', 'v', 'l', 'h', '/', 'E', 'V', 'W', 'X', 'Y', 'Z', '['};

            /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
            private static String m279(String str3) throws JSONException {
                JSONObject jSONObjectJsonObjectInit = IronSourceVideoBridge.jsonObjectInit(str3);
                String strOptString = jSONObjectJsonObjectInit.optString(m278((byte) (TextUtils.getTrimmedLength("") + 107), "\t\u0013Î", KeyEvent.keyCodeFromString("") + 3).intern());
                if ((TextUtils.isEmpty(strOptString) ? '\'' : '+') == '+') {
                    return ju.ﾇ(strOptString, ix.m270(), jSONObjectJsonObjectInit.optString(m278((byte) (79 - (Process.getElapsedCpuTime() > 0L ? 1 : (Process.getElapsedCpuTime() == 0L ? 0 : -1))), "\u0013\u001a", 2 - View.getDefaultSize(0, 0)).intern()), jSONObjectJsonObjectInit.optString(m278((byte) (30 - View.MeasureSpec.getSize(0)), "\u0012\u0019\u001c\b", Color.green(0) + 4).intern()));
                }
                int i2 = f353 + 29;
                f354 = i2 % ByteString.CONCATENATE_BY_COPY_SIZE;
                if (i2 % 2 == 0) {
                    throw null;
                }
                return str3;
            }

            @Override // com.ironsource.adqualitysdk.sdk.i.it
            /* JADX INFO: renamed from: ﾒ */
            public final void mo233() {
                int i2 = f353 + 109;
                f354 = i2 % ByteString.CONCATENATE_BY_COPY_SIZE;
                int i3 = i2 % 2;
                m281(string, jbVar, str2, ipVar);
                int i4 = f354 + 15;
                f353 = i4 % ByteString.CONCATENATE_BY_COPY_SIZE;
                int i5 = i4 % 2;
            }

            /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
            private void m280(final jb jbVar2, final ip ipVar2) {
                ix.m266(ix.this).m259().ﻐ(new ir() { // from class: com.ironsource.adqualitysdk.sdk.i.ix.4.3
                    @Override // com.ironsource.adqualitysdk.sdk.i.ir
                    /* JADX INFO: renamed from: ｋ */
                    public final void mo229() {
                        ix.m266(ix.this).m259().ﾒ(this);
                        ix.m273(ix.this, jbVar2, ipVar2);
                    }
                });
                int i2 = f353 + 63;
                f354 = i2 % ByteString.CONCATENATE_BY_COPY_SIZE;
                if (!(i2 % 2 == 0)) {
                } else {
                    throw null;
                }
            }

            /* JADX WARN: Code restructure failed: missing block: B:21:0x004c, code lost:
            
                if (r2.m237().m238() == 200) goto L22;
             */
            /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct code enable 'Show inconsistent code' option in preferences
            */
            private void m281(java.lang.String r7, com.ironsource.adqualitysdk.sdk.i.jb r8, java.lang.String r9, com.ironsource.adqualitysdk.sdk.i.ip r10) {
                /*
                    Method dump skipped, instruction units count: 470
                    To view this dump change 'Code comments level' option to 'DEBUG'
                */
                throw new UnsupportedOperationException("Method not decompiled: com.ironsource.adqualitysdk.sdk.i.ix.AnonymousClass4.m281(java.lang.String, com.ironsource.adqualitysdk.sdk.i.jb, java.lang.String, com.ironsource.adqualitysdk.sdk.i.ip):void");
            }

            /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
            private static String m278(byte b, String str3, int i2) {
                String str4;
                Object charArray = str3;
                if (str3 != null) {
                    charArray = str3.toCharArray();
                }
                char[] cArr = (char[]) charArray;
                synchronized (i.ﻏ) {
                    char[] cArr2 = f356;
                    char c = f355;
                    char[] cArr3 = new char[i2];
                    if (i2 % 2 != 0) {
                        i2--;
                        cArr3[i2] = (char) (cArr[i2] - b);
                    }
                    if (i2 > 1) {
                        i.ﾒ = 0;
                        while (true) {
                            int i3 = i.ﾒ;
                            if (i3 >= i2) {
                                break;
                            }
                            i.ﾇ = cArr[i3];
                            i.ﻛ = cArr[i.ﾒ + 1];
                            if (i.ﾇ == i.ﻛ) {
                                cArr3[i.ﾒ] = (char) (i.ﾇ - b);
                                cArr3[i.ﾒ + 1] = (char) (i.ﻛ - b);
                            } else {
                                i.ｋ = i.ﾇ / c;
                                i.ﱟ = i.ﾇ % c;
                                i.ﻐ = i.ﻛ / c;
                                i.ﮐ = i.ﻛ % c;
                                if (i.ﱟ == i.ﮐ) {
                                    i.ｋ = ((i.ｋ + c) - 1) % c;
                                    i.ﻐ = ((i.ﻐ + c) - 1) % c;
                                    int i4 = (i.ｋ * c) + i.ﱟ;
                                    int i5 = (i.ﻐ * c) + i.ﮐ;
                                    int i6 = i.ﾒ;
                                    cArr3[i6] = cArr2[i4];
                                    cArr3[i6 + 1] = cArr2[i5];
                                } else if (i.ｋ == i.ﻐ) {
                                    i.ﱟ = ((i.ﱟ + c) - 1) % c;
                                    i.ﮐ = ((i.ﮐ + c) - 1) % c;
                                    int i7 = (i.ｋ * c) + i.ﱟ;
                                    int i8 = (i.ﻐ * c) + i.ﮐ;
                                    int i9 = i.ﾒ;
                                    cArr3[i9] = cArr2[i7];
                                    cArr3[i9 + 1] = cArr2[i8];
                                } else {
                                    int i10 = (i.ｋ * c) + i.ﮐ;
                                    int i11 = (i.ﻐ * c) + i.ﱟ;
                                    int i12 = i.ﾒ;
                                    cArr3[i12] = cArr2[i10];
                                    cArr3[i12 + 1] = cArr2[i11];
                                }
                            }
                            i.ﾒ += 2;
                        }
                    }
                    str4 = new String(cArr3);
                }
                return str4;
            }
        });
        int i2 = f346 + 33;
        f345 = i2 % ByteString.CONCATENATE_BY_COPY_SIZE;
        int i3 = i2 % 2;
    }

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    public final String m276(String str, String str2, ip ipVar) {
        String strM275 = m275(new jb.b(str, str2), ipVar);
        int i = f345 + 101;
        f346 = i % ByteString.CONCATENATE_BY_COPY_SIZE;
        if ((i % 2 == 0 ? (char) 29 : 'T') != 29) {
            return strM275;
        }
        throw null;
    }

    static {
        m268();
        boolean z = false;
        f347 = m267(69 - (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1)), Process.getGidForName("") + 71, (ViewConfiguration.getZoomControlsTimeout() > 0L ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0L ? 0 : -1)) + ByteString.CONCATENATE_BY_COPY_SIZE, "ￗ\ufff6\u0014\u0013ￛￎ\u001a\u0013\ufff6\u0015￠\ufff2\uffdd ￛ￩\f\uffde\uffde\f\u0019ￚ\u0015\n\u0019 \u0017\u001b\uffd8ￗ\u0015ￔ\ufff7\u0019ￗ\u001d\uffd8\u000b\fￜ%\u001b\u000f\f\t\f\u001a\u001b%ￜ\f\n\u001c\u0019\u0010\ufffb \u0010\ufff5\u001b\uffef\f\ufffe\u0016\u0019\u0013\u000bￒￔￋ", false).intern();
        int i = f345 + 67;
        f346 = i % ByteString.CONCATENATE_BY_COPY_SIZE;
        if (i % 2 != 0) {
            z = true;
        }
        if (z) {
        } else {
            throw null;
        }
    }

    public ix(Context context, iw iwVar, String str) {
        this.f349 = new je(context, m267(10 - (ExpandableListView.getPackedPositionForGroup(0) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0L ? 0 : -1)), (AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1)) + 24, Color.rgb(0, 0, 0) + 16777353, "ￍ\n\u0002\u0000\u0001\u0004\u0002\u0000\u0011\u0013\u0001\u0003\u0004\u0013\u000e\f\u0004\u0011ￍ\u0001\u0003ￍ\u0015\n", true).intern(), m267(9 - (ViewConfiguration.getWindowTouchSlop() >> 8), 17 - ExpandableListView.getPackedPositionGroup(0L), 136 - (KeyEvent.getMaxKeyCode() >> 16), "\u0005\u0003\u0012\u0005\u0014ￍￔ\u0004\u0002\u0013\u000f\u000f\r\f\u0001ￍ\u0013", false).intern());
        this.f350 = iwVar;
        this.f348 = str;
        as.ﻐ().ﾇ(new at() { // from class: com.ironsource.adqualitysdk.sdk.i.ix.1
            /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
            public final void m277() {
                ArrayList arrayList;
                synchronized (this) {
                    arrayList = new ArrayList(ix.m272(ix.this));
                    ix.m272(ix.this).clear();
                }
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    ((Runnable) it.next()).run();
                }
            }
        });
    }

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    public final String m275(final jb jbVar, final ip ipVar) {
        if (TextUtils.isEmpty(jbVar.ﻛ()) || TextUtils.isEmpty(jbVar.ﾇ())) {
            return null;
        }
        String str = jbVar.ﻐ();
        boolean z = true;
        synchronized (this) {
            if (!as.ﻐ().ﻏ()) {
                z = false;
                this.f351.add(new it() { // from class: com.ironsource.adqualitysdk.sdk.i.ix.5
                    @Override // com.ironsource.adqualitysdk.sdk.i.it
                    /* JADX INFO: renamed from: ﾒ */
                    public final void mo233() {
                        ix.m273(ix.this, jbVar, ipVar);
                    }
                });
            }
        }
        if (z) {
            m274(jbVar, ipVar);
        }
        return this.f349.ﾇ(str);
    }
}
