package com.ironsource.adqualitysdk.sdk.i;

import android.app.Activity;
import android.content.Context;
import android.graphics.Color;
import android.graphics.ImageFormat;
import android.media.AudioTrack;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Process;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.Gravity;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import com.leaf.library.R$styleable;
import com.safedk.android.internal.partials.IronSourceVideoBridge;
import java.io.UnsupportedEncodingException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.PriorityQueue;
import java.util.UUID;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public final class ai {

    /* JADX INFO: renamed from: リ, reason: contains not printable characters */
    private static short[] f71 = null;

    /* JADX INFO: renamed from: ヮ, reason: contains not printable characters */
    private static int f72 = 0;

    /* JADX INFO: renamed from: ヶ, reason: contains not printable characters */
    private static byte[] f73 = {-67, 36, 47, -51, -9, -52, 45, 45, 34, -35, 38, -48, 39, -45, -39, -60, 8, -64, 63, -37, -12, 8, 36, -108, 105, -34, -110, 117, -40, 38, -37, -10, 7, -43, -43, -47, -48, -16, 48, 63, -39, 71, 115, -86, -32, 63, -28, -123, -89, -19, -126, -81, -17, 51, -26, 49, 72, 125, 39, 69, 48, 39, 58, -39, -115, 29, -22, 120, 53, 43, 69, 35, 35, 65, 25, -9, 36, -58, -49, 45, -41, 39, 22, -49, 26, 121, 90, -61, -113, 110, -55, 27, -56, -21, -109, -68, -100, -99, -105, -106, -56, -108, 13, -113, -111, -51, -97, -106, -55, -65, -105, -110, -66, 81, 1, -66, -65, -112, 86, -17, -67, -106, -117, -83, -93, 87, -5, -69, -105, -105, -58, -117, -94, 0, 0, 0, 0, 0, 0, 0, 0};

    /* JADX INFO: renamed from: 丫, reason: contains not printable characters */
    private static int f74 = 150247227;

    /* JADX INFO: renamed from: 乁, reason: contains not printable characters */
    private static int f75 = 1;

    /* JADX INFO: renamed from: 爫, reason: contains not printable characters */
    private static long f76 = -3754559011066112028L;

    /* JADX INFO: renamed from: טּ, reason: contains not printable characters */
    private static int f77 = 10;

    /* JADX INFO: renamed from: ףּ, reason: contains not printable characters */
    private static int f78 = -358631162;

    /* JADX INFO: renamed from: ﬤ, reason: contains not printable characters */
    private String f79;

    /* JADX INFO: renamed from: סּ, reason: contains not printable characters */
    private q f80;

    /* JADX INFO: renamed from: ﭖ, reason: contains not printable characters */
    private Context f81;

    /* JADX INFO: renamed from: ﭴ, reason: contains not printable characters */
    private jm f82;

    /* JADX INFO: renamed from: ﭸ, reason: contains not printable characters */
    private ah f83;

    /* JADX INFO: renamed from: ﮉ, reason: contains not printable characters */
    private ir f84;

    /* JADX INFO: renamed from: ﮐ, reason: contains not printable characters */
    private boolean f86;

    /* JADX INFO: renamed from: ﱟ, reason: contains not printable characters */
    private Handler f87;

    /* JADX INFO: renamed from: ﺙ, reason: contains not printable characters */
    private boolean f89;

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private ja f91;

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private ae f92;

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private boolean f93;

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private aj f94;

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private iw f95;

    /* JADX INFO: renamed from: ﱡ, reason: contains not printable characters */
    private List<ag> f88 = new ArrayList();

    /* JADX INFO: renamed from: ﻏ, reason: contains not printable characters */
    private List<je.e> f90 = new ArrayList();

    /* JADX INFO: renamed from: ﮌ, reason: contains not printable characters */
    private Thread.UncaughtExceptionHandler f85 = Thread.getDefaultUncaughtExceptionHandler();

    /* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.ai$3, reason: invalid class name */
    public class AnonymousClass3 implements iy, ja.d {
        /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
        public final void m135(iu iuVar) {
            ai.m92(ai.this);
            ai.m112(ai.this);
        }

        public AnonymousClass3() {
        }

        /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
        public final void m134(List<jd> list) {
            try {
                if (list != null && !list.isEmpty()) {
                    PriorityQueue priorityQueue = new PriorityQueue();
                    Iterator<jd> it = list.iterator();
                    while (it.hasNext()) {
                        priorityQueue.add(new af(it.next()));
                    }
                    ArrayList arrayList = new ArrayList();
                    for (af afVar = (af) priorityQueue.poll(); afVar != null; afVar = (af) priorityQueue.poll()) {
                        if (ai.m116(ai.this, afVar)) {
                            if (TextUtils.isEmpty(afVar.m53())) {
                                afVar.m52(ai.m76(ai.this).ﾇ().m191());
                            }
                            arrayList.add(afVar);
                        } else {
                            ai.m74(ai.this).ｋ(afVar.m50());
                        }
                    }
                    if (arrayList.isEmpty()) {
                        return;
                    }
                    ai.m98(ai.this, arrayList, this);
                    return;
                }
                ai.m92(ai.this);
            } catch (Exception unused) {
                ai.m92(ai.this);
            }
        }

        /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
        public final void m136(iu iuVar, String str) {
            ai.m92(ai.this);
        }
    }

    /* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.ai$4, reason: invalid class name */
    public class AnonymousClass4 implements ae.b {

        /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
        public final /* synthetic */ List f112;

        /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
        public final /* synthetic */ iy f113;

        /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
        public final /* synthetic */ JSONArray f114;

        public AnonymousClass4(JSONArray jSONArray, List list, iy iyVar) {
            this.f114 = jSONArray;
            this.f112 = list;
            this.f113 = iyVar;
        }

        @Override // com.ironsource.adqualitysdk.sdk.i.ae.b
        public void onEventGenerated(JSONObject jSONObject) {
            ai.m103(ai.this).m68(jSONObject);
            ai.m73(ai.this).ﻛ(ai.m82(ai.this).m168(ai.m81(ai.this)), jSONObject, new iy() { // from class: com.ironsource.adqualitysdk.sdk.i.ai.4.5

                /* JADX INFO: renamed from: ﱟ, reason: contains not printable characters */
                private static int f116 = 1;

                /* JADX INFO: renamed from: ﱡ, reason: contains not printable characters */
                private static int f117 = 0;

                /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
                private static boolean f118 = true;

                /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
                private static boolean f119 = true;

                /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
                private static int f120 = 96;

                /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
                private static char[] f121 = {161, 206, 193, 204, 217, 212, 201, 195, 211, 167, 207, 128, 213, 197, 210, 208, 198, 196, 165, 214, 129, 179, 205, 200, 199, 215, 142, 154};

                /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
                public final void m138(final iu iuVar) {
                    final int i = iuVar.ﾇ().ﻐ();
                    final String str = iuVar.ﾇ().ﾒ();
                    boolean z = false;
                    if (i >= 200 && i <= 299) {
                        n.ﾒ(m137(126 - TextUtils.indexOf((CharSequence) "", '0'), null, null, "\u0089\u0088\u0087\u0086\u0085\u0084\u0083\u0082\u0081").intern(), m137(TextUtils.getOffsetBefore("", 0) + 127, null, null, "\u0095\u0086\u0082\u008e\u0094\u0093\u0092\u0082\u008e\u0089\u008c\u008f\u008b\u0091\u008c\u008e\u0089\u0082\u008b\u0090\u0089\u008e\u008f\u008c\u0089\u0089\u008e\u0088\u0088\u008d\u0089\u008c\u0083\u008c\u0086\u008b\u008a").intern(), AnonymousClass4.this.f114);
                        z = true;
                    } else if (i == 403) {
                        synchronized (ai.this) {
                            for (final je.e eVar : ai.m71(ai.this)) {
                                s.ｋ(new it() { // from class: com.ironsource.adqualitysdk.sdk.i.ai.4.5.5
                                    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
                                    public final void m144() {
                                        eVar.ﾒ();
                                    }
                                });
                            }
                        }
                    } else {
                        String strIntern = m137(Color.red(0) + 127, null, null, "\u0089\u0088\u0087\u0086\u0085\u0084\u0083\u0082\u0081").intern();
                        StringBuilder sb = new StringBuilder();
                        sb.append(m137((ViewConfiguration.getTapTimeout() >> 16) + 127, null, null, "\u008c\u009c\u008e\u0089\u0082\u008b\u0090\u0089\u008e\u008f\u008c\u0086\u008b\u008a\u008c\u009b\u0086\u0082\u008e\u0094\u0093\u0092\u0082\u008e\u0089\u008c\u0098\u0086\u0087\u009a\u008c\u0099\u0082\u008b\u008f\u009a\u008c\u0086\u0082\u008e\u009a\u008c\u0099\u0082\u0087\u0098\u0086\u008e\u0097\u008b\u0096").intern());
                        sb.append(i);
                        sb.append(m137((ViewConfiguration.getLongPressTimeout() >> 16) + 127, null, null, "\u008c").intern());
                        sb.append(str);
                        n.ﾒ(strIntern, sb.toString());
                    }
                    if (!z) {
                        s.ｋ(new it() { // from class: com.ironsource.adqualitysdk.sdk.i.ai.4.5.2

                            /* JADX INFO: renamed from: ﮐ, reason: contains not printable characters */
                            private static char f125 = 57418;

                            /* JADX INFO: renamed from: ﱟ, reason: contains not printable characters */
                            private static int f126 = 0;

                            /* JADX INFO: renamed from: ﱡ, reason: contains not printable characters */
                            private static int f127 = 0;

                            /* JADX INFO: renamed from: ﺙ, reason: contains not printable characters */
                            private static int f128 = 1;

                            /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
                            private static long f129;

                            /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
                            private static String m141(String str2, String str3, char c, String str4, int i2) {
                                String str5;
                                Object charArray = str4;
                                if (str4 != null) {
                                    charArray = str4.toCharArray();
                                }
                                char[] cArr = (char[]) charArray;
                                Object charArray2 = str3;
                                if (str3 != null) {
                                    charArray2 = str3.toCharArray();
                                }
                                char[] cArr2 = (char[]) charArray2;
                                Object charArray3 = str2;
                                if (str2 != null) {
                                    charArray3 = str2.toCharArray();
                                }
                                char[] cArr3 = (char[]) charArray3;
                                synchronized (j.ﾒ) {
                                    char[] cArr4 = (char[]) cArr.clone();
                                    char[] cArr5 = (char[]) cArr2.clone();
                                    cArr4[0] = (char) (c ^ cArr4[0]);
                                    cArr5[2] = (char) (cArr5[2] + ((char) i2));
                                    int length = cArr3.length;
                                    char[] cArr6 = new char[length];
                                    j.ﻐ = 0;
                                    while (true) {
                                        int i3 = j.ﻐ;
                                        if (i3 < length) {
                                            int i4 = (i3 + 2) % 4;
                                            int i5 = (i3 + 3) % 4;
                                            int i6 = cArr4[i3 % 4] * 32718;
                                            char c2 = cArr5[i4];
                                            char c3 = (char) ((i6 + c2) % 65535);
                                            j.ｋ = c3;
                                            cArr5[i5] = (char) (((cArr4[i5] * 32718) + c2) / 65535);
                                            cArr4[i5] = c3;
                                            int i7 = j.ﻐ;
                                            cArr6[i7] = (char) (((((long) (c3 ^ cArr3[i7])) ^ f129) ^ ((long) f126)) ^ ((long) f125));
                                            j.ﻐ = i7 + 1;
                                        } else {
                                            str5 = new String(cArr6);
                                        }
                                    }
                                }
                                return str5;
                            }

                            /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
                            public final void m142() {
                                iy iyVar = AnonymousClass4.this.f113;
                                iu iuVar2 = iuVar;
                                StringBuilder sb2 = new StringBuilder();
                                sb2.append(m141("▊娘颵ꯗ❾\uf273䱔唏ﭭ樿愌\uf11a頻状鄦\ueca3化씃㢳猥㜁ᠪ䑀ꓹユ숢佪ᐬ慇\ue1a5艖㋵䵞屫庀쟺龺钸哋䡗\ue2dbꎟ짹딣弆ੋ䴊瞧㘦ʂ긥", "\u0000\u0000\u0000\u0000", (char) (((byte) KeyEvent.getModifierMetaStateMask()) + 1), "椖\u0017钚綒", (-1711270039) - TextUtils.indexOf("", "", 0, 0)).intern());
                                sb2.append(i);
                                sb2.append(m141("쉳", "\u0000\u0000\u0000\u0000", (char) ((ViewConfiguration.getGlobalActionKeyTimeout() > 0L ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0L ? 0 : -1)) + 37577), "ࢼ阀쩽\uec92", 2106982408 - (ViewConfiguration.getScrollBarFadeDuration() >> 16)).intern());
                                sb2.append(str);
                                iyVar.ﻛ(iuVar2, sb2.toString());
                                int i2 = f127 + R$styleable.AppCompatTheme_textAppearanceListItem;
                                f128 = i2 % 128;
                                int i3 = i2 % 2;
                            }
                        });
                        return;
                    }
                    Iterator it = AnonymousClass4.this.f112.iterator();
                    while (it.hasNext()) {
                        ai.m74(ai.this).ｋ(((af) it.next()).m50());
                    }
                    s.ｋ(new it() { // from class: com.ironsource.adqualitysdk.sdk.i.ai.4.5.1
                        /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
                        public final void m140() {
                            AnonymousClass4.this.f113.ﻛ(iuVar);
                        }
                    });
                }

                /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
                private static String m137(int i, int[] iArr, String str, String str2) throws UnsupportedEncodingException {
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
                    synchronized (o.ｋ) {
                        char[] cArr2 = f121;
                        int i2 = f120;
                        if (f119) {
                            int length = bArr.length;
                            o.ﾇ = length;
                            char[] cArr3 = new char[length];
                            o.ﾒ = 0;
                            while (o.ﾒ < o.ﾇ) {
                                int i3 = o.ﾒ;
                                int i4 = o.ﾇ - 1;
                                int i5 = o.ﾒ;
                                cArr3[i3] = (char) (cArr2[bArr[i4 - i5] + i] - i2);
                                o.ﾒ = i5 + 1;
                            }
                            return new String(cArr3);
                        }
                        if (f118) {
                            int length2 = cArr.length;
                            o.ﾇ = length2;
                            char[] cArr4 = new char[length2];
                            o.ﾒ = 0;
                            while (o.ﾒ < o.ﾇ) {
                                int i6 = o.ﾒ;
                                int i7 = o.ﾇ - 1;
                                int i8 = o.ﾒ;
                                cArr4[i6] = (char) (cArr2[cArr[i7 - i8] - i] - i2);
                                o.ﾒ = i8 + 1;
                            }
                            return new String(cArr4);
                        }
                        int length3 = iArr.length;
                        o.ﾇ = length3;
                        char[] cArr5 = new char[length3];
                        o.ﾒ = 0;
                        while (o.ﾒ < o.ﾇ) {
                            int i9 = o.ﾒ;
                            int i10 = o.ﾇ - 1;
                            int i11 = o.ﾒ;
                            cArr5[i9] = (char) (cArr2[iArr[i10 - i11] - i] - i2);
                            o.ﾒ = i11 + 1;
                        }
                        return new String(cArr5);
                    }
                }

                /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
                public final void m139(final iu iuVar, final String str) {
                    s.ｋ(new it() { // from class: com.ironsource.adqualitysdk.sdk.i.ai.4.5.4
                        /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
                        public final void m143() {
                            AnonymousClass4.this.f113.ﻛ(iuVar, str);
                        }
                    });
                    int i = f117 + R$styleable.AppCompatTheme_textAppearanceListItemSmall;
                    f116 = i % 128;
                    if (!(i % 2 != 0)) {
                        int i2 = 96 / 0;
                    }
                }
            });
        }
    }

    public ai(Context context, ao aoVar, aj ajVar, boolean z, String str, q qVar) {
        this.f80 = qVar;
        Thread.setDefaultUncaughtExceptionHandler(new Thread.UncaughtExceptionHandler() { // from class: com.ironsource.adqualitysdk.sdk.i.ai.2

            /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
            private static int f106 = 0;

            /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
            private static char[] f107 = {'A', 'n', 'a', 'l', 'y', 't', 'i', 'c', 's', 'U', 'u', 'g', 'h', ' ', 'e', 'x', 'p', 'o', 'T', 'r', 'b', 'k', 'B', 'C', 'D'};

            /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
            private static int f108 = 1;

            /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
            private static char f109 = 5;

            /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
            private static String m133(byte b, int i, String str2) {
                String str3;
                Object charArray = str2;
                if (str2 != null) {
                    charArray = str2.toCharArray();
                }
                char[] cArr = (char[]) charArray;
                synchronized (i.ﻏ) {
                    char[] cArr2 = f107;
                    char c = f109;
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
                    str3 = new String(cArr3);
                }
                return str3;
            }

            @Override // java.lang.Thread.UncaughtExceptionHandler
            public final void uncaughtException(Thread thread, Throwable th) {
                int i = f106 + 21;
                f108 = i % 128;
                int i2 = i % 2;
                kb.ｋ(m133((byte) ((ViewConfiguration.getScrollBarFadeDuration() >> 16) + 67), 10 - (SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1)), "\u0001\u0002\u0003\u0004\u0000\t\u0007\b¶").intern(), m133((byte) ((ViewConfiguration.getGlobalActionKeyTimeout() > 0L ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0L ? 0 : -1)) + 3), KeyEvent.keyCodeFromString("") + 18, "\u0006\u0004\f\u0007\u000b\f\n\u0007\u000e\n\u0011\u0005\u000b\u0013\u0006\u0007\u0010\u0002").intern(), m133((byte) (TextUtils.getCapsMode("", 0, 0) + 80), (ViewConfiguration.getScrollBarSize() >> 8) + 9, "\u0013\u000f\u0007\f\n\u0018\u0007\f»").intern(), th);
                ai.this.m119();
                ai.m109(ai.this).uncaughtException(thread, th);
                int i3 = f108 + 51;
                f106 = i3 % 128;
                int i4 = i3 % 2;
            }
        });
        this.f94 = ajVar;
        this.f81 = context;
        je jeVar = new je(context, m94("鞐\udf37ۇ乤딅ﲣ⑃毠튇ᩣ䇅襹\uf046➭潈횥ᶕ䔻賗\uf47b㬉报\uaa5bᇰ墏", 18593 - (Process.myTid() >> 22)).intern(), m94("鞗屖1\uf41e룼泔僧Ҝ쥩뵂愴嗾\u19cc췰뇆晶⩚Ḩ숂뛺竔⺬፹음", (ViewConfiguration.getScrollBarSize() >> 8) + 52189).intern());
        this.f91 = new ja(m95((ViewConfiguration.getWindowTouchSlop() >> 8) + 358631162, (Process.getElapsedCpuTime() > 0L ? 1 : (Process.getElapsedCpuTime() == 0L ? 0 : -1)) - 150247156, (short) (ImageFormat.getBitsPerPixel(0) + 15), (-2) - ((Process.getThreadPriority(0) + 20) >> 6), (byte) (52 - TextUtils.getOffsetBefore("", 0))).intern(), m94("鞁鉛鰓蛑肴謧", 1481 - TextUtils.getOffsetBefore("", 0)).intern(), jeVar);
        int iM102 = m102(jeVar);
        this.f92 = new ae(context, aoVar, iM102, m96(jeVar), as.m218().mo223());
        this.f95 = new iw(context);
        this.f93 = false;
        HandlerThread handlerThread = new HandlerThread(m94("鞧깘\ue43d㨛烵뛥첸ʀ奯齄픵\uebe8⇗枯", 14813 - (ViewConfiguration.getPressedStateDuration() >> 16)).intern());
        handlerThread.start();
        this.f87 = new Handler(handlerThread.getLooper());
        this.f83 = new ah(iM102);
        this.f86 = !z;
        this.f79 = str;
        m111(true);
        m85();
    }

    /* JADX INFO: renamed from: ﭖ, reason: contains not printable characters */
    public static /* synthetic */ ja m74(ai aiVar) {
        int i = f72;
        int i2 = i + 65;
        f75 = i2 % 128;
        int i3 = i2 % 2;
        ja jaVar = aiVar.f91;
        int i4 = i + 73;
        f75 = i4 % 128;
        int i5 = i4 % 2;
        return jaVar;
    }

    /* JADX INFO: renamed from: ﭴ, reason: contains not printable characters */
    public static /* synthetic */ ae m76(ai aiVar) {
        int i = f72 + 29;
        int i2 = i % 128;
        f75 = i2;
        int i3 = i % 2;
        ae aeVar = aiVar.f92;
        int i4 = i2 + 29;
        f72 = i4 % 128;
        if ((i4 % 2 != 0 ? (char) 0 : 'J') == 'J') {
            return aeVar;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ﭸ, reason: contains not printable characters */
    public static /* synthetic */ int m78(ai aiVar) {
        int i = f72 + 33;
        f75 = i % 128;
        if ((i % 2 == 0 ? '7' : 'Q') != 'Q') {
            aiVar.m80();
            throw null;
        }
        int iM80 = aiVar.m80();
        int i2 = f75 + 1;
        f72 = i2 % 128;
        if (i2 % 2 == 0) {
            return iM80;
        }
        int i3 = 92 / 0;
        return iM80;
    }

    /* JADX INFO: renamed from: ﮉ, reason: contains not printable characters */
    public static /* synthetic */ String m81(ai aiVar) {
        int i = f75 + 41;
        f72 = i % 128;
        if ((i % 2 != 0 ? (char) 23 : '.') != '.') {
            aiVar.m72();
            throw null;
        }
        String strM72 = aiVar.m72();
        int i2 = f75 + 5;
        f72 = i2 % 128;
        int i3 = i2 % 2;
        return strM72;
    }

    /* JADX INFO: renamed from: ﮌ, reason: contains not printable characters */
    public static /* synthetic */ aj m82(ai aiVar) {
        int i = f75;
        int i2 = i + 59;
        f72 = i2 % 128;
        int i3 = i2 % 2;
        aj ajVar = aiVar.f94;
        int i4 = i + 23;
        f72 = i4 % 128;
        if (i4 % 2 == 0) {
            return ajVar;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ﮐ, reason: contains not printable characters */
    public static /* synthetic */ Handler m84(ai aiVar) {
        int i = f75;
        int i2 = i + 63;
        f72 = i2 % 128;
        int i3 = i2 % 2;
        Handler handler = aiVar.f87;
        int i4 = i + 71;
        f72 = i4 % 128;
        int i5 = i4 % 2;
        return handler;
    }

    /* JADX INFO: renamed from: ﱟ, reason: contains not printable characters */
    public static /* synthetic */ void m87(ai aiVar) {
        int i = f75 + 67;
        f72 = i % 128;
        char c = i % 2 != 0 ? '/' : (char) 21;
        aiVar.m88();
        if (c == '/') {
            throw null;
        }
        int i2 = f75 + R$styleable.AppCompatTheme_windowActionModeOverlay;
        f72 = i2 % 128;
        int i3 = i2 % 2;
    }

    /* JADX INFO: renamed from: ﱡ, reason: contains not printable characters */
    public static /* synthetic */ void m89(ai aiVar) {
        int i = f72 + 35;
        f75 = i % 128;
        if (!(i % 2 != 0)) {
            aiVar.m101(false);
        } else {
            aiVar.m101(true);
        }
        int i2 = f75 + 11;
        f72 = i2 % 128;
        if (i2 % 2 == 0) {
            return;
        }
        int i3 = 81 / 0;
    }

    /* JADX INFO: renamed from: ﺙ, reason: contains not printable characters */
    public static /* synthetic */ void m91(ai aiVar) {
        int i = f72 + 91;
        f75 = i % 128;
        char c = i % 2 == 0 ? 'P' : (char) 14;
        aiVar.m75();
        if (c == 14) {
        } else {
            throw null;
        }
    }

    /* JADX INFO: renamed from: ﻏ, reason: contains not printable characters */
    public static /* synthetic */ void m92(ai aiVar) {
        int i = f75 + 7;
        f72 = i % 128;
        if (i % 2 != 0) {
        }
        aiVar.m107(false);
    }

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    public static /* synthetic */ q m93(ai aiVar) {
        int i = f72 + R$styleable.AppCompatTheme_windowActionModeOverlay;
        f75 = i % 128;
        char c = i % 2 == 0 ? '/' : (char) 24;
        q qVar = aiVar.f80;
        if (c != '/') {
            return qVar;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    public static /* synthetic */ void m97(ai aiVar) {
        int i = f72 + 17;
        f75 = i % 128;
        int i2 = i % 2;
        aiVar.m86();
        int i3 = f72 + 61;
        f75 = i3 % 128;
        int i4 = i3 % 2;
    }

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    public static /* synthetic */ ah m103(ai aiVar) {
        int i = f72;
        int i2 = i + 79;
        f75 = i2 % 128;
        int i3 = i2 % 2;
        ah ahVar = aiVar.f83;
        int i4 = i + 55;
        f75 = i4 % 128;
        if (i4 % 2 != 0) {
            return ahVar;
        }
        int i5 = 33 / 0;
        return ahVar;
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public static /* synthetic */ Thread.UncaughtExceptionHandler m109(ai aiVar) {
        int i = f75 + 61;
        int i2 = i % 128;
        f72 = i2;
        char c = i % 2 != 0 ? '\\' : (char) 27;
        Thread.UncaughtExceptionHandler uncaughtExceptionHandler = aiVar.f85;
        if (c != 27) {
            int i3 = 92 / 0;
        }
        int i4 = i2 + 3;
        f75 = i4 % 128;
        int i5 = i4 % 2;
        return uncaughtExceptionHandler;
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public static /* synthetic */ void m112(ai aiVar) {
        int i = f75 + 89;
        f72 = i % 128;
        int i2 = i % 2;
        aiVar.m111(false);
        int i3 = f72 + 17;
        f75 = i3 % 128;
        int i4 = i3 % 2;
    }

    /* JADX INFO: renamed from: ﬤ, reason: contains not printable characters */
    public static /* synthetic */ List m71(ai aiVar) {
        int i = f72 + 39;
        int i2 = i % 128;
        f75 = i2;
        int i3 = i % 2;
        List<je.e> list = aiVar.f90;
        int i4 = i2 + R$styleable.AppCompatTheme_textAppearanceListItem;
        f72 = i4 % 128;
        int i5 = i4 % 2;
        return list;
    }

    /* JADX INFO: renamed from: טּ, reason: contains not printable characters */
    private String m72() {
        int i = f75 + 57;
        f72 = i % 128;
        int i2 = i % 2;
        if (!(as.m218().mo234())) {
            return m77().m212();
        }
        String strM210 = m77().m210();
        int i3 = f72 + 75;
        f75 = i3 % 128;
        if (i3 % 2 != 0) {
            return strM210;
        }
        int i4 = 98 / 0;
        return strM210;
    }

    /* JADX INFO: renamed from: סּ, reason: contains not printable characters */
    public static /* synthetic */ iw m73(ai aiVar) {
        int i = f72 + 63;
        int i2 = i % 128;
        f75 = i2;
        int i3 = i % 2;
        iw iwVar = aiVar.f95;
        int i4 = i2 + 83;
        f72 = i4 % 128;
        if (i4 % 2 == 0) {
            return iwVar;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ﭖ, reason: contains not printable characters */
    private synchronized void m75() {
        if ((m79() ? (char) 28 : '\f') == 28) {
            int i = f72 + R$styleable.AppCompatTheme_textAppearanceSmallPopupMenu;
            f75 = i % 128;
            int i2 = i % 2;
            if (!(TextUtils.isEmpty(this.f92.ﾇ().m191())) && !m83()) {
                m107(true);
                n.ﾒ(m94("鞥\udc27ß璏뤩\uedf1冃蘼쫿", 19374 - (SystemClock.uptimeMillis() > 0L ? 1 : (SystemClock.uptimeMillis() == 0L ? 0 : -1))).intern(), m95(358631271 - (ViewConfiguration.getDoubleTapTimeout() >> 16), View.resolveSize(0, 0) - 150247144, (short) ((-41) - (ViewConfiguration.getEdgeSlop() >> 16)), 15 - (ViewConfiguration.getLongPressTimeout() >> 16), (byte) (107 - Color.argb(0, 0, 0, 0))).intern());
                this.f91.ﻐ(m77().m217(), new AnonymousClass3());
                int i3 = f75 + 5;
                f72 = i3 % 128;
                if (i3 % 2 != 0) {
                }
            }
        }
        int i4 = f72 + 21;
        f75 = i4 % 128;
        int i5 = i4 % 2;
    }

    /* JADX INFO: renamed from: ﭴ, reason: contains not printable characters */
    private synchronized ar m77() {
        int i = f72 + 31;
        f75 = i % 128;
        if ((i % 2 == 0 ? '\f' : (char) 1) != 1) {
            as.m218().mo232();
            throw null;
        }
        return as.m218().mo232();
    }

    /* JADX INFO: renamed from: ﭸ, reason: contains not printable characters */
    private synchronized boolean m79() {
        boolean z;
        int i = f72 + 99;
        int i2 = i % 128;
        f75 = i2;
        if (!(i % 2 == 0)) {
            z = this.f93;
        } else {
            z = this.f93;
            int i3 = 41 / 0;
        }
        int i4 = i2 + 83;
        f72 = i4 % 128;
        int i5 = i4 % 2;
        return z;
    }

    /* JADX INFO: renamed from: ﮉ, reason: contains not printable characters */
    private int m80() {
        int i = f72 + 55;
        f75 = i % 128;
        if (i % 2 == 0) {
            int i2 = 28 / 0;
            if (m77() == null) {
                return 100;
            }
        } else if (m77() == null) {
            return 100;
        }
        if ((!as.m218().mo234() ? '.' : (char) 19) == 19) {
            return 100;
        }
        int i3 = f75 + R$styleable.AppCompatTheme_textAppearanceSearchResultSubtitle;
        f72 = i3 % 128;
        if (i3 % 2 == 0) {
            return m77().m216();
        }
        m77().m216();
        try {
            throw null;
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: renamed from: ﮌ, reason: contains not printable characters */
    private synchronized boolean m83() {
        int i = f72 + 15;
        f75 = i % 128;
        if ((i % 2 == 0 ? '-' : (char) 14) != 14) {
            throw null;
        }
        return this.f89;
    }

    /* JADX INFO: renamed from: ﮐ, reason: contains not printable characters */
    private void m85() {
        this.f84 = new ir() { // from class: com.ironsource.adqualitysdk.sdk.i.ai.10
            /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
            public final void m128() {
                ai.m97(ai.this);
            }
        };
        this.f95.ﻛ().ﻐ(this.f84);
        this.f82 = new jm(new jo() { // from class: com.ironsource.adqualitysdk.sdk.i.ai.7

            /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
            private static int f146 = 0;

            /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
            private static long f147 = 799436707019204526L;

            /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
            private static int f148 = 1;

            /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
            public static /* synthetic */ JSONObject m150(Activity activity) {
                int i = f148 + 23;
                f146 = i % 128;
                if (!(i % 2 != 0)) {
                    return m151(activity);
                }
                m151(activity);
                throw null;
            }

            /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
            private static String m149(String str, int i) {
                String str2;
                Object charArray = str;
                if (str != null) {
                    charArray = str.toCharArray();
                }
                char[] cArr = (char[]) charArray;
                synchronized (f.ﾒ) {
                    char[] cArr2 = f.ﾒ(f147, cArr, i);
                    f.ﾇ = 4;
                    while (true) {
                        int i2 = f.ﾇ;
                        if (i2 < cArr2.length) {
                            f.ﻛ = i2 - 4;
                            int i3 = f.ﾇ;
                            cArr2[i3] = (char) (((long) (cArr2[i3] ^ cArr2[i3 % 4])) ^ (((long) f.ﻛ) * f147));
                            f.ﾇ++;
                        } else {
                            str2 = new String(cArr2, 4, cArr2.length - 4);
                        }
                    }
                }
                return str2;
            }

            /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
            public final void m152(final Activity activity) {
                s.ﻐ(new it() { // from class: com.ironsource.adqualitysdk.sdk.i.ai.7.4

                    /* JADX INFO: renamed from: ﱟ, reason: contains not printable characters */
                    private static char f155 = 40980;

                    /* JADX INFO: renamed from: ﱡ, reason: contains not printable characters */
                    private static int f156 = 1;

                    /* JADX INFO: renamed from: ﻏ, reason: contains not printable characters */
                    private static int f157 = 0;

                    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
                    private static char f158 = 2472;

                    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
                    private static char f159 = 23007;

                    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
                    private static char f160 = 62074;

                    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
                    private static String m156(String str, int i) {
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
                                        char c3 = (char) (c - (((c2 + i3) ^ ((c2 << 4) + f160)) ^ ((c2 >>> 5) + f155)));
                                        cArr3[1] = c3;
                                        cArr3[0] = (char) (c2 - (((c3 >>> 5) + f158) ^ ((c3 + i3) ^ ((c3 << 4) + f159))));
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

                    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
                    public final void m157() {
                        int i = f156 + 95;
                        f157 = i % 128;
                        int i2 = i % 2;
                        ai.m93(ai.this).onEvent(m156("১⤆\ue650췧澙鳛ᝦ涗\ua6fa\udadc", 10 - View.resolveSize(0, 0)).intern());
                        ai.this.m125(m156("১⤆\ue650췧澙鳛ᝦ涗\ua6fa\udadc", TextUtils.getTrimmedLength("") + 10).intern(), AnonymousClass7.m150(activity));
                        int i3 = f156 + 43;
                        f157 = i3 % 128;
                        if ((i3 % 2 != 0 ? '#' : '1') != '#') {
                        } else {
                            throw null;
                        }
                    }
                });
                int i = f146 + 29;
                f148 = i % 128;
                int i2 = i % 2;
            }

            /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
            public final void m153(final Activity activity) {
                s.ﻐ(new it() { // from class: com.ironsource.adqualitysdk.sdk.i.ai.7.1

                    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
                    private static int f150 = 0;

                    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
                    private static int f151 = 1;

                    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
                    private static int f152 = 138;

                    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
                    private static String m154(String str, boolean z, int i, int i2, int i3) {
                        String str2;
                        Object charArray = str;
                        if (str != null) {
                            charArray = str.toCharArray();
                        }
                        char[] cArr = (char[]) charArray;
                        synchronized (b.ﻛ) {
                            char[] cArr2 = new char[i];
                            b.ｋ = 0;
                            while (true) {
                                int i4 = b.ｋ;
                                if (i4 >= i) {
                                    break;
                                }
                                b.ﻐ = cArr[i4];
                                cArr2[b.ｋ] = (char) (b.ﻐ + i2);
                                int i5 = b.ｋ;
                                cArr2[i5] = (char) (cArr2[i5] - f152);
                                b.ｋ = i5 + 1;
                            }
                            if (i3 > 0) {
                                b.ﾇ = i3;
                                char[] cArr3 = new char[i];
                                System.arraycopy(cArr2, 0, cArr3, 0, i);
                                int i6 = b.ﾇ;
                                System.arraycopy(cArr3, 0, cArr2, i - i6, i6);
                                int i7 = b.ﾇ;
                                System.arraycopy(cArr3, i7, cArr2, 0, i - i7);
                            }
                            if (z) {
                                char[] cArr4 = new char[i];
                                b.ｋ = 0;
                                while (true) {
                                    int i8 = b.ｋ;
                                    if (i8 >= i) {
                                        break;
                                    }
                                    cArr4[i8] = cArr2[(i - i8) - 1];
                                    b.ｋ = i8 + 1;
                                }
                                cArr2 = cArr4;
                            }
                            str2 = new String(cArr2);
                        }
                        return str2;
                    }

                    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
                    public final void m155() {
                        int i = f150 + 79;
                        f151 = i % 128;
                        int i2 = i % 2;
                        ai.m93(ai.this).onEvent(m154("\b\ufff4\u0007\ufffa\b\t\u0004\u0007\ufffa\ufff9\ufffb\u0004\ufff8\n", false, 14 - ((Process.getThreadPriority(0) + 20) >> 6), (ViewConfiguration.getGlobalActionKeyTimeout() > 0L ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0L ? 0 : -1)) + 244, View.resolveSize(0, 0) + 10).intern());
                        ai.this.m125(m154("\b\ufff4\u0007\ufffa\b\t\u0004\u0007\ufffa\ufff9\ufffb\u0004\ufff8\n", false, 14 - (ViewConfiguration.getMaximumFlingVelocity() >> 16), (ViewConfiguration.getMinimumFlingVelocity() >> 16) + 245, TextUtils.getOffsetAfter("", 0) + 10).intern(), AnonymousClass7.m150(activity));
                        int i3 = f151 + 21;
                        f150 = i3 % 128;
                        int i4 = i3 % 2;
                    }
                });
                int i = f146 + 63;
                f148 = i % 128;
                int i2 = i % 2;
            }

            /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
            private static JSONObject m151(Activity activity) {
                JSONObject jSONObjectJsonObjectInit = IronSourceVideoBridge.jsonObjectInit();
                try {
                    jSONObjectJsonObjectInit.put(m149("\ue5d9\ue5b8彋屖\uf886덹\u137e笀뺍ﴏ䐽", (-1) - ImageFormat.getBitsPerPixel(0)).intern(), activity.getClass().getName());
                    int i = f146 + R$styleable.AppCompatTheme_textColorSearchUrl;
                    f148 = i % 128;
                    int i2 = i % 2;
                } catch (JSONException unused) {
                    n.ｋ(m149("韵鞴ȣ蕋ꗣࢄ쩶ऴ\ue3f1␋橃￢꫶", 1 - (ViewConfiguration.getGlobalActionKeyTimeout() > 0L ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0L ? 0 : -1))).intern(), m149("鱁鰄䫺忍\ued26獫უʋꭠﺖᆨ萎ꅕࡑ鱁뀓䁉溑㬄坈\ue6c8쿞\udab6\uf590薠ⱀ硹铍⑼늽", (ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1)) - 1).intern());
                }
                return jSONObjectJsonObjectInit;
            }
        });
        ji.ｋ().ﻛ(new jf() { // from class: com.ironsource.adqualitysdk.sdk.i.ai.8
            /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
            public final void m158(Activity activity) {
                ai.m87(ai.this);
            }

            /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
            public final void m159(Activity activity) {
                ai.this.m119();
            }
        });
        as.m218().mo246(new at() { // from class: com.ironsource.adqualitysdk.sdk.i.ai.14
            /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
            public final void m132() {
                ai.m89(ai.this);
            }
        });
        int i = f75 + R$styleable.AppCompatTheme_textAppearanceListItemSmall;
        f72 = i % 128;
        if ((i % 2 != 0 ? '&' : '_') != '&') {
        } else {
            throw null;
        }
    }

    /* JADX INFO: renamed from: ﱟ, reason: contains not printable characters */
    private void m86() {
        int i = f75 + 43;
        f72 = i % 128;
        if (i % 2 == 0) {
            m111(false);
        } else {
            m111(true);
        }
    }

    /* JADX WARN: Code duplicated, block: B:20:0x002a */
    /* JADX INFO: renamed from: ﱡ, reason: contains not printable characters */
    private void m88() {
        int i = f72 + 75;
        f75 = i % 128;
        if (i % 2 == 0) {
            int i2 = 38 / 0;
            if (this.f86) {
                m124();
                int i3 = f75 + 97;
                f72 = i3 % 128;
                int i4 = i3 % 2;
            }
        } else {
            if ((this.f86 ? '<' : '^') == '<') {
                m124();
                int i5 = f75 + 97;
                f72 = i5 % 128;
                int i6 = i5 % 2;
            }
        }
        this.f86 = false;
    }

    /* JADX INFO: renamed from: ﺙ, reason: contains not printable characters */
    private void m90() {
        int i = f72 + 27;
        f75 = i % 128;
        int i2 = i % 2;
        if ((this.f84 != null ? '\b' : '\"') != '\"') {
            this.f95.ﻛ().ﾒ(this.f84);
        }
        this.f82.m1009();
        this.f82 = null;
        int i3 = f72 + 79;
        f75 = i3 % 128;
        int i4 = i3 % 2;
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    public static /* synthetic */ void m98(ai aiVar, List list, iy iyVar) {
        int i = f75 + R$styleable.AppCompatTheme_textAppearanceListItemSmall;
        f72 = i % 128;
        boolean z = i % 2 == 0;
        aiVar.m113((List<af>) list, iyVar);
        if (z) {
        } else {
            throw null;
        }
    }

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    public static /* synthetic */ void m105(ai aiVar, JSONObject jSONObject, it itVar) {
        int i = f72 + 17;
        f75 = i % 128;
        char c = i % 2 == 0 ? (char) 3 : '.';
        aiVar.m100(jSONObject, itVar);
        if (c != '.') {
            int i2 = 5 / 0;
        }
        int i3 = f75 + 17;
        f72 = i3 % 128;
        int i4 = i3 % 2;
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public static /* synthetic */ boolean m116(ai aiVar, af afVar) {
        int i = f72 + 23;
        f75 = i % 128;
        int i2 = i % 2;
        boolean zM115 = aiVar.m115(afVar);
        int i3 = f72 + 71;
        f75 = i3 % 128;
        int i4 = i3 % 2;
        return zM115;
    }

    /* JADX INFO: renamed from: ﻏ, reason: contains not printable characters */
    public final String m117() {
        String strM96 = m96(new je(this.f81, m94("鞐\udf37ۇ乤딅ﲣ⑃毠튇ᩣ䇅襹\uf046➭潈횥ᶕ䔻賗\uf47b㬉报\uaa5bᇰ墏", 18592 - TextUtils.indexOf((CharSequence) "", '0', 0)).intern(), m94("鞗屖1\uf41e룼泔僧Ҝ쥩뵂愴嗾\u19cc췰뇆晶⩚Ḩ숂뛺竔⺬፹음", 52189 - (ViewConfiguration.getMaximumFlingVelocity() >> 16)).intern()));
        int i = f72 + R$styleable.AppCompatTheme_windowActionModeOverlay;
        f75 = i % 128;
        int i2 = i % 2;
        return strM96;
    }

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    public final void m118() {
        synchronized (this) {
            Handler handler = this.f87;
            if (handler != null) {
                handler.removeCallbacksAndMessages(null);
            }
            m111(true);
        }
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public final void m124() {
        s.ﻐ(new it() { // from class: com.ironsource.adqualitysdk.sdk.i.ai.6

            /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
            private static int[] f142 = {1474598743, 1914610265, 1634236885, 1574818424, 947208223, -2080604357, 1174119990, 1367281495, -641165346, 157301556, -1596801094, 101247352, -1717506258, 1114522566, -839232188, -1927796726, -473849871, -272674303};

            /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
            private static int f143 = 0;

            /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
            private static int f144 = 1;

            /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
            private static String m147(int[] iArr, int i) {
                String str;
                synchronized (d.ﾇ) {
                    char[] cArr = new char[4];
                    char[] cArr2 = new char[iArr.length << 1];
                    int[] iArr2 = (int[]) f142.clone();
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
                            int i8 = d.ﻛ;
                            int i9 = d.ﾒ;
                            cArr[0] = (char) (i9 >>> 16);
                            cArr[1] = (char) i9;
                            int i10 = d.ｋ;
                            cArr[2] = (char) (i10 >>> 16);
                            cArr[3] = (char) i10;
                            d.ﾒ(iArr2);
                            int i11 = d.ﻛ;
                            cArr2[i11 << 1] = cArr[0];
                            cArr2[(i11 << 1) + 1] = cArr[1];
                            cArr2[(i11 << 1) + 2] = cArr[2];
                            cArr2[(i11 << 1) + 3] = cArr[3];
                            d.ﻛ = i11 + 2;
                        } else {
                            str = new String(cArr2, 0, i);
                        }
                    }
                }
                return str;
            }

            /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
            public final void m148() {
                ai.m93(ai.this).onEvent(m147(new int[]{-1125590518, 1805723236, 460382547, 1536734548, -769832624, 1604549817, 778288372, 1590502897}, 13 - ((Process.getThreadPriority(0) + 20) >> 6)).intern());
                ai.this.m125(m147(new int[]{-1125590518, 1805723236, 460382547, 1536734548, -769832624, 1604549817, 778288372, 1590502897}, Color.red(0) + 13).intern(), IronSourceVideoBridge.jsonObjectInit());
                int i = f144 + 65;
                f143 = i % 128;
                int i2 = i % 2;
            }
        });
        int i = f72 + 5;
        f75 = i % 128;
        int i2 = i % 2;
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private synchronized void m101(boolean z) {
        int i = f75 + 19;
        f72 = i % 128;
        if (i % 2 == 0) {
            this.f93 = true;
            m111(true);
        } else {
            this.f93 = true;
            m111(false);
        }
    }

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    public static /* synthetic */ boolean m108(ai aiVar, int i) {
        int i2 = f72 + 9;
        f75 = i2 % 128;
        int i3 = i2 % 2;
        boolean zM114 = aiVar.m114(i);
        int i4 = f72 + 1;
        f75 = i4 % 128;
        int i5 = i4 % 2;
        return zM114;
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public final void m125(String str, JSONObject jSONObject) {
        int i = f75 + R$styleable.AppCompatTheme_switchStyle;
        f72 = i % 128;
        boolean z = i % 2 == 0;
        m99(str, jSONObject, (JSONObject) null);
        if (!z) {
            int i2 = 42 / 0;
        }
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public final void m126() {
        s.ﻐ(new it() { // from class: com.ironsource.adqualitysdk.sdk.i.ai.5

            /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
            private static int f138 = 0;

            /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
            private static int f139 = 1;

            /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
            private static long f140 = -452148896423034100L;

            /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
            public final void m146() {
                ai.m93(ai.this).onEvent(m145("瞑ᮗ知\ud8eb졐燐丗낹範퓘婫곥澔삕噌", (ViewConfiguration.getGlobalActionKeyTimeout() > 0L ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0L ? 0 : -1)) - 1).intern());
                ai.this.m125(m145("瞑ᮗ知\ud8eb졐燐丗낹範퓘婫곥澔삕噌", (AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1))).intern(), IronSourceVideoBridge.jsonObjectInit());
                int i = f139 + 85;
                f138 = i % 128;
                int i2 = i % 2;
            }

            /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
            private static String m145(String str, int i) {
                String str2;
                Object charArray = str;
                if (str != null) {
                    charArray = str.toCharArray();
                }
                char[] cArr = (char[]) charArray;
                synchronized (f.ﾒ) {
                    char[] cArr2 = f.ﾒ(f140, cArr, i);
                    f.ﾇ = 4;
                    while (true) {
                        int i2 = f.ﾇ;
                        if (i2 < cArr2.length) {
                            f.ﻛ = i2 - 4;
                            int i3 = f.ﾇ;
                            cArr2[i3] = (char) (((long) (cArr2[i3] ^ cArr2[i3 % 4])) ^ (((long) f.ﻛ) * f140));
                            f.ﾇ++;
                        } else {
                            str2 = new String(cArr2, 4, cArr2.length - 4);
                        }
                    }
                }
                return str2;
            }
        });
        int i = f72 + 67;
        f75 = i % 128;
        int i2 = i % 2;
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private synchronized void m111(final boolean z) {
        this.f91.ﻐ(new ja.e() { // from class: com.ironsource.adqualitysdk.sdk.i.ai.13
            /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
            public final void m129(int i) {
                ai.m84(ai.this).removeCallbacksAndMessages(null);
                ai.m84(ai.this).postDelayed(new it() { // from class: com.ironsource.adqualitysdk.sdk.i.ai.13.3

                    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
                    private static int f101 = 0;

                    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
                    private static long f102 = 3457255484627974385L;

                    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
                    private static int f103 = 1;

                    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
                    private static String m130(String str, int i2) {
                        String str2;
                        Object charArray = str;
                        if (str != null) {
                            charArray = str.toCharArray();
                        }
                        char[] cArr = (char[]) charArray;
                        synchronized (f.ﾒ) {
                            char[] cArr2 = f.ﾒ(f102, cArr, i2);
                            f.ﾇ = 4;
                            while (true) {
                                int i3 = f.ﾇ;
                                if (i3 < cArr2.length) {
                                    f.ﻛ = i3 - 4;
                                    int i4 = f.ﾇ;
                                    cArr2[i4] = (char) (((long) (cArr2[i4] ^ cArr2[i4 % 4])) ^ (((long) f.ﻛ) * f102));
                                    f.ﾇ++;
                                } else {
                                    str2 = new String(cArr2, 4, cArr2.length - 4);
                                }
                            }
                        }
                        return str2;
                    }

                    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
                    public final void m131() {
                        int i2 = f103 + 93;
                        f101 = i2 % 128;
                        try {
                            if (!(i2 % 2 == 0)) {
                                ai.m91(ai.this);
                                throw null;
                            }
                            ai.m91(ai.this);
                            int i3 = f103 + 33;
                            f101 = i3 % 128;
                            int i4 = i3 % 2;
                        } catch (Throwable th) {
                            n.ﾒ(m130("혜홝뉬ゔ쫳섗⧟䍠㖡防ᓘ末ᇧ", (Process.getElapsedCpuTime() > 0L ? 1 : (Process.getElapsedCpuTime() == 0L ? 0 : -1))).intern(), m130("惴悱翴偍ݷꇝʀ格荂寢琈䱲꜒䝪ᣞサ쯟⍪㲖ᓩ\uef81༘⅛\ufb10ሀ\uecd4씙\udf48㘁죞\ue9c4쎊嫋둒趆", (AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1)) + 1).intern(), th);
                            ai.m92(ai.this);
                        }
                    }
                }, (ai.m108(ai.this, i) || z) ? 0L : ai.m78(ai.this));
            }
        });
        int i = f75 + 71;
        f72 = i % 128;
        int i2 = i % 2;
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private boolean m114(int i) {
        int i2 = f72 + 13;
        f75 = i2 % 128;
        if ((i2 % 2 == 0 ? 'K' : '#') == 'K') {
            int i3 = 87 / 0;
            if ((i >= m77().m217() ? '\"' : '*') == '\"') {
                return true;
            }
        } else if (i >= m77().m217()) {
            return true;
        }
        int i4 = f72 + R$styleable.AppCompatTheme_windowActionModeOverlay;
        f75 = i4 % 128;
        int i5 = i4 % 2;
        return false;
    }

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    public final synchronized void m122() {
        this.f93 = false;
        Handler handler = this.f87;
        if ((handler != null ? (char) 2 : ' ') == 2) {
            int i = f72 + 31;
            f75 = i % 128;
            if (!(i % 2 == 0)) {
                handler.removeCallbacksAndMessages(null);
            } else {
                handler.removeCallbacksAndMessages(null);
                throw null;
            }
            throw th;
        }
        this.f95.ﻐ();
        m90();
        int i2 = f75 + 51;
        f72 = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 63 / 0;
        }
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private void m110(JSONObject jSONObject) {
        int i = f72 + 11;
        f75 = i % 128;
        int i2 = i % 2;
        Iterator<String> it = m77().m214().iterator();
        while (true) {
            if (!(it.hasNext())) {
                return;
            }
            int i3 = f75 + 73;
            f72 = i3 % 128;
            if (!(i3 % 2 == 0)) {
                jSONObject.remove(it.next());
                throw null;
            }
            jSONObject.remove(it.next());
        }
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private boolean m115(af afVar) {
        int i = f72 + 85;
        f75 = i % 128;
        int i2 = i % 2;
        boolean zMo242 = as.m218().mo242(afVar.m49(), this.f79);
        int i3 = f75 + R$styleable.AppCompatTheme_switchStyle;
        f72 = i3 % 128;
        int i4 = i3 % 2;
        return zMo242;
    }

    /* JADX WARN: Code duplicated, block: B:30:0x0082 */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class c5g5rj.w888ba$agw53h
    	at c5g5rj.w888ba.v3uzmn(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:17)
    	at usa6cy.vk34n7.mye8t4(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:3)
    	at rk6g8a.aq9rv5.ur5k65(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:14)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.xp45qt(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:102)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.k9tktj(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:74)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.sy8xg2(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:21)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.agw53h(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:1)
    	at hxx7mf.aq9rv5.apply(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:44)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.aq9rv5(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:32)
     */
    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private void m113(List<af> list, iy iyVar) {
        af next;
        JSONObject jSONObjectM48;
        JSONArray jSONArray = new JSONArray();
        Iterator<af> it = list.iterator();
        while (true) {
            if ((it.hasNext() ? (char) 19 : '>') != 19) {
                this.f92.m33(jSONArray, this.f95.ﻛ().ﾒ(), new AnonymousClass4(jSONArray, list, iyVar));
                return;
            }
            int i = f75 + 57;
            f72 = i % 128;
            if ((i % 2 != 0 ? 'A' : 'K') != 'K') {
                next = it.next();
                jSONObjectM48 = next.m48();
                if (!jSONObjectM48.has(m94("鞀\ue321绵", 2082 >>> KeyEvent.getDeadChar(1, 1)).intern())) {
                    try {
                        jSONObjectM48.put(m94("鞀\ue321绵", View.combineMeasuredStates(0, 0) + 29873).intern(), jSONObjectM48.optLong(ik.ﱟ));
                    } catch (JSONException unused) {
                    }
                }
            } else {
                next = it.next();
                jSONObjectM48 = next.m48();
                if (!jSONObjectM48.has(m94("鞀\ue321绵", KeyEvent.getDeadChar(0, 0) + 29873).intern())) {
                    try {
                        jSONObjectM48.put(m94("鞀\ue321绵", View.combineMeasuredStates(0, 0) + 29873).intern(), jSONObjectM48.optLong(ik.ﱟ));
                    } catch (JSONException unused2) {
                    }
                }
            }
            if (this.f83.m68(jSONObjectM48)) {
                int i2 = f72 + 7;
                f75 = i2 % 128;
                int i3 = i2 % 2;
                this.f91.ﻛ(next.m50(), null);
            }
            jSONArray.put(jSONObjectM48);
        }
    }

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private static String m94(String str, int i) {
        String str2;
        Object charArray = str;
        if (str != null) {
            charArray = str.toCharArray();
        }
        char[] cArr = (char[]) charArray;
        synchronized (g.ﾇ) {
            g.ﾒ = i;
            char[] cArr2 = new char[cArr.length];
            g.ｋ = 0;
            while (true) {
                int i2 = g.ｋ;
                if (i2 < cArr.length) {
                    cArr2[i2] = (char) (((long) (cArr[i2] ^ (g.ﾒ * i2))) ^ f76);
                    g.ｋ++;
                } else {
                    str2 = new String(cArr2);
                }
            }
        }
        return str2;
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    public final synchronized void m120(ag agVar) {
        int i = f72 + R$styleable.AppCompatTheme_windowMinWidthMinor;
        f75 = i % 128;
        if ((i % 2 == 0 ? '\'' : '8') == '\'') {
            this.f88.add(agVar);
            throw null;
        }
        this.f88.add(agVar);
        int i2 = f72 + 35;
        f75 = i2 % 128;
        int i3 = i2 % 2;
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    public final void m119() {
        int i = f72 + 13;
        f75 = i % 128;
        int i2 = i % 2;
        try {
            this.f86 = true;
            m126();
            m118();
            int i3 = f72 + R$styleable.AppCompatTheme_switchStyle;
            f75 = i3 % 128;
            if (i3 % 2 != 0) {
            } else {
                throw null;
            }
        } catch (Exception e) {
            kb.ﾇ(m94("鞥\udc27ß璏뤩\uedf1冃蘼쫿", 19373 - (ViewConfiguration.getScrollDefaultDelay() >> 16)).intern(), m95((ViewConfiguration.getKeyRepeatDelay() >> 16) + 358631169, View.MeasureSpec.makeMeasureSpec(0, 0) - 150247158, (short) ((-128) - (ViewConfiguration.getEdgeSlop() >> 16)), 15 - (ExpandableListView.getPackedPositionForChild(0, 0) > 0L ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0L ? 0 : -1)), (byte) (Gravity.getAbsoluteGravity(0, 0) + 91)).intern(), e, false);
        }
    }

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    public final synchronized void m123(je.e eVar) {
        int i = f75 + 75;
        f72 = i % 128;
        int i2 = i % 2;
        this.f90.add(eVar);
        int i3 = f75 + 51;
        f72 = i3 % 128;
        int i4 = i3 % 2;
    }

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    public static JSONObject m104(String str, String str2, String str3, String str4, JSONObject jSONObject) {
        JSONObject jSONObjectJsonObjectInit = IronSourceVideoBridge.jsonObjectInit();
        try {
            jSONObjectJsonObjectInit.put(m94("鞁̣뻺⦚앗", (ViewConfiguration.getGlobalActionKeyTimeout() > 0L ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0L ? 0 : -1)) + 38068).intern(), str);
            jSONObjectJsonObjectInit.put(m94("鞁㨷쳋齴ℇ", 44449 - TextUtils.indexOf("", "", 0, 0)).intern(), str2);
            jSONObjectJsonObjectInit.put(m94("鞁쇧㭥铘칄➴", 22129 - View.MeasureSpec.getSize(0)).intern(), str3);
            if (!TextUtils.isEmpty(str4)) {
                int i = f75 + R$styleable.AppCompatTheme_textAppearanceListItem;
                f72 = i % 128;
                int i2 = i % 2;
                jSONObjectJsonObjectInit.put(m95((ViewConfiguration.getZoomControlsTimeout() > 0L ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0L ? 0 : -1)) + 358631193, (-150247126) - (TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1)), (short) ((-106) - ExpandableListView.getPackedPositionGroup(0L)), TextUtils.indexOf((CharSequence) "", '0') - 4, (byte) (105 - ExpandableListView.getPackedPositionChild(0L))).intern(), str4);
                int i3 = f72 + 77;
                f75 = i3 % 128;
                int i4 = i3 % 2;
            }
            if ((jSONObject != null ? '5' : '_') != '_') {
                int i5 = f72 + 45;
                f75 = i5 % 128;
                int i6 = i5 % 2;
                kc.ﻐ(jSONObjectJsonObjectInit, jSONObject);
                int i7 = f72 + R$styleable.AppCompatTheme_textAppearanceListItem;
                f75 = i7 % 128;
                int i8 = i7 % 2;
            }
        } catch (JSONException e) {
            n.ﻛ(m94("鞥\udc27ß璏뤩\uedf1冃蘼쫿", (ViewConfiguration.getWindowTouchSlop() >> 8) + 19373).intern(), m94("鞡⛯\uf564菠割\ue099뽓䷏᱈\uaacc礰㞰왨钤⌈\uf181耛废\ued46뱲䫵\u197aퟱ晚㓛썐", 45433 - TextUtils.getOffsetBefore("", 0)).intern(), e);
        }
        int i9 = f72 + R$styleable.AppCompatTheme_windowFixedWidthMinor;
        f75 = i9 % 128;
        int i10 = i9 % 2;
        return jSONObjectJsonObjectInit;
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private void m99(String str, JSONObject jSONObject, JSONObject jSONObject2) {
        int i = f72 + 89;
        f75 = i % 128;
        int i2 = i % 2;
        m121(str, jSONObject, jSONObject2, null);
        int i3 = f75 + R$styleable.AppCompatTheme_windowActionBar;
        f72 = i3 % 128;
        int i4 = i3 % 2;
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    public final void m121(String str, JSONObject jSONObject, JSONObject jSONObject2, final it itVar) {
        String strIntern = m94("鞥\udc27ß璏뤩\uedf1冃蘼쫿", 19373 - View.MeasureSpec.getMode(0)).intern();
        StringBuilder sb = new StringBuilder();
        sb.append(m95(TextUtils.indexOf((CharSequence) "", '0', 0, 0) + 358631199, (Process.getElapsedCpuTime() > 0L ? 1 : (Process.getElapsedCpuTime() == 0L ? 0 : -1)) - 150247144, (short) (ExpandableListView.getPackedPositionGroup(0L) + R$styleable.AppCompatTheme_toolbarNavigationButtonStyle), 13 - (SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1)), (byte) (TextUtils.indexOf((CharSequence) "", '0', 0) - 89)).intern());
        sb.append(str);
        sb.append(m94("韄\ueb46渧\ue1ef擘\ue7ed筿﹏焸\uf4eb矗쫣乱셛䐤쟰媎", ExpandableListView.getPackedPositionType(0L) + 31957).intern());
        n.ﾒ(strIntern, sb.toString(), jSONObject);
        try {
            if (m77().m213().contains(str)) {
                String strIntern2 = m94("鞥\udc27ß璏뤩\uedf1冃蘼쫿", 19373 - (ViewConfiguration.getMaximumFlingVelocity() >> 16)).intern();
                StringBuilder sb2 = new StringBuilder();
                sb2.append(m94("鞪歠湆愅搻朖稈緭烕珉皭䧝䲅䁽䍛䙏夠屟引勼嗌⣋⯶⺗\u218d╺㡟㬗㹰", View.resolveSizeAndState(0, 0, 0) + 64747).intern());
                sb2.append(str);
                sb2.append(m95(358631219 - View.getDefaultSize(0, 0), (-150247196) - ((byte) KeyEvent.getModifierMetaStateMask()), (short) ((-49) - Color.red(0)), 11 - (ViewConfiguration.getMaximumDrawingCacheSize() >> 24), (byte) ((-6) - MotionEvent.axisFromString(""))).intern());
                n.ﾒ(strIntern2, sb2.toString());
                return;
            }
            String strIntern3 = m94("鞥\udc27ß璏뤩\uedf1冃蘼쫿", (SystemClock.elapsedRealtime() > 0L ? 1 : (SystemClock.elapsedRealtime() == 0L ? 0 : -1)) + 19372).intern();
            StringBuilder sb3 = new StringBuilder();
            sb3.append(m94("鞰⤛\uea87갪涾⽂\ue08aꉋ揣┱\ue615ꞎ礖㪩ﱲ뷂罂ボ\uf260돧瓀㘂\uf793褻䪴ఁ췘轚䃥ɸ썘蓗", 48781 - KeyEvent.keyCodeFromString("")).intern());
            sb3.append(str);
            n.ﾒ(strIntern3, sb3.toString());
            this.f92.m34(str, jSONObject, jSONObject2, this.f95.ﻛ().ﾒ(), new ae.b() { // from class: com.ironsource.adqualitysdk.sdk.i.ai.9
                @Override // com.ironsource.adqualitysdk.sdk.i.ae.b
                public void onEventGenerated(JSONObject jSONObject3) {
                    ai.m103(ai.this).m68(jSONObject3);
                    ai.m105(ai.this, jSONObject3, new it() { // from class: com.ironsource.adqualitysdk.sdk.i.ai.9.3

                        /* JADX INFO: renamed from: ﱡ, reason: contains not printable characters */
                        private static int f166 = 1;

                        /* JADX INFO: renamed from: ﻏ, reason: contains not printable characters */
                        private static int f167 = 0;

                        /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
                        private static boolean f168 = true;

                        /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
                        private static int f169 = 229;

                        /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
                        private static char[] f170 = {294, 339, 326, 337, 350, 345, 334, 328, 344, 298, 343, 340, 261, 330, 329, 347, 287, 296, 338, 341};

                        /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
                        private static boolean f171 = true;

                        /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
                        private static String m160(int i, int[] iArr, String str2, String str3) throws UnsupportedEncodingException {
                            Object bytes = str3;
                            if (str3 != null) {
                                bytes = str3.getBytes("ISO-8859-1");
                            }
                            byte[] bArr = (byte[]) bytes;
                            Object charArray = str2;
                            if (str2 != null) {
                                charArray = str2.toCharArray();
                            }
                            char[] cArr = (char[]) charArray;
                            synchronized (o.ｋ) {
                                char[] cArr2 = f170;
                                int i2 = f169;
                                if (f168) {
                                    int length = bArr.length;
                                    o.ﾇ = length;
                                    char[] cArr3 = new char[length];
                                    o.ﾒ = 0;
                                    while (o.ﾒ < o.ﾇ) {
                                        int i3 = o.ﾒ;
                                        int i4 = o.ﾇ - 1;
                                        int i5 = o.ﾒ;
                                        cArr3[i3] = (char) (cArr2[bArr[i4 - i5] + i] - i2);
                                        o.ﾒ = i5 + 1;
                                    }
                                    return new String(cArr3);
                                }
                                if (f171) {
                                    int length2 = cArr.length;
                                    o.ﾇ = length2;
                                    char[] cArr4 = new char[length2];
                                    o.ﾒ = 0;
                                    while (o.ﾒ < o.ﾇ) {
                                        int i6 = o.ﾒ;
                                        int i7 = o.ﾇ - 1;
                                        int i8 = o.ﾒ;
                                        cArr4[i6] = (char) (cArr2[cArr[i7 - i8] - i] - i2);
                                        o.ﾒ = i8 + 1;
                                    }
                                    return new String(cArr4);
                                }
                                int length3 = iArr.length;
                                o.ﾇ = length3;
                                char[] cArr5 = new char[length3];
                                o.ﾒ = 0;
                                while (o.ﾒ < o.ﾇ) {
                                    int i9 = o.ﾒ;
                                    int i10 = o.ﾇ - 1;
                                    int i11 = o.ﾒ;
                                    cArr5[i9] = (char) (cArr2[iArr[i10 - i11] - i] - i2);
                                    o.ﾒ = i11 + 1;
                                }
                                return new String(cArr5);
                            }
                        }

                        /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
                        public final void m161() {
                            ai.m112(ai.this);
                            it itVar2 = itVar;
                            if (itVar2 != null) {
                                int i = f167 + 13;
                                f166 = i % 128;
                                try {
                                    if ((i % 2 == 0 ? 'T' : (char) 0) == 0) {
                                        itVar2.ﾒ();
                                        return;
                                    } else {
                                        itVar2.ﾒ();
                                        int i2 = 57 / 0;
                                        return;
                                    }
                                } catch (Exception e) {
                                    kb.ﾒ(m160(127 - (ViewConfiguration.getPressedStateDuration() >> 16), null, null, "\u0089\u0088\u0087\u0086\u0085\u0084\u0083\u0082\u0081").intern(), m160(127 - Gravity.getAbsoluteGravity(0, 0), null, null, "\u0082\u008c\u0087\u0086\u008e\u0084\u0094\u0093\u008c\u0092\u0082\u008c\u008d\u0091\u0086\u0082\u008e\u0090\u008a\u008f\u0082\u008e\u0089\u008d\u0082\u0087\u008d\u008b\u008c\u008b\u008b\u008a").intern(), e, false, false, true);
                                }
                            }
                            int i3 = f167 + 19;
                            f166 = i3 % 128;
                            int i4 = i3 % 2;
                        }
                    });
                }
            });
            int i = f72 + 59;
            f75 = i % 128;
            if (!(i % 2 == 0)) {
            } else {
                throw null;
            }
        } catch (Exception e) {
            kb.ﾒ(m94("鞥\udc27ß璏뤩\uedf1冃蘼쫿", 19374 - (SystemClock.elapsedRealtime() > 0L ? 1 : (SystemClock.elapsedRealtime() == 0L ? 0 : -1))).intern(), m95(358631239 - View.MeasureSpec.getMode(0), (ViewConfiguration.getMaximumFlingVelocity() >> 16) - 150247158, (short) (14 - (Process.getElapsedCpuTime() > 0L ? 1 : (Process.getElapsedCpuTime() == 0L ? 0 : -1))), 8 - (ViewConfiguration.getLongPressTimeout() >> 16), (byte) ((ViewConfiguration.getEdgeSlop() >> 16) - 43)).intern(), e, false, false, true);
        }
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private static String m96(je jeVar) {
        int i = f75 + R$styleable.AppCompatTheme_textAppearanceListItem;
        f72 = i % 128;
        int i2 = i % 2;
        String str = jeVar.ﾇ(m95(358631257 - (ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1)), (ViewConfiguration.getMaximumDrawingCacheSize() >> 24) - 150247112, (short) ((ViewConfiguration.getPressedStateDuration() >> 16) - 48), (ViewConfiguration.getScrollBarSize() >> 8) + 6, (byte) ((-105) - ((byte) KeyEvent.getModifierMetaStateMask()))).intern());
        if (!(TextUtils.isEmpty(str))) {
            return str;
        }
        int i3 = f75 + 53;
        f72 = i3 % 128;
        int i4 = i3 % 2;
        String string = UUID.randomUUID().toString();
        jeVar.ﾒ(m95(358631255 - TextUtils.indexOf((CharSequence) "", '0', 0, 0), (-150247112) - (ViewConfiguration.getScrollDefaultDelay() >> 16), (short) ((-49) - TextUtils.lastIndexOf("", '0')), 6 - (ViewConfiguration.getEdgeSlop() >> 16), (byte) ((ViewConfiguration.getScrollBarFadeDuration() >> 16) - 104)).intern(), string);
        return string;
    }

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private static int m102(je jeVar) {
        String str = jeVar.ﾇ(m94("鞍ꤳ\ueae2⯡浳긜\uefc1ₘ扥ꌁ", (ExpandableListView.getPackedPositionForGroup(0) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0L ? 0 : -1)) + 16057).intern());
        int i = 1;
        if ((!TextUtils.isEmpty(str) ? ' ' : (char) 24) == ' ') {
            int i2 = f72 + R$styleable.AppCompatTheme_textAppearanceSearchResultSubtitle;
            f75 = i2 % 128;
            i = !(i2 % 2 == 0) ? 1 + Integer.parseInt(str) : Integer.parseInt(str) + 0;
        }
        jeVar.ﾒ(m94("鞍ꤳ\ueae2⯡浳긜\uefc1ₘ扥ꌁ", 16057 - TextUtils.getTrimmedLength("")).intern(), String.valueOf(i));
        int i3 = f75 + R$styleable.AppCompatTheme_windowActionModeOverlay;
        f72 = i3 % 128;
        int i4 = i3 % 2;
        return i;
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private void m100(JSONObject jSONObject, it itVar) {
        m110(jSONObject);
        af afVar = new af(ja.ﾒ(jSONObject));
        afVar.m51(m77().m215());
        this.f91.ﻛ(afVar.m50(), itVar);
        m106(afVar.m48());
        s.ｋ(itVar);
        int i = f75 + 13;
        f72 = i % 128;
        int i2 = i % 2;
    }

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private synchronized void m107(boolean z) {
        int i = f75 + 31;
        f72 = i % 128;
        if (i % 2 != 0) {
            this.f89 = z;
            throw null;
        }
        this.f89 = z;
    }

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private void m106(final JSONObject jSONObject) {
        final ArrayList arrayList;
        if (r.ﻛ().ﾒ()) {
            synchronized (this) {
                arrayList = new ArrayList(this.f88);
            }
            s.ｋ(new it() { // from class: com.ironsource.adqualitysdk.sdk.i.ai.1
                /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
                public final void m127() {
                    Iterator it = arrayList.iterator();
                    while (it.hasNext()) {
                        ((ag) it.next()).onEventReceived(jSONObject);
                    }
                }
            });
        }
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private static String m95(int i, int i2, short s, int i3, byte b) {
        String string;
        synchronized (k.ﮐ) {
            StringBuilder sb = new StringBuilder();
            int i4 = f77;
            int i5 = i3 + i4;
            boolean z = i5 == -1;
            if (z) {
                byte[] bArr = f73;
                if (bArr != null) {
                    i5 = (byte) (bArr[f78 + i] + i4);
                } else {
                    i5 = (short) (f71[f78 + i] + i4);
                }
            }
            if (i5 > 0) {
                k.ｋ = ((i + i5) - 2) + f78 + (z ? 1 : 0);
                k.ﻐ = b;
                char c = (char) (i2 + f74);
                k.ﾇ = c;
                sb.append(c);
                k.ﻛ = k.ﾇ;
                k.ﾒ = 1;
                while (k.ﾒ < i5) {
                    byte[] bArr2 = f73;
                    if (bArr2 != null) {
                        int i6 = k.ｋ;
                        k.ｋ = i6 - 1;
                        k.ﾇ = (char) (k.ﻛ + (((byte) (bArr2[i6] + s)) ^ k.ﻐ));
                    } else {
                        short[] sArr = f71;
                        int i7 = k.ｋ;
                        k.ｋ = i7 - 1;
                        k.ﾇ = (char) (k.ﻛ + (((short) (sArr[i7] + s)) ^ k.ﻐ));
                    }
                    sb.append(k.ﾇ);
                    k.ﻛ = k.ﾇ;
                    k.ﾒ++;
                }
            }
            string = sb.toString();
        }
        return string;
    }
}
