package com.mbridge.msdk.dycreator.baseview.extview;

import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.GradientDrawable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import android.view.MotionEvent;
import android.widget.RelativeLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.ironsource.mediationsdk.config.VersionInfo;
import com.ironsource.u6;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.dycreator.baseview.GradientOrientationUtils;
import com.mbridge.msdk.dycreator.baseview.cusview.MBridgeBaitClickView;
import com.mbridge.msdk.dycreator.baseview.inter.InterBase;
import com.mbridge.msdk.dycreator.engine.b;
import com.mbridge.msdk.dycreator.engine.c;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.tools.g0;
import com.mbridge.msdk.foundation.tools.o0;
import com.safedk.android.analytics.brandsafety.DetectTouchUtils;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public class MBExtMBridgeBaitClickView extends MBridgeBaitClickView implements InterBase {
    private Map<String, String> m;

    public MBExtMBridgeBaitClickView(@NonNull Context context) {
        super(context);
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent me) {
        DetectTouchUtils.viewOnTouch("com.mintegral.msdk", this, me);
        return super.dispatchTouchEvent(me);
    }

    @Override // android.widget.RelativeLayout, android.view.View
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        if (1 == 0) {
            setMeasuredDimension(0, 0);
        } else {
            super.onMeasure(widthMeasureSpec, heightMeasureSpec);
        }
    }

    public void setDynamicReport(String str, CampaignEx campaignEx) {
    }

    /* JADX INFO: renamed from: com.mbridge.msdk.dycreator.baseview.extview.MBExtMBridgeBaitClickView$1, reason: invalid class name */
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
                a[c.Q.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[c.h0.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                a[c.U.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                a[c.P.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                a[c.b.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                a[c.c.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                a[c.e.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                a[c.u.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                a[c.v.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                a[c.f.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                a[c.g.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                a[c.h.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                a[c.j.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                a[c.i.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                a[c.k.ordinal()] = 16;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                a[c.q.ordinal()] = 17;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                a[c.l.ordinal()] = 18;
            } catch (NoSuchFieldError unused18) {
            }
            try {
                a[c.m.ordinal()] = 19;
            } catch (NoSuchFieldError unused19) {
            }
            try {
                a[c.n.ordinal()] = 20;
            } catch (NoSuchFieldError unused20) {
            }
            try {
                a[c.o.ordinal()] = 21;
            } catch (NoSuchFieldError unused21) {
            }
            try {
                a[c.s.ordinal()] = 22;
            } catch (NoSuchFieldError unused22) {
            }
            try {
                a[c.t.ordinal()] = 23;
            } catch (NoSuchFieldError unused23) {
            }
            try {
                a[c.d0.ordinal()] = 24;
            } catch (NoSuchFieldError unused24) {
            }
            try {
                a[c.f0.ordinal()] = 25;
            } catch (NoSuchFieldError unused25) {
            }
            try {
                a[c.g0.ordinal()] = 26;
            } catch (NoSuchFieldError unused26) {
            }
            try {
                a[c.c0.ordinal()] = 27;
            } catch (NoSuchFieldError unused27) {
            }
            try {
                a[c.e0.ordinal()] = 28;
            } catch (NoSuchFieldError unused28) {
            }
            try {
                a[c.y.ordinal()] = 29;
            } catch (NoSuchFieldError unused29) {
            }
        }
    }

    public MBExtMBridgeBaitClickView(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        super(context);
        try {
            this.m = com.mbridge.msdk.dycreator.utils.c.a(context, attributeSet);
            setAttributeSet(attributeSet);
            setLayoutParams(generateLayoutParams(attributeSet));
            com.mbridge.msdk.dycreator.utils.c.a(this.m, this);
        } catch (Exception e) {
            o0.b("MBExtMBridgeBaitClickView", e.getMessage());
        }
    }

    @Override // android.widget.RelativeLayout, android.view.ViewGroup
    public RelativeLayout.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(0, 0);
        HashMap mapB = b.a().b();
        int attributeCount = attributeSet.getAttributeCount();
        for (int i = 0; i < attributeCount; i++) {
            c cVar = (c) mapB.get(attributeSet.getAttributeName(i));
            if (cVar != null) {
                switch (AnonymousClass1.a[cVar.ordinal()]) {
                    case 6:
                        String attributeValue = attributeSet.getAttributeValue(i);
                        if (attributeValue.startsWith("fill") || attributeValue.startsWith("match")) {
                            layoutParams.width = -1;
                        } else if (attributeValue.startsWith("w")) {
                            layoutParams.width = -2;
                        } else {
                            layoutParams.width = b.a().a(attributeValue);
                        }
                        break;
                    case MBridgeConstans.NOTIFY_CLICK_CLOSE_BUTTON /* 7 */:
                        String attributeValue2 = attributeSet.getAttributeValue(i);
                        if (attributeValue2.startsWith("fill") || attributeValue2.startsWith("match")) {
                            layoutParams.height = -1;
                        } else if (attributeValue2.startsWith("wrap")) {
                            layoutParams.height = -2;
                        } else {
                            layoutParams.height = b.a().a(attributeValue2);
                        }
                        break;
                    case MBridgeConstans.NOTIFY_CLICK_CLOSE_ALERT /* 8 */:
                        if (attributeSet.getAttributeBooleanValue(i, false)) {
                            layoutParams.addRule(14, -1);
                        }
                        break;
                    case MBridgeConstans.NOTIFY_CLICK_LINK /* 9 */:
                        if (attributeSet.getAttributeBooleanValue(i, false)) {
                            layoutParams.addRule(12, -1);
                        }
                        break;
                    case MBridgeConstans.WEBVIEW_RENDER_TYPE_BIG_TEMPLATE /* 10 */:
                        if (attributeSet.getAttributeBooleanValue(i, false)) {
                            layoutParams.addRule(10, -1);
                        }
                        break;
                    case MBridgeConstans.WEBVIEW_RENDER_TYPE_TEMPLATE /* 11 */:
                        if (attributeSet.getAttributeBooleanValue(i, false)) {
                            layoutParams.addRule(15, -1);
                        }
                        break;
                    case MBridgeConstans.WEBVIEW_RENDER_TYPE_END_CARD /* 12 */:
                        String attributeValue3 = attributeSet.getAttributeValue(i);
                        if (attributeValue3.startsWith("@+id")) {
                            layoutParams.addRule(3, attributeValue3.substring(5).hashCode());
                        }
                        break;
                    case 13:
                        String attributeValue4 = attributeSet.getAttributeValue(i);
                        if (attributeValue4.startsWith("@+id")) {
                            layoutParams.addRule(2, attributeValue4.substring(5).hashCode());
                        }
                        break;
                    case 14:
                        String attributeValue5 = attributeSet.getAttributeValue(i);
                        if (attributeValue5.startsWith("@+id")) {
                            layoutParams.addRule(0, attributeValue5.substring(5).hashCode());
                        }
                        break;
                    case 15:
                        String attributeValue6 = attributeSet.getAttributeValue(i);
                        if (attributeValue6.startsWith("@+id")) {
                            layoutParams.addRule(1, attributeValue6.substring(5).hashCode());
                        }
                        break;
                    case 16:
                        String attributeValue7 = attributeSet.getAttributeValue(i);
                        if (attributeValue7.startsWith("@+id")) {
                            layoutParams.addRule(17, attributeValue7.substring(5).hashCode());
                        }
                        break;
                    case MBridgeConstans.TEMPLATE_TYPE_WEB_RENDER_FAIL_PLAY /* 17 */:
                        int iA = b.a().a(attributeSet.getAttributeValue(i));
                        layoutParams.setMargins(iA, iA, iA, iA);
                        break;
                    case MBridgeConstans.TEMPLATE_TYPE_WEB_RENDER_FAIL_EC /* 18 */:
                        layoutParams.leftMargin = b.a().a(attributeSet.getAttributeValue(i));
                        break;
                    case 19:
                        layoutParams.rightMargin = b.a().a(attributeSet.getAttributeValue(i));
                        break;
                    case 20:
                        layoutParams.topMargin = b.a().a(attributeSet.getAttributeValue(i));
                        break;
                    case 21:
                        layoutParams.bottomMargin = b.a().a(attributeSet.getAttributeValue(i));
                        break;
                    case 22:
                        if (attributeSet.getAttributeBooleanValue(i, false)) {
                            layoutParams.addRule(11, -1);
                        }
                        break;
                    case 23:
                        if (attributeSet.getAttributeBooleanValue(i, false)) {
                            layoutParams.addRule(9, -1);
                        }
                        break;
                    case 24:
                        String attributeValue8 = attributeSet.getAttributeValue(i);
                        if (attributeValue8.startsWith("@+id")) {
                            layoutParams.addRule(6, attributeValue8.substring(5).hashCode());
                        }
                        break;
                    case u6.i /* 25 */:
                        String attributeValue9 = attributeSet.getAttributeValue(i);
                        if (attributeValue9.startsWith("@+id")) {
                            layoutParams.addRule(5, attributeValue9.substring(5).hashCode());
                        }
                        break;
                    case 26:
                        String attributeValue10 = attributeSet.getAttributeValue(i);
                        if (attributeValue10.startsWith("@+id")) {
                            layoutParams.addRule(7, attributeValue10.substring(5).hashCode());
                        }
                        break;
                    case 27:
                        String attributeValue11 = attributeSet.getAttributeValue(i);
                        if (attributeValue11.startsWith("@+id")) {
                            layoutParams.addRule(8, attributeValue11.substring(5).hashCode());
                        }
                        break;
                    case 28:
                        if (attributeSet.getAttributeBooleanValue(i, false)) {
                            layoutParams.addRule(13, -1);
                        }
                        break;
                    case 29:
                        if (attributeSet.getAttributeBooleanValue(i, false)) {
                            layoutParams.addRule(21, -1);
                        }
                        break;
                }
            }
        }
        return layoutParams;
    }

    public String getActionDes() {
        Map<String, String> map = this.m;
        return (map == null || !map.containsKey("mbridgeAction")) ? VersionInfo.MAVEN_GROUP : this.m.get("mbridgeAction");
    }

    public String getBindDataDes() {
        Map<String, String> map = this.m;
        return (map == null || !map.containsKey("mbridgeData")) ? VersionInfo.MAVEN_GROUP : this.m.get("mbridgeData");
    }

    public String getEffectDes() {
        Map<String, String> map = this.m;
        return (map == null || !map.containsKey("mbridgeEffect")) ? VersionInfo.MAVEN_GROUP : this.m.get("mbridgeEffect");
    }

    public String getReportDes() {
        Map<String, String> map = this.m;
        return (map == null || !map.containsKey("mbridgeReport")) ? VersionInfo.MAVEN_GROUP : this.m.get("mbridgeReport");
    }

    public String getStrategyDes() {
        Map<String, String> map = this.m;
        return (map == null || !map.containsKey("mbridgeStrategy")) ? VersionInfo.MAVEN_GROUP : this.m.get("mbridgeStrategy");
    }

    public void setAttributeSet(AttributeSet attributeSet) {
        String[] strArrSplit;
        HashMap mapC = b.a().c();
        int attributeCount = attributeSet.getAttributeCount();
        for (int i = 0; i < attributeCount; i++) {
            c cVar = (c) mapC.get(attributeSet.getAttributeName(i));
            if (cVar != null) {
                int i2 = AnonymousClass1.a[cVar.ordinal()];
                if (i2 != 1) {
                    if (i2 != 2) {
                        if (i2 != 3) {
                            if (i2 != 4) {
                                if (i2 == 5) {
                                    String attributeValue = attributeSet.getAttributeValue(i);
                                    if (!TextUtils.isEmpty(attributeValue)) {
                                        if (attributeValue.equals("invisible")) {
                                            setVisibility(4);
                                        } else if (attributeValue.equalsIgnoreCase("gone")) {
                                            setVisibility(8);
                                        }
                                    }
                                }
                            } else {
                                setGravity(b.a().b(attributeSet.getAttributeValue(i)));
                            }
                        } else {
                            int iA = b.a().a(attributeSet.getAttributeValue(i));
                            setPadding(iA, iA, iA, iA);
                        }
                    } else {
                        Log.i("litongtest", "设置背景颜色");
                        String attributeValue2 = attributeSet.getAttributeValue(i);
                        if (attributeValue2.startsWith("#")) {
                            try {
                                strArrSplit = attributeValue2.split("-");
                            } catch (Exception unused) {
                                strArrSplit = null;
                            }
                            if (strArrSplit != null && strArrSplit.length <= 2) {
                                setBackgroundColor(b.a().d(attributeSet.getAttributeValue(i)));
                            } else if (strArrSplit != null && strArrSplit.length == 3) {
                                try {
                                    GradientDrawable gradientDrawable = new GradientDrawable(GradientOrientationUtils.getOrientation(strArrSplit[2]), new int[]{Color.parseColor(strArrSplit[0]), Color.parseColor(strArrSplit[1])});
                                    gradientDrawable.setGradientType(0);
                                    setBackground(gradientDrawable);
                                } catch (Exception unused2) {
                                    setBackgroundColor(b.a().d(attributeSet.getAttributeValue(i)));
                                }
                            } else {
                                setBackgroundColor(b.a().d(attributeSet.getAttributeValue(i)));
                            }
                        } else {
                            if (attributeValue2.startsWith("@drawable/")) {
                                attributeValue2 = attributeValue2.substring(10);
                            }
                            setBackgroundResource(g0.a(com.mbridge.msdk.foundation.controller.c.m().d(), attributeValue2, "drawable"));
                        }
                    }
                } else {
                    String attributeValue3 = attributeSet.getAttributeValue(i);
                    if (attributeValue3.startsWith("@+id/")) {
                        setId(attributeValue3.substring(5).hashCode());
                    }
                }
            }
        }
    }

    public MBExtMBridgeBaitClickView(@NonNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }
}
