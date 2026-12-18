package com.ironsource.adqualitysdk.sdk.i;

import android.app.Activity;
import android.os.Handler;
import android.os.Looper;
import android.view.Choreographer;
import java.io.UnsupportedEncodingException;
import java.util.HashMap;
import java.util.Iterator;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class jc {

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private static jc f28;

    /* JADX INFO: renamed from: ﱡ, reason: contains not printable characters */
    private jf f29;

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private boolean f30;

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private Choreographer.FrameCallback f33;

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private HashMap<il, it> f32 = new HashMap<>();

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private Handler f31 = new Handler(Looper.getMainLooper());

    /* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.jc$5, reason: invalid class name */
    public class AnonymousClass5 extends it {
        public AnonymousClass5() {
        }

        /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
        public final void m84() {
            if (jc.this.f29 == null) {
                jc.this.f29 = new jf() { // from class: com.ironsource.adqualitysdk.sdk.i.jc.5.4
                    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
                    public final void m85(Activity activity) {
                        s.ﻐ(new it() { // from class: com.ironsource.adqualitysdk.sdk.i.jc.5.4.4
                            /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
                            public final void m88() {
                                jc.m74(jc.this);
                            }
                        });
                    }

                    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
                    public final void m86(Activity activity) {
                        s.ﻐ(new it() { // from class: com.ironsource.adqualitysdk.sdk.i.jc.5.4.3
                            /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
                            public final void m87() {
                                final jc jcVar = jc.this;
                                s.ﻐ(new it() { // from class: com.ironsource.adqualitysdk.sdk.i.jc.2
                                    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
                                    public final void m80() {
                                        jc.m65(jc.this);
                                    }
                                });
                            }
                        });
                    }
                };
                jc.this.f31.post(new it() { // from class: com.ironsource.adqualitysdk.sdk.i.jc.5.5
                    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
                    public final void m89() {
                        ji.m91().m94(jc.this.f29);
                        s.ﻐ(new it() { // from class: com.ironsource.adqualitysdk.sdk.i.jc.5.5.4
                            /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
                            public final void m90() {
                                jc.m74(jc.this);
                            }
                        });
                    }
                });
            }
        }
    }

    /* JADX INFO: renamed from: ﱟ, reason: contains not printable characters */
    public static /* synthetic */ boolean m65(jc jcVar) {
        jcVar.f30 = false;
        return false;
    }

    /* JADX INFO: renamed from: ﱡ, reason: contains not printable characters */
    public static /* synthetic */ HashMap m66(jc jcVar) {
        return new HashMap(jcVar.f32);
    }

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    public static synchronized jc m67() {
        if (f28 == null) {
            f28 = new jc();
        }
        return f28;
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public static /* synthetic */ void m74(jc jcVar) {
        if (jcVar.f30 || new HashMap(jcVar.f32).isEmpty()) {
            return;
        }
        jcVar.f30 = true;
        s.ﻐ(new it() { // from class: com.ironsource.adqualitysdk.sdk.i.jc.1
            /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
            public final void m78() {
                if (!jc.this.f30) {
                    jc.this.f33 = null;
                    return;
                }
                HashMap mapM66 = jc.m66(jc.this);
                Iterator it = mapM66.keySet().iterator();
                while (it.hasNext()) {
                    jc.this.f31.post((Runnable) mapM66.get((il) it.next()));
                }
                if (jc.this.f33 == null) {
                    jc.this.f33 = new Choreographer.FrameCallback() { // from class: com.ironsource.adqualitysdk.sdk.i.jc.1.2

                        /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
                        private static int f35 = 1;

                        /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
                        private static int f36;

                        /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
                        private static char[] f37 = {' ', 'R', 'Z', 'c', 'k', 'f', 'j', 'n', 'v', 'f', 'K', 'G', '3', 'c', 'e', 'j', 'h', 'd', 'B', 'B', 'i', 'Z', '\\', 'i', 'g', 'i'};

                        /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
                        private static String m79(boolean z, int[] iArr, String str) throws UnsupportedEncodingException {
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
                                System.arraycopy(f37, i, cArr, 0, i2);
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

                        @Override // android.view.Choreographer.FrameCallback
                        public final void doFrame(long j) {
                            int i = f36 + 97;
                            f35 = i % 128;
                            try {
                                if ((i % 2 == 0 ? (char) 21 : 'E') != 'E') {
                                    s.ﾒ(this);
                                    throw null;
                                }
                                s.ﾒ(this);
                                int i2 = f36 + 93;
                                f35 = i2 % 128;
                                int i3 = i2 % 2;
                            } catch (Throwable th) {
                                n.ﻛ(m79(false, new int[]{0, 12, 0, 0}, "\u0001\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0001\u0000\u0001\u0001").intern(), m79(false, new int[]{12, 14, 0, 0}, "\u0000\u0001\u0000\u0001\u0001\u0001\u0000\u0000\u0001\u0001\u0000\u0001\u0001\u0001").intern(), th, false);
                            }
                        }
                    };
                }
                Choreographer.getInstance().postFrameCallback(jc.this.f33);
            }
        });
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    public final void m75(final il ilVar) {
        s.ﻐ(new it() { // from class: com.ironsource.adqualitysdk.sdk.i.jc.3
            /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
            public final void m81() {
                jc.this.f32.remove(ilVar);
            }
        });
    }

    private jc() {
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public final synchronized void m76() {
        s.ﻐ(new AnonymousClass5());
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public final void m77(final il ilVar) {
        s.ﻐ(new it() { // from class: com.ironsource.adqualitysdk.sdk.i.jc.4
            /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
            public final void m82() {
                jc.this.f32.put(ilVar, new it() { // from class: com.ironsource.adqualitysdk.sdk.i.jc.4.4
                    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
                    public final void m83() {
                        ilVar.ｋ();
                    }
                });
                jc.m74(jc.this);
            }
        });
    }
}
