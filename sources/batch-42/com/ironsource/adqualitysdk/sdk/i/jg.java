package com.ironsource.adqualitysdk.sdk.i;

import android.R;
import android.app.Activity;
import android.graphics.Color;
import android.graphics.PointF;
import android.media.AudioTrack;
import android.os.Handler;
import android.os.Looper;
import android.os.Process;
import android.os.SystemClock;
import android.text.AndroidCharacter;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.ExpandableListView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.ironsource.mediationsdk.config.VersionInfo;
import com.safedk.android.analytics.brandsafety.DetectTouchUtils;
import java.util.Iterator;
import java.util.Map;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class jg {

    /* JADX INFO: renamed from: ﱡ, reason: contains not printable characters */
    private static int f0 = 1;

    /* JADX INFO: renamed from: ﻏ, reason: contains not printable characters */
    private static int f1 = 0;

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private static int f2 = 161;

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private static jg f3;

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private jn f6;

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private Map<RelativeLayout, Object> f5 = new WeakHashMap();

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private ig f4 = new ig(-1, -1, -1L, -1L);

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    public static /* synthetic */ View.OnLayoutChangeListener m1(jg jgVar, ViewGroup viewGroup) {
        int i = f1 + 51;
        f0 = i % 128;
        if (i % 2 == 0) {
            jgVar.m0(viewGroup);
            throw null;
        }
        View.OnLayoutChangeListener onLayoutChangeListenerM0 = jgVar.m0(viewGroup);
        int i2 = f1 + 41;
        f0 = i2 % 128;
        if (i2 % 2 != 0) {
            return onLayoutChangeListenerM0;
        }
        int i3 = 93 / 0;
        return onLayoutChangeListenerM0;
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    public static /* synthetic */ ViewGroup m4(ViewGroup viewGroup, ViewGroup viewGroup2) {
        int i = f0 + 61;
        f1 = i % 128;
        if (!(i % 2 == 0)) {
            m15(viewGroup, viewGroup2);
            throw null;
        }
        ViewGroup viewGroupM15 = m15(viewGroup, viewGroup2);
        int i2 = f0 + 103;
        f1 = i2 % 128;
        int i3 = i2 % 2;
        return viewGroupM15;
    }

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    public static /* synthetic */ void m11(jg jgVar, MotionEvent motionEvent) {
        int i = f0 + 109;
        f1 = i % 128;
        char c = i % 2 != 0 ? (char) 31 : (char) 27;
        jgVar.m7(motionEvent);
        if (c != 27) {
            int i2 = 81 / 0;
        }
        int i3 = f1 + 3;
        f0 = i3 % 128;
        int i4 = i3 % 2;
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public static /* synthetic */ void m16(View view, hk.d dVar) {
        int i = f0 + 67;
        f1 = i % 128;
        char c = i % 2 != 0 ? ')' : 'D';
        m2(view, dVar);
        if (c != ')') {
        } else {
            throw null;
        }
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public final synchronized void m19() {
        int i = f0 + 69;
        f1 = i % 128;
        if ((i % 2 != 0 ? '@' : 'O') != 'O') {
            throw null;
        }
        if (this.f6 == null) {
            this.f6 = new jn() { // from class: com.ironsource.adqualitysdk.sdk.i.jg.5
                @Override // com.ironsource.adqualitysdk.sdk.i.jn
                /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
                public final void mo24(View view) {
                }

                @Override // com.ironsource.adqualitysdk.sdk.i.jn
                /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
                public final void mo25(View view) {
                    if (!r.m83().m114()) {
                        if (view instanceof ViewGroup) {
                            ViewGroup viewGroupM4 = (ViewGroup) view;
                            if (viewGroupM4.getContext() instanceof Activity) {
                                viewGroupM4 = jg.m4(viewGroupM4, (ViewGroup) ((Activity) viewGroupM4.getContext()).findViewById(R.id.content));
                            }
                            jg jgVar = jg.this;
                            jg.m3(jgVar, viewGroupM4, jg.m1(jgVar, viewGroupM4));
                            return;
                        }
                        return;
                    }
                    jg.this.m20();
                }
            };
            jj.m30().m36(this.f6);
            int i2 = f1 + 57;
            f0 = i2 % 128;
            if (i2 % 2 == 0) {
            }
        }
    }

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    public static /* synthetic */ void m3(jg jgVar, ViewGroup viewGroup, View.OnLayoutChangeListener onLayoutChangeListener) {
        int i = f0 + 49;
        f1 = i % 128;
        char c = i % 2 != 0 ? '\'' : 'b';
        jgVar.m17(viewGroup, onLayoutChangeListener);
        if (c == 'b') {
        } else {
            throw null;
        }
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    public static /* synthetic */ void m10(jg jgVar, ViewGroup viewGroup, View.OnLayoutChangeListener onLayoutChangeListener) {
        int i = f0 + 47;
        f1 = i % 128;
        int i2 = i % 2;
        jgVar.m13(viewGroup, onLayoutChangeListener);
        int i3 = f1 + 105;
        f0 = i3 % 128;
        int i4 = i3 % 2;
    }

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    public static /* synthetic */ void m12(jg jgVar, ig igVar) {
        int i = f1 + 25;
        f0 = i % 128;
        char c = i % 2 == 0 ? (char) 30 : '?';
        jgVar.m9(igVar);
        if (c != 30) {
        } else {
            throw null;
        }
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public final synchronized void m20() {
        if (this.f6 != null) {
            Iterator<RelativeLayout> it = this.f5.keySet().iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                int i = f0 + 29;
                f1 = i % 128;
                int i2 = i % 2;
                RelativeLayout next = it.next();
                ViewParent parent = next.getParent();
                if (parent instanceof ViewGroup) {
                    int i3 = f1 + 41;
                    f0 = i3 % 128;
                    int i4 = i3 % 2;
                    ((ViewGroup) parent).removeView(next);
                }
            }
            this.f5.clear();
            jj.m30().m37(this.f6);
            this.f6 = null;
        }
        int i5 = f1 + 29;
        f0 = i5 % 128;
        if (i5 % 2 == 0) {
            throw null;
        }
    }

    private jg() {
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    public static synchronized jg m5() {
        if (f3 == null) {
            f3 = new jg();
            int i = f1 + 19;
            f0 = i % 128;
            int i2 = i % 2;
        }
        jg jgVar = f3;
        int i3 = f0 + 87;
        f1 = i3 % 128;
        if ((i3 % 2 != 0 ? (char) 5 : '\b') != 5) {
            return jgVar;
        }
        int i4 = 46 / 0;
        return jgVar;
    }

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    public final synchronized ig m18() {
        ig igVar;
        int i = f1 + 81;
        f0 = i % 128;
        if (!(i % 2 == 0)) {
            igVar = this.f4;
        } else {
            igVar = this.f4;
            int i2 = 75 / 0;
        }
        return igVar;
    }

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private View.OnLayoutChangeListener m0(final ViewGroup viewGroup) {
        View.OnLayoutChangeListener onLayoutChangeListener = new View.OnLayoutChangeListener() { // from class: com.ironsource.adqualitysdk.sdk.i.jg.3

            /* JADX INFO: renamed from: ﻏ, reason: contains not printable characters */
            private static int f11 = 1;

            /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
            private static int f12 = 0;

            /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
            private static char f13 = 5;

            /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
            private static char[] f14 = {'G', 'l', 'o', 'b', 'a', 'T', 'u', 'c', 'h', 'L', 'i', 's', 't', 'e', 'n', 'r', 'S', 'v', 'E', ' ', 'y', 'C', 'g', 'H', 'I'};

            /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
            private static String m22(byte b, String str, int i) {
                String str2;
                Object charArray = str;
                if (str != null) {
                    charArray = str.toCharArray();
                }
                char[] cArr = (char[]) charArray;
                synchronized (i.ﻏ) {
                    char[] cArr2 = f14;
                    char c = f13;
                    char[] cArr3 = new char[i];
                    if (i % 2 != 0) {
                        i--;
                        cArr3[i] = (char) (cArr[i] - b);
                    }
                    if (i > 1) {
                        i.ﾒ = 0;
                        while (true) {
                            int i2 = i.ﾒ;
                            if (i2 >= i) {
                                break;
                            }
                            i.ﾇ = cArr[i2];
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
                                    int i3 = (i.ｋ * c) + i.ﱟ;
                                    int i4 = (i.ﻐ * c) + i.ﮐ;
                                    int i5 = i.ﾒ;
                                    cArr3[i5] = cArr2[i3];
                                    cArr3[i5 + 1] = cArr2[i4];
                                } else if (i.ｋ == i.ﻐ) {
                                    i.ﱟ = ((i.ﱟ + c) - 1) % c;
                                    i.ﮐ = ((i.ﮐ + c) - 1) % c;
                                    int i6 = (i.ｋ * c) + i.ﱟ;
                                    int i7 = (i.ﻐ * c) + i.ﮐ;
                                    int i8 = i.ﾒ;
                                    cArr3[i8] = cArr2[i6];
                                    cArr3[i8 + 1] = cArr2[i7];
                                } else {
                                    int i9 = (i.ｋ * c) + i.ﮐ;
                                    int i10 = (i.ﻐ * c) + i.ﱟ;
                                    int i11 = i.ﾒ;
                                    cArr3[i11] = cArr2[i9];
                                    cArr3[i11 + 1] = cArr2[i10];
                                }
                            }
                            i.ﾒ += 2;
                        }
                    }
                    str2 = new String(cArr3);
                }
                return str2;
            }

            @Override // android.view.View.OnLayoutChangeListener
            public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
                int i9 = f12 + 63;
                f11 = i9 % 128;
                if ((i9 % 2 == 0 ? 'U' : (char) 20) == 'U') {
                    r.m83().m114();
                    try {
                        throw null;
                    } catch (Throwable th) {
                        throw th;
                    }
                } else {
                    if (r.m83().m114()) {
                        return;
                    }
                    int i10 = f12 + 55;
                    f11 = i10 % 128;
                    int i11 = i10 % 2;
                    try {
                        jg.m3(jg.this, viewGroup, this);
                    } catch (Throwable th2) {
                        kb.ﾇ(m22((byte) (Process.getGidForName(VersionInfo.MAVEN_GROUP) + 102), "\u0001\u0002\u0003\u0004\u0000\u0002\u0007\u0000\u0007\b\t\u0005\u000b\f\r\u000e\n\u000e\u0010\u0011\n\u0012\u000f\f\b\f", (ViewConfiguration.getTapTimeout() >> 16) + 26).intern(), m22((byte) TextUtils.getOffsetBefore(VersionInfo.MAVEN_GROUP, 0), "\u0013\u0010\u0011\u0000\u0010\u000f\u000b\n\u0011\u0004\u0013\u000e\u0000\u0018\u0001\u0007\u000b\u0016\t\u0003\f\u0018e", 22 - TextUtils.indexOf((CharSequence) VersionInfo.MAVEN_GROUP, '0', 0)).intern(), th2, false);
                    }
                }
            }
        };
        int i = f0 + 49;
        f1 = i % 128;
        if ((i % 2 != 0 ? '`' : '?') != '`') {
            return onLayoutChangeListener;
        }
        int i2 = 6 / 0;
        return onLayoutChangeListener;
    }

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private static void m2(View view, hk.d dVar) {
        int i = f1 + 95;
        f0 = i % 128;
        int i2 = i % 2;
        jx.ﻐ(view, dVar);
        int i3 = f0 + 95;
        f1 = i3 % 128;
        if (i3 % 2 == 0) {
        } else {
            throw null;
        }
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private synchronized void m9(ig igVar) {
        int i = f1 + 23;
        int i2 = i % 128;
        f0 = i2;
        int i3 = i % 2;
        this.f4 = igVar;
        int i4 = i2 + 45;
        f1 = i4 % 128;
        if ((i4 % 2 != 0 ? 'U' : (char) 2) != 2) {
            throw null;
        }
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private void m8(final ViewGroup viewGroup, final View.OnLayoutChangeListener onLayoutChangeListener) {
        final RelativeLayout relativeLayout = new RelativeLayout(viewGroup.getContext()) { // from class: com.ironsource.adqualitysdk.sdk.i.jg.2
            @Override // android.view.ViewGroup, android.view.View
            public boolean dispatchTouchEvent(MotionEvent me) {
                DetectTouchUtils.viewOnTouch("com.supersonicads", this, me);
                return super.dispatchTouchEvent(me);
            }

            @Override // android.widget.RelativeLayout, android.view.View
            protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
                if (1 == 0) {
                    setMeasuredDimension(0, 0);
                } else {
                    super.onMeasure(widthMeasureSpec, heightMeasureSpec);
                }
            }

            @Override // android.view.ViewGroup
            public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
                jg.m11(jg.this, motionEvent);
                return super.onInterceptTouchEvent(motionEvent);
            }
        };
        relativeLayout.setAlpha(0.0f);
        synchronized (this) {
            this.f5.put(relativeLayout, new Object());
        }
        relativeLayout.setId(160766228);
        new Handler(Looper.getMainLooper()).post(new it() { // from class: com.ironsource.adqualitysdk.sdk.i.jg.1
            /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
            public final void m21() {
                viewGroup.addView(relativeLayout, new ViewGroup.LayoutParams(-1, -1));
                viewGroup.removeOnLayoutChangeListener(onLayoutChangeListener);
                viewGroup.addOnLayoutChangeListener(onLayoutChangeListener);
            }
        });
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private void m13(final ViewGroup viewGroup, final View.OnLayoutChangeListener onLayoutChangeListener) {
        final hk.d dVar = new hk.d() { // from class: com.ironsource.adqualitysdk.sdk.i.jg.4
            /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
            public final boolean m23(hk hkVar, View view, MotionEvent motionEvent) {
                jg.m11(jg.this, motionEvent);
                return true;
            }
        };
        new Handler(Looper.getMainLooper()).post(new it() { // from class: com.ironsource.adqualitysdk.sdk.i.jg.7
            /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
            public final void m26() {
                jg.m16(viewGroup, dVar);
                for (int i = 0; i < viewGroup.getChildCount(); i++) {
                    View childAt = viewGroup.getChildAt(i);
                    if (childAt instanceof ViewGroup) {
                        jg.m10(jg.this, (ViewGroup) childAt, onLayoutChangeListener);
                    } else {
                        jg.m16(childAt, dVar);
                    }
                }
                viewGroup.removeOnLayoutChangeListener(onLayoutChangeListener);
                viewGroup.addOnLayoutChangeListener(onLayoutChangeListener);
            }
        });
        int i = f1 + 5;
        f0 = i % 128;
        int i2 = i % 2;
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private static boolean m14(ViewGroup viewGroup) {
        try {
            if (viewGroup.getChildCount() == 0) {
                int i = f0 + 43;
                f1 = i % 128;
                return i % 2 != 0;
            }
            int i2 = 0;
            while (true) {
                if ((i2 < viewGroup.getChildCount() ? '\n' : 'K') != '\n') {
                    return true;
                }
                int i3 = f1 + 31;
                f0 = i3 % 128;
                if ((i3 % 2 == 0 ? (char) 18 : '\r') != '\r') {
                    boolean z = viewGroup.getChildAt(i2) instanceof TextView;
                    throw null;
                }
                if ((!(viewGroup.getChildAt(i2) instanceof TextView) ? 'b' : '@') == 'b') {
                    return false;
                }
                i2++;
            }
        } catch (Throwable th) {
            n.ﻛ(m6(26 - View.combineMeasuredStates(0, 0), View.MeasureSpec.makeMeasureSpec(0, 0) + 26, View.MeasureSpec.getSize(0) + 263, "￡\u0006\t￼\ufffb\u0006￮\t\u000f�\u0002￦\u0003\r\u000e\uffff\b\uffff\f￭\uffff\f\u0010\u0003�\uffff", false).intern(), m6(15 - (SystemClock.uptimeMillis() > 0L ? 1 : (SystemClock.uptimeMillis() == 0L ? 0 : -1)), 52 - (AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1)), (ViewConfiguration.getLongPressTimeout() >> 16) + 257, "\u0007\u000e\t\u000b\u0003\u0005\b\u0003\uffc0\u0012\u000f\u0012\u0012￥\u0013\u0017\u0005\t\ufff6\u0014\u0018\u0005\ufff4\uffc0\u0019\f\u000e\u000f\uffc0\u0013\u000e\t\u0001\u0014\u000e\u000f\u0003\uffc0\u0010\u0015\u000f\u0012\uffe7\u0017\u0005\t\ufff6\uffc0\u0006\t\uffc0", true).intern(), th);
            return false;
        }
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private static ViewGroup m15(ViewGroup viewGroup, ViewGroup viewGroup2) {
        if (viewGroup2 == null) {
            return viewGroup;
        }
        ViewGroup viewGroup3 = viewGroup2;
        while (viewGroup2 != null) {
            ViewParent parent = viewGroup2.getParent();
            if (parent != viewGroup) {
                if (!(parent instanceof ViewGroup)) {
                    break;
                }
                viewGroup3 = viewGroup2;
                viewGroup2 = (ViewGroup) parent;
            } else {
                if ((viewGroup3 == viewGroup2 ? 'R' : ',') != 'R') {
                    return viewGroup3;
                }
                int i = f1 + 87;
                int i2 = i % 128;
                f0 = i2;
                int i3 = i % 2;
                int i4 = i2 + 107;
                f1 = i4 % 128;
                if ((i4 % 2 != 0 ? '\f' : (char) 5) != '\f') {
                    return viewGroup2;
                }
                throw null;
            }
        }
        return viewGroup2;
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private void m7(MotionEvent motionEvent) {
        try {
            final MotionEvent motionEventObtain = MotionEvent.obtain(motionEvent);
            s.ﻐ(new it() { // from class: com.ironsource.adqualitysdk.sdk.i.jg.9

                /* JADX INFO: renamed from: ﻏ, reason: contains not printable characters */
                private static int f23 = 1;

                /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
                private static int f24 = 0;

                /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
                private static char[] f25 = {'G', 'l', 'o', 'b', 'a', 'T', 'u', 'c', 'h', 'L', 'i', 's', 't', 'e', 'n', 'r', 'S', 'v', ' ', 'd', 'f', ':', '{', ',', '}', 'E', 'H', 'I', 'J', 'K', 'M', 'N', 'O', 'P', 'Q', 'R'};

                /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
                private static char f26 = 6;

                /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
                private static String m27(byte b, String str, int i) {
                    String str2;
                    Object charArray = str;
                    if (str != null) {
                        charArray = str.toCharArray();
                    }
                    char[] cArr = (char[]) charArray;
                    synchronized (i.ﻏ) {
                        char[] cArr2 = f25;
                        char c = f26;
                        char[] cArr3 = new char[i];
                        if (i % 2 != 0) {
                            i--;
                            cArr3[i] = (char) (cArr[i] - b);
                        }
                        if (i > 1) {
                            i.ﾒ = 0;
                            while (true) {
                                int i2 = i.ﾒ;
                                if (i2 >= i) {
                                    break;
                                }
                                i.ﾇ = cArr[i2];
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
                                        int i3 = (i.ｋ * c) + i.ﱟ;
                                        int i4 = (i.ﻐ * c) + i.ﮐ;
                                        int i5 = i.ﾒ;
                                        cArr3[i5] = cArr2[i3];
                                        cArr3[i5 + 1] = cArr2[i4];
                                    } else if (i.ｋ == i.ﻐ) {
                                        i.ﱟ = ((i.ﱟ + c) - 1) % c;
                                        i.ﮐ = ((i.ﮐ + c) - 1) % c;
                                        int i6 = (i.ｋ * c) + i.ﱟ;
                                        int i7 = (i.ﻐ * c) + i.ﮐ;
                                        int i8 = i.ﾒ;
                                        cArr3[i8] = cArr2[i6];
                                        cArr3[i8 + 1] = cArr2[i7];
                                    } else {
                                        int i9 = (i.ｋ * c) + i.ﮐ;
                                        int i10 = (i.ﻐ * c) + i.ﱟ;
                                        int i11 = i.ﾒ;
                                        cArr3[i11] = cArr2[i9];
                                        cArr3[i11 + 1] = cArr2[i10];
                                    }
                                }
                                i.ﾒ += 2;
                            }
                        }
                        str2 = new String(cArr3);
                    }
                    return str2;
                }

                /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
                public final void m28() {
                    try {
                        int iRound = Math.round(motionEventObtain.getRawX());
                        int iRound2 = Math.round(motionEventObtain.getRawY());
                        if (jy.ｋ(iRound, iRound2)) {
                            jg.m12(jg.this, new ig(iRound, iRound2, ju.ﾇ(), ju.ｋ()));
                            int i = f24 + 9;
                            f23 = i % 128;
                            if (i % 2 == 0) {
                                throw null;
                            }
                            return;
                        }
                        String strIntern = m27((byte) ((Process.myPid() >> 22) + 23), "\u0001\u0002\u0003\u0004\u0005\u0002\u0000\u0003\u0007\b\t\n\u000b\u0006\r\u000e\u000f\u000e\u0010\u0011\u000e\u0010\u0010\u000b\r\u0013", 26 - (TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1))).intern();
                        StringBuilder sb = new StringBuilder();
                        sb.append(m27((byte) (Color.argb(0, 0, 0, 0) + 71), "\u0000\u0003\u0007\b\u0006\u0014\u000e\f\u000e\u000f\u0012\u0018\u0010\u000e\r\u0013\u000b\u0010\u0013\u0019\u0014\u0000\f\u0012\u0014\u0000\u0015\u0013\u0004\u0003\b\f\u0017\u0007\u0013\u0006¶¶\r\u0015\b\u0010\u0000\u0010\u0011\u0007\u0016\u0013Â", ExpandableListView.getPackedPositionChild(0L) + 50).intern());
                        sb.append(iRound);
                        sb.append(m27((byte) (View.resolveSizeAndState(0, 0, 0) + 60), "\u0012\u0013", 2 - TextUtils.indexOf(VersionInfo.MAVEN_GROUP, VersionInfo.MAVEN_GROUP)).intern());
                        sb.append(iRound2);
                        sb.append(m27((byte) (123 - TextUtils.getCapsMode(VersionInfo.MAVEN_GROUP, 0, 0)), "ø", Color.alpha(0) + 1).intern());
                        n.ｋ(strIntern, sb.toString());
                        int i2 = f24 + 35;
                        f23 = i2 % 128;
                        int i3 = i2 % 2;
                    } catch (Throwable th) {
                        kb.ﾇ(m27((byte) (24 - (SystemClock.uptimeMillis() > 0L ? 1 : (SystemClock.uptimeMillis() == 0L ? 0 : -1))), "\u0001\u0002\u0003\u0004\u0005\u0002\u0000\u0003\u0007\b\t\n\u000b\u0006\r\u000e\u000f\u000e\u0010\u0011\u000e\u0010\u0010\u000b\r\u0013", (ViewConfiguration.getMinimumFlingVelocity() >> 16) + 26).intern(), m27((byte) (44 - View.combineMeasuredStates(0, 0)), "\u001b\r\u000e\u0003\f\u0015\b\u0010\u0014\u0000\u0011\u0002\u0000\b\b\t", 16 - (ViewConfiguration.getWindowTouchSlop() >> 8)).intern(), th, false);
                    }
                }
            });
            int i = f0 + 37;
            f1 = i % 128;
            int i2 = i % 2;
        } catch (Throwable th) {
            kb.ﾇ(m6((ViewConfiguration.getKeyRepeatDelay() >> 16) + 26, AndroidCharacter.getMirror('0') - 22, TextUtils.lastIndexOf(VersionInfo.MAVEN_GROUP, '0') + 264, "￡\u0006\t￼\ufffb\u0006￮\t\u000f�\u0002￦\u0003\r\u000e\uffff\b\uffff\f￭\uffff\f\u0010\u0003�\uffff", false).intern(), m6(4 - (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1)), 32 - (ViewConfiguration.getTapTimeout() >> 16), (ViewConfiguration.getJumpTapTimeout() >> 16) + 256, "\u0010\u0013\u0013￦\ufffa\u0018\u0002\u0013\uffc1\u0013\u0010\uffc1\ufff9\u0018\u0002\u0013\uffc1\t\u0004\u0016\u0010\u0015\uffc1\b\u000f\n\u0015\u0015\u0006\b\uffc1\u0013", true).intern(), th, false);
        }
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private void m17(ViewGroup viewGroup, View.OnLayoutChangeListener onLayoutChangeListener) {
        int i = f1 + 121;
        f0 = i % 128;
        if (i % 2 == 0) {
            int i2 = 57 / 0;
            if ((viewGroup != null ? (char) 25 : (char) 30) != 25) {
                return;
            }
        } else if (viewGroup == null) {
            return;
        }
        if (m14(viewGroup)) {
            return;
        }
        Activity activity = ke.ﾒ(viewGroup);
        if ((jl.m48().m49(activity) ? 'b' : 'L') != 'L') {
            if (viewGroup.findViewById(160766228) == null) {
                int i3 = f1 + 25;
                f0 = i3 % 128;
                if (i3 % 2 != 0) {
                    m8(viewGroup, onLayoutChangeListener);
                    return;
                }
                m8(viewGroup, onLayoutChangeListener);
                try {
                    throw null;
                } catch (Throwable th) {
                    throw th;
                }
            }
        } else if (jl.m48().m51(activity)) {
            m13(viewGroup, onLayoutChangeListener);
            int i4 = f0 + 59;
            f1 = i4 % 128;
            int i5 = i4 % 2;
        }
        int i6 = f0 + 49;
        f1 = i6 % 128;
        if ((i6 % 2 != 0 ? (char) 6 : 'a') == 'a') {
            return;
        }
        try {
            throw null;
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private static String m6(int i, int i2, int i3, String str, boolean z) {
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
                cArr2[i5] = (char) (cArr2[i5] - f2);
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
}
