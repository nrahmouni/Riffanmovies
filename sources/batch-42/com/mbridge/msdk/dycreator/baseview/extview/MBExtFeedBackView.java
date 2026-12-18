package com.mbridge.msdk.dycreator.baseview.extview;

import android.content.Context;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import android.view.MotionEvent;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import com.ironsource.mediationsdk.config.VersionInfo;
import com.ironsource.u6;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.dycreator.baseview.inter.InterBase;
import com.mbridge.msdk.dycreator.engine.b;
import com.mbridge.msdk.dycreator.engine.c;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.same.report.l;
import com.mbridge.msdk.foundation.tools.g0;
import com.mbridge.msdk.foundation.tools.o0;
import com.mbridge.msdk.foundation.tools.t0;
import com.mbridge.msdk.widget.FeedBackButton;
import com.safedk.android.analytics.brandsafety.DetectTouchUtils;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public class MBExtFeedBackView extends FeedBackButton implements InterBase {
    private Map<String, String> a;
    private Map<String, Boolean> b;
    private String c;

    public MBExtFeedBackView(Context context) {
        super(context);
        this.c = VersionInfo.MAVEN_GROUP;
    }

    @Override // android.view.View
    public boolean dispatchTouchEvent(MotionEvent me) {
        DetectTouchUtils.viewOnTouch("com.mintegral.msdk", this, me);
        return super.dispatchTouchEvent(me);
    }

    @Override // android.widget.TextView, android.view.View
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        if (1 == 0) {
            setMeasuredDimension(0, 0);
        } else {
            super.onMeasure(widthMeasureSpec, heightMeasureSpec);
        }
    }

    /* JADX INFO: renamed from: com.mbridge.msdk.dycreator.baseview.extview.MBExtFeedBackView$1, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass1 {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[c.values().length];
            a = iArr;
            try {
                iArr[c.a.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[c.G.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[c.H.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                a[c.I.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                a[c.K.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                a[c.a0.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                a[c.b0.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                a[c.L.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                a[c.M.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                a[c.N.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                a[c.O.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                a[c.P.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                a[c.Q.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                a[c.R.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                a[c.S.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                a[c.W.ordinal()] = 16;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                a[c.Y.ordinal()] = 17;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                a[c.U.ordinal()] = 18;
            } catch (NoSuchFieldError unused18) {
            }
            try {
                a[c.h0.ordinal()] = 19;
            } catch (NoSuchFieldError unused19) {
            }
            try {
                a[c.i0.ordinal()] = 20;
            } catch (NoSuchFieldError unused20) {
            }
            try {
                a[c.j0.ordinal()] = 21;
            } catch (NoSuchFieldError unused21) {
            }
            try {
                a[c.k0.ordinal()] = 22;
            } catch (NoSuchFieldError unused22) {
            }
            try {
                a[c.l0.ordinal()] = 23;
            } catch (NoSuchFieldError unused23) {
            }
            try {
                a[c.m0.ordinal()] = 24;
            } catch (NoSuchFieldError unused24) {
            }
            try {
                a[c.n0.ordinal()] = 25;
            } catch (NoSuchFieldError unused25) {
            }
            try {
                a[c.b.ordinal()] = 26;
            } catch (NoSuchFieldError unused26) {
            }
            try {
                a[c.c.ordinal()] = 27;
            } catch (NoSuchFieldError unused27) {
            }
        }
    }

    public ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -1);
        HashMap mapB = b.a().b();
        int attributeCount = attributeSet.getAttributeCount();
        for (int i = 0; i < attributeCount; i++) {
            c cVar = (c) mapB.get(attributeSet.getAttributeName(i));
            if (cVar != null) {
                int i2 = AnonymousClass1.a[cVar.ordinal()];
                if (i2 == 26) {
                    String attributeValue = attributeSet.getAttributeValue(i);
                    if (attributeValue.startsWith("f") || attributeValue.startsWith("m")) {
                        layoutParams.width = -1;
                    } else if (attributeValue.startsWith("wrap")) {
                        layoutParams.width = -2;
                    } else {
                        layoutParams.width = b.a().a(attributeValue);
                    }
                } else if (i2 == 27) {
                    String attributeValue2 = attributeSet.getAttributeValue(i);
                    if (attributeValue2.startsWith("f") || attributeValue2.startsWith("m")) {
                        layoutParams.height = -1;
                    } else if (attributeValue2.startsWith("wrap")) {
                        layoutParams.height = -2;
                    } else {
                        layoutParams.height = b.a().a(attributeValue2);
                    }
                }
            }
        }
        return layoutParams;
    }

    public String getActionDes() {
        Map<String, String> map = this.a;
        return (map == null || !map.containsKey("mbridgeAction")) ? VersionInfo.MAVEN_GROUP : this.a.get("mbridgeAction");
    }

    public String getBindDataDes() {
        Map<String, String> map = this.a;
        return (map == null || !map.containsKey("mbridgeData")) ? VersionInfo.MAVEN_GROUP : this.a.get("mbridgeData");
    }

    public String getEffectDes() {
        Map<String, String> map = this.a;
        return (map == null || !map.containsKey("mbridgeEffect")) ? VersionInfo.MAVEN_GROUP : this.a.get("mbridgeEffect");
    }

    public String getReportDes() {
        Map<String, String> map = this.a;
        return (map == null || !map.containsKey("mbridgeReport")) ? VersionInfo.MAVEN_GROUP : this.a.get("mbridgeReport");
    }

    public String getStrategyDes() {
        Map<String, String> map = this.a;
        return (map == null || !map.containsKey("mbridgeStrategy")) ? VersionInfo.MAVEN_GROUP : this.a.get("mbridgeStrategy");
    }

    public MBExtFeedBackView(Context context, AttributeSet attributeSet) {
        super(context);
        this.c = VersionInfo.MAVEN_GROUP;
        try {
            this.a = com.mbridge.msdk.dycreator.utils.c.a(context, attributeSet);
            setAttributeSet(attributeSet);
            setLayoutParams(generateLayoutParams(attributeSet));
            com.mbridge.msdk.dycreator.utils.c.a(this.a, this);
        } catch (Exception e) {
            o0.b("MBExtFeedBackView", e.getMessage());
        }
    }

    @Override // android.widget.TextView, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        Map<String, Boolean> map = this.b;
        if (map != null && map.containsKey("mbridgeAttached") && this.b.get("mbridgeAttached").booleanValue()) {
            new l.b("mbridgeAttached").a().b(this.c);
        }
    }

    @Override // android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        Map<String, Boolean> map = this.b;
        if (map != null && map.containsKey("mbridgeDetached") && this.b.get("mbridgeDetached").booleanValue()) {
            new l.b("mbridgeDetached").a().b(this.c);
        }
    }

    public void setAttributeSet(AttributeSet attributeSet) {
        String strSubstring;
        HashMap mapC = b.a().c();
        int attributeCount = attributeSet.getAttributeCount();
        int iA = 0;
        int iA2 = 0;
        int iA3 = 0;
        int iA4 = 0;
        for (int i = 0; i < attributeCount; i++) {
            c cVar = (c) mapC.get(attributeSet.getAttributeName(i));
            if (cVar != null) {
                Log.d("setupview", cVar.toString());
                switch (AnonymousClass1.a[cVar.ordinal()]) {
                    case 1:
                        String attributeValue = attributeSet.getAttributeValue(i);
                        if (attributeValue.startsWith("@+id/")) {
                            setId(attributeValue.substring(5).hashCode());
                        }
                        break;
                    case 2:
                        String attributeValue2 = attributeSet.getAttributeValue(i);
                        if (!TextUtils.isEmpty(attributeValue2)) {
                            if (attributeValue2.startsWith("@string/")) {
                                setText(b.a().f(attributeSet.getAttributeValue(i)));
                            } else {
                                setText(attributeValue2);
                            }
                        }
                        break;
                    case 3:
                        String attributeValue3 = attributeSet.getAttributeValue(i);
                        if (!TextUtils.isEmpty(attributeValue3)) {
                            if (attributeValue3.equals("end")) {
                                setEllipsize(TextUtils.TruncateAt.END);
                            }
                            if (attributeValue3.equals("start")) {
                                setEllipsize(TextUtils.TruncateAt.START);
                            }
                            if (attributeValue3.equals("middle")) {
                                setEllipsize(TextUtils.TruncateAt.MIDDLE);
                            }
                            if (attributeValue3.equals("marquee")) {
                                setEllipsize(TextUtils.TruncateAt.MARQUEE);
                            }
                        }
                        break;
                    case 4:
                        setSingleLine(attributeSet.getAttributeBooleanValue(i, false));
                        break;
                    case 5:
                        setLines(attributeSet.getAttributeIntValue(i, 1));
                        break;
                    case 6:
                        String attributeValue4 = attributeSet.getAttributeValue(i);
                        if (attributeValue4.startsWith("@drawable/")) {
                            strSubstring = attributeValue4.substring(10);
                        } else {
                            strSubstring = VersionInfo.MAVEN_GROUP;
                        }
                        if (!TextUtils.isEmpty(strSubstring)) {
                            Drawable drawable = getResources().getDrawable(g0.a(com.mbridge.msdk.foundation.controller.c.m().d(), strSubstring, "drawable"));
                            drawable.setBounds(0, 0, t0.a(getContext(), 14.0f), t0.a(getContext(), 14.0f));
                            setCompoundDrawables(drawable, null, null, null);
                        }
                        break;
                    case MBridgeConstans.NOTIFY_CLICK_CLOSE_BUTTON /* 7 */:
                        setCompoundDrawablePadding(b.a().a(attributeSet.getAttributeValue(i)));
                        break;
                    case MBridgeConstans.NOTIFY_CLICK_CLOSE_ALERT /* 8 */:
                        setHorizontalFadingEdgeEnabled(attributeSet.getAttributeBooleanValue(i, false));
                        break;
                    case MBridgeConstans.NOTIFY_CLICK_LINK /* 9 */:
                        setHorizontallyScrolling(attributeSet.getAttributeBooleanValue(i, false));
                        break;
                    case MBridgeConstans.WEBVIEW_RENDER_TYPE_BIG_TEMPLATE /* 10 */:
                        setTextColor(b.a().d(attributeSet.getAttributeValue(i)));
                        break;
                    case MBridgeConstans.WEBVIEW_RENDER_TYPE_TEMPLATE /* 11 */:
                        String attributeValue5 = attributeSet.getAttributeValue(i);
                        if (!TextUtils.isEmpty(attributeValue5)) {
                            setTextSize(b.a().a(attributeValue5));
                        }
                        break;
                    case MBridgeConstans.WEBVIEW_RENDER_TYPE_END_CARD /* 12 */:
                        String attributeValue6 = attributeSet.getAttributeValue(i);
                        if (!TextUtils.isEmpty(attributeValue6)) {
                            if (attributeValue6.equals("invisible")) {
                                setVisibility(4);
                            } else if (attributeValue6.equalsIgnoreCase("gone")) {
                                setVisibility(8);
                            }
                        }
                        break;
                    case 13:
                        String attributeValue7 = attributeSet.getAttributeValue(i);
                        if (attributeValue7.startsWith("#")) {
                            setBackgroundColor(b.a().d(attributeSet.getAttributeValue(i)));
                        } else {
                            if (attributeValue7.startsWith("@drawable/")) {
                                attributeValue7 = attributeValue7.substring(10);
                            }
                            setBackgroundResource(getResources().getIdentifier(attributeValue7, "drawable", getContext().getPackageName()));
                        }
                        break;
                    case 14:
                        if ("bold".equalsIgnoreCase(attributeSet.getAttributeValue(i))) {
                            setTypeface(Typeface.defaultFromStyle(1));
                        }
                        break;
                    case 15:
                        String attributeValue8 = attributeSet.getAttributeValue(i);
                        String strSubstring2 = attributeValue8.substring(attributeValue8.indexOf("/") + 1);
                        setTextAppearance(getContext(), b.a().c("R.style." + strSubstring2));
                        break;
                    case 16:
                        String attributeValue9 = attributeSet.getAttributeValue(i);
                        if (!TextUtils.isEmpty(attributeValue9)) {
                            CharSequence charSequence = (String) com.mbridge.msdk.dycreator.utils.b.a.get(attributeValue9.substring(8));
                            if (!TextUtils.isEmpty(charSequence)) {
                                setContentDescription(charSequence);
                            }
                        }
                        break;
                    case MBridgeConstans.TEMPLATE_TYPE_WEB_RENDER_FAIL_PLAY /* 17 */:
                        String attributeValue10 = attributeSet.getAttributeValue(i);
                        if (!TextUtils.isEmpty(attributeValue10)) {
                            String str = (String) com.mbridge.msdk.dycreator.utils.b.a.get(attributeValue10.substring(8));
                            if (!TextUtils.isEmpty(str)) {
                                setTag(str);
                            }
                        }
                        break;
                    case MBridgeConstans.TEMPLATE_TYPE_WEB_RENDER_FAIL_EC /* 18 */:
                        setGravity(b.a().b(attributeSet.getAttributeValue(i)));
                        break;
                    case 19:
                        int iA5 = b.a().a(attributeSet.getAttributeValue(i));
                        setPadding(iA5, iA5, iA5, iA5);
                        break;
                    case 20:
                        iA4 = b.a().a(attributeSet.getAttributeValue(i));
                        setPadding(iA, iA4, iA2, iA3);
                        break;
                    case 21:
                        iA3 = b.a().a(attributeSet.getAttributeValue(i));
                        setPadding(iA, iA4, iA2, iA3);
                        break;
                    case 22:
                        iA = b.a().a(attributeSet.getAttributeValue(i));
                        setPadding(iA, iA4, iA2, iA3);
                        break;
                    case 23:
                        iA2 = b.a().a(attributeSet.getAttributeValue(i));
                        setPadding(iA, iA4, iA2, iA3);
                        break;
                    case 24:
                        setPadding(b.a().a(attributeSet.getAttributeValue(i)), iA4, iA2, iA3);
                        break;
                    case u6.i /* 25 */:
                        setPadding(iA, iA4, b.a().a(attributeSet.getAttributeValue(i)), iA3);
                        break;
                }
            }
        }
    }

    public void setDynamicReport(String str, CampaignEx campaignEx) {
        this.b = com.mbridge.msdk.dycreator.utils.c.a(str);
        if (campaignEx != null) {
            this.c = campaignEx.getCampaignUnitId();
        }
    }

    public MBExtFeedBackView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.c = VersionInfo.MAVEN_GROUP;
    }
}
