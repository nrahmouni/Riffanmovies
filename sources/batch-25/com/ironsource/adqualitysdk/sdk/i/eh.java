package com.ironsource.adqualitysdk.sdk.i;

import android.graphics.Color;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import com.leaf.library.R$styleable;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public final class eh extends ej {

    /* JADX INFO: renamed from: ﱟ, reason: contains not printable characters */
    private static int f722 = 1;

    /* JADX INFO: renamed from: ﺙ, reason: contains not printable characters */
    private static int f723 = 0;

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private static int f724 = -684344474;

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private static short[] f725 = null;

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private static byte[] f726 = {37, 79, -100, -93, -109, -99, -85, -112, -97, -107, -80, -30, 73, -84, -101, -28, 73, -95, -92, -108, -84, -115, -82, -118, -97, -16, 86, -106, -94, -110, -80, -119, -90, -88, -120, -82, -30, 75, -96, -102, -99, -54, 36, -55, 46, 27, 24, 37, 16, 108, -39, 28, 14, 31, 32, 28, 29, 24, 31, 34, 22, 114, -49, 28, 108, -32, 31, 88, -40, 15, 27, 114, -50, 24, 113, -42, 22, 34, 13, 36, 27, 113, 3};

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private static int f727 = 5;

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private static int f728 = -1158122413;

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private static String m881(byte b, short s, int i, int i2, int i3) {
        String string;
        synchronized (k.ﮐ) {
            StringBuilder sb = new StringBuilder();
            int i4 = f727;
            int i5 = i + i4;
            boolean z = i5 == -1;
            if (z) {
                byte[] bArr = f726;
                i5 = bArr != null ? (byte) (bArr[f724 + i2] + i4) : (short) (f725[f724 + i2] + i4);
            }
            if (i5 > 0) {
                k.ｋ = ((i2 + i5) - 2) + f724 + (z ? 1 : 0);
                k.ﻐ = b;
                char c = (char) (i3 + f728);
                k.ﾇ = c;
                sb.append(c);
                k.ﻛ = k.ﾇ;
                k.ﾒ = 1;
                while (k.ﾒ < i5) {
                    byte[] bArr2 = f726;
                    if (bArr2 != null) {
                        int i6 = k.ｋ;
                        k.ｋ = i6 - 1;
                        k.ﾇ = (char) (k.ﻛ + (((byte) (bArr2[i6] + s)) ^ k.ﻐ));
                    } else {
                        short[] sArr = f725;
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

    @Override // com.ironsource.adqualitysdk.sdk.i.ee
    /* JADX INFO: renamed from: ｋ */
    public final du mo839(dr drVar, cp cpVar) {
        du duVarM873 = m884().m873(drVar, cpVar);
        try {
            Object objM832 = m885().m873(drVar, cpVar).m832();
            if (objM832 instanceof JSONObject) {
                return new du(((JSONObject) objM832).opt((String) duVarM873.m832()));
            }
            if (objM832 instanceof JSONArray) {
                return new du(((JSONArray) objM832).opt(duVarM873.m837().intValue()));
            }
            if (objM832 instanceof Map) {
                return new du(((Map) objM832).get(duVarM873.m832()));
            }
            if (objM832 instanceof List) {
                return new du(((List) objM832).get(duVarM873.m837().intValue()));
            }
            if (objM832.getClass().isArray()) {
                du duVar = new du(((Object[]) objM832)[duVarM873.m837().intValue()]);
                int i = f723 + R$styleable.AppCompatTheme_windowFixedWidthMinor;
                f722 = i % 128;
                if ((i % 2 == 0 ? '6' : '!') != '6') {
                    return duVar;
                }
                throw null;
            }
            String str = cpVar.ﺙ();
            StringBuilder sb = new StringBuilder();
            sb.append(m881((byte) TextUtils.getOffsetBefore("", 0), (short) (99 - View.resolveSizeAndState(0, 0, 0)), (-6) - (ViewConfiguration.getEdgeSlop() >> 16), View.resolveSize(0, 0) + 684344474, 1158122482 - ExpandableListView.getPackedPositionGroup(0L)).intern());
            sb.append(this);
            sb.append(m872());
            sb.append(m881((byte) Color.red(0), (short) ((ViewConfiguration.getFadingEdgeLength() >> 16) - 29), TextUtils.getCapsMode("", 0, 0) - 6, 684344516 - (ViewConfiguration.getTapTimeout() >> 16), 1158122471 - Color.green(0)).intern());
            sb.append(objM832);
            cq.m569(str, sb.toString(), null);
            du duVar2 = new du(null);
            int i2 = f722 + 81;
            f723 = i2 % 128;
            if ((i2 % 2 != 0 ? (char) 22 : 'G') != 22) {
                return duVar2;
            }
            throw null;
        } catch (Exception e) {
            String str2 = cpVar.ﺙ();
            StringBuilder sb2 = new StringBuilder();
            sb2.append(m881((byte) (ViewConfiguration.getMaximumFlingVelocity() >> 16), (short) (99 - (TypedValue.complexToFloat(0) > 0.0f ? 1 : (TypedValue.complexToFloat(0) == 0.0f ? 0 : -1))), (-5) - (ViewConfiguration.getZoomControlsTimeout() > 0L ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0L ? 0 : -1)), (ViewConfiguration.getWindowTouchSlop() >> 8) + 684344474, 1158122483 - (SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1))).intern());
            sb2.append(this);
            sb2.append(m872());
            cq.m569(str2, sb2.toString(), e);
        }
    }

    public eh(ee eeVar, ee eeVar2, dm dmVar) {
        super(eeVar, eeVar2, dmVar);
    }
}
