package com.ironsource.adqualitysdk.sdk.i;

import android.graphics.Color;
import android.graphics.ImageFormat;
import android.graphics.drawable.Drawable;
import android.media.AudioTrack;
import android.os.Process;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.Gravity;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import com.leaf.library.R$styleable;
import com.safedk.android.internal.partials.IronSourceVideoBridge;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public final class au {

    /* JADX INFO: renamed from: ﭖ, reason: contains not printable characters */
    private static int f271 = 0;

    /* JADX INFO: renamed from: ﭸ, reason: contains not printable characters */
    private static short[] f272 = null;

    /* JADX INFO: renamed from: ﮉ, reason: contains not printable characters */
    private static int f273 = 1;

    /* JADX INFO: renamed from: ﮐ, reason: contains not printable characters */
    private static int f274 = 91;

    /* JADX INFO: renamed from: ﱟ, reason: contains not printable characters */
    private static long f275 = -2712609236675154410L;

    /* JADX INFO: renamed from: ﱡ, reason: contains not printable characters */
    private static int f276 = -1881330655;

    /* JADX INFO: renamed from: ﺙ, reason: contains not printable characters */
    private static int f277 = 419090097;

    /* JADX INFO: renamed from: ﻏ, reason: contains not printable characters */
    private static byte[] f278 = {51, 61, -59, 59, -61, 39, 20, -21, 21, -18, 49, -59, 20, -23, 19, 45, -15, -49, 51, -63, 59, 55, -64, 63, -59, 114, -13, 49, -59, 52, -55, 51, 13, -9, -56, 58, -124, -118, 114, -116, 116, -112, -93, 92, -94, 89, -122, 114, -93, 94, -92, -102, 70, 120, -124, 118, -116, -128, 119, -120, 114, -59, 58, -114, -126, -78, 68, -122, 114, -125, 126, -124, -70, 64, 127, -115, 89, 85, 87, -120, 105, -125, -65, -76, 67, -26, -63, -53, 54, 52, -53, -53, 38, 55, 3, -10, -77, 68, 75, 0, 0, 0, 0, 0, 0, 0, 0, 0};

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private JSONObject f279;

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private JSONObject f280;

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private final List<String> f281;

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private final List<String> f283 = Arrays.asList(m297("\uf49f\uf4fc衊☳洧ㅦﭹ\uf115䲦䀳▆㦑葀㢜\ufdde膥\udde0\uf148됰졅ᖖꤠಝჵ", ViewConfiguration.getWindowTouchSlop() >> 8).intern(), m297("\uea35\uea54憪쿒朝㭕߹\u0dc9刂꧕⾵앍髲텱\uf7eb絠썔ᢸ빏", ViewConfiguration.getMaximumDrawingCacheSize() >> 24).intern(), "");

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private final List<String> f282 = new ArrayList();

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    public static /* synthetic */ void m296(au auVar, String str) {
        int i = f273 + 41;
        f271 = i % 128;
        int i2 = i % 2;
        auVar.m298(str);
        int i3 = f271 + 35;
        f273 = i3 % 128;
        int i4 = i3 % 2;
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0024 */
    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private void m298(String str) {
        int i = f273 + R$styleable.AppCompatTheme_textAppearanceListItemSmall;
        f271 = i % 128;
        if (i % 2 != 0) {
            int i2 = 14 / 0;
            if (!TextUtils.isEmpty(str)) {
                try {
                    this.f279 = IronSourceVideoBridge.jsonObjectInit(str);
                    return;
                } catch (JSONException unused) {
                }
            }
        } else if (!TextUtils.isEmpty(str)) {
            try {
                this.f279 = IronSourceVideoBridge.jsonObjectInit(str);
                return;
            } catch (JSONException unused2) {
            }
        }
        int i3 = f271 + 73;
        f273 = i3 % 128;
        int i4 = i3 % 2;
    }

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    public final void m304(ix ixVar) {
        m298(ixVar.ﻐ(m295((byte) (Gravity.getAbsoluteGravity(0, 0) - 55), (short) (TextUtils.lastIndexOf("", '0', 0, 0) + 1), (-82) - (KeyEvent.getMaxKeyCode() >> 16), (-419090011) - (Process.myPid() >> 22), 1881330771 - (ViewConfiguration.getMaximumDrawingCacheSize() >> 24)).intern(), m295((byte) (1 - Color.blue(0)), (short) ((-1) - ExpandableListView.getPackedPositionChild(0L)), (-88) - TextUtils.getCapsMode("", 0, 0), Color.red(0) - 419090003, 1881330709 - TextUtils.lastIndexOf("", '0', 0)).intern(), new ip() { // from class: com.ironsource.adqualitysdk.sdk.i.au.4
            /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
            public final void m309(String str) {
                au.m296(au.this, str);
            }
        }));
        int i = f273 + R$styleable.AppCompatTheme_textColorSearchUrl;
        f271 = i % 128;
        if (!(i % 2 == 0)) {
            int i2 = 96 / 0;
        }
    }

    /* JADX INFO: renamed from: ﮐ, reason: contains not printable characters */
    public final String m299() {
        int i = f273 + 43;
        f271 = i % 128;
        int i2 = i % 2;
        String strOptString = this.f279.optString(m297("胾肚㽋鄩冤෬뷥럓", 1 - (AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1))).intern(), m297("ꃳꂒ鬼㕞㴔慔\ue667", ViewConfiguration.getMaximumDrawingCacheSize() >> 24).intern());
        int i3 = f271 + R$styleable.AppCompatTheme_tooltipFrameBackground;
        f273 = i3 % 128;
        if ((i3 % 2 == 0 ? '9' : '/') != '9') {
            return strOptString;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ﱡ, reason: contains not printable characters */
    public final int m300() {
        int i = f271 + 83;
        f273 = i % 128;
        int i2 = i % 2;
        int iOptInt = this.f279.optInt(m295((byte) (64 - TextUtils.indexOf((CharSequence) "", '0', 0, 0)), (short) TextUtils.getOffsetBefore("", 0), (-87) - (ViewConfiguration.getKeyRepeatDelay() >> 16), (-419090001) - (ViewConfiguration.getScrollDefaultDelay() >> 16), 1881330754 - (ExpandableListView.getPackedPositionForGroup(0) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0L ? 0 : -1))).intern(), 3000);
        int i3 = f271 + 69;
        f273 = i3 % 128;
        int i4 = i3 % 2;
        return iOptInt;
    }

    /* JADX INFO: renamed from: ﺙ, reason: contains not printable characters */
    public final JSONObject m301() {
        JSONObject jSONObjectOptJSONObject = this.f279.optJSONObject(m297("\uf56b\uf50f뾲ᇐ祧┭␒⸳", (-1) - (ExpandableListView.getPackedPositionForChild(0, 0) > 0L ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0L ? 0 : -1))).intern());
        if ((jSONObjectOptJSONObject == null ? 'S' : ':') == ':') {
            return jSONObjectOptJSONObject;
        }
        int i = f271;
        int i2 = i + R$styleable.AppCompatTheme_textAppearanceListItemSmall;
        f273 = i2 % 128;
        if ((i2 % 2 == 0 ? '\b' : (char) 15) == '\b') {
            try {
                throw null;
            } catch (Throwable th) {
                throw th;
            }
        }
        JSONObject jSONObject = this.f280;
        int i3 = i + 5;
        f273 = i3 % 128;
        int i4 = i3 % 2;
        return jSONObject;
    }

    /* JADX INFO: renamed from: ﻏ, reason: contains not printable characters */
    public final List<String> m302() {
        List<String> list = kc.ﻛ(this.f279, m297("㔚㕿㜾饜\ude0b艟쫉", KeyEvent.keyCodeFromString("")).intern(), new ArrayList());
        int i = f273 + 37;
        f271 = i % 128;
        if ((i % 2 == 0 ? (char) 5 : (char) 2) == 5) {
            return list;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    public final List<String> m305() {
        List<String> list = kc.ﻛ(this.f279, m297("꭪ꬌ骋㓩\uee3d뉩፴", Color.red(0)).intern(), new ArrayList());
        int i = f271 + 25;
        f273 = i % 128;
        int i2 = i % 2;
        return list;
    }

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    public final List<String> m306() {
        int i = f271 + R$styleable.AppCompatTheme_toolbarStyle;
        f273 = i % 128;
        int i2 = i % 2;
        List<String> list = kc.ﻛ(this.f279, m297("梯棆龩㇜浊ㄖ㊗", ViewConfiguration.getTouchSlop() >> 8).intern(), this.f282);
        int i3 = f273 + 91;
        f271 = i3 % 128;
        if ((i3 % 2 != 0 ? (char) 19 : 'R') != 19) {
            return list;
        }
        int i4 = 56 / 0;
        return list;
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public final int m308() {
        int i = f273 + 85;
        f271 = i % 128;
        int i2 = i % 2;
        int iOptInt = this.f279.optInt(m295((byte) ((ViewConfiguration.getEdgeSlop() >> 16) - 88), (short) (ViewConfiguration.getWindowTouchSlop() >> 8), TextUtils.indexOf((CharSequence) "", '0') - 86, (-419090022) - TextUtils.indexOf((CharSequence) "", '0', 0), (ViewConfiguration.getWindowTouchSlop() >> 8) + 1881330774).intern(), 7);
        int i3 = f273 + 35;
        f271 = i3 % 128;
        int i4 = i3 % 2;
        return iOptInt;
    }

    public au() {
        List<String> listAsList = Arrays.asList(m295((byte) (TextUtils.indexOf((CharSequence) "", '0') + 55), (short) (ViewConfiguration.getScrollBarFadeDuration() >> 16), (-16777270) - Color.rgb(0, 0, 0), Gravity.getAbsoluteGravity(0, 0) - 419090097, 1881330754 - TextUtils.getOffsetAfter("", 0)).intern(), m295((byte) ((-127) - (ViewConfiguration.getJumpTapTimeout() >> 16)), (short) (ViewConfiguration.getScrollDefaultDelay() >> 16), (SystemClock.elapsedRealtime() > 0L ? 1 : (SystemClock.elapsedRealtime() == 0L ? 0 : -1)) - 51, Color.alpha(0) - 419090061, (ViewConfiguration.getFadingEdgeLength() >> 16) + 1881330754).intern(), m297("䶈䷡鄖㽯█禊䢜䊮\uf5a2奤浽詧㵟⇌땸㈇擮\ue805ﳛ箤겛끭䑯ꍊ푙磀谂\ueb48ῑ㼧ퟂᒫ䞒蝢Ὢ屟輼俐朇藲㛑ᘢ꺺춯纎\ude80\uf662畗", (-1) - TextUtils.indexOf((CharSequence) "", '0', 0, 0)).intern(), m297("䵁䴨퀌繵᱉䁋莏覽\uf56b\u187e咼䅴㶖惖貹樂搧ꤟ씚낷걒\uf177綮桙풐㧚뗃⁛ἤ縺\uee59\udf94䝇왿⚺靗迲໗廎仹㘰场靣ڔ繒龇쾾빋ꛠ\ue7df߆", MotionEvent.axisFromString("") + 1).intern());
        this.f281 = listAsList;
        m297("逳遄뛎\u18ae嶂Ǟ职", View.MeasureSpec.makeMeasureSpec(0, 0)).intern();
        m295((byte) ((-88) - (ViewConfiguration.getMinimumFlingVelocity() >> 16)), (short) View.MeasureSpec.getSize(0), (ViewConfiguration.getPressedStateDuration() >> 16) - 87, Drawable.resolveOpacity(0, 0) - 419090021, View.MeasureSpec.getMode(0) + 1881330774).intern();
        m297("梯棆龩㇜浊ㄖ㊗", TextUtils.indexOf("", "")).intern();
        m295((byte) (121 - KeyEvent.getDeadChar(0, 0)), (short) (ViewConfiguration.getJumpTapTimeout() >> 16), (-87) - (ViewConfiguration.getScrollBarFadeDuration() >> 16), (-419090018) - Color.argb(0, 0, 0, 0), 1881330760 - (ViewConfiguration.getWindowTouchSlop() >> 8)).intern();
        m297("꭪ꬌ骋㓩\uee3d뉩፴", TextUtils.indexOf((CharSequence) "", '0', 0) + 1).intern();
        m297("㔚㕿㜾饜\ude0b艟쫉", ViewConfiguration.getFadingEdgeLength() >> 16).intern();
        m295((byte) ((ViewConfiguration.getKeyRepeatTimeout() >> 16) - 69), (short) (1 - (AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1))), (ViewConfiguration.getEdgeSlop() >> 16) - 87, (Process.myPid() >> 22) - 419090015, TextUtils.indexOf((CharSequence) "", '0') + 1881330761).intern();
        this.f279 = IronSourceVideoBridge.jsonObjectInit();
        this.f280 = IronSourceVideoBridge.jsonObjectInit();
        try {
            Iterator<String> it = listAsList.iterator();
            while (it.hasNext()) {
                this.f280.put(it.next(), m295((byte) (View.MeasureSpec.getSize(0) + 28), (short) ((-1) - TextUtils.lastIndexOf("", '0', 0, 0)), (-90) - TextUtils.lastIndexOf("", '0', 0), (-419090012) - (ViewConfiguration.getMaximumDrawingCacheSize() >> 24), 1881330769 - Color.green(0)).intern());
            }
        } catch (JSONException unused) {
        }
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private static String m295(byte b, short s, int i, int i2, int i3) {
        String string;
        synchronized (k.ﮐ) {
            StringBuilder sb = new StringBuilder();
            int i4 = f274;
            int i5 = i + i4;
            boolean z = i5 == -1;
            if (z) {
                byte[] bArr = f278;
                if (bArr != null) {
                    i5 = (byte) (bArr[f277 + i2] + i4);
                } else {
                    i5 = (short) (f272[f277 + i2] + i4);
                }
            }
            if (i5 > 0) {
                k.ｋ = ((i2 + i5) - 2) + f277 + (z ? 1 : 0);
                k.ﻐ = b;
                char c = (char) (i3 + f276);
                k.ﾇ = c;
                sb.append(c);
                k.ﻛ = k.ﾇ;
                k.ﾒ = 1;
                while (k.ﾒ < i5) {
                    byte[] bArr2 = f278;
                    if (bArr2 != null) {
                        int i6 = k.ｋ;
                        k.ｋ = i6 - 1;
                        k.ﾇ = (char) (k.ﻛ + (((byte) (bArr2[i6] + s)) ^ k.ﻐ));
                    } else {
                        short[] sArr = f272;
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

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    public final int m303() {
        int i = f271 + 37;
        f273 = i % 128;
        int i2 = i % 2;
        int iOptInt = this.f279.optInt(m295((byte) (121 - (ViewConfiguration.getMaximumFlingVelocity() >> 16)), (short) View.MeasureSpec.makeMeasureSpec(0, 0), (SystemClock.uptimeMillis() > 0L ? 1 : (SystemClock.uptimeMillis() == 0L ? 0 : -1)) - 88, (ExpandableListView.getPackedPositionForChild(0, 0) > 0L ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0L ? 0 : -1)) - 419090017, ImageFormat.getBitsPerPixel(0) + 1881330761).intern(), 2);
        int i3 = f271 + R$styleable.AppCompatTheme_windowMinWidthMinor;
        f273 = i3 % 128;
        int i4 = i3 % 2;
        return iOptInt;
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public final List<String> m307() {
        JSONObject jSONObject;
        int maxKeyCode;
        int i = f271 + 79;
        f273 = i % 128;
        if ((i % 2 == 0 ? (char) 25 : '@') != 25) {
            jSONObject = this.f279;
            maxKeyCode = KeyEvent.getMaxKeyCode() >> 16;
        } else {
            jSONObject = this.f279;
            maxKeyCode = KeyEvent.getMaxKeyCode() / 99;
        }
        List<String> list = kc.ﻛ(jSONObject, m297("逳遄뛎\u18ae嶂Ǟ职", maxKeyCode).intern(), this.f283);
        int i2 = f273 + 15;
        f271 = i2 % 128;
        if ((i2 % 2 != 0 ? ',' : 'K') != ',') {
            return list;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private static String m297(String str, int i) {
        String str2;
        Object charArray = str;
        if (str != null) {
            charArray = str.toCharArray();
        }
        char[] cArr = (char[]) charArray;
        synchronized (f.ﾒ) {
            char[] cArr2 = f.ﾒ(f275, cArr, i);
            f.ﾇ = 4;
            while (true) {
                int i2 = f.ﾇ;
                if (i2 < cArr2.length) {
                    f.ﻛ = i2 - 4;
                    int i3 = f.ﾇ;
                    cArr2[i3] = (char) (((long) (cArr2[i3] ^ cArr2[i3 % 4])) ^ (((long) f.ﻛ) * f275));
                    f.ﾇ++;
                } else {
                    str2 = new String(cArr2, 4, cArr2.length - 4);
                }
            }
        }
        return str2;
    }
}
