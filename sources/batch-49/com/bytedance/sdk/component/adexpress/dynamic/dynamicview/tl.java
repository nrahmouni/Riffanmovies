package com.bytedance.sdk.component.adexpress.dynamic.dynamicview;

import android.content.Context;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.ViewGroup;
import android.widget.TextView;
import com.safedk.android.analytics.brandsafety.DetectTouchUtils;
import java.text.DecimalFormat;
import java.util.ArrayList;
import org.json.JSONArray;
import org.json.JSONException;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public class tl extends vCE {
    private boolean IlO() {
        DynamicRootView dynamicRootView = ((Cc) this).bWL;
        return (dynamicRootView == null || dynamicRootView.getRenderRequest() == null || ((Cc) this).bWL.getRenderRequest().NV() == 4) ? false : true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent me) {
        DetectTouchUtils.viewOnTouch("com.bytedance.sdk", this, me);
        return super.dispatchTouchEvent(me);
    }

    @Override // android.widget.FrameLayout, android.view.View
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        if (1 == 0) {
            setMeasuredDimension(0, 0);
        } else {
            super.onMeasure(widthMeasureSpec, heightMeasureSpec);
        }
    }

    private void EV() {
        if (((Cc) this).ea instanceof com.bytedance.sdk.component.adexpress.vCE.IlO) {
            String text = getText();
            ArrayList arrayList = new ArrayList();
            try {
                JSONArray jSONArray = new JSONArray(text);
                for (int i = 0; i < jSONArray.length(); i++) {
                    arrayList.add(jSONArray.optString(i));
                }
            } catch (JSONException unused) {
                arrayList.add(text);
            }
            ((com.bytedance.sdk.component.adexpress.vCE.IlO) ((Cc) this).ea).setMaxLines(1);
            ((com.bytedance.sdk.component.adexpress.vCE.IlO) ((Cc) this).ea).setTextColor(((Cc) this).rp.Bc());
            ((com.bytedance.sdk.component.adexpress.vCE.IlO) ((Cc) this).ea).setTextSize(((Cc) this).rp.Cc());
            ((com.bytedance.sdk.component.adexpress.vCE.IlO) ((Cc) this).ea).setAnimationText(arrayList);
            ((com.bytedance.sdk.component.adexpress.vCE.IlO) ((Cc) this).ea).setAnimationType(((Cc) this).rp.ssS());
            ((com.bytedance.sdk.component.adexpress.vCE.IlO) ((Cc) this).ea).setAnimationDuration(((Cc) this).rp.BS() * 1000);
            ((com.bytedance.sdk.component.adexpress.vCE.IlO) ((Cc) this).ea).IlO();
        }
    }

    private void NV() {
        int iIlO;
        if (TextUtils.equals(((Cc) this).hp.NV().MY(), "source") || TextUtils.equals(((Cc) this).hp.NV().MY(), "title") || TextUtils.equals(((Cc) this).hp.NV().MY(), "text_star")) {
            int[] iArrMY = com.bytedance.sdk.component.adexpress.dynamic.Cc.EV.MY(((Cc) this).rp.vCE(), ((Cc) this).rp.Cc(), true);
            int iIlO2 = (int) com.bytedance.sdk.component.adexpress.tV.Bc.IlO(getContext(), ((Cc) this).rp.MY());
            int iIlO3 = (int) com.bytedance.sdk.component.adexpress.tV.Bc.IlO(getContext(), ((Cc) this).rp.EO());
            int iIlO4 = (int) com.bytedance.sdk.component.adexpress.tV.Bc.IlO(getContext(), ((Cc) this).rp.tV());
            int iIlO5 = (int) com.bytedance.sdk.component.adexpress.tV.Bc.IlO(getContext(), ((Cc) this).rp.IlO());
            int iMin = Math.min(iIlO2, iIlO5);
            if (TextUtils.equals(((Cc) this).hp.NV().MY(), "source") && (iIlO = ((((Cc) this).lEW - ((int) com.bytedance.sdk.component.adexpress.tV.Bc.IlO(getContext(), ((Cc) this).rp.Cc()))) - iIlO2) - iIlO5) > 1 && iIlO <= iMin * 2) {
                int i = iIlO / 2;
                ((Cc) this).ea.setPadding(iIlO3, iIlO2 - i, iIlO4, iIlO5 - (iIlO - i));
                return;
            }
            int i2 = (((iArrMY[1] + iIlO2) + iIlO5) - ((Cc) this).lEW) - 2;
            if (i2 <= 1) {
                return;
            }
            if (i2 <= iMin * 2) {
                int i3 = i2 / 2;
                ((Cc) this).ea.setPadding(iIlO3, iIlO2 - i3, iIlO4, iIlO5 - (i2 - i3));
            } else if (i2 > iIlO2 + iIlO5) {
                final int i4 = (i2 - iIlO2) - iIlO5;
                ((Cc) this).ea.setPadding(iIlO3, 0, iIlO4, 0);
                if (i4 <= ((int) com.bytedance.sdk.component.adexpress.tV.Bc.IlO(getContext(), 1.0f)) + 1) {
                    ((TextView) ((Cc) this).ea).setTextSize(((Cc) this).rp.Cc() - 1.0f);
                } else if (i4 <= (((int) com.bytedance.sdk.component.adexpress.tV.Bc.IlO(getContext(), 1.0f)) + 1) * 2) {
                    ((TextView) ((Cc) this).ea).setTextSize(((Cc) this).rp.Cc() - 2.0f);
                } else {
                    post(new Runnable() { // from class: com.bytedance.sdk.component.adexpress.dynamic.dynamicview.tl.1
                        @Override // java.lang.Runnable
                        public void run() {
                            try {
                                ViewGroup.LayoutParams layoutParams = ((Cc) tl.this).ea.getLayoutParams();
                                tl tlVar = tl.this;
                                layoutParams.height = ((Cc) tlVar).lEW + i4;
                                ((Cc) tlVar).ea.setLayoutParams(layoutParams);
                                ((Cc) tl.this).ea.setTranslationY(-i4);
                                ((ViewGroup) ((Cc) tl.this).ea.getParent()).setClipChildren(false);
                                ((ViewGroup) ((Cc) tl.this).ea.getParent().getParent()).setClipChildren(false);
                            } catch (Throwable unused) {
                            }
                        }
                    });
                }
            } else if (iIlO2 > iIlO5) {
                ((Cc) this).ea.setPadding(iIlO3, iIlO2 - (i2 - iMin), iIlO4, iIlO5 - iMin);
            } else {
                ((Cc) this).ea.setPadding(iIlO3, iIlO2 - iMin, iIlO4, iIlO5 - (i2 - iMin));
            }
        }
        if (TextUtils.equals(((Cc) this).hp.NV().MY(), "fillButton")) {
            ((Cc) this).ea.setTextAlignment(2);
            ((TextView) ((Cc) this).ea).setGravity(17);
        }
    }

    public String getText() {
        String strVCE = ((Cc) this).rp.vCE();
        if (TextUtils.isEmpty(strVCE)) {
            if (!com.bytedance.sdk.component.adexpress.tV.MY() && TextUtils.equals(((Cc) this).hp.NV().MY(), "text_star")) {
                strVCE = "5";
            }
            if (!com.bytedance.sdk.component.adexpress.tV.MY() && TextUtils.equals(((Cc) this).hp.NV().MY(), "score-count")) {
                strVCE = "6870";
            }
        }
        return (TextUtils.equals(((Cc) this).hp.NV().MY(), "title") || TextUtils.equals(((Cc) this).hp.NV().MY(), "subtitle")) ? strVCE.replace("\n", "") : strVCE;
    }

    public tl(Context context, DynamicRootView dynamicRootView, com.bytedance.sdk.component.adexpress.dynamic.tV.lEW lew) {
        super(context, dynamicRootView, lew);
        ((Cc) this).lEW += 6;
        if (((Cc) this).rp.zLG()) {
            com.bytedance.sdk.component.adexpress.vCE.IlO ilO = new com.bytedance.sdk.component.adexpress.vCE.IlO(context, ((Cc) this).rp.Bc(), ((Cc) this).rp.Cc(), 1, ((Cc) this).rp.lEW());
            ((Cc) this).ea = ilO;
            ilO.setMaxLines(1);
        } else {
            TextView textView = new TextView(context);
            ((Cc) this).ea = textView;
            textView.setIncludeFontPadding(false);
        }
        ((Cc) this).ea.setTag(Integer.valueOf(getClickArea()));
        addView(((Cc) this).ea, getWidgetLayoutParams());
    }

    public boolean DmF() {
        int i;
        super.DmF();
        if (TextUtils.isEmpty(getText())) {
            ((Cc) this).ea.setVisibility(4);
            return true;
        }
        if (((Cc) this).rp.zLG()) {
            EV();
            return true;
        }
        ((TextView) ((Cc) this).ea).setText(((Cc) this).rp.vCE());
        ((TextView) ((Cc) this).ea).setTextDirection(5);
        ((Cc) this).ea.setTextAlignment(((Cc) this).rp.lEW());
        ((TextView) ((Cc) this).ea).setTextColor(((Cc) this).rp.Bc());
        ((TextView) ((Cc) this).ea).setTextSize(((Cc) this).rp.Cc());
        if (!((Cc) this).rp.oeT()) {
            ((TextView) ((Cc) this).ea).setMaxLines(1);
            ((TextView) ((Cc) this).ea).setGravity(17);
            ((TextView) ((Cc) this).ea).setEllipsize(TextUtils.TruncateAt.END);
        } else {
            int iVAh = ((Cc) this).rp.vAh();
            if (iVAh > 0) {
                ((TextView) ((Cc) this).ea).setLines(iVAh);
                ((TextView) ((Cc) this).ea).setEllipsize(TextUtils.TruncateAt.END);
            }
        }
        com.bytedance.sdk.component.adexpress.dynamic.tV.lEW lew = ((Cc) this).hp;
        if (lew != null && lew.NV() != null) {
            if (com.bytedance.sdk.component.adexpress.tV.MY() && IlO() && (TextUtils.equals(((Cc) this).hp.NV().MY(), "text_star") || TextUtils.equals(((Cc) this).hp.NV().MY(), "score-count") || TextUtils.equals(((Cc) this).hp.NV().MY(), "score-count-type-1") || TextUtils.equals(((Cc) this).hp.NV().MY(), "score-count-type-2"))) {
                setVisibility(8);
                return true;
            }
            if (!TextUtils.equals(((Cc) this).hp.NV().MY(), "score-count") && !TextUtils.equals(((Cc) this).hp.NV().MY(), "score-count-type-2")) {
                if (TextUtils.equals(((Cc) this).hp.NV().MY(), "text_star")) {
                    double d = -1.0d;
                    try {
                        d = Double.parseDouble(getText());
                    } catch (Exception unused) {
                    }
                    if (d < 0.0d || d > 5.0d) {
                        if (com.bytedance.sdk.component.adexpress.tV.MY()) {
                            setVisibility(8);
                            return true;
                        }
                        ((Cc) this).ea.setVisibility(0);
                    }
                    ((TextView) ((Cc) this).ea).setIncludeFontPadding(false);
                    ((TextView) ((Cc) this).ea).setText(String.format("%.1f", Double.valueOf(d)));
                } else if (TextUtils.equals("privacy-detail", ((Cc) this).hp.NV().MY())) {
                    ((TextView) ((Cc) this).ea).setText("Permission list | Privacy policy");
                } else if (TextUtils.equals(((Cc) this).hp.NV().MY(), "development-name")) {
                    ((TextView) ((Cc) this).ea).setText(com.bytedance.sdk.component.utils.pP.IlO(com.bytedance.sdk.component.adexpress.tV.IlO(), "tt_text_privacy_development") + getText());
                } else if (TextUtils.equals(((Cc) this).hp.NV().MY(), "app-version")) {
                    ((TextView) ((Cc) this).ea).setText(com.bytedance.sdk.component.utils.pP.IlO(com.bytedance.sdk.component.adexpress.tV.IlO(), "tt_text_privacy_app_version") + getText());
                } else {
                    ((TextView) ((Cc) this).ea).setText(getText());
                }
            } else {
                try {
                    try {
                        i = Integer.parseInt(getText());
                    } catch (NumberFormatException unused2) {
                        i = -1;
                    }
                    if (i < 0) {
                        if (com.bytedance.sdk.component.adexpress.tV.MY()) {
                            setVisibility(8);
                            return true;
                        }
                        ((Cc) this).ea.setVisibility(0);
                    }
                    if (TextUtils.equals(((Cc) this).hp.NV().MY(), "score-count-type-2")) {
                        ((TextView) ((Cc) this).ea).setText(String.format(new DecimalFormat("(###,###,###)").format(i), Integer.valueOf(i)));
                        ((TextView) ((Cc) this).ea).setGravity(17);
                        return true;
                    }
                    IlO((TextView) ((Cc) this).ea, i, getContext(), "tt_comment_num");
                } catch (Exception unused3) {
                }
            }
            ((Cc) this).ea.setTextAlignment(((Cc) this).rp.lEW());
            ((TextView) ((Cc) this).ea).setGravity(((Cc) this).rp.DmF());
            if (com.bytedance.sdk.component.adexpress.tV.MY()) {
                NV();
            }
        }
        return true;
    }

    public void IlO(TextView textView, int i, Context context, String str) {
        textView.setText("(" + String.format(com.bytedance.sdk.component.utils.pP.IlO(context, str), Integer.valueOf(i)) + ")");
        if (i == -1) {
            textView.setVisibility(8);
        }
    }
}
