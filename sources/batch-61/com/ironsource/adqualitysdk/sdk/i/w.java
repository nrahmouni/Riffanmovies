package com.ironsource.adqualitysdk.sdk.i;

import android.graphics.Color;
import android.graphics.ImageFormat;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.webkit.WebView;
import com.safedk.android.internal.partials.IronSourceVideoBridge;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.WeakHashMap;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public abstract class w<T> extends x<WebView, T> {

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private iq f79;

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private ab f81;

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private Map<T, ab> f82 = new WeakHashMap();

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private w<T>.e f80 = new e();

    public class e {

        /* JADX INFO: renamed from: ﭴ, reason: contains not printable characters */
        private boolean f93;

        /* JADX INFO: renamed from: ﮐ, reason: contains not printable characters */
        private boolean f94;

        /* JADX INFO: renamed from: ﱟ, reason: contains not printable characters */
        private boolean f95;

        /* JADX INFO: renamed from: ﱡ, reason: contains not printable characters */
        private boolean f96;

        /* JADX INFO: renamed from: ﺙ, reason: contains not printable characters */
        private boolean f97;

        /* JADX INFO: renamed from: ﻏ, reason: contains not printable characters */
        private boolean f98;

        /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
        private boolean f99;

        /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
        private String f100;

        /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
        private boolean f101;

        /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
        public List<String> f102 = new ArrayList();

        /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
        private List<String> f103;

        /* JADX INFO: renamed from: ﱟ, reason: contains not printable characters */
        public final w<T>.e m100(boolean z) {
            this.f98 = z;
            return this;
        }

        /* JADX INFO: renamed from: ﱡ, reason: contains not printable characters */
        public final w<T>.e m101(boolean z) {
            this.f94 = z;
            return this;
        }

        /* JADX INFO: renamed from: ﺙ, reason: contains not printable characters */
        public final w<T>.e m102(boolean z) {
            this.f93 = z;
            return this;
        }

        /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
        public final w<T>.e m103(boolean z) {
            this.f96 = z;
            return this;
        }

        /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
        public final w<T>.e m105(boolean z) {
            this.f95 = z;
            return this;
        }

        /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
        public final w<T>.e m106(String str) {
            this.f100 = str;
            return this;
        }

        /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
        public final w<T>.e m109(boolean z) {
            this.f97 = z;
            return this;
        }

        /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
        public final w<T>.e m110(boolean z) {
            this.f99 = z;
            return this;
        }

        /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
        public final w<T>.e m104(List<String> list) {
            if (list != null) {
                this.f102 = list;
            }
            return this;
        }

        /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
        public final w<T>.e m107(List<String> list) {
            this.f103 = list;
            return this;
        }

        /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
        public final w<T>.e m108(boolean z) {
            this.f101 = z;
            return this;
        }
    }

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    public void m80(T t, String str) {
        m84(IronSourceVideoBridge.jsonObjectInit(), (Object) t, str);
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    public abstract p<WebView, T> m81();

    @Override // com.ironsource.adqualitysdk.sdk.i.p
    /* JADX INFO: renamed from: ｋ */
    public final /* synthetic */ void mo14(JSONObject jSONObject, Object obj, Object obj2) {
        super.ﻐ(jSONObject, (WebView) obj, obj2);
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public abstract View m85(T t);

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public abstract ab m86();

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public abstract void m88(T t, List<WebView> list);

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public void m76(T t, List<WebView> list) {
        (((e) this.f80).f98 ? this.f82.get(t) : this.f81).ｋ(list);
        if (((e) this.f80).f101) {
            (((e) this.f80).f98 ? this.f82.get(t) : this.f81).ﾇ(Integer.toHexString(list.get(0).hashCode()));
        }
    }

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    public void m79(T t) {
        ﻛ(IronSourceVideoBridge.jsonObjectInit(), (((e) this.f80).f98 ? this.f82.get(t) : this.f81).ﾒ(), t);
    }

    public w(iq iqVar) {
        this.f79 = iqVar;
    }

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    public final void m83(w<T>.e eVar) {
        this.f80 = eVar;
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public final void m87(iq iqVar) {
        this.f79 = iqVar;
    }

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    public final void m84(final JSONObject jSONObject, final T t, String str) {
        ab abVarM86;
        boolean z = ((e) this.f80).f99 && !TextUtils.isEmpty(((e) this.f80).f100);
        if (((e) this.f80).f98) {
            abVarM86 = this.f82.get(t);
        } else {
            abVarM86 = this.f81;
        }
        if (abVarM86 == null) {
            abVarM86 = m86();
            if (((e) this.f80).f98) {
                this.f82.put(t, abVarM86);
            } else {
                this.f81 = abVarM86;
            }
            abVarM86.ﾇ(m81());
        }
        abVarM86.ﻛ();
        abVarM86.ｋ(((e) this.f80).f100, ((e) this.f80).f103, z, ((e) this.f80).f96, ((e) this.f80).f94);
        abVarM86.ﾇ(str);
        if (!((e) this.f80).f95) {
            super.ｋ(jSONObject, (Object) null, t);
            return;
        }
        ArrayList arrayList = new ArrayList();
        m88(t, arrayList);
        List arrayList2 = new ArrayList();
        iq iqVar = this.f79;
        if (iqVar != null) {
            arrayList2 = iqVar.ｋ(t);
        }
        final List<WebView> list = ju.ﾒ(arrayList, arrayList2);
        if (list.isEmpty() || ((e) this.f80).f97) {
            View viewM85 = m85(t);
            if (viewM85 != null) {
                viewM85.addOnLayoutChangeListener(new View.OnLayoutChangeListener() { // from class: com.ironsource.adqualitysdk.sdk.i.w.2

                    /* JADX INFO: renamed from: ﱡ, reason: contains not printable characters */
                    private static int f83 = 1;

                    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
                    private static int f85;

                    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
                    private static char[] f84 = {9414, 25138, 43362, 61625, 16367, 17664, 35928, 52116, 4829, 22545, 59143, 11881, 30108, 48378, 64012, 333, 18588, 38866, 56588, 19589, 2677, 49468, 39162, 22446, 11523, 58371, 41951, 31448, 12368, 36712, 17921, 7669, 54434, 37453, 26908, 8388, 65460, 46422, 3172, 52002, 33524, 22975};

                    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
                    private static long f86 = 4886772979458262727L;

                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // android.view.View.OnLayoutChangeListener
                    public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
                        try {
                            ArrayList arrayList3 = new ArrayList();
                            w.this.m88(t, arrayList3);
                            if (!arrayList3.isEmpty()) {
                                int i9 = f85 + 21;
                                f83 = i9 % 128;
                                int i10 = i9 % 2;
                                View viewM86 = w.this.m85(t);
                                if (viewM86 != null) {
                                    int i11 = f85 + 39;
                                    f83 = i11 % 128;
                                    if ((i11 % 2 == 0 ? '[' : '7') != '7') {
                                        boolean unused = w.this.f80.f97;
                                        throw null;
                                    }
                                    if (!w.this.f80.f97) {
                                        viewM86.removeOnLayoutChangeListener(this);
                                    }
                                }
                                w.this.m76(t, arrayList3);
                                w.this.ﾒ(IronSourceVideoBridge.jsonObjectInit(), arrayList3.get(0), t);
                            }
                            int i12 = f83 + 69;
                            f85 = i12 % 128;
                            if ((i12 % 2 != 0 ? (char) 31 : ']') != 31) {
                                return;
                            }
                            int i13 = 25 / 0;
                        } catch (Throwable th) {
                            kb.ﾇ(m89(ViewConfiguration.getDoubleTapTimeout() >> 16, (char) (Color.argb(0, 0, 0, 0) + 9344), 18 - ImageFormat.getBitsPerPixel(0)).intern(), m89(TextUtils.getOffsetAfter("", 0) + 19, (char) (19648 - KeyEvent.normalizeMetaState(0)), 23 - TextUtils.indexOf("", "", 0)).intern(), th, false);
                        }
                    }

                    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
                    private static String m89(int i, char c, int i2) {
                        String str2;
                        synchronized (a.f21) {
                            char[] cArr = new char[i2];
                            a.f22 = 0;
                            while (true) {
                                int i3 = a.f22;
                                if (i3 < i2) {
                                    cArr[i3] = (char) ((((long) f84[i + i3]) ^ (((long) i3) * f86)) ^ ((long) c));
                                    a.f22 = i3 + 1;
                                } else {
                                    str2 = new String(cArr);
                                }
                            }
                        }
                        return str2;
                    }
                });
            }
            if (list.isEmpty()) {
                super.ｋ(jSONObject, (Object) null, t);
                return;
            }
        }
        if (!((e) this.f80).f93) {
            m76(t, list);
            super.ｋ(jSONObject, list.get(0), t);
        } else {
            s.m52().post(new Runnable() { // from class: com.ironsource.adqualitysdk.sdk.i.w.4
                @Override // java.lang.Runnable
                public final void run() {
                    w.this.m76(t, list);
                    w.super.ｋ(jSONObject, (WebView) list.get(0), t);
                }
            });
        }
    }

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    public final String m82(T t) {
        ab abVar;
        if (((e) this.f80).f98) {
            abVar = this.f82.get(t);
        } else {
            abVar = this.f81;
        }
        return abVar.ｋ(t);
    }
}
