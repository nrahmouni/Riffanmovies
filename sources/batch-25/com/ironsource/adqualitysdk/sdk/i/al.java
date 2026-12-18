package com.ironsource.adqualitysdk.sdk.i;

import android.graphics.Color;
import android.graphics.PointF;
import android.graphics.drawable.Drawable;
import android.media.AudioTrack;
import android.os.Process;
import android.text.AndroidCharacter;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import com.ironsource.adqualitysdk.sdk.ISAdQualitySegment;
import com.leaf.library.R$styleable;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public final class al {

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private static char[] f180 = {'s', 'e', 't', '_', 'g', 'm', 'n', 'a', 'l', 'v', 'p', 'y', 'i', 'u', 'c', 'd'};

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private static char f181 = 4;

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private static int f182 = 1;

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private static int f183;

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private final ai f184;

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public final void m172(ISAdQualitySegment iSAdQualitySegment) {
        ai aiVar;
        String strM170;
        int i = f182 + R$styleable.AppCompatTheme_toolbarStyle;
        f183 = i % 128;
        if (i % 2 != 0) {
            aiVar = this.f184;
            strM170 = m170((byte) (100 >>> (PointF.length(2.0f, 0.0f) > 1.0f ? 1 : (PointF.length(2.0f, 0.0f) == 1.0f ? 0 : -1))), "\u0001\u0002\u0003\u0000\u0001\u0002\u0005\u0006\u0002\u0005\u0096", 83 >>> View.MeasureSpec.makeMeasureSpec(1, 1));
        } else {
            aiVar = this.f184;
            strM170 = m170((byte) (34 - (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1))), "\u0001\u0002\u0003\u0000\u0001\u0002\u0005\u0006\u0002\u0005\u0096", 11 - View.MeasureSpec.makeMeasureSpec(0, 0));
        }
        aiVar.m125(strM170.intern(), m171(iSAdQualitySegment));
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private static String m170(byte b, String str, int i) {
        String str2;
        Object charArray = str;
        if (str != null) {
            charArray = str.toCharArray();
        }
        char[] cArr = (char[]) charArray;
        synchronized (i.ﻏ) {
            char[] cArr2 = f180;
            char c = f181;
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
    private static JSONObject m171(ISAdQualitySegment iSAdQualitySegment) {
        JSONObject jSONObject = new JSONObject(iSAdQualitySegment.getCustomData());
        try {
            if (!TextUtils.isEmpty(iSAdQualitySegment.getName())) {
                int i = f182 + 47;
                f183 = i % 128;
                jSONObject.put(i % 2 != 0 ? m170((byte) (R$styleable.AppCompatTheme_viewInflaterClass >> ExpandableListView.getPackedPositionChild(0L)), "\u0004\b\u0007\u0006", Drawable.resolveOpacity(0, 0) * 3).intern() : m170((byte) (ExpandableListView.getPackedPositionChild(0L) + 48), "\u0004\b\u0007\u0006", 4 - Drawable.resolveOpacity(0, 0)).intern(), iSAdQualitySegment.getName());
            }
            if ((iSAdQualitySegment.getAge() != -1 ? (char) 3 : (char) 21) == 3) {
                jSONObject.put(m170((byte) (TextUtils.lastIndexOf("", '0') + 50), "\u0003\u0004\u0005\u0000", AndroidCharacter.getMirror('0') - ',').intern(), iSAdQualitySegment.getAge());
            }
            if ((!TextUtils.isEmpty(iSAdQualitySegment.getGender()) ? 'c' : 'Z') != 'Z') {
                jSONObject.put(m170((byte) (63 - TextUtils.lastIndexOf("", '0', 0)), "\u0004\b\u0002\u0005", 4 - KeyEvent.getDeadChar(0, 0)).intern(), iSAdQualitySegment.getGender());
            }
            if (iSAdQualitySegment.getLevel() != -1) {
                int i2 = f183 + 21;
                f182 = i2 % 128;
                int i3 = i2 % 2;
                jSONObject.put(m170((byte) (119 - (ViewConfiguration.getFadingEdgeLength() >> 16)), "\u0004\f\n\t", 4 - ((Process.getThreadPriority(0) + 20) >> 6)).intern(), iSAdQualitySegment.getLevel());
            }
            if (iSAdQualitySegment.getIsPaying() != null) {
                jSONObject.put(m170((byte) (113 - TextUtils.lastIndexOf("", '0', 0)), "\u0002\b\u000b\u000f", (ViewConfiguration.getWindowTouchSlop() >> 8) + 4).intern(), iSAdQualitySegment.getIsPaying().get());
            }
            if ((iSAdQualitySegment.getInAppPurchasesTotal() != -1.0d ? 'X' : (char) 15) == 'X') {
                jSONObject.put(m170((byte) (((byte) KeyEvent.getModifierMetaStateMask()) + 34), "\u0004\u0000\u0006\u000b\u0095", Color.alpha(0) + 5).intern(), iSAdQualitySegment.getInAppPurchasesTotal());
            }
            if (iSAdQualitySegment.getUserCreationDate() != 0) {
                int i4 = f182 + 19;
                f183 = i4 % 128;
                int i5 = i4 % 2;
                jSONObject.put(m170((byte) (123 - (AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1))), "\u0001\f\u000f\f", TextUtils.getTrimmedLength("") + 4).intern(), iSAdQualitySegment.getUserCreationDate());
            }
        } catch (JSONException unused) {
        }
        return jSONObject;
    }

    public al(ai aiVar) {
        this.f184 = aiVar;
    }
}
