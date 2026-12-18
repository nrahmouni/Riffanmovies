package com.ironsource.adqualitysdk.sdk.i;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.graphics.Color;
import android.media.MediaPlayer;
import android.os.Process;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.webkit.WebChromeClient;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import java.io.UnsupportedEncodingException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.List;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class cy extends cz {

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private static int f211 = 1;

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private static char f212 = 6;

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private static char[] f213 = {'E', 'r', 'o', ' ', 'c', 'e', 'a', 't', 'i', 'n', 'g', 'M', 'd', 'P', 'l', 'y', 'O', 'I', 'f', 'L', 's', 'S', 'k', 'C', 'm', 'p', 'u', 'h', 'A', 'F', 'G', 'H', 'J', 'K', 'N', 'Q'};

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private static int f214 = 0;

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private static long f215 = -4213525505828552577L;

    /* JADX INFO: renamed from: ﱡ, reason: contains not printable characters */
    public static View.OnTouchListener m208(List<Object> list) {
        int i = f214 + 41;
        f211 = i % 128;
        if (i % 2 == 0) {
        }
        View.OnTouchListener onTouchListener = jx.ﾒ((View) cz.ﾇ(list, 0, View.class));
        int i2 = f211 + 69;
        f214 = i2 % 128;
        if ((i2 % 2 != 0 ? '*' : '+') != '*') {
            return onTouchListener;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    public static Object m209(List<Object> list) {
        int i = f211 + 105;
        f214 = i % 128;
        int i2 = i % 2;
        jc.ﻐ().ﾇ((il) cz.ﾇ(list, 0, il.class));
        int i3 = f211 + 97;
        f214 = i3 % 128;
        if ((i3 % 2 != 0 ? (char) 19 : '0') == '0') {
            return null;
        }
        int i4 = 33 / 0;
        return null;
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    public static /* synthetic */ List m210(List list, Object[] objArr) {
        int i = f211 + 25;
        f214 = i % 128;
        int i2 = i % 2;
        List<Object> listM215 = m215((List<Object>) list, objArr);
        int i3 = f211 + 119;
        f214 = i3 % 128;
        if (!(i3 % 2 != 0)) {
            return listM215;
        }
        int i4 = 24 / 0;
        return listM215;
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public static Object m212(List<Object> list) {
        int i = f211 + 71;
        f214 = i % 128;
        int i2 = i % 2;
        jc.ﻐ().ﻛ((il) cz.ﾇ(list, 0, il.class));
        int i3 = f214 + 47;
        f211 = i3 % 128;
        if ((i3 % 2 == 0 ? 'O' : (char) 4) != 'O') {
            return null;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public static View.OnClickListener m213(List<Object> list) {
        int i = f214 + 125;
        f211 = i % 128;
        return jx.ﻛ((View) (!(i % 2 != 0) ? cz.ﾇ(list, 1, View.class) : cz.ﾇ(list, 0, View.class)));
    }

    /* JADX INFO: renamed from: ﮐ, reason: contains not printable characters */
    public final Object m217(final cp cpVar, List<Object> list, final dr drVar) {
        try {
            final dt dtVar = (dt) cz.ﾇ(list, 0, dt.class);
            final List list2 = cz.ﾇ(list, 1);
            hj.a aVar = new hj.a() { // from class: com.ironsource.adqualitysdk.sdk.i.cy.17
                /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
                public final void m246(hj hjVar, MediaPlayer mediaPlayer) {
                    dtVar.ﾒ(drVar, cpVar, cy.m210(list2, new Object[]{this, hjVar, mediaPlayer}));
                }
            };
            int i = f211 + 77;
            f214 = i % 128;
            if ((i % 2 != 0 ? '/' : (char) 18) != '/') {
                return aVar;
            }
            throw null;
        } catch (Exception e) {
            cq.ﻐ(cpVar.ﺙ(), m214((byte) (KeyEvent.keyCodeFromString("") + 125), "\u0001\u0002\u0002\u0003\u0002\u0004\u0005\u0002\u0000\u000b\b\t\n\u000b\u0005\t\u0000\u0011\t\u0007\u000e\u000f\t\f\u0000\u0002\u000f\n\u0017\u0003\u0004\u0017\u0014\u0005\u0019\u001a\u0011\u0002\u000b\u0001\u0014\u0007\u0013\b\u0003\u000b\u0000\u0002", (ViewConfiguration.getTapTimeout() >> 16) + 48).intern(), e);
            return null;
        }
    }

    /* JADX INFO: renamed from: ﱟ, reason: contains not printable characters */
    public final Object m219(final cp cpVar, List<Object> list, final dr drVar) {
        try {
            final dt dtVar = (dt) cz.ﾇ(list, 0, dt.class);
            final List list2 = cz.ﾇ(list, 1);
            final boolean zM216 = m216(list, 2);
            View.OnLayoutChangeListener onLayoutChangeListener = new View.OnLayoutChangeListener() { // from class: com.ironsource.adqualitysdk.sdk.i.cy.5

                /* JADX INFO: renamed from: ﮐ, reason: contains not printable characters */
                private static int f285 = 185;

                /* JADX INFO: renamed from: ﱡ, reason: contains not printable characters */
                private static int f286 = 1;

                /* JADX INFO: renamed from: ﻏ, reason: contains not printable characters */
                private static int f287;

                /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
                private static String m253(int i, int i2, int i3, String str, boolean z) {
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
                            cArr2[i5] = (char) (cArr2[i5] - f285);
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

                @Override // android.view.View.OnLayoutChangeListener
                public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
                    int i9 = f287 + 115;
                    f286 = i9 % 128;
                    int i10 = i9 % 2;
                    try {
                        final List listM210 = cy.m210(list2, new Object[]{this, view, Integer.valueOf(i), Integer.valueOf(i2), Integer.valueOf(i3), Integer.valueOf(i4), Integer.valueOf(i5), Integer.valueOf(i6), Integer.valueOf(i7), Integer.valueOf(i8)});
                        if ((zM216 ? 'L' : ')') != 'L') {
                            s.ﻐ(new it() { // from class: com.ironsource.adqualitysdk.sdk.i.cy.5.1
                                /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
                                public final void m254() {
                                    AnonymousClass5 anonymousClass5 = AnonymousClass5.this;
                                    dtVar.ﾒ(drVar, cpVar, listM210);
                                }
                            });
                            return;
                        }
                        int i11 = f286 + 37;
                        f287 = i11 % 128;
                        int i12 = i11 % 2;
                        dtVar.ﾒ(drVar, cpVar, listM210);
                        int i13 = f286 + 65;
                        f287 = i13 % 128;
                        int i14 = i13 % 2;
                    } catch (Throwable th) {
                        String str = cpVar.ﺙ();
                        StringBuilder sb = new StringBuilder();
                        sb.append(m253(View.MeasureSpec.getMode(0) + 15, 38 - TextUtils.lastIndexOf("", '0', 0), 281 - (KeyEvent.getMaxKeyCode() >> 16), "\u000f\u0019\u0001￬\u000e\uffef\uffc0\u000e\t\uffc0\u0012\u000f\u0012\u0012￥\uffc0\u0005\u0004\t\u0013\u000e\t\uffc0\u0012\u0005\u000e\u0005\u0014\u0013\t￬\u0005\u0007\u000e\u0001\b￣\u0014\u0015", true).intern());
                        sb.append(dtVar.ﾒ());
                        cq.ﻐ(str, sb.toString(), th);
                    }
                }
            };
            int i = f211 + 87;
            f214 = i % 128;
            int i2 = i % 2;
            return onLayoutChangeListener;
        } catch (Exception e) {
            cq.ﻐ(cpVar.ﺙ(), m214((byte) ((ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1)) + 8), "\u0001\u0002\u0002\u0003\u0002\u0004\u0005\u0002\u0000\u000b\b\t\n\u000b\u0004\u000f\u0007\u0015\t\f\b \u000b\u0013\u0018\t\n\u000b\u0001\u0017\u000e\u001a\u000b\u0001\u000b\u0003{", 37 - (ViewConfiguration.getDoubleTapTimeout() >> 16)).intern(), e);
            return null;
        }
    }

    /* JADX INFO: renamed from: ﺙ, reason: contains not printable characters */
    public final Object m222(final cp cpVar, List<Object> list, final dr drVar) {
        try {
            final dt dtVar = (dt) cz.ﾇ(list, 0, dt.class);
            final dt dtVar2 = (dt) cz.ﾇ(list, 1, dt.class);
            final List list2 = cz.ﾇ(list, 2);
            final boolean zM216 = m216(list, 3);
            View.OnAttachStateChangeListener onAttachStateChangeListener = new View.OnAttachStateChangeListener() { // from class: com.ironsource.adqualitysdk.sdk.i.cy.1

                /* JADX INFO: renamed from: ﭖ, reason: contains not printable characters */
                private static int f216 = 1;

                /* JADX INFO: renamed from: ﭴ, reason: contains not printable characters */
                private static char f217 = 8667;

                /* JADX INFO: renamed from: ﭸ, reason: contains not printable characters */
                private static int f218 = 0;

                /* JADX INFO: renamed from: ﱟ, reason: contains not printable characters */
                private static char f219 = 54072;

                /* JADX INFO: renamed from: ﱡ, reason: contains not printable characters */
                private static char f220 = 42212;

                /* JADX INFO: renamed from: ﺙ, reason: contains not printable characters */
                private static char f221 = 44826;

                /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
                private void m234(final dt dtVar3, View view) {
                    try {
                        final List listM210 = cy.m210(list2, new Object[]{this, view});
                        if (!zM216) {
                            s.ﻐ(new it() { // from class: com.ironsource.adqualitysdk.sdk.i.cy.1.2
                                /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
                                public final void m236() {
                                    dt dtVar4 = dtVar3;
                                    AnonymousClass1 anonymousClass1 = AnonymousClass1.this;
                                    dtVar4.ﾒ(drVar, cpVar, listM210);
                                }
                            });
                            int i = f216 + 35;
                            f218 = i % 128;
                            int i2 = i % 2;
                            return;
                        }
                        dtVar3.ﾒ(drVar, cpVar, listM210);
                        int i3 = f218 + 97;
                        f216 = i3 % 128;
                        if (!(i3 % 2 != 0)) {
                            int i4 = 47 / 0;
                        }
                    } catch (Throwable th) {
                        String str = cpVar.ﺙ();
                        StringBuilder sb = new StringBuilder();
                        sb.append(m235("䏼뗼圁\u009f뜉夀⤫氣\ue4ea濳瓸ꐩ䑮ረ\ue2c8ꝱﻝ殴䘙⫃帥ण譸繯\ue6e4ꭘ\ue88a꼈ፅ䟯ᐈ䒍덋罞ᜣ㬔텕膸䙂㐉ಐ퉿柪骮", Color.rgb(0, 0, 0) + 16777260).intern());
                        sb.append(dtVar3.ﾒ());
                        cq.ﻐ(str, sb.toString(), th);
                    }
                }

                /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
                private static String m235(String str, int i) {
                    String str2;
                    Object charArray = str;
                    if (str != null) {
                        charArray = str.toCharArray();
                    }
                    char[] cArr = (char[]) charArray;
                    synchronized (m.ﾒ) {
                        char[] cArr2 = new char[cArr.length];
                        m.ﾇ = 0;
                        char[] cArr3 = new char[2];
                        while (true) {
                            int i2 = m.ﾇ;
                            if (i2 < cArr.length) {
                                cArr3[0] = cArr[i2];
                                cArr3[1] = cArr[i2 + 1];
                                int i3 = 58224;
                                for (int i4 = 0; i4 < 16; i4++) {
                                    char c = cArr3[1];
                                    char c2 = cArr3[0];
                                    char c3 = (char) (c - (((c2 + i3) ^ ((c2 << 4) + f220)) ^ ((c2 >>> 5) + f217)));
                                    cArr3[1] = c3;
                                    cArr3[0] = (char) (c2 - (((c3 >>> 5) + f219) ^ ((c3 + i3) ^ ((c3 << 4) + f221))));
                                    i3 -= 40503;
                                }
                                int i5 = m.ﾇ;
                                cArr2[i5] = cArr3[0];
                                cArr2[i5 + 1] = cArr3[1];
                                m.ﾇ = i5 + 2;
                            } else {
                                str2 = new String(cArr2, 0, i);
                            }
                        }
                    }
                    return str2;
                }

                @Override // android.view.View.OnAttachStateChangeListener
                public final void onViewAttachedToWindow(View view) {
                    int i = f216 + 13;
                    f218 = i % 128;
                    int i2 = i % 2;
                    m234(dtVar, view);
                    int i3 = f218 + 19;
                    f216 = i3 % 128;
                    int i4 = i3 % 2;
                }

                @Override // android.view.View.OnAttachStateChangeListener
                public final void onViewDetachedFromWindow(View view) {
                    int i = f216 + 107;
                    f218 = i % 128;
                    int i2 = i % 2;
                    m234(dtVar2, view);
                    int i3 = f218 + 27;
                    f216 = i3 % 128;
                    if (!(i3 % 2 == 0)) {
                    } else {
                        throw null;
                    }
                }
            };
            int i = f211 + 67;
            f214 = i % 128;
            if (i % 2 == 0) {
                return onAttachStateChangeListener;
            }
            throw null;
        } catch (Exception e) {
            cq.ﻐ(cpVar.ﺙ(), m214((byte) (90 - ((Process.getThreadPriority(0) + 20) >> 6)), "\u0001\u0002\u0002\u0003\u0002\u0004\u0005\u0002\u0000\u000b\b\t\n\u000b\u0004\u000f\n\u001bÎÎ\n\u0000!\u001b\b\u0007\u000b\u0001\u0015\u001d\u0007\n\u000b\u0004\u0014\u0007\u0013\b\u0003\u000b\u0000\u0002", (ViewConfiguration.getMaximumDrawingCacheSize() >> 24) + 42).intern(), e);
            return null;
        }
    }

    /* JADX INFO: renamed from: ﻏ, reason: contains not printable characters */
    public final Object m224(final cp cpVar, List<Object> list, final dr drVar) {
        try {
            final dt dtVar = (dt) cz.ﾇ(list, 0, dt.class);
            final List list2 = cz.ﾇ(list, 1);
            he.a aVar = new he.a() { // from class: com.ironsource.adqualitysdk.sdk.i.cy.18
                /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
                public final void m247(he heVar, MediaPlayer mediaPlayer) {
                    dtVar.ﾒ(drVar, cpVar, cy.m210(list2, new Object[]{this, heVar, mediaPlayer}));
                }
            };
            int i = f211 + 109;
            f214 = i % 128;
            int i2 = i % 2;
            return aVar;
        } catch (Exception e) {
            cq.ﻐ(cpVar.ﺙ(), m211("䱹횎鱘커䰼嚃鳔俶䷷哕黁䷯俤劘飚䯸䧣傚骊䧘䯬庅铟䟨䗅岉雓䗴䟴媛郱䏯䇞墂鋗䇵䏵䚴賲忐巊䒻軎巔忒䊭裫察姈䂯", 1 - (ViewConfiguration.getTapTimeout() >> 16)).intern(), e);
            return null;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x002c, code lost:
    
        if ((m216(r7, 3) ? false : true) != true) goto L15;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x0041, code lost:
    
        if (m216(r7, 2) != false) goto L15;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0043, code lost:
    
        com.ironsource.adqualitysdk.sdk.i.jx.ﻐ(r1, r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0047, code lost:
    
        com.ironsource.adqualitysdk.sdk.i.jx.ﻐ(r1, new com.ironsource.adqualitysdk.sdk.i.cy.AnonymousClass12());
        r7 = com.ironsource.adqualitysdk.sdk.i.cy.f211 + 95;
        com.ironsource.adqualitysdk.sdk.i.cy.f214 = r7 % 128;
        r7 = r7 % 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0058, code lost:
    
        return null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:?, code lost:
    
        return null;
     */
    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object m231(java.util.List<java.lang.Object> r7) {
        /*
            r6 = this;
            java.lang.Class<com.ironsource.adqualitysdk.sdk.i.hc$d> r0 = com.ironsource.adqualitysdk.sdk.i.hc.d.class
            int r1 = com.ironsource.adqualitysdk.sdk.i.cy.f214
            int r1 = r1 + 15
            int r2 = r1 % 128
            com.ironsource.adqualitysdk.sdk.i.cy.f211 = r2
            r2 = 2
            int r1 = r1 % r2
            r3 = 0
            r4 = 1
            if (r1 != 0) goto L12
            r1 = r4
            goto L13
        L12:
            r1 = r3
        L13:
            if (r1 == 0) goto L2f
            java.lang.Class<android.view.View> r1 = android.view.View.class
            java.lang.Object r1 = com.ironsource.adqualitysdk.sdk.i.cz.ﾇ(r7, r4, r1)
            android.view.View r1 = (android.view.View) r1
            java.lang.Object r0 = com.ironsource.adqualitysdk.sdk.i.cz.ﾇ(r7, r3, r0)
            com.ironsource.adqualitysdk.sdk.i.hc$d r0 = (com.ironsource.adqualitysdk.sdk.i.hc.d) r0
            r5 = 3
            boolean r7 = m216(r7, r5)
            if (r7 == 0) goto L2b
            goto L2c
        L2b:
            r3 = r4
        L2c:
            if (r3 == r4) goto L47
            goto L43
        L2f:
            java.lang.Class<android.view.View> r1 = android.view.View.class
            java.lang.Object r1 = com.ironsource.adqualitysdk.sdk.i.cz.ﾇ(r7, r3, r1)
            android.view.View r1 = (android.view.View) r1
            java.lang.Object r0 = com.ironsource.adqualitysdk.sdk.i.cz.ﾇ(r7, r4, r0)
            com.ironsource.adqualitysdk.sdk.i.hc$d r0 = (com.ironsource.adqualitysdk.sdk.i.hc.d) r0
            boolean r7 = m216(r7, r2)
            if (r7 == 0) goto L47
        L43:
            com.ironsource.adqualitysdk.sdk.i.jx.ﻐ(r1, r0)
            goto L58
        L47:
            com.ironsource.adqualitysdk.sdk.i.cy$12 r7 = new com.ironsource.adqualitysdk.sdk.i.cy$12
            r7.<init>()
            com.ironsource.adqualitysdk.sdk.i.jx.ﻐ(r1, r7)
            int r7 = com.ironsource.adqualitysdk.sdk.i.cy.f211
            int r7 = r7 + 95
            int r0 = r7 % 128
            com.ironsource.adqualitysdk.sdk.i.cy.f214 = r0
            int r7 = r7 % r2
        L58:
            r7 = 0
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.adqualitysdk.sdk.i.cy.m231(java.util.List):java.lang.Object");
    }

    /* JADX INFO: renamed from: 爫, reason: contains not printable characters */
    public static WebChromeClient m201(List<Object> list) {
        int i = f214 + 121;
        f211 = i % 128;
        WebChromeClient webChromeClient = kh.ｋ((WebView) cz.ﾇ(list, (i % 2 == 0 ? 'F' : 'L') != 'L' ? 1 : 0, WebView.class));
        int i2 = f211 + 77;
        f214 = i2 % 128;
        if ((i2 % 2 != 0 ? 'W' : 'B') == 'B') {
            return webChromeClient;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ףּ, reason: contains not printable characters */
    public static WebViewClient m202(List<Object> list) {
        int i = f214 + 119;
        f211 = i % 128;
        int i2 = i % 2;
        WebViewClient webViewClient = kh.ﾇ((WebView) cz.ﾇ(list, 0, WebView.class));
        int i3 = f211 + 55;
        f214 = i3 % 128;
        int i4 = i3 % 2;
        return webViewClient;
    }

    /* JADX INFO: renamed from: ﭖ, reason: contains not printable characters */
    public static Object m203(List<Object> list) {
        int i = f211 + 55;
        f214 = i % 128;
        int i2 = i % 2;
        ((jq) cz.ﾇ(list, 0, jq.class)).ﾒ();
        int i3 = f211 + 47;
        f214 = i3 % 128;
        if ((i3 % 2 != 0 ? ')' : '\'') == '\'') {
            return null;
        }
        int i4 = 3 / 0;
        return null;
    }

    /* JADX INFO: renamed from: ﭴ, reason: contains not printable characters */
    public static jq m204(List<Object> list) {
        WebView webView;
        String strM211;
        int i = f211 + 17;
        f214 = i % 128;
        if (i % 2 == 0) {
            webView = (WebView) cz.ﾇ(list, 0, WebView.class);
            strM211 = m211("Ղ䍠ꟳဣԣ썻Ꝯ鄲Ӝ셰ꔳ鍵ڕ", (Process.myTid() >> 22) + 1);
        } else {
            webView = (WebView) cz.ﾇ(list, 0, WebView.class);
            strM211 = m211("Ղ䍠ꟳဣԣ썻Ꝯ鄲Ӝ셰ꔳ鍵ڕ", 1 % (Process.myTid() / 95));
        }
        return jq.ﻐ(webView, strM211.intern());
    }

    /* JADX INFO: renamed from: ﭸ, reason: contains not printable characters */
    public static boolean m205(List<Object> list) {
        int i = f211 + 125;
        f214 = i % 128;
        boolean z = ka.ﾇ(!(i % 2 != 0) ? cz.ﾇ(list, 0, Object.class) : cz.ﾇ(list, 1, Object.class));
        int i2 = f214 + 27;
        f211 = i2 % 128;
        int i3 = i2 % 2;
        return z;
    }

    /* JADX INFO: renamed from: ﮉ, reason: contains not printable characters */
    public static Object m206(List<Object> list) {
        hg hgVar;
        int i = f211 + 33;
        f214 = i % 128;
        if ((i % 2 != 0 ? '#' : (char) 26) != 26) {
            hgVar = (hg) cz.ﾇ(list, 1, hg.class);
            if (hgVar == null) {
                return null;
            }
        } else {
            hgVar = (hg) cz.ﾇ(list, 0, hg.class);
            if (hgVar == null) {
                return null;
            }
        }
        Object obj = hgVar.ﻛ();
        int i2 = f214 + 71;
        f211 = i2 % 128;
        int i3 = i2 % 2;
        return obj;
    }

    /* JADX INFO: renamed from: ﮌ, reason: contains not printable characters */
    public static Object m207(List<Object> list) {
        int i = f211 + 125;
        f214 = i % 128;
        ((jq) (!(i % 2 != 0) ? cz.ﾇ(list, 0, jq.class) : cz.ﾇ(list, 1, jq.class))).ﻛ();
        int i2 = f214 + 101;
        f211 = i2 % 128;
        int i3 = i2 % 2;
        return null;
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    public final il m227(final cp cpVar, List<Object> list, final dr drVar) {
        final dt dtVar = (dt) cz.ﾇ(list, 0, dt.class);
        final ArrayList arrayList = new ArrayList();
        if ((list.size() > 1 ? (char) 20 : 'Y') != 'Y') {
            int i = f211 + 55;
            f214 = i % 128;
            int i2 = i % 2;
            arrayList.addAll((Collection) cz.ﾇ(list, 1, List.class));
        }
        if (dtVar != null) {
            return new il() { // from class: com.ironsource.adqualitysdk.sdk.i.cy.3
                /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
                public final void m250() {
                    arrayList.add(0, this);
                    dtVar.ﾒ(drVar, cpVar, arrayList);
                    arrayList.remove(0);
                }
            };
        }
        int i3 = f214 + 9;
        f211 = i3 % 128;
        int i4 = i3 % 2;
        return null;
    }

    /* JADX INFO: renamed from: ﱡ, reason: contains not printable characters */
    public final Object m221(final cp cpVar, List<Object> list, final dr drVar) {
        try {
            final dt dtVar = (dt) cz.ﾇ(list, 0, dt.class);
            final List list2 = cz.ﾇ(list, 1);
            final boolean zM216 = m216(list, 2);
            BroadcastReceiver broadcastReceiver = new BroadcastReceiver() { // from class: com.ironsource.adqualitysdk.sdk.i.cy.8
                /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
                public static /* synthetic */ void m259(AnonymousClass8 anonymousClass8, dt dtVar2, dr drVar2, cp cpVar2, List list3, Context context, Intent intent) {
                    dtVar2.ﾒ(drVar2, cpVar2, cy.m210(list3, new Object[]{anonymousClass8, context, intent}));
                }

                @Override // android.content.BroadcastReceiver
                public final void onReceive(final Context context, final Intent intent) {
                    if (zM216) {
                        dtVar.ﾒ(drVar, cpVar, cy.m210(list2, new Object[]{this, context, intent}));
                    } else {
                        s.ﻐ(new it() { // from class: com.ironsource.adqualitysdk.sdk.i.cy.8.5
                            /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
                            public final void m260() {
                                AnonymousClass8 anonymousClass8 = AnonymousClass8.this;
                                AnonymousClass8.m259(anonymousClass8, dtVar, drVar, cpVar, list2, context, intent);
                            }
                        });
                    }
                }
            };
            int i = f214 + 41;
            f211 = i % 128;
            if ((i % 2 == 0 ? '^' : 'I') == 'I') {
                return broadcastReceiver;
            }
            int i2 = 8 / 0;
            return broadcastReceiver;
        } catch (Exception e) {
            cq.ﻐ(cpVar.ﺙ(), m211("ᜭ쓽╺ࢍᝨ䓰◶覟ᚣ䚦⟣讆ᒰ䃫⇸趑\u12b7䋩⎨达Ⴏ䳽ⷵ膄Ả价\u2fe3莐Თ䣿⧿薍᪠䫨⯽螞", 1 - (ViewConfiguration.getWindowTouchSlop() >> 8)).intern(), e);
            return null;
        }
    }

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    public final Object m226(final cp cpVar, List<Object> list, final dr drVar) {
        try {
            final dt dtVar = (dt) cz.ﾇ(list, 0, dt.class);
            final List list2 = cz.ﾇ(list, 1);
            hk.d dVar = new hk.d() { // from class: com.ironsource.adqualitysdk.sdk.i.cy.15
                /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
                public final boolean m245(hk hkVar, View view, MotionEvent motionEvent) {
                    return dtVar.ﾒ(drVar, cpVar, cy.m210(list2, new Object[]{this, hkVar, view, motionEvent})).ﾇ();
                }
            };
            int i = f211 + 65;
            f214 = i % 128;
            int i2 = i % 2;
            return dVar;
        } catch (Exception e) {
            cq.ﻐ(cpVar.ﺙ(), m211("ᨶ獪撬\ue1f0ᩳ\uf367搠惢᮸\uf131昵拻ᦫ\uf77c怮擬ᾬ\uf57e找曗ᶯﭠ氵棒Ꮄ凌温櫬ᆽ･栆泼ឡﵽ樫滿ᖳ\ue347", 1 - TextUtils.getOffsetAfter("", 0)).intern(), e);
            return null;
        }
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public final Object m232(final cp cpVar, List<Object> list, final dr drVar) {
        try {
            final dt dtVar = (dt) cz.ﾇ(list, 0, dt.class);
            final List list2 = cz.ﾇ(list, 1);
            hc.d dVar = new hc.d() { // from class: com.ironsource.adqualitysdk.sdk.i.cy.9
                /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
                public final void m261(hc hcVar, View view) {
                    dtVar.ﾒ(drVar, cpVar, cy.m210(list2, new Object[]{this, hcVar, view}));
                }
            };
            int i = f211 + 21;
            f214 = i % 128;
            if (i % 2 == 0) {
                return dVar;
            }
            throw null;
        } catch (Exception e) {
            cq.ﻐ(cpVar.ﺙ(), m211("\ud95bꃑ耨\uffd0\ud91e⃜肤绂\ud8d5⊊花糛\udac6Ⓡ蒪竌\udcc1⛅蛺磷\udec2⣛袱盲탙⫹誮瓐틐ⳝ貂狜퓌⻆躯烟훞ー", -MotionEvent.axisFromString("")).intern(), e);
            return null;
        }
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public final Object m233(final cp cpVar, List<Object> list, final dr drVar) {
        try {
            final dt dtVar = (dt) cz.ﾇ(list, 0, dt.class);
            final List list2 = cz.ﾇ(list, 1);
            hd.e eVar = new hd.e() { // from class: com.ironsource.adqualitysdk.sdk.i.cy.13
                /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
                public final boolean m242(hd hdVar, MediaPlayer mediaPlayer, int i, int i2) {
                    return dtVar.ﾒ(drVar, cpVar, cy.m210(list2, new Object[]{this, hdVar, mediaPlayer, Integer.valueOf(i), Integer.valueOf(i2)})).ﾇ();
                }
            };
            int i = f214 + 79;
            f211 = i % 128;
            int i2 = i % 2;
            return eVar;
        } catch (Exception e) {
            cq.ﻐ(cpVar.ﺙ(), m214((byte) (TextUtils.lastIndexOf("", '0', 0) + 40), "\u0001\u0002\u0002\u0003\u0002\u0004\u0005\u0002\u0000\u000b\b\t\n\u000b\u0005\t\u0000\u0011\t\u0007\u000e\u000f\t\f\u0000\u0002\u000f\n\u000f\u000b\u0014\u0000\u0014\u0007\u0013\b\u0003\u000b\u0000\u0002", View.MeasureSpec.getMode(0) + 40).intern(), e);
            return null;
        }
    }

    /* JADX INFO: renamed from: ﮐ, reason: contains not printable characters */
    public final Object m218(List<Object> list) {
        MediaPlayer mediaPlayer = (MediaPlayer) cz.ﾇ(list, 0, MediaPlayer.class);
        final hd.e eVar = (hd.e) cz.ﾇ(list, 1, hd.e.class);
        if ((m216(list, 2) ? (char) 4 : '6') != '6') {
            jx.ﻛ(mediaPlayer, eVar);
            int i = f211 + 1;
            f214 = i % 128;
            int i2 = i % 2;
        } else {
            jx.ﻛ(mediaPlayer, new hd.e() { // from class: com.ironsource.adqualitysdk.sdk.i.cy.7
                /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
                public final boolean m257(final hd hdVar, final MediaPlayer mediaPlayer2, final int i3, final int i4) {
                    s.ﻐ(new it() { // from class: com.ironsource.adqualitysdk.sdk.i.cy.7.2
                        /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
                        public final void m258() {
                            eVar.ﻛ(hdVar, mediaPlayer2, i3, i4);
                        }
                    });
                    return false;
                }
            });
        }
        int i3 = f214 + 39;
        f211 = i3 % 128;
        int i4 = i3 % 2;
        return null;
    }

    /* JADX INFO: renamed from: ﻏ, reason: contains not printable characters */
    public final Object m225(List<Object> list) {
        int i = f211 + 47;
        f214 = i % 128;
        int i2 = i % 2;
        MediaPlayer mediaPlayer = (MediaPlayer) cz.ﾇ(list, 0, MediaPlayer.class);
        final hf.c cVar = (hf.c) cz.ﾇ(list, 1, hf.c.class);
        if (!(m216(list, 2) ? false : true)) {
            int i3 = f211 + 49;
            f214 = i3 % 128;
            int i4 = i3 % 2;
            jx.ﻛ(mediaPlayer, cVar);
        } else {
            jx.ﻛ(mediaPlayer, new hf.c() { // from class: com.ironsource.adqualitysdk.sdk.i.cy.4
                /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
                public final void m251(final hf hfVar, final MediaPlayer mediaPlayer2) {
                    s.ﻐ(new it() { // from class: com.ironsource.adqualitysdk.sdk.i.cy.4.2
                        /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
                        public final void m252() {
                            cVar.ﾒ(hfVar, mediaPlayer2);
                        }
                    });
                }
            });
            int i5 = f214 + 59;
            f211 = i5 % 128;
            int i6 = i5 % 2;
        }
        int i7 = f214 + 31;
        f211 = i7 % 128;
        int i8 = i7 % 2;
        return null;
    }

    /* JADX INFO: renamed from: ﱟ, reason: contains not printable characters */
    public final Object m220(List<Object> list) {
        int i = f211 + 101;
        f214 = i % 128;
        int i2 = i % 2;
        MediaPlayer mediaPlayer = (MediaPlayer) cz.ﾇ(list, 0, MediaPlayer.class);
        final hj.a aVar = (hj.a) cz.ﾇ(list, 1, hj.a.class);
        if ((m216(list, 2) ? (char) 17 : 'K') != 17) {
            jx.ﾇ(mediaPlayer, new hj.a() { // from class: com.ironsource.adqualitysdk.sdk.i.cy.2
                /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
                public final void m248(final hj hjVar, final MediaPlayer mediaPlayer2) {
                    s.ﻐ(new it() { // from class: com.ironsource.adqualitysdk.sdk.i.cy.2.5
                        /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
                        public final void m249() {
                            aVar.ﾒ(hjVar, mediaPlayer2);
                        }
                    });
                }
            });
        } else {
            jx.ﾇ(mediaPlayer, aVar);
        }
        int i3 = f211 + 23;
        f214 = i3 % 128;
        if (i3 % 2 == 0) {
            return null;
        }
        throw null;
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0047 */
    /* JADX WARN: Code duplicated, block: B:16:0x0050 */
    /* JADX INFO: renamed from: ﺙ, reason: contains not printable characters */
    public final Object m223(List<Object> list) {
        MediaPlayer mediaPlayer;
        final he.a aVar;
        int i = f214 + 69;
        f211 = i % 128;
        if (i % 2 != 0) {
            mediaPlayer = (MediaPlayer) cz.ﾇ(list, 0, MediaPlayer.class);
            aVar = (he.a) cz.ﾇ(list, 1, he.a.class);
            if (!m216(list, 2)) {
                jx.ﻛ(mediaPlayer, new he.a() { // from class: com.ironsource.adqualitysdk.sdk.i.cy.6
                    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
                    public final void m255(final he heVar, final MediaPlayer mediaPlayer2) {
                        s.ﻐ(new it() { // from class: com.ironsource.adqualitysdk.sdk.i.cy.6.5
                            /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
                            public final void m256() {
                                aVar.ﻛ(heVar, mediaPlayer2);
                            }
                        });
                    }
                });
            } else {
                jx.ﻛ(mediaPlayer, aVar);
            }
        } else {
            mediaPlayer = (MediaPlayer) cz.ﾇ(list, 0, MediaPlayer.class);
            aVar = (he.a) cz.ﾇ(list, 0, he.a.class);
            if ((m216(list, 4) ? ')' : 'Y') != ')') {
                jx.ﻛ(mediaPlayer, new he.a() { // from class: com.ironsource.adqualitysdk.sdk.i.cy.6
                    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
                    public final void m255(final he heVar, final MediaPlayer mediaPlayer2) {
                        s.ﻐ(new it() { // from class: com.ironsource.adqualitysdk.sdk.i.cy.6.5
                            /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
                            public final void m256() {
                                aVar.ﻛ(heVar, mediaPlayer2);
                            }
                        });
                    }
                });
            } else {
                jx.ﻛ(mediaPlayer, aVar);
            }
        }
        int i2 = f214 + 111;
        f211 = i2 % 128;
        int i3 = i2 % 2;
        return null;
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    public final Object m229(List<Object> list) {
        int i = f214 + 77;
        f211 = i % 128;
        int i2 = i % 2;
        View view = (View) cz.ﾇ(list, 0, View.class);
        final hk.d dVar = (hk.d) cz.ﾇ(list, 1, hk.d.class);
        if (m216(list, 2)) {
            jx.ﻐ(view, dVar);
            int i3 = f211 + 115;
            f214 = i3 % 128;
            int i4 = i3 % 2;
        } else {
            jx.ﻐ(view, new hk.d() { // from class: com.ironsource.adqualitysdk.sdk.i.cy.14
                /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
                public final boolean m243(final hk hkVar, final View view2, final MotionEvent motionEvent) {
                    s.ﻐ(new it() { // from class: com.ironsource.adqualitysdk.sdk.i.cy.14.3
                        /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
                        public final void m244() {
                            dVar.ﾒ(hkVar, view2, motionEvent);
                        }
                    });
                    return false;
                }
            });
        }
        int i5 = f214 + 65;
        f211 = i5 % 128;
        if ((i5 % 2 == 0 ? '-' : '`') != '-') {
            return null;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private static List<Object> m215(List<Object> list, Object... objArr) {
        ArrayList arrayList = new ArrayList(Arrays.asList(objArr));
        if (list != null) {
            int i = f214 + 81;
            f211 = i % 128;
            int i2 = i % 2;
            arrayList.addAll(list);
        }
        int i3 = f211 + 97;
        f214 = i3 % 128;
        if (!(i3 % 2 != 0)) {
            return arrayList;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    public final Object m230(final cp cpVar, List<Object> list, final dr drVar) {
        try {
            final dt dtVar = (dt) cz.ﾇ(list, 0, dt.class);
            final List list2 = cz.ﾇ(list, 1);
            hf.c cVar = new hf.c() { // from class: com.ironsource.adqualitysdk.sdk.i.cy.11
                /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
                public final void m239(hf hfVar, MediaPlayer mediaPlayer) {
                    dtVar.ﾒ(drVar, cpVar, cy.m210(list2, new Object[]{this, hfVar, mediaPlayer}));
                }
            };
            int i = f214 + 21;
            f211 = i % 128;
            int i2 = i % 2;
            return cVar;
        } catch (Exception e) {
            cq.ﻐ(cpVar.ﺙ(), m211("扉眻㥚媮戌\uf736㧖\udbbc揇\uf560㯃\ud9a5懔\uf32d㷘\udfb2染\uf12f㾈\udd92旜Ｐ㇝펢毵ﴼ㏑톾槄אַ㗳\ud7a5濽浪㟝햿淈\ue716⧡쮗珙\ue509⯳즃燴\ue302ⷩ쾉", -TextUtils.lastIndexOf("", '0', 0, 0)).intern(), e);
            return null;
        }
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private static boolean m216(List<Object> list, int i) {
        if ((list.size() > i ? (char) 1 : (char) 16) != 16) {
            int i2 = f214 + 15;
            f211 = i2 % 128;
            int i3 = i2 % 2;
            Boolean bool = (Boolean) cz.ﾇ(list, i, Boolean.class);
            if (i3 == 0) {
                bool.booleanValue();
                throw null;
            }
            if ((bool.booleanValue() ? 'K' : '\r') == 'K') {
                int i4 = f214 + 99;
                f211 = i4 % 128;
                if (i4 % 2 != 0) {
                    return true;
                }
                throw null;
            }
        }
        int i5 = f214 + 71;
        f211 = i5 % 128;
        int i6 = i5 % 2;
        return false;
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private static String m214(byte b, String str, int i) {
        String str2;
        Object charArray = str;
        if (str != null) {
            charArray = str.toCharArray();
        }
        char[] cArr = (char[]) charArray;
        synchronized (i.ﻏ) {
            char[] cArr2 = f213;
            char c = f212;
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

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private static String m211(String str, int i) {
        String str2;
        Object charArray = str;
        if (str != null) {
            charArray = str.toCharArray();
        }
        char[] cArr = (char[]) charArray;
        synchronized (f.ﾒ) {
            char[] cArr2 = f.ﾒ(f215, cArr, i);
            f.ﾇ = 4;
            while (true) {
                int i2 = f.ﾇ;
                if (i2 < cArr2.length) {
                    f.ﻛ = i2 - 4;
                    int i3 = f.ﾇ;
                    cArr2[i3] = (char) (((long) (cArr2[i3] ^ cArr2[i3 % 4])) ^ (((long) f.ﻛ) * f215));
                    f.ﾇ++;
                } else {
                    str2 = new String(cArr2, 4, cArr2.length - 4);
                }
            }
        }
        return str2;
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    public final Object m228(final cp cpVar, List<Object> list) {
        final String simpleName;
        int i = f214 + 105;
        f211 = i % 128;
        int i2 = i % 2;
        Class cls = (Class) cz.ﾇ(list, 0, Class.class);
        Object obj = cz.ﾇ(list, 1, Object.class);
        final boolean zBooleanValue = (list.size() > 2 ? 'G' : '%') == 'G' ? ((Boolean) cz.ﾇ(list, 2, Boolean.class)).booleanValue() : false;
        if ((list.size() > 3 ? 'W' : '^') != '^') {
            simpleName = (String) cz.ﾇ(list, 3, String.class);
            int i3 = f211 + 17;
            f214 = i3 % 128;
            int i4 = i3 % 2;
        } else {
            simpleName = cls.getSimpleName();
        }
        return ka.ﾒ(cls, obj, new ka.e() { // from class: com.ironsource.adqualitysdk.sdk.i.cy.10

            /* JADX INFO: renamed from: ﱟ, reason: contains not printable characters */
            private static int f232 = 0;

            /* JADX INFO: renamed from: ﻏ, reason: contains not printable characters */
            private static int f233 = 1;

            /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
            private static char[] f234 = {23, 128, 278, 301, 299, 299, 260, 255, 294, 301, 301, 296, 293, 294, 293, 254, 16, ' ', 'G', 'n', 'G', 'B', 'i', 'k', 'n', 'l', 'i', 'A', 137, 144, 139, 135, 'c', 'f', 136, 134};

            /* JADX WARN: Code duplicated, block: B:17:0x0020 */
            /* JADX WARN: Code duplicated, block: B:19:0x0051 */
            /* JADX WARN: Code duplicated, block: B:20:0x0056 */
            /* JADX WARN: Code duplicated, block: B:23:0x006c */
            /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
            public final void m238(Object obj2, Method method, Object[] objArr) {
                List arrayList;
                List listM210;
                ArrayList arrayList2;
                int i5 = f233 + 77;
                f232 = i5 % 128;
                try {
                    if (!(i5 % 2 == 0)) {
                        int i6 = 47 / 0;
                        if (method != null) {
                            StringBuilder sb = new StringBuilder();
                            sb.append(simpleName);
                            sb.append(m237(false, new int[]{0, 1, 0, 0}, "\u0000").intern());
                            sb.append(method.getName());
                            String string = sb.toString();
                            hg hgVar = (hg) obj2;
                            if (objArr != null) {
                                arrayList = Arrays.asList(objArr);
                            } else {
                                arrayList = new ArrayList();
                            }
                            listM210 = cy.m210(arrayList, new Object[]{hgVar});
                            arrayList2 = new ArrayList();
                            if (zBooleanValue) {
                                int i7 = f232 + 113;
                                f233 = i7 % 128;
                                int i8 = i7 % 2;
                                arrayList2.add(listM210);
                                int i9 = f232 + 97;
                                f233 = i9 % 128;
                                int i10 = i9 % 2;
                                listM210 = arrayList2;
                            }
                            cpVar.ﱡ().ﾇ(string, listM210);
                        }
                    } else if (method != null) {
                        StringBuilder sb2 = new StringBuilder();
                        sb2.append(simpleName);
                        sb2.append(m237(false, new int[]{0, 1, 0, 0}, "\u0000").intern());
                        sb2.append(method.getName());
                        String string2 = sb2.toString();
                        hg hgVar2 = (hg) obj2;
                        if (objArr != null) {
                            arrayList = Arrays.asList(objArr);
                        } else {
                            arrayList = new ArrayList();
                        }
                        listM210 = cy.m210(arrayList, new Object[]{hgVar2});
                        arrayList2 = new ArrayList();
                        if (zBooleanValue) {
                            int i11 = f232 + 113;
                            f233 = i11 % 128;
                            int i12 = i11 % 2;
                            arrayList2.add(listM210);
                            int i13 = f232 + 97;
                            f233 = i13 % 128;
                            int i14 = i13 % 2;
                            listM210 = arrayList2;
                        }
                        cpVar.ﱡ().ﾇ(string2, listM210);
                    }
                    int i15 = f232 + 125;
                    f233 = i15 % 128;
                    if (i15 % 2 != 0) {
                        return;
                    }
                    int i16 = 18 / 0;
                } catch (Exception e) {
                    String str = cpVar.ﺙ();
                    StringBuilder sb3 = new StringBuilder();
                    sb3.append(m237(false, new int[]{1, 15, 187, 0}, "\u0000\u0001\u0000\u0001\u0001\u0000\u0001\u0001\u0000\u0001\u0000\u0000\u0001\u0001\u0001").intern());
                    sb3.append(method.getName());
                    sb3.append(m237(true, new int[]{16, 11, 0, 1}, "\u0000\u0000\u0000\u0001\u0001\u0000\u0001\u0001\u0000\u0001\u0000").intern());
                    sb3.append(simpleName);
                    sb3.append(m237(true, new int[]{27, 9, 29, 6}, "\u0000\u0001\u0001\u0000\u0001\u0000\u0000\u0001\u0001").intern());
                    cq.ﻐ(str, sb3.toString(), e);
                }
            }

            /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
            private static String m237(boolean z, int[] iArr, String str) throws UnsupportedEncodingException {
                String str2;
                Object bytes = str;
                if (str != null) {
                    bytes = str.getBytes("ISO-8859-1");
                }
                byte[] bArr = (byte[]) bytes;
                synchronized (h.ﾒ) {
                    int i5 = iArr[0];
                    int i6 = iArr[1];
                    int i7 = iArr[2];
                    int i8 = iArr[3];
                    char[] cArr = new char[i6];
                    System.arraycopy(f234, i5, cArr, 0, i6);
                    if (bArr != null) {
                        char[] cArr2 = new char[i6];
                        h.ﾇ = 0;
                        char c = 0;
                        while (true) {
                            int i9 = h.ﾇ;
                            if (i9 >= i6) {
                                break;
                            }
                            if (bArr[i9] == 1) {
                                cArr2[i9] = (char) (((cArr[i9] << 1) + 1) - c);
                            } else {
                                cArr2[i9] = (char) ((cArr[i9] << 1) - c);
                            }
                            c = cArr2[i9];
                            h.ﾇ = i9 + 1;
                        }
                        cArr = cArr2;
                    }
                    if (i8 > 0) {
                        char[] cArr3 = new char[i6];
                        System.arraycopy(cArr, 0, cArr3, 0, i6);
                        int i10 = i6 - i8;
                        System.arraycopy(cArr3, 0, cArr, i10, i8);
                        System.arraycopy(cArr3, i8, cArr, 0, i10);
                    }
                    if (z) {
                        char[] cArr4 = new char[i6];
                        h.ﾇ = 0;
                        while (true) {
                            int i11 = h.ﾇ;
                            if (i11 >= i6) {
                                break;
                            }
                            cArr4[i11] = cArr[(i6 - i11) - 1];
                            h.ﾇ = i11 + 1;
                        }
                        cArr = cArr4;
                    }
                    if (i7 > 0) {
                        h.ﾇ = 0;
                        while (true) {
                            int i12 = h.ﾇ;
                            if (i12 >= i6) {
                                break;
                            }
                            cArr[i12] = (char) (cArr[i12] - iArr[2]);
                            h.ﾇ = i12 + 1;
                        }
                    }
                    str2 = new String(cArr);
                }
                return str2;
            }
        });
    }
}
