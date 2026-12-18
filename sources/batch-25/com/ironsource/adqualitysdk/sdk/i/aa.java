package com.ironsource.adqualitysdk.sdk.i;

import android.graphics.Color;
import android.graphics.ImageFormat;
import android.media.AudioTrack;
import android.os.Process;
import android.os.SystemClock;
import android.text.AndroidCharacter;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.webkit.WebView;
import android.widget.ExpandableListView;
import com.leaf.library.R$styleable;
import java.util.Arrays;
import java.util.List;
import java.util.WeakHashMap;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public final class aa extends w<View> implements View.OnLayoutChangeListener, jn {

    /* JADX INFO: renamed from: ﮐ, reason: contains not printable characters */
    private static int f2 = 1;

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private static int f3;

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private static int[] f4 = {-195962772, -1974950459, 2032398468, 138799625, 1543825826, -577692779, 1357151006, 1309453754, -554458323, -1350134952, 639469298, -207331019, -66273853, 911925232, -1736004684, 696513830, -243687540, 604323};

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private WeakHashMap<View, Boolean> f5;

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private a f6;

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private Class f7;

    public class a extends w.e {

        /* JADX INFO: renamed from: ﮐ, reason: contains not printable characters */
        private static int f8 = 1;

        /* JADX INFO: renamed from: ﱟ, reason: contains not printable characters */
        private static int f9 = 11;

        /* JADX INFO: renamed from: ﺙ, reason: contains not printable characters */
        private static int f10 = 0;

        /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
        private static long f11 = -8479458958448729447L;

        /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
        private String f12;

        /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
        private String f13;

        /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
        private String f14;

        public a(aa aaVar) {
        }

        /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
        public static /* synthetic */ String m17(a aVar) {
            int i = f8 + 29;
            int i2 = i % 128;
            f10 = i2;
            char c = i % 2 != 0 ? (char) 0 : (char) 15;
            String str = aVar.f12;
            if (c == 0) {
                int i3 = 51 / 0;
            }
            int i4 = i2 + R$styleable.AppCompatTheme_toolbarStyle;
            f8 = i4 % 128;
            int i5 = i4 % 2;
            return str;
        }

        /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
        private a m21(String str) {
            int i = f8 + 73;
            int i2 = i % 128;
            f10 = i2;
            if ((i % 2 != 0 ? 'L' : (char) 16) == 'L') {
                this.f14 = str;
                throw null;
            }
            this.f14 = str;
            int i3 = i2 + R$styleable.AppCompatTheme_windowFixedHeightMinor;
            f8 = i3 % 128;
            int i4 = i3 % 2;
            return this;
        }

        public a(aa aaVar, JSONObject jSONObject) {
            m16(jSONObject.optString(m18("\ue2ee띹䧱\ue240들䥥\ue3f0둹仝\ue355뗘九\ue0eb딹侲\ue037몙伾\ue1a6먠䲔\ue108", 21893 - KeyEvent.keyCodeFromString("")).intern()));
            m21(jSONObject.optString(m22("\uffff\u0010\u0003\uffff\u0011\uffdd\u0006\ufffb\r\r￨\ufffb\u0007", 113 - KeyEvent.getDeadChar(0, 0), 12 - TextUtils.lastIndexOf("", '0', 0), false, (ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1))).intern()));
            m20(jSONObject.optString(m18("\ue2e9쪣뉝鯭䎛⬪ჭ\uf88dꀤ觝煇夂ڸ\uee60혊뾴", 10330 - ((byte) KeyEvent.getModifierMetaStateMask())).intern()));
            ｋ(jSONObject.optString(m22("�\u000e\u0004\r￮\t￣\b\u0004\uffff", (Process.myPid() >> 22) + R$styleable.AppCompatTheme_toolbarStyle, 10 - TextUtils.indexOf("", "", 0), false, 1 - MotionEvent.axisFromString("")).intern()));
            ｋ(false);
            ﻛ(!TextUtils.isEmpty(jSONObject.optString(m22("�\u000e\u0004\r￮\t￣\b\u0004\uffff", 113 - (ExpandableListView.getPackedPositionForGroup(0) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0L ? 0 : -1)), (ViewConfiguration.getKeyRepeatTimeout() >> 16) + 10, false, 2 - View.resolveSize(0, 0)).intern())) || jSONObject.optBoolean(m18("\ue2ecꌍ愲❻\ue560ꭸ榥⾡\uedc4돱燜㘘\uf424멇硕㹤", 16871 - (TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1))).intern()) || jSONObject.optBoolean(m22("\u0000\ufff2\u0000\u000e\u0010\u000f\t\u0000\u0004\u0007\uffde\u0000\b\n\r\u0003\uffde�", TextUtils.getTrimmedLength("") + R$styleable.AppCompatTheme_toolbarNavigationButtonStyle, (TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1)) + 18, true, 5 - View.MeasureSpec.makeMeasureSpec(0, 0)).intern()));
            ﻐ(jSONObject.optBoolean(m18("\ue2ecꌍ愲❻\ue560ꭸ榥⾡\uedc4돱燜㘘\uf424멇硕㹤", 16871 - View.resolveSize(0, 0)).intern()));
            ﱡ(jSONObject.optBoolean(m18("\ue2ec螡⡪촽矍ᢚ봩⟵좋浉", 25931 - KeyEvent.getDeadChar(0, 0)).intern()));
            ｋ(TextUtils.isEmpty(jSONObject.optString(m22("￼\uffff\u000e\u000b\b\u0002￦\b\ufffb", TextUtils.indexOf((CharSequence) "", '0', 0, 0) + R$styleable.AppCompatTheme_windowActionBarOverlay, 8 - ImageFormat.getBitsPerPixel(0), false, (ExpandableListView.getPackedPositionForGroup(0) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0L ? 0 : -1)) + 3).intern())) ? null : Arrays.asList(jSONObject.optString(m22("￼\uffff\u000e\u000b\b\u0002￦\b\ufffb", 117 - (ViewConfiguration.getMinimumFlingVelocity() >> 16), 9 - KeyEvent.getDeadChar(0, 0), false, 4 - (SystemClock.uptimeMillis() > 0L ? 1 : (SystemClock.uptimeMillis() == 0L ? 0 : -1))).intern()).split(m18("\ue2b5", 15054 - (SystemClock.uptimeMillis() > 0L ? 1 : (SystemClock.uptimeMillis() == 0L ? 0 : -1))).intern())));
            ﾒ(jSONObject.optBoolean(m18("\ue2ec\uf5d9첚Ꝋ븴鄐槊䂏孢㈠Ԏᷘ\uf489", (AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1)) + 5938).intern(), true));
            ﾇ(false);
            ﱟ(jSONObject.optBoolean(m22("\uffff\n\u0002\u000b\u0003\t\ufffb\ufff9\u0004\ufff7\n\t\u0004\uffdf\ufffb\u0002\u0006", 117 - (ViewConfiguration.getFadingEdgeLength() >> 16), KeyEvent.normalizeMetaState(0) + 17, true, TextUtils.getCapsMode("", 0, 0) + 5).intern()));
            ﺙ(jSONObject.optBoolean(m22("\uffe7\u0006￨\u0007\u000b\f\u0001\u0005\b", KeyEvent.keyCodeFromString("") + R$styleable.AppCompatTheme_tooltipFrameBackground, (ViewConfiguration.getScrollBarSize() >> 8) + 9, false, (Process.myPid() >> 22) + 6).intern()));
            ﻛ(kc.ﾇ(jSONObject.optJSONArray(m22("￠\u0006￫\n\u000e￼\u0000\r￼\t\u0006\u0005\ufffe", (ViewConfiguration.getMaximumFlingVelocity() >> 16) + R$styleable.AppCompatTheme_viewInflaterClass, Color.blue(0) + 13, true, (ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1)) + 7).intern())));
        }

        /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
        public static /* synthetic */ String m15(a aVar) {
            int i = f8 + 35;
            f10 = i % 128;
            char c = i % 2 != 0 ? 'a' : 'X';
            String str = aVar.f14;
            if (c == 'X') {
                return str;
            }
            throw null;
        }

        /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
        private a m16(String str) {
            int i = f8 + 69;
            f10 = i % 128;
            if (!(i % 2 != 0)) {
                this.f12 = str;
                return this;
            }
            this.f12 = str;
            throw null;
        }

        /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
        public static /* synthetic */ String m19(a aVar) {
            int i = f8 + 73;
            f10 = i % 128;
            char c = i % 2 != 0 ? 'T' : ';';
            String str = aVar.f13;
            if (c != 'T') {
                return str;
            }
            throw null;
        }

        /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
        private a m20(String str) {
            int i = f8;
            int i2 = i + 33;
            f10 = i2 % 128;
            if ((i2 % 2 != 0 ? '&' : (char) 29) == '&') {
                this.f13 = str;
                throw null;
            }
            this.f13 = str;
            int i3 = i + 91;
            f10 = i3 % 128;
            if ((i3 % 2 != 0 ? 'W' : 'O') == 'O') {
                return this;
            }
            throw null;
        }

        /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
        private static String m18(String str, int i) {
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
                        cArr2[i2] = (char) (((long) (cArr[i2] ^ (g.ﾒ * i2))) ^ f11);
                        g.ｋ++;
                    } else {
                        str2 = new String(cArr2);
                    }
                }
            }
            return str2;
        }

        /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
        private static String m22(String str, int i, int i2, boolean z, int i3) {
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
                    cArr2[b.ｋ] = (char) (b.ﻐ + i);
                    int i5 = b.ｋ;
                    cArr2[i5] = (char) (cArr2[i5] - f9);
                    b.ｋ = i5 + 1;
                }
                if (i3 > 0) {
                    b.ﾇ = i3;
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

    public aa(JSONObject jSONObject) {
        super(null);
        this.f5 = new WeakHashMap<>();
        this.f6 = new a(this);
        m12(jSONObject);
    }

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private static View m1(View view) {
        int i = f2;
        int i2 = i + 19;
        f3 = i2 % 128;
        if ((i2 % 2 != 0 ? 'Y' : '\'') == 'Y') {
            throw null;
        }
        int i3 = i + 97;
        f3 = i3 % 128;
        int i4 = i3 % 2;
        return view;
    }

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    public final void m7() {
        int i = f2 + 33;
        f3 = i % 128;
        if (!(i % 2 != 0)) {
            ﾇ((p) null);
            jj.ﻛ().ﾇ(this);
        } else {
            ﾇ((p) null);
            jj.ﻛ().ﾇ(this);
            throw null;
        }
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    public final p<WebView, View> m9() {
        int i = f3 + 11;
        int i2 = i % 128;
        f2 = i2;
        int i3 = i % 2;
        int i4 = i2 + 23;
        f3 = i4 % 128;
        if ((i4 % 2 != 0 ? '6' : 'c') == 'c') {
            return this;
        }
        int i5 = 76 / 0;
        return this;
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public final /* synthetic */ View m11(Object obj) {
        int i = f2 + 15;
        f3 = i % 128;
        int i2 = i % 2;
        View viewM1 = m1((View) obj);
        int i3 = f2 + 65;
        f3 = i3 % 128;
        if ((i3 % 2 != 0 ? (char) 24 : (char) 30) == 30) {
            return viewM1;
        }
        int i4 = 66 / 0;
        return viewM1;
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public final /* synthetic */ void m14(Object obj, List list) {
        int i = f3 + 43;
        f2 = i % 128;
        boolean z = i % 2 == 0;
        m0((View) obj, list);
        if (z) {
            throw null;
        }
        int i2 = f2 + 97;
        f3 = i2 % 128;
        int i3 = i2 % 2;
    }

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private View m2(View view, String str) {
        ViewGroup viewGroup;
        int i;
        int i2 = f3 + 79;
        int i3 = i2 % 128;
        f2 = i3;
        if (i2 % 2 == 0) {
            boolean z = view instanceof ViewGroup;
            throw null;
        }
        if (view instanceof ViewGroup) {
            int i4 = i3 + 77;
            f3 = i4 % 128;
            if (i4 % 2 != 0) {
                viewGroup = (ViewGroup) view;
                i = 1;
            } else {
                viewGroup = (ViewGroup) view;
                i = 0;
            }
            while (true) {
                if (!(i < viewGroup.getChildCount())) {
                    break;
                }
                View childAt = viewGroup.getChildAt(i);
                if (!(!childAt.getClass().getName().startsWith(str))) {
                    return childAt;
                }
                View viewM2 = m2(childAt, str);
                if (viewM2 != null) {
                    return viewM2;
                }
                i++;
            }
        }
        return null;
    }

    @Override // android.view.View.OnLayoutChangeListener
    public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        int i9 = f3 + R$styleable.AppCompatTheme_textAppearanceSearchResultSubtitle;
        f2 = i9 % 128;
        int i10 = i9 % 2;
        try {
            View viewM3 = m3(view, this.f7);
            if (!(viewM3 == null)) {
                int i11 = f3 + R$styleable.AppCompatTheme_switchStyle;
                f2 = i11 % 128;
                if ((i11 % 2 == 0 ? '#' : '_') == '_') {
                    m6(viewM3);
                    view.removeOnLayoutChangeListener(this);
                } else {
                    m6(viewM3);
                    view.removeOnLayoutChangeListener(this);
                    throw null;
                }
            }
        } catch (Throwable th) {
            kb.ﾇ(m4(new int[]{1129516775, -1303352334, -2101213116, 156721360, -1034859228, 1689706910, 154523856, -264714292, -696253829, -1596625137}, 'C' - AndroidCharacter.getMirror('0')).intern(), m4(new int[]{1277651798, -73075828, 1075651811, -1570608783, 1759727075, 77633652, -1305248445, 134319199, 561352239, 1369803384, -1295515608, 403547890}, 23 - (ViewConfiguration.getMaximumFlingVelocity() >> 16)).intern(), th, false);
        }
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    public final void m10(View view) {
        View viewM2;
        View viewM3 = m3(view, this.f7);
        if (viewM3 != null) {
            m6(viewM3);
            return;
        }
        if (!(TextUtils.isEmpty(a.m19(this.f6))) && (viewM2 = m2(view, a.m19(this.f6))) != null) {
            int i = f2 + 19;
            f3 = i % 128;
            int i2 = i % 2;
            viewM2.addOnLayoutChangeListener(this);
            if (i2 != 0) {
                throw null;
            }
        }
        int i3 = f2 + 57;
        f3 = i3 % 128;
        if ((i3 % 2 != 0 ? 'N' : (char) 20) == 20) {
        } else {
            throw null;
        }
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public final void m12(JSONObject jSONObject) {
        a aVar = new a(this, jSONObject);
        ｋ(aVar);
        this.f6 = aVar;
        try {
            this.f7 = Class.forName(a.m15(aVar));
            int i = f2 + R$styleable.AppCompatTheme_windowFixedWidthMinor;
            f3 = i % 128;
            int i2 = i % 2;
            m5();
            int i3 = f2 + 95;
            f3 = i3 % 128;
            if ((i3 % 2 != 0 ? '#' : ',') != '#') {
            } else {
                throw null;
            }
        } catch (ClassNotFoundException e) {
            String strIntern = m4(new int[]{1129516775, -1303352334, -2101213116, 156721360, -1034859228, 1689706910, 154523856, -264714292, -696253829, -1596625137}, 19 - ExpandableListView.getPackedPositionGroup(0L)).intern();
            StringBuilder sb = new StringBuilder();
            sb.append(m4(new int[]{1277651798, -73075828, 157021924, -1170254582, 994903990, -1347846206, 1359229212, 1802901281, -505145627, -742090904, -768612974, -2144440920, -2094029601, 434054352, 2145809065, 1992710471}, 32 - (Process.getElapsedCpuTime() > 0L ? 1 : (Process.getElapsedCpuTime() == 0L ? 0 : -1))).intern());
            sb.append(a.m15(aVar));
            sb.append(m4(new int[]{-1854616036, -2017920942}, 2 - (TypedValue.complexToFloat(0) > 0.0f ? 1 : (TypedValue.complexToFloat(0) == 0.0f ? 0 : -1))).intern());
            sb.append(e.getLocalizedMessage());
            n.ﱡ(strIntern, sb.toString());
        }
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public final ab m13() {
        ad adVar = new ad();
        int i = f3 + 77;
        f2 = i % 128;
        int i2 = i % 2;
        return adVar;
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private void m6(View view) {
        if ((!this.f5.containsKey(view) ? 'B' : '8') != 'B') {
            return;
        }
        int i = f2 + 35;
        f3 = i % 128;
        int i2 = i % 2;
        this.f5.put(view, Boolean.TRUE);
        ﻐ(view, Integer.toHexString(view.hashCode()));
        int i3 = f3 + 17;
        f2 = i3 % 128;
        int i4 = i3 % 2;
    }

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    public final void m8(View view) {
        int i = f3 + 37;
        f2 = i % 128;
        if ((i % 2 == 0 ? (char) 27 : '^') != 27) {
            View viewM3 = m3(view, this.f7);
            if (viewM3 != null) {
                if ((this.f5.remove(viewM3) != null ? '!' : (char) 2) != 2) {
                    int i2 = f3 + 31;
                    f2 = i2 % 128;
                    int i3 = i2 % 2;
                    ﻐ((Object) view);
                    if (i3 == 0) {
                        int i4 = 14 / 0;
                        return;
                    }
                    return;
                }
                return;
            }
            return;
        }
        m3(view, this.f7);
        try {
            throw null;
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private void m5() {
        int i = f3 + 87;
        f2 = i % 128;
        if ((i % 2 == 0 ? (char) 23 : '2') == '2') {
            jj.ﻛ().ﻛ(this);
        } else {
            jj.ﻛ().ﻛ(this);
            throw null;
        }
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private View m3(View view, Class cls) {
        int i = f2 + R$styleable.AppCompatTheme_windowMinWidthMinor;
        f3 = i % 128;
        int i2 = i % 2;
        if ((view instanceof ViewGroup ? 'Z' : 'b') == 'b') {
            return null;
        }
        ViewGroup viewGroup = (ViewGroup) view;
        int i3 = 0;
        while (i3 < viewGroup.getChildCount()) {
            int i4 = f2 + 35;
            f3 = i4 % 128;
            int i5 = i4 % 2;
            View childAt = viewGroup.getChildAt(i3);
            if (cls.isAssignableFrom(childAt.getClass())) {
                return childAt;
            }
            View viewM3 = m3(childAt, cls);
            if (viewM3 != null) {
                return viewM3;
            }
            i3++;
            int i6 = f2 + 57;
            f3 = i6 % 128;
            int i7 = i6 % 2;
        }
        return null;
    }

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private void m0(View view, List<WebView> list) {
        int i = f3 + 13;
        f2 = i % 128;
        if (i % 2 != 0) {
            ke.ｋ(view, WebView.class, a.m17(this.f6), true, false, null, ((w.e) this.f6).ﾇ, list);
        } else {
            ke.ｋ(view, WebView.class, a.m17(this.f6), false, false, null, ((w.e) this.f6).ﾇ, list);
        }
        int i2 = f3 + R$styleable.AppCompatTheme_tooltipFrameBackground;
        f2 = i2 % 128;
        if ((i2 % 2 == 0 ? '!' : ' ') != ' ') {
            int i3 = 8 / 0;
        }
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private static String m4(int[] iArr, int i) {
        String str;
        synchronized (d.ﾇ) {
            char[] cArr = new char[4];
            char[] cArr2 = new char[iArr.length << 1];
            int[] iArr2 = (int[]) f4.clone();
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
}
