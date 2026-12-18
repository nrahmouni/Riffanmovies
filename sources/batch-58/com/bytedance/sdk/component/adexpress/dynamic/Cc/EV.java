package com.bytedance.sdk.component.adexpress.dynamic.Cc;

import android.text.TextUtils;
import android.widget.TextView;
import com.bytedance.sdk.component.adexpress.MY.hp;
import com.bytedance.sdk.component.utils.pP;
import com.safedk.android.internal.partials.PangleVideoBridge;
import java.text.DecimalFormat;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public class EV {
    private static final Set<String> IlO = Collections.unmodifiableSet(new HashSet(Arrays.asList("dislike", "close", "close-fill", "webview-close")));
    private static String MY;

    public static MY.EO IlO(String str, String str2, String str3, boolean z, boolean z2, int i, com.bytedance.sdk.component.adexpress.dynamic.tV.lEW lew, double d, int i2, double d2, String str4, hp hpVar) {
        int i3;
        int i4;
        float f;
        float f2;
        com.bytedance.sdk.component.adexpress.dynamic.tV.vCE vceCc;
        String strOptString = str;
        int i5 = i;
        String strTV = hpVar.tV();
        int iBc = hpVar.Bc();
        if (com.bytedance.sdk.component.adexpress.tV.MY() && i2 != 4 && (TextUtils.equals(str2, "text_star") || TextUtils.equals(str2, "score-count") || TextUtils.equals(str2, "score-count-type-1") || TextUtils.equals(str2, "score-count-type-2"))) {
            return new MY.EO(0.0f, 0.0f);
        }
        MY.EO eo = new MY.EO();
        if (strOptString.startsWith("<svg") || IlO.contains(str2)) {
            try {
                if ("close".equals(str2) || (com.bytedance.sdk.component.adexpress.tV.MY() && "close-fill".equals(str2))) {
                    float fOptDouble = (float) PangleVideoBridge.jsonObjectInit(str3).optDouble("fontSize");
                    eo.IlO = fOptDouble;
                    eo.MY = fOptDouble;
                    return eo;
                }
            } catch (Exception unused) {
            }
            eo.IlO = 10.0f;
            eo.MY = 10.0f;
            return eo;
        }
        if ("logo".equals(str2)) {
            if (!com.bytedance.sdk.component.adexpress.tV.MY() && ((!TextUtils.isEmpty(str) && strOptString.contains("adx:")) || MY())) {
                return MY() ? IlO(eo, strOptString, str3, MY) : IlO(eo, strOptString, str3, "");
            }
            eo.IlO = "union".equals(strOptString) ? 14.0f : 20.0f;
            eo.MY = 10.0f;
            if (com.bytedance.sdk.component.adexpress.tV.MY()) {
                String strTl = hpVar.tl();
                if ("union".equals(strOptString) && TextUtils.isEmpty(strTl)) {
                    eo.IlO = 0.0f;
                }
                String str5 = str2 + strOptString;
                float fMY = (float) MY(str3);
                if (str5.contains("logoad")) {
                    String strOOq = hpVar.OOq();
                    if (!TextUtils.isEmpty(strOOq)) {
                        return IlO(strOOq, str3);
                    }
                    eo.IlO = 0.0f;
                }
                eo.MY = fMY;
            }
            return eo;
        }
        if ("development-name".equals(str2)) {
            strOptString = pP.IlO(com.bytedance.sdk.component.adexpress.tV.IlO(), "tt_text_privacy_development") + strOptString;
        }
        if ("app-version".equals(str2)) {
            strOptString = pP.IlO(com.bytedance.sdk.component.adexpress.tV.IlO(), "tt_text_privacy_app_version") + strOptString;
        }
        if ("score-count".equals(str2)) {
            try {
                i3 = Integer.parseInt(strOptString);
            } catch (NumberFormatException unused2) {
                i3 = 0;
            }
            if (com.bytedance.sdk.component.adexpress.tV.MY() && i3 < 0) {
                return new MY.EO(0.0f, 0.0f);
            }
            return IlO("(" + String.format(pP.IlO(com.bytedance.sdk.component.adexpress.tV.IlO(), "tt_comment_num"), Integer.valueOf(i3)) + ")", str3);
        }
        if ("score-count-type-2".equals(str2)) {
            try {
                i4 = Integer.parseInt(strOptString);
            } catch (NumberFormatException unused3) {
                i4 = 0;
            }
            if (com.bytedance.sdk.component.adexpress.tV.MY() && i4 < 0) {
                return new MY.EO(0.0f, 0.0f);
            }
            return IlO("(" + String.format(new DecimalFormat("###,###,###").format(i4), Integer.valueOf(i4)) + ")", str3);
        }
        if ("feedback-dislike".equals(str2)) {
            if (!com.bytedance.sdk.component.adexpress.tV.MY()) {
                return IlO(pP.IlO(com.bytedance.sdk.component.adexpress.tV.IlO(), "tt_reward_feedback"), str3);
            }
            MY.EO eo2 = new MY.EO();
            float fMY2 = (float) MY(str3);
            eo2.IlO = fMY2;
            eo2.MY = fMY2;
            return eo2;
        }
        if ("skip-with-time-countdown".equals(str2) || TextUtils.equals("skip-with-countdowns-video-countdown", str2)) {
            if (!hpVar.IlO() || !com.bytedance.sdk.component.adexpress.tV.vCE.MY(strTV)) {
                return d < 10.0d ? IlO("0S", str3) : IlO("00S", str3);
            }
            if (((int) (d + 0.5d)) - iBc < 10) {
                return com.bytedance.sdk.component.adexpress.tV.MY() ? IlO("0s", str3) : IlO(String.format(pP.IlO(com.bytedance.sdk.component.adexpress.tV.IlO(), "tt_reward_full_skip"), "0"), str3);
            }
            return com.bytedance.sdk.component.adexpress.tV.MY() ? IlO("00s", str3) : IlO(String.format(pP.IlO(com.bytedance.sdk.component.adexpress.tV.IlO(), "tt_reward_full_skip"), "00"), str3);
        }
        if (TextUtils.equals("skip-with-countdowns-skip-btn", str2)) {
            return IlO("| " + pP.IlO(com.bytedance.sdk.component.adexpress.tV.IlO(), "tt_reward_screen_skip_tx"), str3);
        }
        if (TextUtils.equals("skip-with-countdowns-skip-countdown", str2)) {
            return IlO("| ".concat(String.valueOf(String.format(pP.IlO(com.bytedance.sdk.component.adexpress.tV.IlO(), "tt_reward_full_skip_count_down"), "00"))), str3);
        }
        if ("skip-with-time-skip-btn".equals(str2)) {
            MY.EO eoIlO = IlO("| " + pP.IlO(com.bytedance.sdk.component.adexpress.tV.IlO(), "tt_reward_screen_skip_tx"), str3);
            if (com.bytedance.sdk.component.adexpress.tV.MY()) {
                try {
                    eoIlO.MY = (float) ((((double) eoIlO.MY) * PangleVideoBridge.jsonObjectInit(str3).optDouble("lineHeight")) / 1.2d);
                } catch (Throwable unused4) {
                }
                eoIlO.IlO = eoIlO.MY;
            }
            return eoIlO;
        }
        if ("skip".equals(str2)) {
            return IlO(pP.IlO(com.bytedance.sdk.component.adexpress.tV.IlO(), "tt_reward_screen_skip_tx"), str3);
        }
        if ("timedown".equals(str2)) {
            return IlO("0.0", str3);
        }
        if ("text_star".equals(str2)) {
            return (!com.bytedance.sdk.component.adexpress.tV.MY() || (d2 >= 0.0d && d2 <= 5.0d)) ? IlO("0.0", str3) : new MY.EO(0.0f, 0.0f);
        }
        if (TextUtils.equals("privacy-detail", str2)) {
            return IlO("Permission list | Privacy policy", str3);
        }
        if ("arrowButton".equals(str2)) {
            return IlO("Download", str3);
        }
        if ("text".equals(str2) && com.bytedance.sdk.component.adexpress.tV.MY() && TextUtils.isEmpty(strOptString) && (vceCc = lew.NV().Cc()) != null) {
            strOptString = vceCc.qvT() != null ? lew.NV().Cc().qvT().optString(com.bytedance.sdk.component.adexpress.tV.Bc.EO(com.bytedance.sdk.component.adexpress.tV.IlO())) : "";
        }
        if ("fillButton".equals(str2) || "text".equals(str2) || "button".equals(str2) || "downloadWithIcon".equals(str2) || "downloadButton".equals(str2) || "laceButton".equals(str2) || "cardButton".equals(str2) || "colourMixtureButton".equals(str2) || "arrowButton".equals(str2) || (("source".equals(str2) && !(com.bytedance.sdk.component.adexpress.tV.MY() && "open_ad".equals(strTV))) || TextUtils.equals("app-version", str2) || TextUtils.equals("development-name", str2))) {
            return IlO(strOptString, str3);
        }
        try {
            JSONObject jSONObjectJsonObjectInit = PangleVideoBridge.jsonObjectInit(str3);
            int length = strOptString.length();
            float fOptDouble2 = (float) jSONObjectJsonObjectInit.optDouble("fontSize");
            float fOptDouble3 = (float) jSONObjectJsonObjectInit.optDouble("letterSpacing");
            float fOptDouble4 = (float) jSONObjectJsonObjectInit.optDouble("lineHeight");
            float fOptDouble5 = (float) jSONObjectJsonObjectInit.optDouble("maxWidth");
            float f3 = (length * (fOptDouble2 + fOptDouble3)) - fOptDouble3;
            if ("muted".equals(str2)) {
                eo.IlO = fOptDouble2;
                eo.MY = fOptDouble2;
                return eo;
            }
            if ("star".equals(str2)) {
                if (com.bytedance.sdk.component.adexpress.tV.MY() && (d2 < 0.0d || d2 > 5.0d || i2 != 4)) {
                    return new MY.EO(0.0f, 0.0f);
                }
                MY.EO eoIlO2 = IlO("str", str3);
                eoIlO2.IlO = fOptDouble2 * 5.0f;
                return eoIlO2;
            }
            if ("icon".equals(str2)) {
                eo.IlO = fOptDouble2;
                eo.MY = fOptDouble2;
                return eo;
            }
            if (z) {
                int i6 = ((int) (f3 / fOptDouble5)) + 1;
                if (z2 && i6 >= i5) {
                    i6 = i5;
                }
                f = (float) (((double) (fOptDouble4 * fOptDouble2 * i6)) * 1.2d);
                f2 = fOptDouble5;
            } else {
                f = (float) (((double) (fOptDouble4 * fOptDouble2)) * 1.2d);
                if (f3 > fOptDouble5) {
                    f2 = fOptDouble5;
                } else {
                    f2 = f3;
                }
            }
            if ("title".equals(str2) || (com.bytedance.sdk.component.adexpress.tV.MY() && "open_ad".equals(strTV) && "source".equals(str2))) {
                try {
                    MY.EO eoIlO3 = IlO(strOptString.replace('\n', ' '), str3, false);
                    if (z) {
                        int i7 = ((int) (f3 / fOptDouble5)) + 1;
                        if (!z2 || i7 < i5) {
                            i5 = i7;
                        }
                        eoIlO3.MY *= i5;
                    }
                    return eoIlO3;
                } catch (Exception unused5) {
                }
            }
            eo.IlO = f2;
            eo.MY = f;
            return eo;
        } catch (JSONException unused6) {
        }
    }

    public static double MY(String str) {
        try {
            return Double.parseDouble(PangleVideoBridge.jsonObjectInit(str).optString("fontSize"));
        } catch (Throwable unused) {
            return 0.0d;
        }
    }

    public static int[] MY(String str, float f, boolean z) {
        try {
            TextView textView = new TextView(com.bytedance.sdk.component.adexpress.tV.IlO());
            textView.setTextSize(f);
            textView.setText(str);
            textView.setIncludeFontPadding(false);
            if (z) {
                textView.setSingleLine();
            }
            textView.measure(-2, -2);
            return new int[]{textView.getMeasuredWidth() + 2, textView.getMeasuredHeight() + 2};
        } catch (Exception unused) {
            return new int[]{0, 0};
        }
    }

    public static boolean MY() {
        return !TextUtils.isEmpty(MY);
    }

    public static String IlO(String str) {
        String[] strArrSplit;
        return (TextUtils.isEmpty(str) || (strArrSplit = str.split("adx:")) == null || strArrSplit.length < 2) ? "" : strArrSplit[1];
    }

    private static MY.EO IlO(MY.EO eo, String str, String str2, String str3) {
        if (str.contains("union")) {
            eo.IlO = 0.0f;
            eo.MY = 0.0f;
        } else {
            if (TextUtils.isEmpty(str3)) {
                str3 = IlO(str);
            }
            if (TextUtils.isEmpty(str3)) {
                eo.IlO = 0.0f;
                eo.MY = 0.0f;
            } else {
                return IlO(str3, str2);
            }
        }
        return eo;
    }

    public static MY.EO IlO(String str, String str2) {
        return IlO(str, str2, false);
    }

    public static MY.EO IlO(String str, String str2, boolean z) {
        MY.EO eo = new MY.EO();
        try {
            JSONObject jSONObjectJsonObjectInit = PangleVideoBridge.jsonObjectInit(str2);
            int[] iArrIlO = IlO(str, (float) MY(str2), z);
            eo.IlO = iArrIlO[0];
            eo.MY = iArrIlO[1];
            if (jSONObjectJsonObjectInit.optDouble("lineHeight", 1.0d) == 0.0d) {
                eo.MY = 0.0f;
            }
        } catch (Exception unused) {
        }
        return eo;
    }

    public static int[] IlO(String str, float f, boolean z) {
        int[] iArrMY = MY(str, f, z);
        return new int[]{com.bytedance.sdk.component.adexpress.tV.Bc.MY(com.bytedance.sdk.component.adexpress.tV.IlO(), iArrMY[0]), com.bytedance.sdk.component.adexpress.tV.Bc.MY(com.bytedance.sdk.component.adexpress.tV.IlO(), iArrMY[1])};
    }

    public static String IlO() {
        return MY;
    }
}
